package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class Salp extends Drifter {
    public Salp(EntityType<? extends Salp> type, Level level) { super(type, level); }

    @Override
    protected double reach() { return 6.0D; }
}
