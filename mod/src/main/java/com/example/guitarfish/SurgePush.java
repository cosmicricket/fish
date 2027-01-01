package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// rocks whatever is in the water under a surge wave top: forward on the rush, partway back on the drag
final class SurgePush {
    static final int PERIOD = 96;       // the same length as the animation
    private static final int DEPTH = 8;

    // the surge block over this spot, or null; only looks up through water
    static BlockPos find(Level level, BlockPos from) {
        BlockPos.MutableBlockPos at = from.mutable();
        for (int i = 0; i <= DEPTH; i++) {
            BlockState state = level.getBlockState(at);
            if (state.getBlock() instanceof SurgeTopBlock) return at.immutable();
            if (state.getFluidState().isEmpty()) return null;
            at.move(Direction.UP);
        }
        return null;
    }

    static void tick(EntityTickEvent.Post event) {
        Entity entity = event.getEntity();
        if (!(entity instanceof LivingEntity || entity instanceof ItemEntity) || !entity.isInWater()) return;
        Level level = entity.level();
        // a player moves on their own client, everything else on the server
        if (entity instanceof Player player) {
            if (!level.isClientSide || !player.isLocalPlayer() || player.isSpectator() || player.getAbilities().flying) return;
        } else if (level.isClientSide) {
            return;
        }
        if (entity instanceof MoleCrab crab && crab.isBuried()) return;
        float t = (level.getGameTime() % PERIOD) / (float) PERIOD;
        double force = t < 0.40F ? 0.005D : t > 0.52F && t < 0.80F ? -0.0025D : 0.0D;
        if (force == 0.0D) return;
        BlockPos from = entity.blockPosition();
        BlockPos top = find(level, from);
        if (top == null) return;
        force *= 1.0D - 0.1D * (top.getY() - from.getY());      // weaker further down
        if (entity instanceof ItemEntity) force *= 0.1D;       // items barely slow down in water
        Direction way = level.getBlockState(top).getValue(WaveTopBlock.FACING);
        entity.setDeltaMovement(entity.getDeltaMovement().add(way.getStepX() * force, 0.0D, way.getStepZ() * force));
    }
}
