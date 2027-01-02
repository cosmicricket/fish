package com.example.guitarfish.mixin;

import com.example.guitarfish.ShoalSaver;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Shoal fish keep apart by schooling, so they skip testing every neighbour for a shove each tick
@Mixin(LivingEntity.class)
public class ShoalPushMixin {
    @Inject(method = "pushEntities", at = @At("HEAD"), cancellable = true, require = 0)
    private void guitarfishNoShove(CallbackInfo info) {
        if (ShoalSaver.shoals((LivingEntity) (Object) this)) info.cancel();
    }
}
