package com.example.guitarfish;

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
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;

// Scuttles about with Hybrid Aquatic's hermit crab numbers, in the water or out on the rocks
public class ShoreCrab extends WaterAnimal {
    public ShoreCrab(EntityType<? extends ShoreCrab> type, Level level) {
        super(type, level);
        setPathfindingMalus(PathType.WATER, 0.0F);
    }

    static AttributeSupplier.Builder attributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D)
                .add(Attributes.FOLLOW_RANGE, 4.0D)
                .add(Attributes.ARMOR, 5.0D)
                .add(Attributes.ARMOR_TOUGHNESS, 5.0D);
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
    }

    // a shore crab is at home out of the water too
    @Override
    protected void handleAirSupply(int airSupply) { setAirSupply(getMaxAirSupply()); }

    @Override
    public boolean removeWhenFarAway(double distance) { return false; }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.TURTLE_EGG_CRACK; }

    @Override
    protected SoundEvent getDeathSound() { return SoundEvents.TURTLE_EGG_BREAK; }
}
