package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

// A colony that wanders slowly around the tank, rising and sinking as it goes
public abstract class Drifter extends Guitarfish {
    protected Drifter(EntityType<? extends Drifter> type, Level level) { super(type, level); }

    // how far the model reaches past the small hitbox, so it does not vanish at the screen edge
    protected abstract double reach();

    // whether it lights up the water around it
    boolean glows() { return false; }

    // puts light where the head, middle and tail are
    private void shine() {
        for (double along : new double[] { 1.8D, 0.0D, -1.8D }) {
            BlockPos at = BlockPos.containing(Body.point(this, getYRot(), along, 0.0D));
            if (level().getBlockState(at).is(Blocks.WATER) && level().getFluidState(at).isSource()) {
                level().setBlock(at, TankBlocks.GLOW_WATER.get().defaultBlockState(), 3);
            }
        }
    }

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean staysOnBottom() { return false; }

    private boolean water(double x, double y, double z) {
        return level().getFluidState(BlockPos.containing(x, y, z)).is(FluidTags.WATER);
    }

    @Override
    public void aiStep() {
        resting = true;
        super.aiStep();
        if (level().isClientSide || !isInWater()) return;
        if (glows() && tickCount % 8 == 0) shine();
        float turn = Mth.sin(tickCount * 0.004F + getId()) * 0.35F;
        float r = getYRot() * Mth.DEG_TO_RAD;
        if (!water(getX() - Mth.sin(r) * 2.5D, getY() + 0.4D, getZ() + Mth.cos(r) * 2.5D)) turn = 1.5F;
        setYRot(getYRot() + turn);
        r = getYRot() * Mth.DEG_TO_RAD;
        double rise = Mth.sin(tickCount * 0.009F + getId()) * 0.012D;
        if (!water(getX(), getY() + 2.0D, getZ())) rise = -0.012D;
        else if (!water(getX(), getY() - 2.0D, getZ())) rise = 0.012D;
        setDeltaMovement(-Mth.sin(r) * 0.016D, rise, Mth.cos(r) * 0.016D);
        yBodyRot = getYRot();
        yHeadRot = getYRot();
    }

    @Override
    public boolean isPushable() { return false; }

    @Override
    public AABB getBoundingBoxForCulling() { return getBoundingBox().inflate(reach()); }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) { return distance < 128.0D * 128.0D; }
}
