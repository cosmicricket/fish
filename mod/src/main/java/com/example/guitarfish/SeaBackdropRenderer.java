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

public class SeaBackdropRenderer implements BlockEntityRenderer<SeaBackdropBlockEntity> {
    private static final int WIDTH = 10;    // the picture repeats every ten blocks sideways

    @Override
    public void render(SeaBackdropBlockEntity entity, float partialTick, PoseStack poseStack, MultiBufferSource buffers,
            int packedLight, int packedOverlay) {
        Level level = entity.getLevel();
        BlockState state = entity.getBlockState();
        if (level == null || !(state.getBlock() instanceof SeaBackdropBlock backdrop)) return;
        BlockPos pos = entity.getBlockPos();
        for (Direction side : Direction.values()) {
            if (!SeaBackdropBlock.has(state, side)) continue;
            if (side.getAxis().isVertical()) flat(backdrop, pos, side.getOpposite(), poseStack, buffers);
            else wall(backdrop, entity, level, pos, side, poseStack, buffers);
        }
    }

    private void wall(SeaBackdropBlock backdrop, SeaBackdropBlockEntity entity, Level level, BlockPos pos,
            Direction look, PoseStack poseStack, MultiBufferSource buffers) {
        Direction facing = look.getOpposite();
        Direction right = look.getClockWise();
        int i = look.get3DDataValue();

        // the fade stretches over the whole joined wall, so neighbouring columns always match
        long now = level.getGameTime();
        if (now - entity.measured[i] >= 40 || now < entity.measured[i]) {
            entity.measured[i] = now;
            measure(level, entity, backdrop, look);
        }
        int height = entity.top[i] - entity.bottom[i] + 1;
        float v0 = (entity.top[i] - pos.getY()) / (float) height;
        float v1 = (entity.top[i] - pos.getY() + 1) / (float) height;
        int column = Math.floorMod(pos.getX() * right.getStepX() + pos.getZ() * right.getStepZ(), WIDTH);
        float u0 = column / (float) WIDTH;
        float u1 = (column + 1) / (float) WIDTH;

        float cx = 0.5F + look.getStepX() * 0.498F;
        float cz = 0.5F + look.getStepZ() * 0.498F;
        float lx = cx - right.getStepX() * 0.502F, lz = cz - right.getStepZ() * 0.502F;
        float rx = cx + right.getStepX() * 0.502F, rz = cz + right.getStepZ() * 0.502F;
        int light = LightTexture.pack(13, 13);      // the same on every block
        VertexConsumer out = buffers.getBuffer(RenderType.entitySolid(ResourceLocation.fromNamespaceAndPath(
                GuitarfishMod.ID, "textures/block/" + backdrop.id + ".png")));
        PoseStack.Pose pose = poseStack.last();
        // front, then the back so it never vanishes from behind
        vertex(out, pose, lx, -0.002F, lz, u0, v1, light, facing);
        vertex(out, pose, rx, -0.002F, rz, u1, v1, light, facing);
        vertex(out, pose, rx, 1.002F, rz, u1, v0, light, facing);
        vertex(out, pose, lx, 1.002F, lz, u0, v0, light, facing);
        vertex(out, pose, rx, -0.002F, rz, u1, v1, light, look);
        vertex(out, pose, lx, -0.002F, lz, u0, v1, light, look);
        vertex(out, pose, lx, 1.002F, lz, u0, v0, light, look);
        vertex(out, pose, rx, 1.002F, rz, u1, v0, light, look);
    }

    // floor takes the deepest colour of the picture, ceiling the surface colour with its light rays
    private static void flat(SeaBackdropBlock backdrop, BlockPos pos, Direction facing, PoseStack poseStack,
            MultiBufferSource buffers) {
        int column = Math.floorMod(pos.getX(), WIDTH);
        float u0 = column / (float) WIDTH, u1 = (column + 1) / (float) WIDTH;
        boolean floor = facing == Direction.UP;
        float v0 = floor ? 0.97F : 0.0F, v1 = floor ? 1.0F : 0.04F;
        float y = floor ? 0.002F : 0.998F;
        int light = LightTexture.pack(13, 13);
        VertexConsumer out = buffers.getBuffer(RenderType.entitySolid(ResourceLocation.fromNamespaceAndPath(
                GuitarfishMod.ID, "textures/block/" + backdrop.id + ".png")));
        PoseStack.Pose pose = poseStack.last();
        // both sides, shaded like a wall so floor, wall and ceiling match
        vertex(out, pose, 0, y, 0, u0, v0, light, Direction.NORTH);
        vertex(out, pose, 0, y, 1, u0, v1, light, Direction.NORTH);
        vertex(out, pose, 1, y, 1, u1, v1, light, Direction.NORTH);
        vertex(out, pose, 1, y, 0, u1, v0, light, Direction.NORTH);
        vertex(out, pose, 1, y, 0, u1, v0, light, Direction.NORTH);
        vertex(out, pose, 1, y, 1, u1, v1, light, Direction.NORTH);
        vertex(out, pose, 0, y, 1, u0, v1, light, Direction.NORTH);
        vertex(out, pose, 0, y, 0, u0, v0, light, Direction.NORTH);
    }

    private static void measure(Level level, SeaBackdropBlockEntity entity, SeaBackdropBlock self, Direction side) {
        Direction right = side.getClockWise();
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
                if (state.is(self) && SeaBackdropBlock.has(state, side)) queue.add(next);
            }
        }
        entity.top[side.get3DDataValue()] = top;
        entity.bottom[side.get3DDataValue()] = bottom;
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z, float u, float v,
            int light, Direction normal) {
        out.addVertex(pose, x, y, z).setColor(180, 180, 185, 255).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light).setNormal(pose, normal.getStepX(), 0, normal.getStepZ());
    }

    @Override
    public int getViewDistance() { return 160; }
}
