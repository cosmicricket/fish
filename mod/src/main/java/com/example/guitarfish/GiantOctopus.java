package com.example.guitarfish;

import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

// a big octopus that swims, and settles on floors, walls, glass and ceilings
public class GiantOctopus extends WaterAnimal {
    // which way the surface it is holding lies, or -1 while it is loose
    private static final EntityDataAccessor<Integer> CLING =
            SynchedEntityData.defineId(GiantOctopus.class, EntityDataSerializers.INT);

    private float swim, swimBefore;

    public GiantOctopus(EntityType<? extends GiantOctopus> type, Level level) {
        super(type, level);
        moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.1F, 0.5F, false);
        lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.FOLLOW_RANGE, 16.0D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) { return new WaterBoundPathNavigation(this, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new PanicGoal(this, 1.5D));
        goalSelector.addGoal(2, new OctopusClingGoal(this));
        goalSelector.addGoal(3, new RandomSwimmingGoal(this, 1.0D, 200));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CLING, -1);
    }

    Direction cling() {
        int side = entityData.get(CLING);
        return side < 0 ? null : Direction.from3DDataValue(side);
    }

    void setCling(Direction side) {
        entityData.set(CLING, side == null ? -1 : side.get3DDataValue());
        setNoGravity(side != null);
    }

    float swimAmount(float partial) { return Mth.lerp(partial, swimBefore, swim); }

    @Override
    public void travel(Vec3 input) {
        if (cling() != null) {
            setDeltaMovement(Vec3.ZERO);
        } else if (isEffectiveAi() && isInWater()) {
            moveRelative(getSpeed(), input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9D));
        } else {
            super.travel(input);
        }
    }

    @Override
    public void tick() {
        super.tick();
        // a reload keeps the weightlessness but not the grip
        if (!level().isClientSide && cling() == null && isNoGravity()) setNoGravity(false);
        double moved = (getX() - xo) * (getX() - xo) + (getY() - yo) * (getY() - yo) + (getZ() - zo) * (getZ() - zo);
        swimBefore = swim;
        swim = Mth.clamp(swim + (cling() == null && moved > 0.0004D ? 0.12F : -0.08F), 0.0F, 1.0F);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && level() instanceof ServerLevel level) {
            setCling(null);
            if (isInWater()) {
                level.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.3D, getZ(), 30, 0.3D, 0.2D, 0.3D, 0.02D);
            }
        }
        return hurt;
    }

    @Override
    public boolean removeWhenFarAway(double distance) { return false; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.SQUID_HURT; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.SQUID_DEATH; }
}
