package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// The big many armed star, creeping along the bottom
public class SunflowerStar extends Chiton {
    public SunflowerStar(EntityType<? extends SunflowerStar> type, Level level) { super(type, level); }

    @Override
    protected int creepChance() { return 600; }

    @Override
    protected boolean anyWay() { return true; }
}
