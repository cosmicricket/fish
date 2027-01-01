package com.example.guitarfish;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Keeps swimmers from any mod off the walls: they veer away before touching, and turn round if they still get pinned
class SteerClear {
    private static final Map<Mob, int[]> STATE = new WeakHashMap<>();     // bumps, cooldown

    static void tick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Mob mob) || mob.level().isClientSide) return;
        if (mob.isNoAi() || mob.isPassenger() || !mob.isInWater()) return;
        int[] s = STATE.computeIfAbsent(mob, m -> new int[2]);
        if (mob.horizontalCollision) s[0]++;
        else if (s[0] > 0) s[0]--;
        if (s[1] > 0) s[1]--;
        else if (s[0] >= 20) {
            Unstick.turnAround(mob);
            s[0] = 0;
            s[1] = 40;
        }

        Vec3 v = mob.getDeltaMovement();
        double speed = Math.sqrt(v.x * v.x + v.z * v.z);
        if (speed < 0.02D || (mob.tickCount + mob.getId()) % 4 != 0) return;     // resting, or not its turn to look
        double dx = v.x / speed, dz = v.z / speed, reach = mob.getBbWidth() / 2 + 1.0D;
        if (open(mob, dx, dz, reach)) return;
        // pick whichever side is clear, else head back
        double side = mob.getRandom().nextBoolean() ? 1 : -1;
        double tx = -dz * side, tz = dx * side;
        if (!open(mob, tx, tz, reach)) {
            tx = -tx;
            tz = -tz;
            if (!open(mob, tx, tz, reach)) {
                tx = -dx;
                tz = -dz;
            }
        }
        double push = Math.max(speed, 0.05D);
        mob.setDeltaMovement(v.x * 0.4D + tx * push * 0.6D, v.y, v.z * 0.4D + tz * push * 0.6D);
        float yaw = (float) Math.toDegrees(Math.atan2(-tx, tz));
        mob.setYRot(net.minecraft.util.Mth.approachDegrees(mob.getYRot(), yaw, 30.0F));
        mob.getNavigation().stop();
    }

    private static boolean open(Mob mob, double dx, double dz, double reach) {
        Level level = mob.level();
        BlockPos at = BlockPos.containing(mob.getX() + dx * reach, mob.getY() + mob.getBbHeight() / 2, mob.getZ() + dz * reach);
        return level.getFluidState(at).is(FluidTags.WATER) && level.getBlockState(at).getCollisionShape(level, at).isEmpty();
    }
}
