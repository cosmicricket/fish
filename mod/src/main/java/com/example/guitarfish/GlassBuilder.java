package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;

// Click one corner, click the other, and a flat sheet of tank glass goes up between them.
// The first corner and the reach are kept on the item, so the preview can read them on the client.
class GlassBuilder extends ToolItem {
    private static final long MOST = 32768L;
    private static final int NEAREST = 2, FARTHEST = 32, USUAL = 5;

    // the flat sheet two corners make
    record Plan(BlockPos a, BlockPos b, Direction side, Block block) {
        long size() {
            return (Math.abs(b.getX() - a.getX()) + 1L) * (Math.abs(b.getY() - a.getY()) + 1L) * (Math.abs(b.getZ() - a.getZ()) + 1L);
        }
    }

    static CompoundTag data(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    private static void save(ItemStack stack, CompoundTag tag) {
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    static int reach(ItemStack stack) {
        CompoundTag tag = data(stack);
        return tag.contains("reach") ? tag.getInt("reach") : USUAL;
    }

    // the first corner, if one is set in this dimension
    static BlockPos corner(Level level, ItemStack stack) {
        CompoundTag tag = data(stack);
        if (!tag.contains("corner") || !tag.getString("dim").equals(level.dimension().location().toString())) return null;
        return BlockPos.of(tag.getLong("corner"));
    }

    // right click sets the corners; left click forgets the first one
    @Override
    void left(ServerPlayer player, ItemStack stack) {
        CompoundTag tag = data(stack);
        if (!tag.contains("corner")) return;
        tag.remove("corner");
        save(stack, tag);
        tell(player, "First corner cleared");
    }

    @Override
    void right(ServerPlayer player, ItemStack stack) { click(player, stack); }

    // setting a corner or the reach changes the item, which should not make the hand dip
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack before, ItemStack after, boolean slotChanged) {
        return slotChanged || !after.is(before.getItem());
    }

    // sneaking and scrolling moves the point in open air
    static void scroll(ServerPlayer player, int step) {
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof GlassBuilder)) return;
        CompoundTag tag = data(stack);
        int reach = Math.max(NEAREST, Math.min(FARTHEST, reach(stack) + Integer.signum(step)));
        tag.putInt("reach", reach);
        save(stack, tag);
        tell(player, reach + " blocks out");
    }

    // the space a click would use: against the block looked at, or out in the open
    static BlockPos aim(Player player, ItemStack stack) {
        int reach = reach(stack);
        Level level = player.level();
        BlockHitResult hit = block(player);
        Vec3 eye = player.getEyePosition();
        if (hit != null && hit.getLocation().distanceTo(eye) <= reach) {
            BlockPos at = hit.getBlockPos();
            BlockState there = level.getBlockState(at);
            // a click on glass or grass uses that space, on anything else the space against it
            if (there.getBlock() instanceof ThinGlassBlock || there.getBlock() instanceof GlassFloorBlock || there.canBeReplaced()) return at;
            return at.relative(hit.getDirection());
        }
        return BlockPos.containing(eye.add(player.getViewVector(1.0F).scale(reach)));
    }

    private static Block held(Player player) {
        return player.getOffhandItem().getItem() instanceof BlockItem item ? item.getBlock() : null;
    }

    // always one flat sheet: the direction the corners differ least in is kept at the first corner
    static Plan plan(Player player, BlockPos a, BlockPos at) {
        Block held = held(player);
        int dx = Math.abs(at.getX() - a.getX()), dy = Math.abs(at.getY() - a.getY()), dz = Math.abs(at.getZ() - a.getZ());
        if (held instanceof GlassFloorBlock || (dy < dx && dy < dz)) {
            return new Plan(a, new BlockPos(at.getX(), a.getY(), at.getZ()), null, glass("glass_floor"));
        }
        Block wall = glass(held instanceof HalfThinGlassBlock ? "half_thin_glass" : "thin_glass");
        // a single column faces the way you are looking
        boolean north = dx == 0 && dz == 0 ? player.getDirection().getAxis() == Direction.Axis.Z : dx >= dz;
        if (north) {
            Direction side = player.getZ() > a.getZ() + 0.5D ? Direction.NORTH : Direction.SOUTH;     // the far side from you
            return new Plan(a, new BlockPos(at.getX(), at.getY(), a.getZ()), side, wall);
        }
        Direction side = player.getX() > a.getX() + 0.5D ? Direction.WEST : Direction.EAST;
        return new Plan(a, new BlockPos(a.getX(), at.getY(), at.getZ()), side, wall);
    }

    private static Block glass(String id) {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("guitarfish", id));
    }

    private static void click(ServerPlayer player, ItemStack stack) {
        ServerLevel level = player.serverLevel();
        BlockPos at = aim(player, stack);
        BlockPos a = corner(level, stack);
        CompoundTag tag = data(stack);
        if (a == null) {
            tag.putLong("corner", at.asLong());
            tag.putString("dim", level.dimension().location().toString());
            save(stack, tag);
            done(player, "Now click the other corner");
            return;
        }
        Plan plan = plan(player, a, at);
        if (plan.size() > MOST) {
            tell(player, "Too big, pick a closer corner");
            return;
        }
        Block block = plan.block();
        List<BlockPos> placed = new ArrayList<>();
        for (BlockPos next : BlockPos.betweenClosed(plan.a(), plan.b())) {
            BlockPos pos = next.immutable();
            BlockState state = join(level, pos, block, plan.side());
            if (state == null) continue;
            level.setBlock(pos, state, 3);
            placed.add(pos);
        }
        // go over every new pane and its neighbours once more, so no turn is left with a wall missing
        for (BlockPos pos : placed) {
            for (Direction d : new Direction[] { Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST }) {
                BlockPos near = d == Direction.UP ? pos : pos.relative(d);
                BlockState old = level.getBlockState(near);
                if (!(old.getBlock() instanceof ThinGlassBlock pane) || !pane.turns()) continue;
                BlockState closed = Sides.corner(old, level, near);
                if (closed != old) level.setBlock(near, closed, 3);
            }
        }
        for (BlockPos pos : placed) {
            if (block instanceof ThinGlassBlock) ThinGlassBlock.refresh(level, pos);
            else level.setBlock(pos, Block.updateFromNeighbourShapes(level.getBlockState(pos), level, pos), 3);
        }
        tag.remove("corner");
        save(stack, tag);
        done(player, "Placed " + placed.size() + " glass");
    }

    // what goes in this space: new glass, or another side on glass already there; null if something is in the way
    private static BlockState join(ServerLevel level, BlockPos pos, Block block, Direction side) {
        BlockState was = level.getBlockState(pos);
        if (!was.is(block) && !was.canBeReplaced()) return null;
        BlockState state = was.is(block) ? was : block.defaultBlockState();
        if (side != null && Sides.doubled(level, pos, side)) return null;
        if (side != null) state = state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side), true);
        if (!(block instanceof HalfThinGlassBlock) && was.getFluidState().getType() == Fluids.WATER) {
            state = state.setValue(BlockStateProperties.WATERLOGGED, true);
        }
        return state;
    }

    private static void done(ServerPlayer player, String words) {
        player.playNotifySound(SoundEvents.GLASS_PLACE, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
        tell(player, words);
    }

    @Override
    String help() { return "Right click two corners for a flat sheet of glass, on blocks or in open air. Sneak and scroll for distance. Left click: cancel. Half glass or glass floor in your other hand picks those."; }
}
