package com.example.guitarfish.mixin;

import com.example.guitarfish.Climb;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// climbers crawl up instead of jumping
@Mixin(LivingEntity.class)
public class ClimbNoJumpMixin {
    @ModifyVariable(method = "setJumping", at = @At("HEAD"), argsOnly = true, require = 0)
    private boolean guitarfishNoJump(boolean jumping) {
        LivingEntity self = (LivingEntity) (Object) this;
        // zoo animals still need the jump to stay afloat
        boolean afloat = self instanceof com.example.guitarfish.ZooAnimal && (self.isInWater() || self.isInLava());
        return jumping && (afloat || !Climb.climber(self));
    }
}
