package com.example.guitarfish.mixin;

import com.example.guitarfish.WaterColors;
import com.example.guitarfish.WaterTints;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// The colour seen from under the surface is read from the biome, so dyed water answers here.
@Mixin(Biome.class)
public class BiomeFogMixin {
    @Inject(method = "getWaterFogColor", at = @At("HEAD"), cancellable = true, require = 0)
    private void guitarfishFog(CallbackInfoReturnable<Integer> cir) {
        Minecraft game = Minecraft.getInstance();
        if (game == null || game.level == null || game.gameRenderer == null) return;
        BlockPos eye = game.gameRenderer.getMainCamera().getBlockPosition();
        int colour = WaterColors.at(game.level, eye);
        // a plant, rock or backdrop standing in dyed water takes the colour beside it
        for (int dx = -1; dx <= 1 && colour < 0; dx++) {
            for (int dz = -1; dz <= 1 && colour < 0; dz++) {
                colour = WaterColors.of(game.level.getBlockState(eye.offset(dx, 0, dz)));
            }
        }
        if (colour >= 0) cir.setReturnValue(WaterTints.fog(colour));
    }
}
