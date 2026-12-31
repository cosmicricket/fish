package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class Pyrosome extends Drifter {
    public Pyrosome(EntityType<? extends Pyrosome> type, Level level) { super(type, level); }

    @Override
    boolean glows() { return true; }

    @Override
    protected double reach() { return 12.0D; }
}
