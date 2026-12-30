package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Same slow bottom cruising and resting as the guitarfish
public class Bowmouth extends Guitarfish {
    public Bowmouth(EntityType<? extends Bowmouth> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    @Override
    protected void registerGoals() {
        registerFloorGoals(2400);
    }
}
