package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class EpauletteShark extends Guitarfish {
    public EpauletteShark(EntityType<? extends EpauletteShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    @Override
    protected void registerGoals() {
        registerFloorGoals(1600);
    }
}
