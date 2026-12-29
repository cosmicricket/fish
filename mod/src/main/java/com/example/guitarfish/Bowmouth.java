package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Same slow bottom cruising and resting as the guitarfish
public class Bowmouth extends Guitarfish {
    public Bowmouth(EntityType<? extends Bowmouth> type, Level level) { super(type, level); }
}
