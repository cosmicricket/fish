package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Big slow fish that stays in the lower third of the water
public class WelsCatfish extends Guitarfish {
    public WelsCatfish(EntityType<? extends WelsCatfish> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new LowSwimGoal(this));
    }
}
