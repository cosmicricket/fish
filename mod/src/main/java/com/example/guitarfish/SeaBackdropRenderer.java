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

        // the fade stretches over the whole joined wall, so neighbouring columns always match
        long now = level.getGameTime();
        if (now - entity.measured >= 40 || now < entity.measured) {
            entity.measured = now;
            measure(level, entity, state, right);
        }
        int height = entity.top - entity.bottom + 1;
        float v0 = (entity.top - pos.getY()) / (float) height;
        float v1 = (entity.top - pos.getY() + 1) / (float) height;
        int column = Math.floorMod(pos.getX() * right.getStepX() + pos.getZ() * right.getStepZ(), WIDTH);
        float u0 = column / (float) WIDTH;
        float u1 = (column + 1) / (float) WIDTH;

        float cx = 0.5F + look.getStepX() * 0.4375F;
        float cz = 0.5F + look.getStepZ() * 0.4375F;
        float lx = cx - right.getStepX() * 0.5F, lz = cz - right.getStepZ() * 0.5F;
        float rx = cx + right.getStepX() * 0.5F, rz = cz + right.getStepZ() * 0.5F;
        int light = LightTexture.pack(13, 13);      // the same on every block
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

    private static void measure(Level level, SeaBackdropBlockEntity entity, BlockState self, Direction right) {
        java.util.ArrayDeque<BlockPos> queue = new java.util.ArrayDeque<>();
        java.util.HashSet<BlockPos> seen = new java.util.HashSet<>();
        queue.add(entity.getBlockPos());
        seen.add(entity.getBlockPos());
        int top = entity.getBlockPos().getY(), bottom = top;
        while (!queue.isEmpty()) {
            BlockPos at = queue.poll();
            top = Math.max(top, at.getY());
            bottom = Math.min(bottom, at.getY());
            for (Direction way : new Direction[] { Direction.UP, Direction.DOWN, right, right.getOpposite() }) {
                BlockPos next = at.relative(way);
                if (seen.size() >= 600 || !seen.add(next)) continue;
                BlockState state = level.getBlockState(next);
                if (state.is(self.getBlock()) && state.getValue(BlockStateProperties.HORIZONTAL_FACING)
                        == self.getValue(BlockStateProperties.HORIZONTAL_FACING)) queue.add(next);
            }
        }
        entity.top = top;
        entity.bottom = bottom;
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z, float u, float v,
            int light, Direction normal) {
        out.addVertex(pose, x, y, z).setColor(255, 255, 255, 255).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light).setNormal(pose, normal.getStepX(), 0, normal.getStepZ());
    }

    @Override
    public int getViewDistance() { return 160; }
}
