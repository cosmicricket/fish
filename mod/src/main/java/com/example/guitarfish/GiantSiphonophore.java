package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class GiantSiphonophore extends Drifter {
    public GiantSiphonophore(EntityType<? extends GiantSiphonophore> type, Level level) { super(type, level); }

    @Override
    boolean glows() { return true; }

    @Override
    protected double reach() { return 20.0D; }
}
