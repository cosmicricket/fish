package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// Bottom shark that cruises the floor and rests
public class PortJackson extends Guitarfish {
    public PortJackson(EntityType<? extends PortJackson> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    @Override
    protected void registerGoals() {
        registerFloorGoals(1600);
    }
}
