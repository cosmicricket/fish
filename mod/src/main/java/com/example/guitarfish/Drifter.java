package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

// A colony that just hangs in the water and drifts, turning very slowly
public abstract class Drifter extends Guitarfish {
    protected Drifter(EntityType<? extends Drifter> type, Level level) { super(type, level); }

    // how far the model reaches past the small hitbox, so it does not vanish at the screen edge
    protected abstract double reach();

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    public void aiStep() {
        resting = true;
        super.aiStep();
        if (level().isClientSide || !isInWater()) return;
        double angle = tickCount * 0.003D + getId();
        setDeltaMovement(Math.cos(angle) * 0.008D, Math.sin(tickCount * 0.01D) * 0.002D, Math.sin(angle) * 0.008D);
        setYRot(getYRot() + 0.08F);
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
