package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

// Building into a light block or a sunbeam nudges the light into the next free space instead of losing it
@EventBusSubscriber(modid = "guitarfish")
public class LightKeeper {
    @SubscribeEvent
    public static void placed(BlockEvent.EntityPlaceEvent event) {
        if (event.isCanceled() || !(event.getLevel() instanceof ServerLevel level)) return;
        BlockState old = event.getBlockSnapshot().getState();
        if (event.getPlacedBlock().is(Blocks.LIGHT) && old.getFluidState().getType() == Fluids.WATER
                && old.getFluidState().isSource()) {
            BlockPos at = event.getPos().immutable();
            level.getServer().execute(() -> {
                BlockState now = level.getBlockState(at);
                if (now.is(Blocks.LIGHT)) level.setBlock(at, now.setValue(BlockStateProperties.WATERLOGGED, true), 3);
            });
        }
        if (!(old.is(Blocks.LIGHT) || old.getBlock() instanceof SunbeamBlock)) return;
        if (event.getPlacedBlock().is(old.getBlock())) return;
        BlockPos pos = event.getPos().immutable();
        level.getServer().execute(() -> move(level, pos, old));
    }

    private static void move(ServerLevel level, BlockPos pos, BlockState light) {
        // still there if the placing was undone
        if (level.getBlockState(pos).is(light.getBlock())) return;
        for (Direction d : new Direction[] { Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.DOWN }) {
            BlockPos to = pos.relative(d);
            BlockState there = level.getBlockState(to);
            boolean water = there.getFluidState().getType() == Fluids.WATER;
            if (!there.isAir() && !(there.getBlock() instanceof LiquidBlock && water)) continue;
            level.setBlock(to, light.setValue(BlockStateProperties.WATERLOGGED, water), 3);
            return;
        }
    }
}
