package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Slow cruiser of the kelp
public class SevengillShark extends Guitarfish {
    public SevengillShark(EntityType<? extends SevengillShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
