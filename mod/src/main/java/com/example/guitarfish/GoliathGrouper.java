package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.level.Level;

// Always on the move: no resting goal, so it does not park and sink
public class GoliathGrouper extends Guitarfish {
    public GoliathGrouper(EntityType<? extends GoliathGrouper> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new RandomSwimmingGoal(this, 0.85D, 5));
    }
}
