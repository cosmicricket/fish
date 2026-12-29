package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Decorative eel that glides along the bottom and ripples
public class ElectricEel extends Guitarfish {
    public ElectricEel(EntityType<? extends ElectricEel> type, Level level) { super(type, level); }
}
