package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;

// draws the block just inside whichever panes the space has
public class GlazedGlassRenderer implements BlockEntityRenderer<GlazedGlassBlockEntity> {
    private static float inset(BlockState state, Direction side) {
        return state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side)) ? 1.0F / 16.0F : 0.0F;
    }

    @Override
    public void render(GlazedGlassBlockEntity glazed, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        BlockState state = glazed.getBlockState();
        float x = inset(state, Direction.WEST), y = inset(state, Direction.DOWN), z = inset(state, Direction.NORTH);
        pose.pushPose();
        pose.translate(x, y, z);
        pose.scale(1.0F - x - inset(state, Direction.EAST), 1.0F - y - inset(state, Direction.UP),
                1.0F - z - inset(state, Direction.SOUTH));
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(glazed.look(), pose, buffers, light, overlay);
        pose.popPose();
    }
}
