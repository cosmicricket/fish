package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;

// Little blue penguin: waddles about on land, paddles around in water, never drowns.
public class Penguin extends ZooAnimal {
    public Penguin(EntityType<? extends Penguin> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
        moveControl = new SmoothSwimmingMoveControl(this, 45, 8, 0.8F, 1.0F, false);
        lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    @Override
    protected PathNavigation createNavigation(Level level) { return new AmphibiousPathNavigation(this, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new Paddle(this));
        goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0D, 60));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0F));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        setAirSupply(getMaxAirSupply());
    }

    @Override
    public boolean isPushedByFluid() { return false; }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            moveRelative(getSpeed(), input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.88D));
            // bobs back up toward the surface when it has nowhere to be, and hops out at the edge
            if (getNavigation().isDone()) setDeltaMovement(getDeltaMovement().add(0.0D, 0.008D, 0.0D));
            if (horizontalCollision) setDeltaMovement(getDeltaMovement().add(0.0D, 0.06D, 0.0D));
        } else {
            super.travel(input);
        }
    }

    static class Paddle extends RandomSwimmingGoal {
        Paddle(PathfinderMob mob) { super(mob, 1.0D, 30); }

        @Override
        public boolean canUse() { return mob.isInWater() && super.canUse(); }
    }
}
