package com.example.guitarfish;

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

class Buckets {
    // right click inside a tank: fill it up to that height
    static class Full extends ToolItem {
        @Override
        void right(ServerPlayer player, ItemStack stack) {
            BlockHitResult hit = block(player);
            if (hit == null) return;
            Level level = player.level();
            BlockPos at = TankFill.open(level.getBlockState(hit.getBlockPos()))
                    ? hit.getBlockPos() : hit.getBlockPos().relative(hit.getDirection());
            int done = TankFill.fillNow(level, at);
            if (done < 0) {
                tell(player, "Not closed in at this height");
                return;
            }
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
