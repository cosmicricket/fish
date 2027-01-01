package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public class MusselRenderer implements BlockEntityRenderer<MusselBlockEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            GuitarfishMod.ID, "textures/entity/mussels.png");
    private final ModelPart[] floor = {
            MusselModels.floor1().bakeRoot(), MusselModels.floor2().bakeRoot(),
            MusselModels.floor3().bakeRoot(), MusselModels.floor4().bakeRoot() };
    private final ModelPart[] wall = {
            MusselModels.wall1().bakeRoot(), MusselModels.wall2().bakeRoot(),
            MusselModels.wall3().bakeRoot(), MusselModels.wall4().bakeRoot() };

    @Override
    public void render(MusselBlockEntity entity, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        if (entity.getLevel() == null) return;
        BlockState state = entity.getBlockState();
        if (!(state.getBlock() instanceof MusselBlock)) return;
        Direction side = state.getValue(MusselBlock.SIDE);
        double reach = MusselBlock.reach(state, entity.getLevel(), entity.getBlockPos());
        pose.pushPose();
        pose.translate(0.5D + side.getStepX() * reach, 0.5D + side.getStepY() * reach, 0.5D + side.getStepZ() * reach);
        switch (side) {
            case UP -> pose.mulPose(Axis.XP.rotationDegrees(180F));
            case NORTH -> pose.mulPose(Axis.XP.rotationDegrees(90F));
            case SOUTH -> pose.mulPose(Axis.XP.rotationDegrees(-90F));
            case WEST -> pose.mulPose(Axis.ZP.rotationDegrees(-90F));
            case EAST -> pose.mulPose(Axis.ZP.rotationDegrees(90F));
            default -> { }
        }
        pose.translate(0.0D, -0.5D, 0.0D);
        pose.mulPose(Axis.XP.rotationDegrees(180F));
        ModelPart[] set = side.getAxis().isVertical() ? floor : wall;
        VertexConsumer out = buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        set[state.getValue(MusselBlock.COUNT) - 1].render(pose, out, light, overlay);
        pose.popPose();
    }

    public AABB getRenderBoundingBox(MusselBlockEntity entity) {
        return new AABB(entity.getBlockPos()).inflate(1.0D);
    }
}
