package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Small river fish that pokes around the bottom
public class Bichir extends Guitarfish {
    public Bichir(EntityType<? extends Bichir> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new FloorSwimGoal(this, 0.6D, 30));
    }
}
