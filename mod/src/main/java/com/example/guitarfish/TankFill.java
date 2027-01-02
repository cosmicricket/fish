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

    private record Pouring(BlockPos pos, long time) {}

    private static final WeakHashMap<Level, List<Pouring>> POURS = new WeakHashMap<>();

    static void pour(Level level, BlockPos pos) {
        if (!level.isClientSide) POURS.computeIfAbsent(level, l -> new ArrayList<>()).add(new Pouring(pos.immutable(), level.getGameTime()));
    }

    // was water just poured near here; breaking or placing blocks next to water never counts
    public static boolean poured(Level level, BlockPos pos) {
        List<Pouring> list = POURS.get(level);
        if (list == null) return false;
        list.removeIf(p -> level.getGameTime() - p.time() > 100);
        for (Pouring p : list) {
            if (p.pos().distManhattan(pos) <= 10) return true;
        }
        return false;
    }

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
                if (WaterDyeItem.pane(state, d) || WaterDyeItem.pane(there, d.getOpposite()) || !roomy(there)) continue;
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

    static boolean glass(BlockState state) {
        return state.getBlock() instanceof ThinGlassBlock && !(state.getBlock() instanceof HalfThinGlassBlock);
    }

    // somewhere water can be
    private static boolean roomy(BlockState state) {
        return state.isAir() || glass(state) || !state.getFluidState().isEmpty();
    }

    // air, running water, or a glass space with none in it
    private static boolean needsWater(BlockState state) {
        if (glass(state)) return !state.getValue(BlockStateProperties.WATERLOGGED);
        return state.isAir() || (state.is(Blocks.WATER) && !state.getFluidState().isSource());
    }

    // for the big buckets and the head counter

    static boolean open(BlockState state) {
        return state.isAir() || glass(state) || !state.getFluidState().isEmpty() || state.canBeReplaced()
                || state.getBlock() instanceof FacadeBlock;
    }

    static boolean blocked(BlockState from, BlockState to, Direction d) {
        return WaterDyeItem.pane(from, d) || WaterDyeItem.pane(to, d.getOpposite())
                || (from.getBlock() instanceof FacadeBlock && FacadeBlock.has(from, d))
                || (to.getBlock() instanceof FacadeBlock && FacadeBlock.has(to, d.getOpposite()));
    }

    // every space reachable from the start; null if it is bigger than the limit
    static Set<BlockPos> spread(Level level, BlockPos start, Direction[] ways, java.util.function.Predicate<BlockState> into) {
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> seen = new HashSet<>();
        queue.add(start.immutable());
        seen.add(start.immutable());
        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            BlockState state = level.getBlockState(pos);
            for (Direction d : ways) {
                BlockPos next = pos.relative(d);
                if (seen.contains(next)) continue;
                if (level.isOutsideBuildHeight(next)) continue;
                if (!level.isLoaded(next)) return null;
                BlockState there = level.getBlockState(next);
                if (!into.test(there) || blocked(state, there, d)) continue;
                seen.add(next);
                queue.add(next);
            }
            if (seen.size() > LIMIT) return null;
        }
        return seen;
    }

    static Set<BlockPos> water(Level level, BlockPos start) {
        return spread(level, start, Direction.values(), state -> !state.getFluidState().isEmpty());
    }

    // what fillNow would fill from here; null if it would pour out
    static Set<BlockPos> space(Level level, BlockPos start) {
        return open(level.getBlockState(start)) ? spread(level, start, WAYS, TankFill::open) : null;
    }

    // fill from here sideways and down; how many spaces took water, or -1 if it would pour out
    static int fillNow(Level level, BlockPos start) {
        BlockState first = level.getBlockState(start);
        if (!open(first)) return -1;
        Set<BlockPos> space = spread(level, start, WAYS, TankFill::open);
        if (space == null) return -1;
        BlockState water = first.getBlock() instanceof TintedWaterBlock ? first : Blocks.WATER.defaultBlockState();
        int done = 0;
        busy = true;
        try {
            java.util.List<BlockPos> order = new ArrayList<>(space);
            order.sort((a, b) -> Integer.compare(b.getY(), a.getY()));        // top first, for the surface look
            for (BlockPos pos : order) {
                BlockState state = level.getBlockState(pos);
                if (state.hasProperty(BlockStateProperties.WATERLOGGED)) {
                    if (state.getBlock() instanceof HalfThinGlassBlock || state.getValue(BlockStateProperties.WATERLOGGED)) continue;
                    level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 2 | 16);
                } else if (state.isAir() || state.canBeReplaced()) {
                    if (state.getFluidState().isSource()) continue;
                    BlockState put = water;
                    if (put.getBlock() instanceof TintedWaterBlock) {
                        put = put.setValue(TintedWaterBlock.SURFACE,
                                !level.getFluidState(pos.above()).getType().isSame(Fluids.WATER));
                    }
                    level.setBlock(pos, put, 2 | 16);
                } else {
                    continue;
                }
                done++;
            }
        } finally {
            busy = false;
        }
        return done;
    }
}
