package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Cruises just under the surface
public class Paddlefish extends Guitarfish {
    public Paddlefish(EntityType<? extends Paddlefish> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new SurfaceSwimGoal(this));
    }

    @Override
    protected double[] depthBand(double floor, double surface) {
        double top = Math.max(floor + 0.1D, surface - 0.75D);
        return new double[] { Math.max(floor + 0.05D, top - 0.6D), top };
    }
}
