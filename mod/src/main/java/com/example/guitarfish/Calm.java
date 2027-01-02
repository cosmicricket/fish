package com.example.guitarfish;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.AbstractFish;

// Fish from Tide and Hybrid Aquatic keep their own behaviour, just travelling slower in water.
public class Calm {
    // the smallest are slowed the most, since at the same speed they look far busier than a big fish
    private static final String[] TINY = { "tetra", "danio", "guppy", "neonfish", "tiger_barb", "betta", "shiner",
            "anchovy", "corydora", "pupfish", "minnow", "seahorse", "damselfish" };
    private static final String[] BIG = { "tuna", "shark", "marlin", "sailfish", "swordfish", "arapaima", "manta",
            "sturgeon", "barracuda", "oarfish", "ocean_sunfish", "mahi" };
    private static final String[] SMALL = { "piranha", "clownfish", "bluegill", "goldfish", "discus", "cichlid",
            "gourami", "surgeonfish", "herring", "crappie", "perch", "angelfish", "butterflyfish", "darter", "boxfish",
            "blowfish", "hatchetfish" };

    // how much of each step this kind actually covers
    private static final java.util.Map<net.minecraft.world.entity.EntityType<?>, Double> PACES = new java.util.concurrent.ConcurrentHashMap<>();

    public static double pace(Entity entity) {
        return PACES.computeIfAbsent(entity.getType(), type -> work(entity));
    }

    private static double work(Entity entity) {
        String name = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath();
        // the reef fish go at the pace of the Hybrid Aquatic fish they are built on
        if (entity instanceof ReefFish) return "parrotfish".equals(ReefFish.body(name)) ? 0.75D : 0.60D;
        if (named(name, TINY)) return 0.40D;
        if (named(name, BIG)) return 1.0D;
        if (named(name, SMALL)) return 0.60D;
        return 0.75D;
    }

    private static boolean named(String name, String[] words) {
        for (String word : words) {
            if (name.contains(word)) return true;
        }
        return false;
    }

    // Hybrid Aquatic's urchins creep at a chiton's pace, whatever their own code asks for
    public static net.minecraft.world.phys.Vec3 creep(Entity entity, net.minecraft.world.phys.Vec3 step) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        if (!id.getNamespace().equals("hybrid_aquatic") || !id.getPath().equals("sea_urchin")) return null;
        double flat = Math.sqrt(step.x * step.x + step.z * step.z);
        double keep = flat > 0.005D ? 0.005D / flat : 1.0D;
        return new net.minecraft.world.phys.Vec3(step.x * keep, Math.min(step.y, 0.02D), step.z * keep);
    }

    private static final java.util.Map<net.minecraft.world.entity.EntityType<?>, Boolean> SLOWS = new java.util.concurrent.ConcurrentHashMap<>();

    public static boolean slows(Entity entity) {
        return SLOWS.computeIfAbsent(entity.getType(), type -> check(entity));
    }

    private static boolean check(Entity entity) {
        if (entity instanceof ReefFish) return true;
        String mod = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getNamespace();
        if (!mod.equals("tide") && !mod.equals("hybrid_aquatic")) return false;
        if (entity instanceof AbstractFish) return true;
        for (Class<?> c = entity.getClass(); c != null; c = c.getSuperclass()) {
            String name = c.getSimpleName();
            if (name.equals("BaseFishEntity") || name.equals("BaseSchoolingFishEntity") || name.equals("BaseSharkEntity")) return true;
        }
        return false;
    }
}
