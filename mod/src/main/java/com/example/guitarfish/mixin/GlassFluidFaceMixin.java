package com.example.guitarfish.mixin;

import com.example.guitarfish.FramedGlassBlock;
import com.example.guitarfish.GlassFloorBlock;
import com.example.guitarfish.TankGlassBlock;
import com.example.guitarfish.ThinGlassBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// No sheet of water is drawn against tank glass, so it can be seen through from inside as well as out.
@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache", remap = false)
public class GlassFluidFaceMixin {
    @Inject(method = "shouldDrawFullBlockFluidSide", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void guitarfishClear(BlockState self, BlockGetter view, BlockPos pos, Direction facing, FluidState fluid,
            VoxelShape shape, CallbackInfoReturnable<Boolean> cir) {
        // the surface, seen from above or through a glass floor, stays
        if (facing == Direction.UP) return;
        if (guitarfishWall(self, facing)) {
            cir.setReturnValue(false);
            return;
        }
        BlockState next = view.getBlockState(pos.relative(facing));
        if (next.getBlock() instanceof ThinGlassBlock || next.getBlock() instanceof FramedGlassBlock
                || next.getBlock() instanceof TankGlassBlock
                || (facing == Direction.DOWN && next.getBlock() instanceof GlassFloorBlock)) {
            cir.setReturnValue(false);
        }
    }

    private static boolean guitarfishWall(BlockState state, Direction side) {
        if (state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock) {
            var property = PipeBlock.PROPERTY_BY_DIRECTION.get(side);
            return state.hasProperty(property) && state.getValue(property);
        }
        // tank glass has a wall wherever it is not joined
        if (state.getBlock() instanceof TankGlassBlock) {
            var property = PipeBlock.PROPERTY_BY_DIRECTION.get(side);
            return state.hasProperty(property) && !state.getValue(property);
        }
        return false;
    }
}
