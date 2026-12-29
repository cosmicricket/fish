package com.example.guitarfish;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

// Slow bottom cruiser. No goal ever makes it flee.
public class Guitarfish extends AbstractFish {
    private final Unstick unstick = new Unstick();
    boolean resting;
    private int wallWait;

    public Guitarfish(EntityType<? extends Guitarfish> type, Level level) {
        super(type, level);
        this.moveControl = new CruiseControl(this);
    }

    // lets a fish resting on the floor step up onto the next block
    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes().add(Attributes.STEP_HEIGHT, 1.0D);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new FloorSwimGoal(this));
    }

    // Open-water swimmers override this to false
    protected boolean staysOnBottom() { return true; }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide) return;
        unstick.tick(this, resting);
        if (isInWater()) {
            Body.keepClear(this);
            // turn early, before the nose reaches the glass
            if (wallWait > 0) wallWait--;
            else if (!resting && !getNavigation().isDone() && Body.wallAhead(this)) {
                Unstick.turnAround(this);
                wallWait = 30;
            }
        }
        // bottom dwellers hover just off the floor, and only touch it while resting
        if (staysOnBottom() && !resting && isInWater()) {
            if (onGround() || floorWithin(0.25D)) {
                setDeltaMovement(getDeltaMovement().add(0.0D, 0.012D, 0.0D));
            } else if (!floorWithin(1.2D)) {
                setDeltaMovement(getDeltaMovement().add(0.0D, -0.004D, 0.0D));
            }
        }
    }

    private boolean floorWithin(double distance) {
        return !level().noCollision(this, getBoundingBox().move(0.0D, -distance, 0.0D));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
            MobSpawnType reason, SpawnGroupData data) {
        if (reason == MobSpawnType.SPAWN_EGG) setPersistenceRequired();
        return super.finalizeSpawn(level, difficulty, reason, data);
    }

    @Override
    protected SoundEvent getFlopSound() { return SoundEvents.COD_FLOP; }

    @Override
    public ItemStack getBucketItemStack() { return new ItemStack(Items.WATER_BUCKET); }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) { return InteractionResult.PASS; }

    // Eases up to speed and turns in wide arcs instead of darting
    static class CruiseControl extends MoveControl {
        CruiseControl(Guitarfish fish) { super(fish); }

        private boolean ledgeAhead() {
            double reach = mob.getBbWidth() / 2.0D + 0.8D;
            float yaw = mob.getYRot() * Mth.DEG_TO_RAD;
            BlockPos ahead = BlockPos.containing(mob.getX() - Mth.sin(yaw) * reach, mob.getY() + 0.1D,
                    mob.getZ() + Mth.cos(yaw) * reach);
            return !mob.level().getBlockState(ahead).getCollisionShape(mob.level(), ahead).isEmpty();
        }

        @Override
        public void tick() {
            if (mob.isEyeInFluid(FluidTags.WATER)) {
                mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
            }
            if (operation != MoveControl.Operation.MOVE_TO || mob.getNavigation().isDone()) {
                mob.setSpeed(0.0F);
                return;
            }
            float target = (float) (speedModifier * mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
            mob.setSpeed(Mth.lerp(0.05F, mob.getSpeed(), target));
            double dx = wantedX - mob.getX();
            double dy = wantedY - mob.getY();
            double dz = wantedZ - mob.getZ();
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dy != 0.0D) {
                mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, mob.getSpeed() * (dy / dist) * 0.05D, 0.0D));
            }
            // rise over a ledge or a bump in the sand before running into it
            if (mob.isInWater() && (mob.horizontalCollision || ledgeAhead())) {
                mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, 0.022D, 0.0D));
            }
            if (dx != 0.0D || dz != 0.0D) {
                float yaw = (float) (Mth.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
                float next = rotlerp(mob.getYRot(), yaw, mob.horizontalCollision ? 15.0F : 5.0F);
                // in tight spots, turn gently so the tail does not sweep through the wall
                if (Body.swingsInto(mob, next)) next = rotlerp(mob.getYRot(), yaw, 1.0F);
                mob.setYRot(next);
                mob.yBodyRot = mob.getYRot();
            }
        }
    }

    // Every so often it settles onto the floor and stays put for 10 to 30 seconds
    static class RestGoal extends Goal {
        private final Guitarfish fish;
        private int ticks;

        RestGoal(Guitarfish fish) {
            this.fish = fish;
            setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return fish.isInWater() && fish.getRandom().nextInt(reducedTickDelay(1200)) == 0;
        }

        @Override
        public boolean canContinueToUse() { return ticks > 0 && fish.isInWater(); }

        @Override
        public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void start() {
            ticks = 100 + fish.getRandom().nextInt(160);
            fish.resting = true;
            fish.getNavigation().stop();
        }

        @Override
        public void stop() {
            fish.resting = false;
            fish.setDeltaMovement(fish.getDeltaMovement().add(0.0D, 0.08D, 0.0D));
        }

        @Override
        public void tick() {
            ticks--;
            if (!fish.onGround()) {
                fish.setDeltaMovement(fish.getDeltaMovement().add(0.0D, -0.003D, 0.0D));
            }
        }
    }

    // Uses the whole tank, and dips down to the floor about half the time
    static class MixedSwimGoal extends FloorSwimGoal {
        MixedSwimGoal(Guitarfish fish) { super(fish, 0.85D, 20); }

        @Override
        protected Vec3 getPosition() {
            if (mob.getRandom().nextInt(100) < 45) return super.getPosition();
            return net.minecraft.world.entity.ai.behavior.BehaviorUtils.getRandomSwimmablePos(mob, 10, 7);
        }
    }

    // Half the time on the floor, the other half somewhere in the lower third of the water
    static class LowSwimGoal extends FloorSwimGoal {
        LowSwimGoal(Guitarfish fish) { super(fish, 0.85D, 20); }

        @Override
        protected Vec3 getPosition() {
            Vec3 floor = super.getPosition();
            if (floor == null || mob.getRandom().nextBoolean()) return floor;
            BlockPos pos = BlockPos.containing(floor);
            int depth = 0;
            while (depth < 48 && mob.level().getFluidState(pos.above(depth + 1)).is(FluidTags.WATER)) depth++;
            return floor.add(0.0D, mob.getRandom().nextDouble() * depth / 3.0D, 0.0D);
        }
    }

    // Picks swim targets just above the floor
    static class FloorSwimGoal extends RandomSwimmingGoal {
        FloorSwimGoal(Guitarfish fish) { this(fish, 0.85D, 20); }

        FloorSwimGoal(Guitarfish fish, double speed, int interval) { super(fish, speed, interval); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = super.getPosition();
            if (target == null) return null;
            BlockPos.MutableBlockPos pos = BlockPos.containing(target).mutable();
            while (pos.getY() > mob.level().getMinBuildHeight()
                    && mob.level().getFluidState(pos.below()).is(FluidTags.WATER)) {
                pos.move(Direction.DOWN);
            }
            return Vec3.atBottomCenterOf(pos).add(0, 0.45, 0);
        }
    }
}
