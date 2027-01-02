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
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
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
    private final Glide glide;

    public Guitarfish(EntityType<? extends Guitarfish> type, Level level) {
        super(type, level);
        this.moveControl = new CruiseControl(this);
        Glide.Style style = Glide.of(type);
        this.glide = style == null ? null : new Glide(this, style);
        if (glide != null) goalSelector.removeAllGoals(goal -> true);
    }

    // lets a fish resting on the floor step up onto the next block
    public static AttributeSupplier.Builder createAttributes() {
        return AbstractFish.createAttributes().add(Attributes.STEP_HEIGHT, 1.0D);
    }

    @Override
    protected void registerGoals() {
        if (getClass() == Guitarfish.class) {
            registerFloorGoals(2400);
            return;
        }
        goalSelector.addGoal(1, new LowSwimGoal(this));
    }

    // long slow cruising along the floor, with a lie down now and then
    protected void registerFloorGoals(int restChance) {
        goalSelector.addGoal(0, new RestGoal(this, restChance));
        goalSelector.addGoal(1, new FloorCruiseGoal(this));
    }

    // in the water nothing hops up a block; it swims over or goes round
    @Override
    public float maxUpStep() {
        float step = super.maxUpStep();
        return isInWater() ? Math.min(step, 0.1F) : step;
    }

    // true for kinds that run on goals and controls of their own
    protected boolean plain() { return false; }

    // the guitarfish hugs the floor, as do the kinds that override this
    protected boolean staysOnBottom() { return getClass() == Guitarfish.class; }

    // a move that would push any part of the body into glass is cut back or dropped
    @Override
    public void move(net.minecraft.world.entity.MoverType type, Vec3 step) {
        if (!level().isClientSide && isInWater() && type == net.minecraft.world.entity.MoverType.SELF
                && Body.clear(this, Vec3.ZERO, getYRot()) && !Body.clear(this, step, getYRot())) {
            Vec3 alongX = new Vec3(step.x, step.y, 0.0D), alongZ = new Vec3(0.0D, step.y, step.z);
            step = Body.clear(this, alongX, getYRot()) ? alongX : Body.clear(this, alongZ, getYRot()) ? alongZ : Vec3.ZERO;
        }
        super.move(type, step);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || plain()) return;
        if (glide != null) {
            if (isInWater()) {
                if (level().getBlockState(blockPosition()).getBlock() instanceof TankGlassBlock) {
                    setDeltaMovement(Vec3.ZERO);
                } else {
                    Body.keepClear(this);
                    glide.tick();
                }
            }
            return;
        }
        unstick.tick(this, resting);
        // no wall dodging inside a tank cell, it is all wall
        boolean inCell = level().getBlockState(blockPosition()).getBlock() instanceof TankGlassBlock;
        if (isInWater() && !inCell) {
            if (getClass() != Chiton.class) Body.keepClear(this);
            // turn early, before the nose reaches the glass
            if (wallWait > 0) wallWait--;
            else if (!resting && !getNavigation().isDone() && Body.wallAhead(this)) {
                Unstick.turnAround(this);
                wallWait = 30;
            }
        }
        // every kind holds its own depth, whatever the pathfinding wants
        if (!resting && isInWater() && !inCell) holdDepth();
    }

    // gliding fish move exactly as told, with none of the vanilla sinking and bobbing
    @Override
    public void travel(Vec3 input) {
        if (glide != null && isControlledByLocalInstance() && isInWater()) {
            move(net.minecraft.world.entity.MoverType.SELF, getDeltaMovement());
            calculateEntityAnimation(false);
            return;
        }
        super.travel(input);
    }

    // lowest and highest height this kind swims at, given the floor and the water line; null is anywhere
    protected double[] depthBand(double floor, double surface) {
        if (staysOnBottom()) return new double[] { floor + 0.08D, floor + 0.6D };
        return new double[] { floor + clearance(floor, surface), Double.MAX_VALUE };
    }

    // room kept under a swimming fish
    protected static double clearance(double floor, double surface) {
        return Math.min(1.0D, (surface - floor) * 0.3D);
    }

    // the bottom half of the tank, however deep, without touching the floor
    protected double[] lowerWater(double floor, double surface) {
        double low = floor + clearance(floor, surface);
        double depth = surface - floor;
        double high = floor + depth * 0.5D;
        return new double[] { low, Math.max(low + 0.2D, high) };
    }

    // floor and water line, looked up twice a second rather than every tick
    private int depthAt = -100;
    private double depthFloor, depthTop;

    private void holdDepth() {
        BlockPos here = blockPosition();
        if (!level().getFluidState(here).is(FluidTags.WATER)) return;
        if (tickCount - depthAt >= 10) {
            depthAt = tickCount;
            BlockPos.MutableBlockPos low = here.mutable();
            for (int i = 0; i < 48 && open(low.below()); i++) low.move(Direction.DOWN);
            BlockPos.MutableBlockPos high = here.mutable();
            for (int i = 0; i < 48 && level().getFluidState(high.above()).is(FluidTags.WATER); i++) high.move(Direction.UP);
            depthFloor = low.getY();
            depthTop = high.getY() + 0.89D;
        }
        double[] band = depthBand(depthFloor, depthTop);
        if (band == null) return;
        Vec3 v = getDeltaMovement();
        double y = v.y;
        // a slow, even glide back to its own depth
        if (getY() > band[1]) y = Math.max(y - 0.002D, Math.min(y, -0.022D));
        else if (getY() < band[0]) y = Math.min(y + 0.002D, Math.max(y, 0.022D));
        // and no quick drops or pops while it swims
        y = Mth.clamp(y, -0.03D, 0.035D);
        if (y != v.y) setDeltaMovement(v.x, y, v.z);
    }

    private boolean open(BlockPos pos) {
        return level().getFluidState(pos).is(FluidTags.WATER)
                && level().getBlockState(pos).getCollisionShape(level(), pos).isEmpty();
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
            if (mob.level().getBlockState(mob.blockPosition()).getBlock() instanceof TankGlassBlock) return false;
            double reach = mob.getBbWidth() / 2.0D + 0.8D;
            float yaw = mob.getYRot() * Mth.DEG_TO_RAD;
            BlockPos ahead = BlockPos.containing(mob.getX() - Mth.sin(yaw) * reach, mob.getY() + 0.1D,
                    mob.getZ() + Mth.cos(yaw) * reach);
            return !mob.level().getBlockState(ahead).getCollisionShape(mob.level(), ahead).isEmpty();
        }

        @Override
        public void tick() {
            if (((Guitarfish) mob).glide != null) return;
            if (mob.isEyeInFluid(FluidTags.WATER)) {
                mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
            }
            if (operation != MoveControl.Operation.MOVE_TO || mob.getNavigation().isDone()) {
                mob.setSpeed(0.0F);
                return;
            }
            float target = (float) (speedModifier * mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
            // floor cruisers glide at one steady slow pace in wide, straight sweeps
            boolean cruiser = ((Guitarfish) mob).staysOnBottom();
            target *= cruiser ? 0.75F : 1.0F;
            float pacing = Mth.sqrt(mob.getScale());
            target *= pacing;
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
                float next = rotlerp(mob.getYRot(), yaw, (mob.horizontalCollision ? 15.0F : cruiser ? 2.5F : 3.0F) / pacing);
                // in tight spots, turn gently so the tail does not sweep through the wall
                if (Body.swingsInto(mob, next)) next = rotlerp(mob.getYRot(), yaw, 1.0F / pacing);
                mob.setYRot(next);
                mob.yBodyRot = mob.getYRot();
            }
        }
    }

    // Every so often it settles onto the floor and stays put for 10 to 30 seconds
    static class RestGoal extends Goal {
        private final Guitarfish fish;
        private int ticks;
        private final int chance;

        RestGoal(Guitarfish fish, int chance) {
            this.fish = fish;
            this.chance = chance;
            setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return fish.isInWater() && fish.getRandom().nextInt(reducedTickDelay(chance)) == 0;
        }

        @Override
        public boolean canContinueToUse() { return ticks > 0 && fish.isInWater(); }

        @Override
        public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void start() {
            ticks = 200 + fish.getRandom().nextInt(300);
            fish.resting = true;
            fish.getNavigation().stop();
        }

        @Override
        public void stop() {
            fish.resting = false;
            fish.setDeltaMovement(fish.getDeltaMovement().add(0.0D, 0.025D, 0.0D));
        }

        @Override
        public void tick() {
            ticks--;
            if (!fish.onGround()) {
                fish.setDeltaMovement(fish.getDeltaMovement().add(0.0D, -0.003D, 0.0D));
            }
        }
    }

    // the best of a few spots: far off and mostly straight ahead, so it rarely doubles back
    static Vec3 ahead(PathfinderMob mob) {
        float yaw = mob.getYRot() * Mth.DEG_TO_RAD;
        Vec3 heading = new Vec3(-Mth.sin(yaw), 0.0D, Mth.cos(yaw));
        Vec3 best = null;
        double bestScore = -Double.MAX_VALUE;
        for (int i = 0; i < 6; i++) {
            Vec3 spot = BehaviorUtils.getRandomSwimmablePos(mob, 16, 4);
            if (spot == null) continue;
            Vec3 way = new Vec3(spot.x - mob.getX(), 0.0D, spot.z - mob.getZ());
            double score = way.normalize().dot(heading) * 8.0D + Math.min(way.length(), 14.0D);
            if (score > bestScore) {
                bestScore = score;
                best = spot;
            }
        }
        return best;
    }

    // Uses the whole tank
    static class MixedSwimGoal extends RandomSwimmingGoal {
        MixedSwimGoal(Guitarfish fish) { super(fish, 0.85D, 20); }

        @Override
        protected Vec3 getPosition() {
            Vec3 spot = ahead(mob);
            if (spot == null) return null;
            Vec3 level = new Vec3(spot.x, mob.getY() + Mth.clamp(spot.y - mob.getY(), -2.0D, 2.0D), spot.z);
            return mob.level().getFluidState(BlockPos.containing(level)).is(FluidTags.WATER) ? level : spot;
        }
    }

    // Picks targets in the lower water, clear of the floor
    static class LowSwimGoal extends FloorSwimGoal {
        LowSwimGoal(Guitarfish fish) { super(fish, 0.85D, 20); }

        @Override
        protected Vec3 getPosition() {
            Vec3 floor = super.getPosition();
            if (floor == null) return null;
            BlockPos pos = BlockPos.containing(floor);
            int depth = 1;
            while (depth < 48 && mob.level().getFluidState(pos.above(depth)).is(FluidTags.WATER)) depth++;
            double[] band = ((Guitarfish) mob).lowerWater(pos.getY(), pos.getY() + depth - 0.11D);
            return new Vec3(floor.x, band[0] + mob.getRandom().nextDouble() * (band[1] - band[0]), floor.z);
        }
    }

    // Picks swim targets just under the water line
    static class SurfaceSwimGoal extends RandomSwimmingGoal {
        SurfaceSwimGoal(Guitarfish fish) { super(fish, 0.9D, 20); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = super.getPosition();
            if (target == null) return null;
            BlockPos.MutableBlockPos pos = BlockPos.containing(target).mutable();
            for (int i = 0; i < 48 && mob.level().getFluidState(pos.above()).is(FluidTags.WATER); i++) pos.move(Direction.UP);
            if (mob.level().getFluidState(pos.below()).is(FluidTags.WATER)) pos.move(Direction.DOWN);
            return Vec3.atBottomCenterOf(pos).add(0, 0.2, 0);
        }
    }

    // Picks swim targets just above the floor
    static class FloorSwimGoal extends RandomSwimmingGoal {
        FloorSwimGoal(Guitarfish fish) { this(fish, 0.85D, 20); }

        FloorSwimGoal(Guitarfish fish, double speed, int interval) { super(fish, speed, interval); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = pick();
            if (target == null) return null;
            BlockPos.MutableBlockPos pos = BlockPos.containing(target).mutable();
            while (pos.getY() > mob.level().getMinBuildHeight()
                    && mob.level().getFluidState(pos.below()).is(FluidTags.WATER)) {
                pos.move(Direction.DOWN);
            }
            return Vec3.atBottomCenterOf(pos).add(0, 0.45, 0);
        }

        protected Vec3 pick() { return ahead(mob); }
    }

    // Keeps moving, choosing far spots that are mostly ahead of it so it rarely doubles back
    static class FloorCruiseGoal extends FloorSwimGoal {
        FloorCruiseGoal(Guitarfish fish) { super(fish, 0.85D, 2); }
    }
}
