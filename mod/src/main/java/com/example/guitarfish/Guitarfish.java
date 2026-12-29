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
    public Guitarfish(EntityType<? extends Guitarfish> type, Level level) {
        super(type, level);
        this.moveControl = new CruiseControl(this);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new RestGoal(this));
        goalSelector.addGoal(1, new FloorSwimGoal(this));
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
            if (dx != 0.0D || dz != 0.0D) {
                float yaw = (float) (Mth.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
                mob.setYRot(rotlerp(mob.getYRot(), yaw, 5.0F));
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
            return fish.isInWater() && fish.getRandom().nextInt(reducedTickDelay(500)) == 0;
        }

        @Override
        public boolean canContinueToUse() { return ticks > 0 && fish.isInWater(); }

        @Override
        public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void start() {
            ticks = 200 + fish.getRandom().nextInt(400);
            fish.getNavigation().stop();
        }

        @Override
        public void tick() {
            ticks--;
            if (!fish.onGround()) {
                fish.setDeltaMovement(fish.getDeltaMovement().add(0.0D, -0.003D, 0.0D));
            }
        }
    }

    // Picks swim targets just above the floor
    static class FloorSwimGoal extends RandomSwimmingGoal {
        FloorSwimGoal(Guitarfish fish) { super(fish, 0.85D, 20); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = super.getPosition();
            if (target == null) return null;
            BlockPos.MutableBlockPos pos = BlockPos.containing(target).mutable();
            while (pos.getY() > mob.level().getMinBuildHeight()
                    && mob.level().getFluidState(pos.below()).is(FluidTags.WATER)) {
                pos.move(Direction.DOWN);
            }
            return Vec3.atBottomCenterOf(pos).add(0, 0.15, 0);
        }
    }
}
