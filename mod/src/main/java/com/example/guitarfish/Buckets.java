package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

class Buckets {
    // right click inside a tank: fill it up to that height
    static class Full extends ToolItem {
        @Override
        void right(ServerPlayer player, ItemStack stack) {
            BlockHitResult hit = block(player);
            if (hit == null) return;
            Level level = player.level();
            BlockPos clicked = hit.getBlockPos();
            List<BlockPos> tries = new ArrayList<>();
            if (TankFill.glass(level.getBlockState(clicked))) {
                // either side of the pane may be the tank: a step past it, and the side you are on
                Vec3 spot = hit.getLocation(), out = Vec3.atLowerCornerOf(hit.getDirection().getNormal());
                tries.add(BlockPos.containing(spot.subtract(out.scale(0.1D))));
                tries.add(BlockPos.containing(spot.add(out.scale(0.02D))));
            } else {
                tries.add(TankFill.open(level.getBlockState(clicked)) ? clicked : clicked.relative(hit.getDirection()));
            }
            // the smallest closed space wins, and never the one you are standing in unless you sneak
            BlockPos at = null;
            int smallest = Integer.MAX_VALUE;
            boolean roomOnly = false;
            for (BlockPos start : tries) {
                Set<BlockPos> space = TankFill.space(level, start);
                if (space == null) continue;
                if (!player.isShiftKeyDown() && (space.contains(player.blockPosition())
                        || space.contains(BlockPos.containing(player.getEyePosition())))) {
                    roomOnly = true;
                    continue;
                }
                if (space.size() < smallest) {
                    smallest = space.size();
                    at = start;
                }
            }
            if (at == null) {
                tell(player, roomOnly ? "That would flood where you're standing: check for a gap in the glass"
                        : "Not closed in at this height");
                return;
            }
            int done = TankFill.fillNow(level, at);
            level.playSound(null, at, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 0.8F);
            tell(player, "Filled " + done + " blocks");
        }

        @Override
        String help() { return "Right click inside a tank to fill it up to that height."; }
    }

    // right click water: take all of it
    static class Empty extends ToolItem {
        @Override
        void right(ServerPlayer player, ItemStack stack) {
            Level level = player.level();
            HitResult hit = player.pick(RANGE, 1.0F, true);
            if (!(hit instanceof BlockHitResult found) || found.getType() != HitResult.Type.BLOCK) return;
            BlockPos at = found.getBlockPos();
            if (level.getFluidState(at).isEmpty()) at = at.relative(found.getDirection());
            if (level.getFluidState(at).isEmpty()) {
                tell(player, "Point at water");
                return;
            }
            Set<BlockPos> water = TankFill.water(level, at);
            if (water == null) {
                tell(player, "Too much water to take at once");
                return;
            }
            for (BlockPos pos : water) {
                BlockState state = level.getBlockState(pos);
                if (state.hasProperty(BlockStateProperties.WATERLOGGED)) {
                    level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, false), 2 | 16);
                } else if (state.getFluidState().is(Fluids.WATER) || state.getFluidState().is(Fluids.FLOWING_WATER)) {
                    level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2 | 16);
                }
            }
            level.playSound(null, at, SoundEvents.BUCKET_FILL, SoundSource.BLOCKS, 1.0F, 0.8F);
            tell(player, "Took " + water.size() + " blocks of water");
        }

        @Override
        String help() { return "Right click water to take all of it."; }
    }
}
