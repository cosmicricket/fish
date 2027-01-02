package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Sits on the floor and now and then walks a little way on its fins
public class Frogfish extends Chiton {
    public Frogfish(EntityType<? extends Frogfish> type, Level level) { super(type, level); }

    @Override
    protected boolean climbs() { return false; }
}
