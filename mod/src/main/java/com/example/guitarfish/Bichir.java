package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Small river fish that uses the whole tank
public class Bichir extends Guitarfish {
    public Bichir(EntityType<? extends Bichir> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
