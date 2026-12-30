package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Big slow fish that stays in the lower third of the water
public class WelsCatfish extends Guitarfish {
    public WelsCatfish(EntityType<? extends WelsCatfish> type, Level level) { super(type, level); }

    @Override
    protected double[] depthBand(double floor, double surface) { return lowerWater(floor, surface); }
}
