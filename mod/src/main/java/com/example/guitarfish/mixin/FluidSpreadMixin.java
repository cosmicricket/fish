package com.example.guitarfish.mixin;

import com.example.guitarfish.FramedGlassBlock;
import com.example.guitarfish.GlassFloorBlock;
import com.example.guitarfish.TankGlassBlock;
import com.example.guitarfish.ThinGlassBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Water in a tank stays put: none of it spreads from a space in or right beside this mod's glass.
@Mixin(FlowingFluid.class)
public class FluidSpreadMixin {
    @Inject(method = "spread", at = @At("HEAD"), cancellable = true, require = 0)
    private void guitarfishHold(Level level, BlockPos pos, FluidState state, CallbackInfo ci) {
        if (!state.is(FluidTags.WATER)) return;
        BlockPos.MutableBlockPos near = new BlockPos.MutableBlockPos();
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    Block block = level.getBlockState(near.setWithOffset(pos, x, y, z)).getBlock();
                    if (block instanceof ThinGlassBlock || block instanceof FramedGlassBlock
                            || block instanceof TankGlassBlock || block instanceof GlassFloorBlock) {
                        ci.cancel();
                        if (com.example.guitarfish.TankFill.poured(level, pos)) com.example.guitarfish.TankFill.fill(level, pos);
                        return;
                    }
                }
            }
        }
    }
}
