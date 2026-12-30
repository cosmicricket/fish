package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Stays in the lower third of the water and settles to rest
public class Sturgeon extends Guitarfish {
    public Sturgeon(EntityType<? extends Sturgeon> type, Level level) { super(type, level); }

    @Override
    protected double[] depthBand(double floor, double surface) { return lowerWater(floor, surface); }
}
