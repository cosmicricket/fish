package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import java.util.function.Predicate;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

class Sides {
    // which side of the cell a new flat piece takes: the side you are looking toward, wherever
    // in the space you aim. A second side only goes in when you come at it facing another way.
    static Direction pick(BlockPlaceContext context) {
        Direction same = continued(context);
        if (same != null) return same;
        Direction face = context.getClickedFace();
        Player player = context.getPlayer();
        // sneaking on a floor or ceiling lays it flat
        if (!face.getAxis().isHorizontal() && player != null && player.isShiftKeyDown()) return face.getOpposite();
        return context.getHorizontalDirection();
    }

    // clicking the thin edge of a pane carries the same wall on, up, down or sideways
    static Direction continued(BlockPlaceContext context) {
        Vec3 spot = context.getClickLocation();
        Direction face = context.getClickedFace();
        BlockPos pos = BlockPos.containing(spot.x - face.getStepX() * 0.01D, spot.y - face.getStepY() * 0.01D,
                spot.z - face.getStepZ() * 0.01D);
        BlockState state = context.getLevel().getBlockState(pos);
        if (!(state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock)) return null;
        Direction best = null;
        double nearest = 0.15D;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (d.getAxis() == face.getAxis() || !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) continue;
            double away = d.getAxis() == Direction.Axis.X
                    ? Math.abs(spot.x - pos.getX() - (d.getStepX() > 0 ? 1 : 0))
                    : Math.abs(spot.z - pos.getZ() - (d.getStepZ() > 0 ? 1 : 0));
            if (away < nearest) {
                nearest = away;
                best = d;
            }
        }
        return best;
    }

    // is there already glass on the far face of this same boundary, in the space next door
    static boolean doubled(BlockPlaceContext context, Direction side) {
        return doubled(context.getLevel(), context.getClickedPos(), side);
    }

    static boolean doubled(BlockGetter level, BlockPos pos, Direction side) {
        BlockState next = level.getBlockState(pos.relative(side));
        Direction back = side.getOpposite();
        if (next.getBlock() instanceof ThinGlassBlock) return next.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(back));
        if (next.getBlock() instanceof FramedGlassBlock) {
            return back.getAxis().isHorizontal() && next.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(back));
        }
        // tank glass has a wall wherever it is not joined
        return next.getBlock() instanceof TankGlassBlock && !next.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(back));
    }

    // to animals a glass wall stands half a block higher than it looks, so they can't hop or swim over
    static VoxelShape tall(VoxelShape shape, CollisionContext context, Predicate<Direction> wall) {
        if (!(context instanceof EntityCollisionContext entity) || !(entity.getEntity() instanceof LivingEntity living) || living instanceof Player) return shape;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (wall.test(d)) shape = Shapes.or(shape, slab(d).move(0.0D, 0.5D, 0.0D));
        }
        return shape;
    }

    private static boolean walled(BlockState state, Direction side) {
        return (state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock)
                && !(state.getBlock() instanceof GlazedGlassBlock) && state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side));
    }

    // where a run of glass turns, the corner space gets its second wall so no water gets out
    static BlockState corner(BlockState state, BlockGetter level, BlockPos pos) {
        for (Direction wall : Direction.Plane.HORIZONTAL) {
            if (!state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(wall))) continue;
            BlockState behind = level.getBlockState(pos.relative(wall.getOpposite()));
            for (Direction turn : new Direction[] { wall.getClockWise(), wall.getCounterClockWise() }) {
                // the other run arrives from behind, and this one does not carry on past the turn
                if (walled(behind, turn) && !walled(level.getBlockState(pos.relative(turn)), wall) && !doubled(level, pos, turn)) {
                    state = state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(turn), true);
                }
            }
        }
        return state;
    }

    // Several panes can share a space, say one from each of two tanks standing close. Breaking takes only
    // the one being looked at. Gives that side, or null when there is just the one and it breaks as usual.
    static Direction aimed(BlockState state, BlockPos pos, Player player, Iterable<Direction> panes) {
        int count = 0;
        for (Direction d : panes) if (state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) count++;
        if (count < 2 || !(player.pick(player.blockInteractionRange() + 1.0D, 1.0F, false) instanceof BlockHitResult hit)
                || !hit.getBlockPos().equals(pos)) return null;
        Vec3 at = hit.getLocation().subtract(pos.getX(), pos.getY(), pos.getZ());
        Direction best = null;
        double nearest = 9.0D;
        for (Direction d : panes) {
            if (!state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) continue;
            double v = at.get(d.getAxis());
            double gap = Math.max(0.0D, d.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 0.9375D - v : v - 0.0625D);
            if (d == hit.getDirection().getOpposite()) gap -= 0.001D;
            if (gap < nearest) {
                nearest = gap;
                best = d;
            }
        }
        return best;
    }

    // do two pieces of glass have a wall on the same side, so that they actually touch?
    static boolean shares(BlockState a, BlockState b) {
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (a.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)) && b.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) return true;
        }
        return false;
    }

    static VoxelShape slab(Direction d) {
        double t = 1.0D / 16.0D;
        int x = d.getStepX(), y = d.getStepY(), z = d.getStepZ();
        return Shapes.box(x > 0 ? 1 - t : 0, y > 0 ? 1 - t : 0, z > 0 ? 1 - t : 0,
                x < 0 ? t : 1, y < 0 ? t : 1, z < 0 ? t : 1);
    }
}
