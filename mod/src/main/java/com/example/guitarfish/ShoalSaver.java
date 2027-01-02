package com.example.guitarfish;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

// Hybrid Aquatic's shoals, with the same pull, heading and spacing, but each fish only weighs
// its nearest few neighbours instead of every fish in the swarm
@EventBusSubscriber(modid = "guitarfish")
public class ShoalSaver {
    static final int NEIGHBOURS = 12;
    private static final java.util.Set<net.minecraft.world.entity.Entity> SHOALS =
            java.util.Collections.newSetFromMap(new java.util.WeakHashMap<>());

    public static boolean shoals(net.minecraft.world.entity.Entity fish) {
        return !fish.level().isClientSide && SHOALS.contains(fish);
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void join(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof PathfinderMob mob)) return;
        if (mob instanceof ReefFish reef && reef.schools()) SHOALS.add(reef);
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType());
        // Tide's tuna and anchovy swim on their own, so give them a shoal
        if (id.getNamespace().equals("tide") && (id.getPath().equals("tuna") || id.getPath().equals("anchovy"))) {
            mob.goalSelector.addGoal(3, new Regroup(mob));
            mob.goalSelector.addGoal(5, new Boids(mob));
            SHOALS.add(mob);
            return;
        }
        if (!id.getNamespace().equals("hybrid_aquatic")) return;
        int priority = -1;
        for (var wrapped : mob.goalSelector.getAvailableGoals()) {
            if (wrapped.getGoal().getClass().getSimpleName().equals("BoidGoal")) priority = wrapped.getPriority();
        }
        if (priority < 0) {
            // the ones schooling through their base class keep that, and just stop shoving each other
            for (Class<?> c = mob.getClass(); c != null; c = c.getSuperclass()) {
                if (c.getSimpleName().equals("BaseSchoolingFishEntity")) SHOALS.add(mob);
            }
            return;
        }
        mob.goalSelector.removeAllGoals(goal -> goal.getClass().getSimpleName().equals("BoidGoal"));
        mob.goalSelector.addGoal(priority, new Boids(mob));
        SHOALS.add(mob);
    }

    // the nearest few of its own kind
    static <T extends PathfinderMob> List<T> nearest(PathfinderMob mob, Class<T> kind) {
        List<T> found = new ArrayList<>(mob.level().getEntitiesOfClass(kind, mob.getBoundingBox().inflate(4.0D),
                o -> o != mob && o.getType() == mob.getType()));
        if (found.size() > NEIGHBOURS) {
            found.sort(Comparator.comparingDouble(o -> mob.distanceToSqr(o)));
            found.subList(NEIGHBOURS, found.size()).clear();
        }
        return found;
    }

    // swims back to the oldest of its kind when it has drifted away from the others
    private static class Regroup extends Goal {
        private final PathfinderMob fish;
        private PathfinderMob leader;
        private int wait;

        Regroup(PathfinderMob fish) {
            this.fish = fish;
            setFlags(java.util.EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!fish.isInWater() || --wait > 0) return false;
            wait = reducedTickDelay(60 + fish.getRandom().nextInt(60));
            leader = null;
            for (PathfinderMob other : fish.level().getEntitiesOfClass(PathfinderMob.class, fish.getBoundingBox().inflate(12.0D),
                    o -> o.getType() == fish.getType())) {
                if (other.getId() < (leader == null ? fish.getId() : leader.getId())) leader = other;
            }
            return leader != null && fish.distanceToSqr(leader) > 16.0D;
        }

        @Override
        public boolean canContinueToUse() {
            return leader != null && leader.isAlive() && !fish.getNavigation().isDone()
                    && fish.distanceToSqr(leader) > 9.0D;
        }

        @Override
        public void start() { fish.getNavigation().moveTo(leader, 1.0D); }

        @Override
        public void stop() { leader = null; }
    }

    private static class Boids extends Goal {
        private final PathfinderMob fish;
        private List<PathfinderMob> near = new ArrayList<>();
        private int wait;

        Boids(PathfinderMob fish) { this.fish = fish; }

        @Override
        public boolean canUse() {
            if (!fish.isUnderWater()) return false;
            if (--wait <= 0) {
                // spread out so a whole shoal does not look around on the same tick
                wait = adjustedTickDelay(30 + fish.getRandom().nextInt(20));
                near = nearest(fish, PathfinderMob.class);
            } else {
                near.removeIf(o -> !o.isAlive());
            }
            return !near.isEmpty();
        }

        @Override
        public boolean canContinueToUse() { return canUse(); }

        @Override
        public void tick() {
            if (near.isEmpty()) return;
            double max = fish.getAttributeValue(Attributes.MOVEMENT_SPEED);
            Vec3 apart = Vec3.ZERO, heading = Vec3.ZERO, middle = Vec3.ZERO;
            for (PathfinderMob other : near) {
                Vec3 to = other.position().subtract(fish.position());
                if (to.lengthSqr() < 0.25D) apart = apart.subtract(to);
                heading = heading.add(other.getDeltaMovement());
                middle = middle.add(other.position());
            }
            double each = 1.0D / near.size();
            Vec3 push = middle.scale(each).subtract(fish.position()).scale(0.05D)
                    .add(heading.scale(each).subtract(fish.getDeltaMovement()).scale(0.4D))
                    .add(apart.scale(0.25D));
            if (fish.getDeltaMovement().length() < max * 0.001D) {
                float yaw = (float) (fish.getRandom().nextGaussian() * 40.0D - 20.0D);
                float pitch = (float) (fish.getRandom().nextGaussian() * 2.0D - 1.0D);
                push = push.add(Vec3.directionFromRotation(pitch, yaw).scale(0.1D));
            } else {
                push = push.add(fish.getForward().scale(0.1D));
            }
            if (push.length() > max * 0.075D) push = push.normalize().scale(max * 0.075D);
            fish.addDeltaMovement(push);
            Vec3 at = fish.position().add(fish.getDeltaMovement());
            fish.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(at.x, at.y + fish.getEyeHeight(), at.z));
        }
    }
}
