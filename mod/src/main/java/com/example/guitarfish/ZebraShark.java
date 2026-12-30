package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Slow bottom cruiser that rests on the floor
public class ZebraShark extends Guitarfish {
    public ZebraShark(EntityType<? extends ZebraShark> type, Level level) { super(type, level); }

    @Override
    protected double[] depthBand(double floor, double surface) { return lowerWater(floor, surface); }
}
