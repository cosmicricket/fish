package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

// draws the chosen block squashed down to the thickness of the plate
public class FacadeRenderer implements BlockEntityRenderer<FacadeBlockEntity> {
    @Override
    public void render(FacadeBlockEntity facade, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        float t = 1.0F / 16.0F;
        for (Direction side : Direction.values()) {
            if (!FacadeBlock.has(facade.getBlockState(), side)) continue;
            BlockState look = facade.look(side);
            // plain stone until a block is pressed onto it
            if (look.isAir() || look.getRenderShape() != RenderShape.MODEL) look = Blocks.SMOOTH_STONE.defaultBlockState();
            pose.pushPose();
            pose.translate(side.getStepX() > 0 ? 1 - t : 0, side.getStepY() > 0 ? 1 - t : 0, side.getStepZ() > 0 ? 1 - t : 0);
            pose.scale(side.getStepX() != 0 ? t : 1, side.getStepY() != 0 ? t : 1, side.getStepZ() != 0 ? t : 1);
            Minecraft.getInstance().getBlockRenderer().renderSingleBlock(look, pose, buffers, light, overlay);
            pose.popPose();
        }
    }
}
