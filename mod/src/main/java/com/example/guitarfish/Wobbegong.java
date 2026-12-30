package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Slow floor cruiser that rests a lot
public class Wobbegong extends Guitarfish {
    public Wobbegong(EntityType<? extends Wobbegong> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    // lies still more often than the others
    @Override
    protected void registerGoals() {
        registerFloorGoals(800);
    }
}
