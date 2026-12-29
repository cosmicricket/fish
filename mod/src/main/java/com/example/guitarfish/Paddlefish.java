package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.level.Level;

// Cruises through open water
public class Paddlefish extends Guitarfish {
    public Paddlefish(EntityType<? extends Paddlefish> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new RandomSwimmingGoal(this, 0.9D, 30));
    }
}
