package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Port Jackson body in a spotted olive coat
public class HornShark extends Guitarfish {
    public HornShark(EntityType<? extends HornShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    @Override
    protected void registerGoals() {
        registerFloorGoals(1600);
    }
}
