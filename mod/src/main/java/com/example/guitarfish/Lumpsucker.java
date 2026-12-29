package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Sits on the bottom and makes short slow hops
public class Lumpsucker extends Guitarfish {
    public Lumpsucker(EntityType<? extends Lumpsucker> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new FloorSwimGoal(this, 0.5D, 40));
    }
}
