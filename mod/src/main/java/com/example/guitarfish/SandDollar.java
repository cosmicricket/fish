package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Lies flat and inches its way over the sand
public class SandDollar extends Chiton {
    public SandDollar(EntityType<? extends SandDollar> type, Level level) { super(type, level); }

    @Override
    protected int creepChance() { return 1500; }

    @Override
    protected boolean climbs() { return false; }
}
