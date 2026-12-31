package com.example.guitarfish.mixin;

import com.example.guitarfish.SunbeamBlock;
import com.example.guitarfish.TintedWaterBlock;
import com.example.guitarfish.WaterTints;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import com.example.guitarfish.TankGlassBlock;
import com.example.guitarfish.WaterColors;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.BlockAndTintGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Vanilla, Sodium and shader packs all ask here what colour the water at a spot is.
@Mixin(BiomeColors.class)
public class BiomeColorsMixin {
    private static int colourOf(BlockState state) {
        return WaterColors.of(state);
    }

    @Inject(method = "getAverageWaterColor", at = @At("HEAD"), cancellable = true, require = 0)
    private static void guitarfishTint(BlockAndTintGetter level, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        BlockState here = level.getBlockState(pos);
        int own = WaterColors.at(level, pos);
        if (own >= 0) {
            cir.setReturnValue(WaterTints.surface(own));
        } else if (here.getBlock() instanceof TankGlassBlock) {
            // undyed tank glass holds clear water, not the biome's blue
            cir.setReturnValue(WaterTints.surface(0xECECEC));
        } else if (here.getBlock() instanceof com.example.guitarfish.ThinGlassBlock && !here.getFluidState().isEmpty()) {
            // water held in glass never borrows a colour from across the pane
            return;
        } else if ((!here.is(Blocks.WATER) || here.getBlock() instanceof SunbeamBlock)) {
            // glass, sand, air and light blocks beside tinted water answer with its colour
            BlockPos.MutableBlockPos near = new BlockPos.MutableBlockPos();
            for (int dy = 0; dy >= -1; dy--) {
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        near.setWithOffset(pos, dx, dy, dz);
                        int colour = colourOf(level.getBlockState(near));
                        if (colour >= 0) {
                            cir.setReturnValue(WaterTints.surface(colour));
                            return;
                        }
                    }
                }
            }
        }
    }
}
