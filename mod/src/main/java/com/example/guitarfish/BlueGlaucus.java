package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
        BlockPos.MutableBlockPos top = BlockPos.containing(getX(), getY(), getZ()).mutable();
        if (!level().getFluidState(top).is(FluidTags.WATER)) top.move(Direction.DOWN);
        for (int i = 0; i < 48 && level().getFluidState(top.above()).is(FluidTags.WATER); i++) top.move(Direction.UP);
        double line = top.getY() + level().getFluidState(top).getHeight(level(), top);
        double rise = Mth.clamp((line - 0.012D - getY()) * 0.3D, -0.02D, 0.03D) + (isEyeInFluid(FluidTags.WATER) ? 0.0D : 0.005D);
        setYRot(getYRot() + Mth.sin(tickCount * 0.01F + getId()) * 0.6F);
        float r = getYRot() * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * 0.004D, rise, Mth.cos(r) * 0.004D);
        yBodyRot = getYRot();
        yHeadRot = getYRot();
    }

    @Override
    public boolean isPushable() { return false; }
}
