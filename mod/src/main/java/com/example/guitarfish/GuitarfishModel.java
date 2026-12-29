package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuitarfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GuitarfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -1.5F, -22F, 2F, 2.5F, 2F).texOffs(8, 0).addBox(-1.5F, -1.5F, -20F, 3.0F, 2.5F, 2F).texOffs(18, 0).addBox(-2F, -1.5F, -18F, 4F, 2.5F, 2F).texOffs(30, 0).addBox(-3F, -1.5F, -16F, 6F, 2.5F, 2F).texOffs(46, 0).addBox(-3.5F, -1.5F, -14F, 7.0F, 2.5F, 2F).texOffs(64, 0).addBox(-4F, -0.7F, -14F, 0.5F, 1.3F, 2F).texOffs(70, 0).addBox(3.5F, -0.7F, -14F, 0.5F, 1.3F, 2F).texOffs(76, 0).addBox(-3.5F, -1.5F, -12F, 7.0F, 2.5F, 2F).texOffs(94, 0).addBox(-5F, -0.7F, -12F, 1.5F, 1.3F, 2F).texOffs(102, 0).addBox(3.5F, -0.7F, -12F, 1.5F, 1.3F, 2F).texOffs(110, 0).addBox(-3.5F, -1.5F, -10F, 7.0F, 2.5F, 2F).texOffs(128, 0).addBox(-6.5F, -0.7F, -10F, 3.0F, 1.3F, 2F).texOffs(138, 0).addBox(3.5F, -0.7F, -10F, 3.0F, 1.3F, 2F).texOffs(148, 0).addBox(-3.5F, -1.5F, -8F, 7.0F, 2.5F, 2F).texOffs(166, 0).addBox(-8F, -0.7F, -8F, 4.5F, 1.3F, 2F).texOffs(180, 0).addBox(3.5F, -0.7F, -8F, 4.5F, 1.3F, 2F).texOffs(194, 0).addBox(-3.5F, -1.5F, -6F, 7.0F, 2.5F, 2F).texOffs(212, 0).addBox(-9.5F, -0.7F, -6F, 6.0F, 1.3F, 2F).texOffs(228, 0).addBox(3.5F, -0.7F, -6F, 6.0F, 1.3F, 2F).texOffs(0, 5).addBox(-3.5F, -1.5F, -4F, 7.0F, 2.5F, 2F).texOffs(18, 5).addBox(-10.5F, -0.7F, -4F, 7.0F, 1.3F, 2F).texOffs(36, 5).addBox(3.5F, -0.7F, -4F, 7.0F, 1.3F, 2F).texOffs(54, 5).addBox(-3.5F, -1.5F, -2F, 7.0F, 2.5F, 2F).texOffs(72, 5).addBox(-11F, -0.7F, -2F, 7.5F, 1.3F, 2F).texOffs(92, 5).addBox(3.5F, -0.7F, -2F, 7.5F, 1.3F, 2F).texOffs(112, 5).addBox(-3.5F, -1.5F, 0F, 7.0F, 2.5F, 2F).texOffs(130, 5).addBox(-10F, -0.7F, 0F, 6.5F, 1.3F, 2F).texOffs(148, 5).addBox(3.5F, -0.7F, 0F, 6.5F, 1.3F, 2F).texOffs(166, 5).addBox(-3.5F, -1.5F, 2F, 7.0F, 2.5F, 2F).texOffs(184, 5).addBox(-7.5F, -0.7F, 2F, 4.0F, 1.3F, 2F).texOffs(196, 5).addBox(3.5F, -0.7F, 2F, 4.0F, 1.3F, 2F).texOffs(208, 5).addBox(-2.5F, -2.2F, -10F, 5F, 0.7F, 16F).texOffs(0, 22).addBox(-2.95F, -2.5F, -12F, 1.5F, 1F, 2F).texOffs(8, 22).addBox(-2.7F, -1.9F, -9.5F, 1F, 0.4F, 1F).texOffs(12, 22).addBox(-6F, 0.0F, 4F, 3F, 0.8F, 2F).texOffs(22, 22).addBox(-7F, 0.0F, 6F, 4F, 0.8F, 2F).texOffs(34, 22).addBox(-6F, 0.0F, 8F, 3F, 0.8F, 2F).texOffs(44, 22).addBox(1.4500000000000002F, -2.5F, -12F, 1.5F, 1F, 2F).texOffs(52, 22).addBox(1.7000000000000002F, -1.9F, -9.5F, 1F, 0.4F, 1F).texOffs(56, 22).addBox(3F, 0.0F, 4F, 3F, 0.8F, 2F).texOffs(66, 22).addBox(3F, 0.0F, 6F, 4F, 0.8F, 2F).texOffs(78, 22).addBox(3F, 0.0F, 8F, 3F, 0.8F, 2F), PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(88, 22).addBox(-3.5F, -2.0F, -2F, 7F, 3.2F, 7F).texOffs(116, 22).addBox(-3F, -2F, 5F, 6F, 3F, 6F).texOffs(140, 22).addBox(-0.5F, -3F, 5F, 1F, 1F, 5F).texOffs(152, 22).addBox(-0.5F, -4F, 6.5F, 1F, 1F, 3.5F).texOffs(162, 22).addBox(-0.5F, -5F, 8F, 1F, 1F, 2.5F).texOffs(170, 22).addBox(-0.5F, -6F, 9F, 1F, 1F, 1.5F), PartPose.offset(0F, 0F, 6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(176, 22).addBox(-2.5F, -1.7999999999999998F, 0F, 5F, 2.8F, 6F).texOffs(198, 22).addBox(-2F, -1.7F, 6F, 4F, 2.5F, 5F).texOffs(216, 22).addBox(-0.5F, -2.6F, 5F, 1F, 1F, 5F).texOffs(228, 22).addBox(-0.5F, -3.5999999999999996F, 6.5F, 1F, 1F, 3.5F).texOffs(238, 22).addBox(-0.5F, -4.6F, 8F, 1F, 1F, 2.5F).texOffs(246, 22).addBox(-0.5F, -5.6F, 9F, 1F, 1F, 1.5F), PartPose.offset(0F, 0F, 11F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(0, 33).addBox(-1.5F, -1.5000000000000002F, 0F, 3F, 2.2F, 8F).texOffs(22, 33).addBox(-0.5F, -2.5F, 5F, 1F, 3.5F, 3F).texOffs(30, 33).addBox(-0.5F, -4.0F, 8F, 1F, 4.5F, 3F).texOffs(38, 33).addBox(-0.5F, -5F, 11F, 1F, 4F, 3F), PartPose.offset(0F, 0F, 11F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.25F : 0.9F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.18F;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.25F;
    }
}
