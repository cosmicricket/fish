package com.example.guitarfish;

import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;

// Scuttles about for a while, digs itself in backwards, waits, comes up and moves on
public class MoleCrab extends WaterAnimal {
    private static final EntityDataAccessor<Boolean> BURIED =
            SynchedEntityData.defineId(MoleCrab.class, EntityDataSerializers.BOOLEAN);

    private int wait;
    private float down, before;

    public MoleCrab(EntityType<? extends MoleCrab> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
        wait = 100 + random.nextInt(200);
    }

    static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.2D);
    }

    // it walks; it never jumps up a block
    @Override
    public void setJumping(boolean jumping) { super.setJumping(false); }

    @Override
    protected PathNavigation createNavigation(Level level) { return new GroundPathNavigation(this, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(3, new RandomStrollGoal(this, 0.6D, 200) {
            @Override
            public boolean canUse() { return !isBuried() && super.canUse(); }

            @Override
            public boolean canContinueToUse() { return !isBuried() && super.canContinueToUse(); }
        });
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(BURIED, false);
    }

    boolean isBuried() { return entityData.get(BURIED); }

    // how far in it is, for the model
    float buried(float partial) { return Mth.lerp(partial, before, down); }

    @Override
    public void aiStep() {
        super.aiStep();
        before = down;
        down = Mth.approach(down, isBuried() ? 1.0F : 0.0F, 0.04F);
        if (!(level() instanceof ServerLevel level)) return;
        boolean moving = down > 0.0F && down < 1.0F;
        var under = level.getBlockState(getOnPos());
        if (moving && tickCount % 3 == 0 && !under.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, under),
                    getX(), getY() + 0.05D, getZ(), 3, 0.08D, 0.02D, 0.08D, 0.02D);
        }
        // someone walking right up to it sends it under at once
        // under a surge it backs into the sand as each wave arrives and comes up once it has gone by
        if (SurgePush.find(level(), blockPosition()) != null) {
            float t = (level().getGameTime() % SurgePush.PERIOD) / (float) SurgePush.PERIOD;
            float late = (getId() % 5) * 0.02F;           // so they do not all move as one
            boolean want = t > 0.04F + late && t < 0.58F + late;
            if (want != isBuried() && (!want || onGround())) {
                getNavigation().stop();
                entityData.set(BURIED, want);
            }
            if (isBuried()) setDeltaMovement(0.0D, Math.min(0.0D, getDeltaMovement().y), 0.0D);
            return;
        }
        Player near = level.getNearestPlayer(this, 2.0D);
        boolean scared = near != null && !near.isSpectator();
        if (isBuried()) {
            getNavigation().stop();
            setDeltaMovement(0.0D, Math.min(0.0D, getDeltaMovement().y), 0.0D);
            if (scared) wait = Math.max(wait, 100);
            else if (--wait <= 0) {
                entityData.set(BURIED, false);
                wait = 200 + random.nextInt(300);
            }
        } else if (onGround() && (scared || --wait <= 0)) {
            getNavigation().stop();
            entityData.set(BURIED, true);
            wait = 300 + random.nextInt(500);
        }
    }

    // at home in the wash, wet or dry
    @Override
    protected void handleAirSupply(int airSupply) { setAirSupply(getMaxAirSupply()); }

    @Override
    public boolean removeWhenFarAway(double distance) { return false; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.TURTLE_EGG_CRACK; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.TURTLE_EGG_BREAK; }
}
