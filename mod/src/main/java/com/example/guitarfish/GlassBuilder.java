package com.example.guitarfish;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;

// Click one corner, click the other, and a flat sheet of tank glass goes up between them.
class GlassBuilder extends ToolItem {
    private record Mark(BlockPos pos, BlockState was, BlockState put) {}

    private static final Map<UUID, Mark> FIRST = new HashMap<>();
    private static final long MOST = 32768L;

    @Override
    void left(ServerPlayer player, ItemStack stack) { click(player); }

    @Override
    void right(ServerPlayer player, ItemStack stack) { click(player); }

    private static Block glass(String id) {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath("guitarfish", id));
    }

    private static void click(ServerPlayer player) {
        BlockHitResult hit = block(player);
        if (hit == null) return;
        ServerLevel level = player.serverLevel();
        BlockPos at = hit.getBlockPos();
        BlockState there = level.getBlockState(at);
        // a click on glass or grass uses that space, on anything else the space against it
        if (!(there.getBlock() instanceof ThinGlassBlock || there.getBlock() instanceof GlassFloorBlock || there.canBeReplaced())) {
            at = at.relative(hit.getDirection());
        }
        // half glass in the other hand builds half glass, glass floor lays floor; otherwise it follows the corners
        Block held = player.getOffhandItem().getItem() instanceof BlockItem item ? item.getBlock() : null;
        boolean half = held instanceof HalfThinGlassBlock;
        Block wall = glass(half ? "half_thin_glass" : "thin_glass");

        Mark first = FIRST.get(player.getUUID());
        if (first == null) {
            BlockState was = level.getBlockState(at);
            BlockState put = held instanceof GlassFloorBlock ? join(level, at, held, null) : join(level, at, wall, player.getDirection());
            if (put == null) return;
            level.setBlock(at, put, 3);
            if (put.getBlock() instanceof ThinGlassBlock) ThinGlassBlock.refresh(level, at);
            FIRST.put(player.getUUID(), new Mark(at, was, level.getBlockState(at)));
            done(player, "Now click the other corner");
            return;
        }

        BlockPos a = first.pos();
        int dx = Math.abs(at.getX() - a.getX()), dy = Math.abs(at.getY() - a.getY()), dz = Math.abs(at.getZ() - a.getZ());
        // always one flat sheet: the direction the corners differ least in is kept at the first corner
        boolean floor = held instanceof GlassFloorBlock || (dy < dx && dy < dz);
        BlockPos b;
        Direction side = null;
        if (floor) b = new BlockPos(at.getX(), a.getY(), at.getZ());
        else if (dx >= dz) {
            b = new BlockPos(at.getX(), at.getY(), a.getZ());
            side = player.getZ() > a.getZ() + 0.5D ? Direction.NORTH : Direction.SOUTH;     // the far side from you
        } else {
            b = new BlockPos(a.getX(), at.getY(), at.getZ());
            side = player.getX() > a.getX() + 0.5D ? Direction.WEST : Direction.EAST;
        }
        if ((Math.abs(b.getX() - a.getX()) + 1L) * (Math.abs(b.getY() - a.getY()) + 1L) * (Math.abs(b.getZ() - a.getZ()) + 1L) > MOST) {
            tell(player, "Too big, pick a closer corner");
            return;
        }
        Block block = floor ? glass("glass_floor") : wall;
        // the marker is laid again so it faces the same way as the rest
        if (level.getBlockState(a) == first.put()) level.setBlock(a, first.was(), 3);
        List<BlockPos> placed = new ArrayList<>();
        for (BlockPos next : BlockPos.betweenClosed(a, b)) {
            BlockPos pos = next.immutable();
            BlockState state = join(level, pos, block, side);
            if (state == null) continue;
            level.setBlock(pos, state, 3);
            placed.add(pos);
        }
        for (BlockPos pos : placed) {
            if (block instanceof ThinGlassBlock) ThinGlassBlock.refresh(level, pos);
            else level.setBlock(pos, Block.updateFromNeighbourShapes(level.getBlockState(pos), level, pos), 3);
        }
        FIRST.remove(player.getUUID());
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

    // putting the tool away forgets the first corner; the glass block stays as it is
    static void switched(LivingEquipmentChangeEvent event) {
        if (event.getSlot() == EquipmentSlot.MAINHAND && !(event.getTo().getItem() instanceof GlassBuilder)) {
            FIRST.remove(event.getEntity().getUUID());
        }
    }

    @Override
    String help() { return "Click one corner, then the other, for a flat sheet of glass. Half glass or glass floor in your other hand picks those."; }
}
