package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.phys.Vec3;

// Notices a fish pushing against something, or barely moving, and sends it another way
class Unstick {
    private Vec3 last;
    private int ticks, bumped, cooldown;

    void tick(PathfinderMob mob, boolean resting) {
        if (mob.level().isClientSide) return;
        if (resting || !mob.isInWater() || last == null) {
            last = mob.position();
            ticks = 0;
            bumped = 0;
            return;
        }
        if (mob.horizontalCollision) bumped++;
        else if (bumped > 0) bumped--;
        if (++ticks >= 100) {
            if (mob.position().distanceToSqr(last) < 0.09D) bumped = 100;   // barely moved in five seconds
            last = mob.position();
            ticks = 0;
        }
        if (cooldown > 0) {
            cooldown--;
        } else if (bumped >= 30) {
            turnAround(mob);
            bumped = 0;
            cooldown = 40;
        }
    }

    // Try roughly backwards first, then sweep around until there is open water
    static void turnAround(net.minecraft.world.entity.Mob mob) {
        mob.getNavigation().stop();
        double start = Math.toRadians(mob.getYRot() + 180 + mob.getRandom().nextInt(90) - 45);
        // long way out first, then shorter hops so it also works in a small shallow pool
        for (double far : new double[] {4.0D, 2.5D, 1.2D}) {
            for (int i = 0; i < 8; i++) {
                double angle = start + i * Math.PI / 4;
                double dx = -Math.sin(angle), dz = Math.cos(angle);
                Vec3 to = mob.position().add(dx * far, 0, dz * far);
                BlockPos at = BlockPos.containing(to);
                if (!mob.level().getFluidState(at).is(FluidTags.WATER)
                        || !mob.level().getBlockState(at).getCollisionShape(mob.level(), at).isEmpty()) continue;
                if (mob.getNavigation().moveTo(to.x, to.y, to.z, 1.0D) || far < 2.0D) {
                    mob.setYRot((float) Math.toDegrees(Math.atan2(-dx, dz)));
                    mob.setDeltaMovement(mob.getDeltaMovement().add(dx * 0.08D, 0.02D, dz * 0.08D));
                    return;
                }
            }
        }
    }
}
