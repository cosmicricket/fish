package com.example.guitarfish;

import java.util.EnumSet;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.goal.Goal;

// stops now and then to rummage in the ground while someone is around to see
class CrabDigGoal extends Goal {
    private final MidCrab crab;
    private int time, next;

    CrabDigGoal(MidCrab crab) {
        this.crab = crab;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        next = 400 + crab.getRandom().nextInt(10) * 80;
    }

    @Override
    public boolean canUse() {
        return crab.tickCount >= next && crab.level().getNearestPlayer(crab, 32.0D) != null && crab.getRandom().nextInt(40) == 0;
    }

    @Override
    public void start() {
        time = 40;
        next = crab.tickCount + 200 + crab.getRandom().nextInt(10) * 20;
        crab.getNavigation().stop();
        crab.setDigging(true);
        if (crab.level() instanceof ServerLevel level) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(crab.blockPosition().below())),
                    crab.getX(), crab.getY() + 0.1D, crab.getZ(), 6, 0.3D, 0.1D, 0.3D, 0.02D);
        }
    }

    @Override
    public void stop() { crab.setDigging(false); }

    @Override
    public boolean canContinueToUse() { return time > 0; }

    @Override
    public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void tick() { time--; }
}
