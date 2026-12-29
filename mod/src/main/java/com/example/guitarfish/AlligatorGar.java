package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.level.Level;

// Swims through open water instead of hugging the floor
public class AlligatorGar extends Guitarfish {
    public AlligatorGar(EntityType<? extends AlligatorGar> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new RandomSwimmingGoal(this, 1.05D, 30));
    }
}
