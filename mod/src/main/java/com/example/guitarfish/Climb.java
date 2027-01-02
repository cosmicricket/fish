package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Walking animals never hop up a block; they crawl up the face of it and over
@EventBusSubscriber(modid = "guitarfish")
public class Climb {
    private static final String[] NAMES = { "crab", "lobster", "crayfish", "crawfish", "cucumber", "starfish",
            "urchin", "slug", "nudibranch", "snail" };
    private static final java.util.Map<net.minecraft.world.entity.EntityType<?>, Boolean> KINDS = new java.util.concurrent.ConcurrentHashMap<>();

    public static boolean climber(Entity entity) {
        if (!(entity instanceof Mob) || entity instanceof Chiton) return false;
        if (entity instanceof ZooAnimal) return true;
        return KINDS.computeIfAbsent(entity.getType(), type -> {
            String name = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
            for (String word : NAMES) {
                if (name.contains(word)) return true;
            }
            return false;
        });
    }

    // one climb in progress: the height to reach, the way it faces, and how long it may take
    private record Going(double top, float yaw, int left) {}

    private static final java.util.Map<Mob, Going> GOING = new java.util.WeakHashMap<>();

    @SubscribeEvent
    public static void tick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Mob mob) || mob.level().isClientSide) return;
        // once started it keeps going to the top in one smooth movement, instead of bobbing at the face
        Going going = GOING.get(mob);
        if (going != null) {
            if (going.left() <= 0 || mob.getY() > going.top() + 0.02D || !mob.isAlive()) {
                GOING.remove(mob);
            } else {
                GOING.put(mob, new Going(going.top(), going.yaw(), going.left() - 1));
                crawl(mob, going.yaw());
            }
            return;
        }
        if (!mob.horizontalCollision || mob.getNavigation().isDone() || !climber(mob)) return;
        double reach = mob.getBbWidth() / 2.0D + 0.2D;
        double yaw = Math.toRadians(mob.getYRot());
        BlockPos ahead = BlockPos.containing(mob.getX() - Math.sin(yaw) * reach, mob.getY() + 0.1D,
                mob.getZ() + Math.cos(yaw) * reach);
        var face = mob.level().getBlockState(ahead);
        var shape = face.getCollisionShape(mob.level(), ahead);
        // one block of rock with room on top: never a barrier, a fence, decor or a tall wall
        if (shape.isEmpty() || !Chiton.rock(face, shape)) return;
        var over = mob.level().getBlockState(ahead.above());
        if (over.is(Blocks.BARRIER) || !over.getCollisionShape(mob.level(), ahead.above()).isEmpty()) return;
        GOING.put(mob, new Going(ahead.getY() + shape.max(net.minecraft.core.Direction.Axis.Y), mob.getYRot(), 60));
        crawl(mob, mob.getYRot());
    }

    private static void crawl(Mob mob, float yaw) {
        double r = Math.toRadians(yaw);
        mob.setYRot(yaw);
        mob.yBodyRot = yaw;
        mob.setDeltaMovement(-Math.sin(r) * 0.03D, 0.09D, Math.cos(r) * 0.03D);
        mob.resetFallDistance();
    }
}
