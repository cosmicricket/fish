package com.example.guitarfish.mixin;

import com.example.guitarfish.SunbeamBlock;
import com.example.guitarfish.TintedWaterBlock;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Vanilla, Sodium and shader packs all ask here what colour the water at a spot is.
@Mixin(BiomeColors.class)
public class BiomeColorsMixin {
    @Inject(method = "getAverageWaterColor", at = @At("HEAD"), cancellable = true, require = 0)
    private static void guitarfishTint(BlockAndTintGetter level, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if (level.getBlockState(pos).getBlock() instanceof TintedWaterBlock water) {
            cir.setReturnValue(water.tint);
        } else if (level.getBlockState(pos).getBlock() instanceof SunbeamBlock) {
            for (Direction side : Direction.values()) {
                if (level.getBlockState(pos.relative(side)).getBlock() instanceof TintedWaterBlock near) {
                    cir.setReturnValue(near.tint);
                    return;
                }
            }
        }
    }
}
