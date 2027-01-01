package com.example.guitarfish.mixin;

import com.example.guitarfish.Flashes;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// The hurt flash is a row of red in a small lookup picture. Row 0 is repainted electric blue
// (hurting uses row 3) and a flashing animal is pointed at it.
@Mixin(OverlayTexture.class)
public class FlashOverlayMixin {
    @Shadow @Final private DynamicTexture texture;

    @Inject(method = "<init>", at = @At("RETURN"), require = 0)
    private void guitarfishBlueRow(CallbackInfo ci) {
        NativeImage image = texture.getPixels();
        if (image == null) return;
        for (int x = 0; x < 16; x++) image.setPixelRGBA(x, 0, 0x55FF9610);   // alpha, blue, green, red
        texture.upload();
    }

    @Inject(method = "pack(II)I", at = @At("HEAD"), cancellable = true, require = 0)
    private static void guitarfishBlue(int u, int v, CallbackInfoReturnable<Integer> cir) {
        if (Flashes.drawing) cir.setReturnValue(0);
    }
}
