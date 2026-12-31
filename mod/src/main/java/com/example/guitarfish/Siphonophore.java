package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class Siphonophore extends Drifter {
    public Siphonophore(EntityType<? extends Siphonophore> type, Level level) { super(type, level); }

    @Override
    boolean glows() { return true; }

    @Override
    protected double reach() { return 5.0D; }
}
