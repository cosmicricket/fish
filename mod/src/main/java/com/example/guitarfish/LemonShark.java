package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Cruises the shallows and lies up on the sand
public class LemonShark extends Guitarfish {
    public LemonShark(EntityType<? extends LemonShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
