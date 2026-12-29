package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Ripples through the tank and dips down to the floor
public class CongerEel extends Guitarfish {
    public CongerEel(EntityType<? extends CongerEel> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new MixedSwimGoal(this));
    }
}
