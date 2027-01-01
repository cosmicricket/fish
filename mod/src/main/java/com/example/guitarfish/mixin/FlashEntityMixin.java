package com.example.guitarfish.mixin;

import com.example.guitarfish.Flashes;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class FlashEntityMixin {
    @Inject(method = "render", at = @At("HEAD"), require = 0)
    private void guitarfishStart(Entity entity, double x, double y, double z, float yaw, float partial,
            PoseStack pose, MultiBufferSource buffers, int light, CallbackInfo ci) {
        Flashes.drawing = Flashes.flashing(entity.getId());
    }

    @Inject(method = "render", at = @At("RETURN"), require = 0)
    private void guitarfishStop(Entity entity, double x, double y, double z, float yaw, float partial,
            PoseStack pose, MultiBufferSource buffers, int light, CallbackInfo ci) {
        Flashes.drawing = false;
    }
}
