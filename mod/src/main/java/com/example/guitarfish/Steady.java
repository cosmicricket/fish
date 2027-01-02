package com.example.guitarfish;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Swimming fish from vanilla and other mods move the same way ours do: steady, bending turns,
// no darting, fleeing, hopping or dropping.
public class Steady {
    private static final Map<Entity, Glide> GLIDES = new IdentityHashMap<>();
    private static final Map<Entity, Vec3> STEPS = new IdentityHashMap<>();

    // crawlers, walkers, drifters and air breathers keep moving their own way
    private static final String[] LEAVE = { "crab", "lobster", "crayfish", "crawfish", "shrimp", "prawn", "star",
            "urchin", "snail", "slug", "nudibranch", "cucumber", "clam", "jelly", "octopus", "squid", "cuttlefish",
            "nautilus", "sea_lion", "seal", "turtle", "frog", "axolotl", "penguin", "dolphin", "whale", "orca",
            "otter", "seahorse", "crawler", "bug", "pentapus" };
    private static final String[] SCHOOLS = { "tetra", "danio", "neonfish", "shiner", "anchovy", "minnow",
            "herring", "barb", "sardine" };
    private static final String[] BOTTOM = { "ray", "skate", "flounder", "halibut", "catfish", "angelshark", "sawshark",
            "sturgeon", "goby", "corydora", "pleco", "loach" };

    // big unhurried fish, well under the pace of the other large ones
    private static final String[] HEAVY = { "arapaima", "arowana", "catfish", "grouper", "sunfish", "coelacanth",
            "carp", "pike", "gar" };

    private static boolean named(String name, String[] words) {
        for (String word : words) {
            if (name.contains(word)) return true;
        }
        return false;
    }

    private static boolean swimmer(Entity entity) {
        if (!(entity instanceof PathfinderMob)) return false;
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        String mod = id.getNamespace(), name = id.getPath();
        boolean fishy = name.contains("shark") || name.contains("fish") && !name.contains("star") && !name.contains("cray") && !name.contains("craw")
                && !name.contains("jelly") && !name.contains("cuttle");
        if (mod.equals("guitarfish") || named(name, LEAVE) && !fishy) return false;
        if (mod.equals("koopascritters") && name.equals("ocellate_river_ray")) return true;
        if (mod.equals("hybrid_aquatic") && name.equals("corydora")) return true;
        // Hybrid Aquatic's schoolers keep their own schooling, only slowed by Calm
        for (Class<?> c = entity.getClass(); c != null; c = c.getSuperclass()) {
            if (c.getSimpleName().equals("BaseSchoolingFishEntity")) return false;
        }
        // hound sharks, the leopard shark among them, keep their own free swimming in every direction
        if (mod.equals("hybrid_aquatic") && name.equals("hound_shark")) return false;
        // Tide's tuna already moves the way it should
        if (mod.equals("tide") && name.contains("tuna")) return false;
        // most of Tide's fish are built on its own base class, not on vanilla's fish
        if (mod.equals("tide") || entity instanceof AbstractFish || mod.equals("benssharks") || mod.equals("benssharks_lite")) return true;
        for (Class<?> c = entity.getClass(); c != null; c = c.getSuperclass()) {
            String kind = c.getSimpleName();
            if (kind.equals("BaseFishEntity") || kind.equals("BaseSchoolingFishEntity") || kind.equals("BaseSharkEntity")) return true;
        }
        return false;
    }

    private static Glide.Style style(PathfinderMob mob) {
        String name = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getPath();
        float width = mob.getBbWidth();
        boolean big = width >= 0.9F || name.contains("shark") || name.contains("tuna") || name.contains("marlin");
        float speed = big ? 0.028F : width < 0.45F ? 0.018F : 0.022F;
        float turn = big ? 1.3F : 2.0F;
        if (name.equals("ocellate_river_ray") || name.contains("flounder") || name.contains("halibut")) {
            return new Glide.Style(0.016F, 1.6F, 0.020F, 0.0F, 0.0F, 0.35F, Glide.Depth.FLOOR);
        }
        if (name.equals("corydora")) return new Glide.Style(0.012F, 2.4F, 0.030F, 0.0F, 0.0F, 0.50F, Glide.Depth.FLOOR);
        if (name.equals("moray_eel")) return new Glide.Style(0.022F, 1.3F, 0.005F, 0.02F, 0.60F, 0.0F);
        if (name.equals("stonefish")) return new Glide.Style(0.018F, 2.0F, 0.020F, 0.0F, 0.0F, 0.30F, Glide.Depth.FLOOR);
        if (name.equals("arapaima")) return new Glide.Style(0.016F, 0.8F, 0.004F, 0.35F, 0.90F, 0.35F);
        if (named(name, HEAVY) && !named(name, BOTTOM)) return new Glide.Style(0.018F, 1.0F, 0.004F, 0.10F, 0.80F, 0.30F);
        if (named(name, BOTTOM)) return new Glide.Style(speed * 0.85F, turn, 0.005F, 0.02F, 0.35F, 0.25F);
        if (named(name, SCHOOLS)) return new Glide.Style(speed, turn, 0.006F, 0.25F, 0.80F, 0.05F, Glide.Depth.SCHOOL);
        return new Glide.Style(speed, turn, 0.006F, 0.10F, 0.85F, 0.15F);
    }

    static void join(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !swimmer(event.getEntity())) return;
        PathfinderMob mob = (PathfinderMob) event.getEntity();
        // every goal that steers goes: wandering, fleeing, leaping, chasing
        mob.goalSelector.removeAllGoals(goal -> goal.getFlags().contains(Goal.Flag.MOVE) || goal.getFlags().contains(Goal.Flag.JUMP));
        mob.getNavigation().stop();
        GLIDES.put(mob, new Glide(mob, style(mob)));
    }

    static void leave(EntityLeaveLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        GLIDES.remove(event.getEntity());
        STEPS.remove(event.getEntity());
    }

    static void tick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof PathfinderMob mob) || mob.level().isClientSide) return;
        Glide glide = GLIDES.get(mob);
        if (glide == null) return;
        if (!mob.isInWater() || mob.isPassenger() || mob.isNoAi() || !mob.isAlive()
                || mob.level().getBlockState(mob.blockPosition()).getBlock() instanceof TankGlassBlock) {
            STEPS.remove(mob);
            return;
        }
        glide.tick();
        mob.setXRot(0.0F);
        STEPS.put(mob, mob.getDeltaMovement());
    }

    // the step this fish should take now, whatever its own code asked for; null leaves it alone
    public static Vec3 step(Entity entity) {
        return entity.level().isClientSide ? null : STEPS.get(entity);
    }
}
