package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Winds slowly about and stops to sway only where there is cover; see Glide
public class Eel extends Swimmer {
    // where the body wave has got to, kept here for the model
    float wave, waveAge, waveSpeed;

    public Eel(EntityType<? extends Swimmer> type, Level level) { super(type, level); }
}
