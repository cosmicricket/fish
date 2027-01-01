package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Cruises the reef and settles to rest
public class WhitetipReefShark extends Guitarfish {
    public WhitetipReefShark(EntityType<? extends WhitetipReefShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
