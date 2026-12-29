package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Floats up to the surface and drifts there, turning slowly
public class BlueGlaucus extends Guitarfish {
    public BlueGlaucus(EntityType<? extends BlueGlaucus> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    public void aiStep() {
        resting = true;
        super.aiStep();
        if (level().isClientSide || !isInWater()) return;
        boolean under = level().getFluidState(BlockPos.containing(getX(), getY() + 0.25D, getZ())).is(FluidTags.WATER);
        setYRot(getYRot() + Mth.sin(tickCount * 0.01F + getId()) * 0.6F);
        float r = getYRot() * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * 0.004D, under ? 0.025D : -0.003D, Mth.cos(r) * 0.004D);
        yBodyRot = getYRot();
        yHeadRot = getYRot();
    }

    @Override
    public boolean isPushable() { return false; }
}
