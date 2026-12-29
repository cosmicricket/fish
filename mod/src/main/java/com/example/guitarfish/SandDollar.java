package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Lies flat on the floor and stays put
public class SandDollar extends Chiton {
    public SandDollar(EntityType<? extends SandDollar> type, Level level) { super(type, level); }

    @Override
    protected boolean creeps() { return false; }
}
