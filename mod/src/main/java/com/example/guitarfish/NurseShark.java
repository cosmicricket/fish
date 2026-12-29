package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Cruises at mixed heights and settles to rest
public class NurseShark extends Guitarfish {
    public NurseShark(EntityType<? extends NurseShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
