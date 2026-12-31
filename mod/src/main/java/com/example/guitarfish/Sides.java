package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

class Sides {
    // which side of the cell a new flat piece sticks to: against a wall you click,
    // on your near edge when you click a floor, flat on the floor or ceiling if sneaking
    static Direction pick(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Player player = context.getPlayer();
        if (!face.getAxis().isHorizontal() && (player == null || !player.isShiftKeyDown())) {
            Direction same = continued(context);
            if (same != null) return same;
        }
        if (face.getAxis().isHorizontal() || player == null || player.isShiftKeyDown()) return face.getOpposite();
        return context.getHorizontalDirection().getOpposite();
    }

    // clicking the top or bottom edge of a pane carries the same wall on upwards or downwards
    static Direction continued(BlockPlaceContext context) {
        Vec3 spot = context.getClickLocation();
        Direction face = context.getClickedFace();
        BlockPos pos = BlockPos.containing(spot.x, spot.y - face.getStepY() * 0.01D, spot.z);
        BlockState state = context.getLevel().getBlockState(pos);
        if (!(state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock)) return null;
        Direction best = null;
        double nearest = 0.3D;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (!state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) continue;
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

    static VoxelShape slab(Direction d) {
        double t = 1.0D / 16.0D;
        int x = d.getStepX(), y = d.getStepY(), z = d.getStepZ();
        return Shapes.box(x > 0 ? 1 - t : 0, y > 0 ? 1 - t : 0, z > 0 ? 1 - t : 0,
                x < 0 ? t : 1, y < 0 ? t : 1, z < 0 ? t : 1);
    }
}
