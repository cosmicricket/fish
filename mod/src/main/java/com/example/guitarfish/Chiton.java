package com.example.guitarfish;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

// Clings to the floor, creeping a little now and then
public class Chiton extends Guitarfish {
    private static final EntityDataAccessor<Boolean> CLINGING =
            SynchedEntityData.defineId(Chiton.class, EntityDataSerializers.BOOLEAN);
    private int creep;
    private float heading = Float.NaN;

    public Chiton(EntityType<? extends Chiton> type, Level level) { super(type, level); }

    protected boolean creeps() { return true; }

    // one in this many ticks starts a new crawl when in water
    protected int creepChance() { return 300; }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CLINGING, false);
    }

    // on the side of a rock or the glass; the renderer tips it nose up
    boolean isClinging() { return entityData.get(CLINGING); }

    // a mollusc never hops up a step, it glues itself to the face and crawls over
    @Override
    public float maxUpStep() { return livesOnLand() ? 0.05F : super.maxUpStep(); }

    // one muscular foot: very slow, in little waves, long stops, and it turns lazily
    private void glide() {
        boolean clinging = isClinging();
        if (creep > 0) creep--;
        else if (getRandom().nextInt(200) == 0) {
            creep = 100 + getRandom().nextInt(200);
            if (!clinging) heading = getRandom().nextFloat() * 360F;
        }
        if (!clinging && creep > 0 && !Float.isNaN(heading)) setYRot(Mth.approachDegrees(getYRot(), heading, 0.6F));
        yBodyRot = getYRot();
        yHeadRot = getYRot();
        if (creep > 0 && (onGround() || clinging)) {
            double speed = 0.0035D * (1.0D + 0.6D * Mth.sin(tickCount * 0.25F));
            float r = getYRot() * Mth.DEG_TO_RAD;
            move(MoverType.SELF, new Vec3(-Mth.sin(r) * speed, clinging ? speed : -0.01D, Mth.cos(r) * speed));
            boolean wall = horizontalCollision;
            if (clinging && verticalCollision) {          // something overhead: let go and go elsewhere
                wall = false;
                heading = getYRot() + 180F;
                setYRot(heading);
            }
            entityData.set(CLINGING, wall);
        }
        // holds still on a wall, otherwise settles onto the floor
        setDeltaMovement(0.0D, isClinging() ? 0.0D : -0.03D, 0.0D);
    }

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean staysOnBottom() { return false; }

    @Override
    public void aiStep() {
        resting = true;
        // fish only flop after touching the floor out of water, so a chiton forgets it touched
        if (livesOnLand() && !isInWater()) verticalCollision = false;
        super.aiStep();
        if (level().isClientSide) return;
        if (livesOnLand()) {
            if (isInWater() || onGround() || isClinging()) glide();
            return;
        }
        if (!isInWater()) return;
        if (creep > 0) creep--;
        else if (creeps() && getRandom().nextInt(creepChance()) == 0) {
            creep = 60 + getRandom().nextInt(100);
            heading = getRandom().nextFloat() * 360F;
        }
        if (!Float.isNaN(heading)) setYRot(Mth.approachDegrees(getYRot(), heading, 2F));
        double speed = creep > 0 && onGround() ? 0.006D : 0.0D;
        float r = getYRot() * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * speed, -0.03D, Mth.cos(r) * speed);
        yBodyRot = getYRot();
        yHeadRot = getYRot();
    }

    // real chitons sit out of the water at low tide; frogfish and sand dollars do not
    boolean livesOnLand() { return getClass() == Chiton.class; }

    @Override
    protected void handleAirSupply(int airSupply) {
        if (livesOnLand()) setAirSupply(getMaxAirSupply());
        else super.handleAirSupply(airSupply);
    }

    @Override
    public boolean isPushable() { return false; }
}
