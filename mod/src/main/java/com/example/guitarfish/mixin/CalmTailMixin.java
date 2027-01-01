package com.example.guitarfish.mixin;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Tide's fish keep their own swim, played a bit slower while they're in water.
@Mixin(LivingEntityRenderer.class)
public class CalmTailMixin {
    @Inject(method = "getBob", at = @At("RETURN"), cancellable = true, require = 0)
    private void guitarfishSlower(LivingEntity entity, float partialTick, CallbackInfoReturnable<Float> cir) {
        // a frozen animal holds its pose: tails and fins run off this clock
        if (entity instanceof net.minecraft.world.entity.Mob mob && mob.isNoAi()) {
            cir.setReturnValue(0.0F);
            return;
        }
        if (entity.isInWater()
                && BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getNamespace().equals("tide")) {
            cir.setReturnValue(cir.getReturnValueF() * 0.65F);
        }
    }
}
