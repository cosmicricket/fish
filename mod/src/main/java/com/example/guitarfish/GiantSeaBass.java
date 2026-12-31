package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class GiantSeaBass extends Guitarfish {
    public GiantSeaBass(EntityType<? extends GiantSeaBass> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return false; }
}
