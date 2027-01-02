package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.pathfinder.PathType;

// A mid-sized crab with Hybrid Aquatic's Dungeness numbers and habits
public class MidCrab extends WaterAnimal {
    private static final EntityDataAccessor<Boolean> DIGGING =
            SynchedEntityData.defineId(MidCrab.class, EntityDataSerializers.BOOLEAN);

    private BlockPos jukebox;

    public MidCrab(EntityType<? extends MidCrab> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
    }

    static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D)
                .add(Attributes.FOLLOW_RANGE, 4.0D);
    }

    // it walks; it never jumps up a block
    @Override
    public void setJumping(boolean jumping) { super.setJumping(false); }

    @Override
    protected PathNavigation createNavigation(Level level) { return new GroundPathNavigation(this, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 16.0F, 0.3D, 0.75D));
        goalSelector.addGoal(1, new PanicGoal(this, 1.0D));
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.4D, 500));
        goalSelector.addGoal(4, new MeleeAttackGoal(this, 1.0D, true));
        goalSelector.addGoal(5, new CrabDigGoal(this));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Turtle.class, 10, false, false,
                Turtle.BABY_ON_LAND_SELECTOR));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DIGGING, false);
    }

    boolean isDigging() { return entityData.get(DIGGING); }

    void setDigging(boolean digging) { entityData.set(DIGGING, digging); }

    @Override
    public void setRecordPlayingNearby(BlockPos pos, boolean playing) { jukebox = playing ? pos : null; }

    boolean isDancing() {
        return jukebox != null && jukebox.closerToCenterThan(position(), 3.5D) && level().getBlockState(jukebox).is(Blocks.JUKEBOX);
    }

    @Override
    public void aiStep() {
        updateSwingTime();
        super.aiStep();
        // sand kicked up as it surfaces
        if (level().isClientSide && tickCount == 1) {
            var under = level().getBlockState(blockPosition().below());
            for (int i = 0; i < 10; i++) {
                level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, under),
                        getX() + random.nextGaussian() * 0.2D, getY(), getZ() + random.nextGaussian() * 0.2D,
                        random.nextGaussian() * 0.05D, 0.3D + random.nextDouble() * 0.4D, random.nextGaussian() * 0.05D);
            }
        }
    }

    // like the shore crabs, happy out of the water too
    @Override
    protected void handleAirSupply(int airSupply) { setAirSupply(getMaxAirSupply()); }

    @Override
    public boolean removeWhenFarAway(double distance) { return false; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.TURTLE_EGG_CRACK; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.TURTLE_EGG_BREAK; }
}
