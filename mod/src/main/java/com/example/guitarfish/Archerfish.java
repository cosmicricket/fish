package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.goal.FollowFlockLeaderGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

// Small schooling fish that hangs just under the surface and never flees
public class Archerfish extends AbstractSchoolingFish {
    private final Unstick unstick = new Unstick();

    public Archerfish(EntityType<? extends Archerfish> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FollowFlockLeaderGoal(this));
        goalSelector.addGoal(2, new SurfaceSwimGoal(this));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        unstick.tick(this, false);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
            MobSpawnType reason, SpawnGroupData data) {
        if (reason == MobSpawnType.SPAWN_EGG) setPersistenceRequired();
        return super.finalizeSpawn(level, difficulty, reason, data);
    }

    @Override
    protected SoundEvent getFlopSound() { return SoundEvents.TROPICAL_FISH_FLOP; }

    @Override
    public ItemStack getBucketItemStack() { return new ItemStack(Items.WATER_BUCKET); }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) { return InteractionResult.PASS; }

    static class SurfaceSwimGoal extends RandomSwimmingGoal {
        SurfaceSwimGoal(Archerfish fish) { super(fish, 0.9D, 30); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = super.getPosition();
            if (target == null) return null;
            BlockPos.MutableBlockPos pos = BlockPos.containing(target).mutable();
            while (pos.getY() < mob.level().getMaxBuildHeight()
                    && mob.level().getFluidState(pos.above()).is(FluidTags.WATER)) {
                pos.move(Direction.UP);
            }
            return Vec3.atBottomCenterOf(pos).add(0, 0.2, 0);
        }
    }
}
