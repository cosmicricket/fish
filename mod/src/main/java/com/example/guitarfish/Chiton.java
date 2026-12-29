package com.example.guitarfish;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Clings to the floor, creeping a little now and then
public class Chiton extends Guitarfish {
    private int creep;
    private float heading = Float.NaN;

    public Chiton(EntityType<? extends Chiton> type, Level level) { super(type, level); }

    protected boolean creeps() { return true; }

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    public void aiStep() {
        resting = true;
        super.aiStep();
        if (level().isClientSide || !isInWater()) return;
        if (creep > 0) creep--;
        else if (creeps() && getRandom().nextInt(300) == 0) {
            creep = 60 + getRandom().nextInt(100);
            heading = getRandom().nextFloat() * 360F;
        }
        if (!Float.isNaN(heading)) setYRot(Mth.approachDegrees(getYRot(), heading, 2F));
        double speed = creep > 0 && onGround() ? 0.006D : 0.0D;
        float r = getYRot() * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * speed, -0.03D, Mth.cos(r) * speed);
        yBodyRot = getYRot();
        yHeadRot = getYRot();
    }

    @Override
    public boolean isPushable() { return false; }
}
