package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Small round fish that keeps to the lower half
public class Lumpsucker extends Guitarfish {
    public Lumpsucker(EntityType<? extends Lumpsucker> type, Level level) { super(type, level); }

    @Override
    protected double[] depthBand(double floor, double surface) { return lowerWater(floor, surface); }
}
