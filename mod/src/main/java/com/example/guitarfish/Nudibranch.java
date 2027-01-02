package com.example.guitarfish;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TryFindWaterGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;

// Crawls the bottom the way Hybrid Aquatic's sea slugs do, with the same numbers
public class Nudibranch extends WaterAnimal {
    public Nudibranch(EntityType<? extends Nudibranch> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
        setPathfindingMalus(PathType.WATER_BORDER, -1.0F);
    }

    static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 2.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 2.0D);
    }

    // it walks; it never jumps up a block
    @Override
    public void setJumping(boolean jumping) { super.setJumping(false); }

    @Override
    protected PathNavigation createNavigation(Level level) { return new GroundPathNavigation(this, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.3D, 600));
        goalSelector.addGoal(5, new TryFindWaterGoal(this));
    }

    @Override
    public boolean removeWhenFarAway(double distance) { return false; }

    @Override
    public int getAmbientSoundInterval() { return 120; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.SLIME_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.SLIME_DEATH_SMALL; }
}
