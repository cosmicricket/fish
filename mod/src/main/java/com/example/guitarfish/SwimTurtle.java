package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

// A turtle breathes air, so it is never harmed out of the water
public class SwimTurtle extends Swimmer {
    public SwimTurtle(EntityType<? extends Swimmer> type, Level level) { super(type, level); }

    @Override
    protected void handleAirSupply(int airSupply) { setAirSupply(getMaxAirSupply()); }
}
