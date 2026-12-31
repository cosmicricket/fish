package com.example.guitarfish;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;

// When water reaches this mod's glass, a closed-in tank fills right up: sideways and down from that
// water, glass spaces included. If the space is open to somewhere bigger, nothing is changed.
public class TankFill {
    private static final int LIMIT = 32768;
    private static final int REST = 40;        // ticks before the same space is looked at again
    private static final Direction[] WAYS = { Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST };
    private static final WeakHashMap<Level, Long2LongOpenHashMap> SEEN = new WeakHashMap<>();
    private static boolean busy;

    public static void fill(Level level, BlockPos start) {
        if (level.isClientSide || busy) return;
        long now = level.getGameTime();
        Long2LongOpenHashMap seenAt = SEEN.computeIfAbsent(level, l -> new Long2LongOpenHashMap());
        if (seenAt.containsKey(start.asLong()) && now - seenAt.get(start.asLong()) < REST) return;
        if (seenAt.size() > 200000) seenAt.clear();

        BlockState first = level.getBlockState(start);
        BlockState water = first.getBlock() instanceof TintedWaterBlock ? first : Blocks.WATER.defaultBlockState();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> seen = new HashSet<>();
        List<BlockPos> dry = new ArrayList<>();
        queue.add(start.immutable());
        seen.add(start.immutable());
        boolean closed = true;
        while (closed && !queue.isEmpty()) {
            BlockPos pos = queue.poll();
            BlockState state = level.getBlockState(pos);
            if (needsWater(state)) dry.add(pos);
            for (Direction d : WAYS) {
                BlockPos next = pos.relative(d);
                if (seen.contains(next)) continue;
                if (!level.isLoaded(next) || level.isOutsideBuildHeight(next)) {
                    closed = false;
                    break;
                }
                BlockState there = level.getBlockState(next);
                if (WaterDyeItem.pane(state, d) || WaterDyeItem.pane(there, d.getOpposite()) || !open(there)) continue;
                seen.add(next);
                queue.add(next);
            }
            if (seen.size() > LIMIT) closed = false;
        }
        for (BlockPos pos : seen) seenAt.put(pos.asLong(), now);
        if (!closed) return;

        busy = true;
        try {
            for (BlockPos pos : dry) {
                BlockState state = level.getBlockState(pos);
                if (state.getBlock() instanceof ThinGlassBlock) {
                    level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 2 | 16);
                } else {
                    BlockState put = water;
                    if (put.getBlock() instanceof TintedWaterBlock) {
                        put = put.setValue(TintedWaterBlock.SURFACE,
                                !level.getFluidState(pos.above()).getType().isSame(Fluids.WATER));
                    }
                    level.setBlock(pos, put, 2 | 16);
                }
            }
        } finally {
            busy = false;
        }
    }

    private static boolean glass(BlockState state) {
        return state.getBlock() instanceof ThinGlassBlock && !(state.getBlock() instanceof HalfThinGlassBlock);
    }

    // somewhere water can be
    private static boolean open(BlockState state) {
        return state.isAir() || glass(state) || !state.getFluidState().isEmpty();
    }

    // air, running water, or a glass space with none in it
    private static boolean needsWater(BlockState state) {
        if (glass(state)) return !state.getValue(BlockStateProperties.WATERLOGGED);
        return state.isAir() || (state.is(Blocks.WATER) && !state.getFluidState().isSource());
    }
}
