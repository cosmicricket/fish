package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Glides through open water
public class Swimmer extends Guitarfish {
    public Swimmer(EntityType<? extends Swimmer> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }
}
