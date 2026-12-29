package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Cruises just off the bottom and settles to rest
public class Sturgeon extends Guitarfish {
    public Sturgeon(EntityType<? extends Sturgeon> type, Level level) { super(type, level); }
}
