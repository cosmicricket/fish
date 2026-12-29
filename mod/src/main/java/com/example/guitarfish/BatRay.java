package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.level.Level;

// Glides to points above, below and around it, and sometimes rests on the floor
public class BatRay extends Guitarfish {
    public BatRay(EntityType<? extends BatRay> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new RandomSwimmingGoal(this, 0.95D, 20));
    }
}
