package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class SeaBackdropRenderer implements BlockEntityRenderer<SeaBackdropBlockEntity> {
    private static final int WIDTH = 10;    // the picture repeats every ten blocks sideways

    @Override
    public void render(SeaBackdropBlockEntity entity, float partialTick, PoseStack poseStack, MultiBufferSource buffers,
            int packedLight, int packedOverlay) {
        Level level = entity.getLevel();
        BlockState state = entity.getBlockState();
        if (level == null || !(state.getBlock() instanceof SeaBackdropBlock backdrop)) return;
        BlockPos pos = entity.getBlockPos();
        Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
        Direction look = facing.getOpposite();
        Direction right = look.getClockWise();

        // how tall this column is, so the fade stretches over the whole wall
        int above = count(level, pos, state, Direction.UP);
        int height = above + count(level, pos, state, Direction.DOWN) + 1;
        float v0 = above / (float) height;
        float v1 = (above + 1) / (float) height;
        int column = Math.floorMod(pos.getX() * right.getStepX() + pos.getZ() * right.getStepZ(), WIDTH);
        float u0 = column / (float) WIDTH;
        float u1 = (column + 1) / (float) WIDTH;

        float cx = 0.5F + look.getStepX() * 0.4375F;
        float cz = 0.5F + look.getStepZ() * 0.4375F;
        float lx = cx - right.getStepX() * 0.5F, lz = cz - right.getStepZ() * 0.5F;
        float rx = cx + right.getStepX() * 0.5F, rz = cz + right.getStepZ() * 0.5F;
        int light = LightTexture.pack(Math.max(LightTexture.block(packedLight), 10), LightTexture.sky(packedLight));
        VertexConsumer out = buffers.getBuffer(RenderType.entitySolid(ResourceLocation.fromNamespaceAndPath(
                GuitarfishMod.ID, "textures/block/" + backdrop.id + ".png")));
        PoseStack.Pose pose = poseStack.last();
        // front, then the back so it never vanishes from behind
        vertex(out, pose, lx, 0, lz, u0, v1, light, facing);
        vertex(out, pose, rx, 0, rz, u1, v1, light, facing);
        vertex(out, pose, rx, 1, rz, u1, v0, light, facing);
        vertex(out, pose, lx, 1, lz, u0, v0, light, facing);
        vertex(out, pose, rx, 0, rz, u1, v1, light, look);
        vertex(out, pose, lx, 0, lz, u0, v1, light, look);
        vertex(out, pose, lx, 1, lz, u0, v0, light, look);
        vertex(out, pose, rx, 1, rz, u1, v0, light, look);
    }

    private static int count(Level level, BlockPos pos, BlockState self, Direction way) {
        BlockPos.MutableBlockPos next = pos.mutable();
        int n = 0;
        while (n < 32) {
            BlockState state = level.getBlockState(next.move(way));
            if (!state.is(self.getBlock()) || state.getValue(BlockStateProperties.HORIZONTAL_FACING)
                    != self.getValue(BlockStateProperties.HORIZONTAL_FACING)) break;
            n++;
        }
        return n;
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z, float u, float v,
            int light, Direction normal) {
        out.addVertex(pose, x, y, z).setColor(255, 255, 255, 255).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light).setNormal(pose, normal.getStepX(), 0, normal.getStepZ());
    }

    @Override
    public int getViewDistance() { return 160; }
}
