package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

// The stun stick's shot. It flies nearly as well through water as through air.
public class StunBolt extends ThrowableItemProjectile {
    public StunBolt(EntityType<? extends StunBolt> type, Level level) { super(type, level); }

    StunBolt(EntityType<? extends StunBolt> type, LivingEntity shooter, Level level) { super(type, shooter, level); }

    @Override
    protected Item getDefaultItem() { return Items.GLOWSTONE_DUST; }

    @Override
    protected double getDefaultGravity() { return isInWater() ? 0.008D : 0.03D; }

    @Override
    public void tick() {
        super.tick();
        // make up most of the drag water puts on a thrown thing
        if (isInWater()) setDeltaMovement(getDeltaMovement().scale(1.22D));
        if (!level().isClientSide && tickCount > 100) discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        StunStick.toggle(result.getEntity());
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!level().isClientSide) discard();
    }
}
