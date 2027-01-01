package com.example.guitarfish;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// The mantises and beetles of Mantislight and Scarablight drown if held under; the swimming beetles don't
class Drown {
    private static final String KEY = "guitarfishUnder";

    static void tick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living) || living.level().isClientSide || !living.isAlive()) return;
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(living.getType());
        String mod = id.getNamespace(), name = id.getPath();
        if (!mod.equals("mantislight") && !mod.equals("scarablight")) return;
        if (name.contains("diving") || name.contains("water") || name.contains("whirligig")) return;
        var data = living.getPersistentData();
        if (!living.isEyeInFluid(FluidTags.WATER)) {
            data.remove(KEY);
            return;
        }
        // ten seconds of breath, then a heart every second
        int under = data.getInt(KEY) + 1;
        data.putInt(KEY, under);
        if (under > 200 && under % 20 == 0) living.hurt(living.damageSources().drown(), 2.0F);
    }
}
