package com.example.guitarfish;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// A peaceful animal never hunts or hurts anything, and nothing picks it as prey.
class Peace {
    private static final String KEY = "guitarfish_calm";

    static void calm(Mob mob) {
        mob.getPersistentData().putBoolean(KEY, true);
        mob.setTarget(null);
        // Hybrid Aquatic's own switch: its sharks do not attack once "from the creature net"
        try {
            mob.getClass().getMethod("setFromCreatureNet", boolean.class).invoke(mob, true);
        } catch (ReflectiveOperationException ignored) {
            // not one of those
        }
    }

    private static boolean calmed(Entity e) { return e instanceof Mob && e.getPersistentData().getBoolean(KEY); }

    static void target(LivingChangeTargetEvent event) {
        LivingEntity prey = event.getNewAboutToBeSetTarget();
        if (prey != null && (calmed(event.getEntity()) || calmed(prey))) event.setCanceled(true);
    }

    static void damage(LivingIncomingDamageEvent event) {
        if (calmed(event.getSource().getEntity())) event.setCanceled(true);
    }

    static void tick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof Mob mob && !mob.level().isClientSide && mob.getTarget() != null && calmed(mob)) {
            mob.setTarget(null);
        }
    }
}
