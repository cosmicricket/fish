package com.example.guitarfish;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;

// Small schooling fish that hangs just under the surface and never flees
public class Archerfish extends AbstractSchoolingFish {
    private final Glide glide;

    public Archerfish(EntityType<? extends Archerfish> type, Level level) {
        super(type, level);
        glide = new Glide(this, Glide.of(type));
        goalSelector.removeAllGoals(goal -> true);
        moveControl = new MoveControl(this) {
            @Override
            public void tick() {}
        };
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide) glide.tick();
    }

    @Override
    public void travel(Vec3 input) {
        if (isControlledByLocalInstance() && isInWater()) {
            move(net.minecraft.world.entity.MoverType.SELF, getDeltaMovement());
            calculateEntityAnimation(false);
            return;
        }
        super.travel(input);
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

    @Override
    public void move(net.minecraft.world.entity.MoverType type, net.minecraft.world.phys.Vec3 step) {
        net.minecraft.world.phys.Vec3 still = net.minecraft.world.phys.Vec3.ZERO;
        if (!level().isClientSide && isInWater() && type == net.minecraft.world.entity.MoverType.SELF
                && Body.clear(this, still, getYRot()) && !Body.clear(this, step, getYRot())) step = still;
        super.move(type, step);
    }
}
