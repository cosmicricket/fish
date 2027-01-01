package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Hangs slowly in the water and now and then settles
public class SandTigerShark extends Guitarfish {
    public SandTigerShark(EntityType<? extends SandTigerShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
