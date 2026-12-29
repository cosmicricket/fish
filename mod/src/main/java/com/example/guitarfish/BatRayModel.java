package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BatRayModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public BatRayModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.00F, -2.00F, -6.00F, 6.00F, 3.00F, 11F).texOffs(34, 0).addBox(-2.50F, -2.00F, -10.00F, 5.00F, 3.00F, 4F),
            PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1",
            CubeListBuilder.create().texOffs(52, 0).addBox(-1.00F, -1.00F, 0.00F, 2.00F, 1.00F, 8F).texOffs(72, 0).addBox(-0.50F, -3.00F, 1.00F, 1.00F, 2.00F, 2F),
            PartPose.offset(0F, 0F, 5F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2",
            CubeListBuilder.create().texOffs(78, 0).addBox(-0.50F, -1.00F, 0.00F, 1.00F, 1.00F, 7F),
            PartPose.offset(0F, 0F, 8F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3",
            CubeListBuilder.create().texOffs(94, 0).addBox(-0.50F, -1.00F, 0.00F, 1.00F, 1.00F, 8F),
            PartPose.offset(0F, 0F, 7F));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing", CubeListBuilder.create(),
            PartPose.offset(3F, 0F, 0F));
        rightWing.addOrReplaceChild("plate0",
            CubeListBuilder.create().texOffs(0, 16).addBox(-2.00F, -0.50F, 0.0F, 2.00F, 1.0F, 12.83F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -6.00F, 0.0F, 1.030F, 0.0F));
        rightWing.addOrReplaceChild("plate1",
            CubeListBuilder.create().texOffs(33, 16).addBox(-2.00F, -0.52F, 0.0F, 2.00F, 1.0F, 11.57F),
            PartPose.offsetAndRotation(11.00F, 0.0F, 1.40F, 0.0F, -1.255F, 0.0F));
        rightWing.addOrReplaceChild("plate2",
            CubeListBuilder.create().texOffs(64, 16).addBox(-0.50F, -0.54F, 0.0F, 4.00F, 1.0F, 7.80F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -3.80F, 0.0F, 0.000F, 0.0F));
        rightWing.addOrReplaceChild("plate3",
            CubeListBuilder.create().texOffs(91, 16).addBox(3.50F, -0.56F, 0.0F, 3.00F, 1.0F, 5.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -2.00F, 0.0F, 0.000F, 0.0F));
        rightWing.addOrReplaceChild("plate4",
            CubeListBuilder.create().texOffs(110, 16).addBox(6.50F, -0.58F, 0.0F, 2.20F, 1.0F, 2.60F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -0.20F, 0.0F, 0.000F, 0.0F));
        PartDefinition leftWing = body.addOrReplaceChild("left_wing", CubeListBuilder.create(),
            PartPose.offset(-3F, 0F, 0F));
        leftWing.addOrReplaceChild("plate0",
            CubeListBuilder.create().texOffs(123, 16).addBox(0.00F, -0.50F, 0.0F, 2.00F, 1.0F, 12.83F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -6.00F, 0.0F, -1.030F, 0.0F));
        leftWing.addOrReplaceChild("plate1",
            CubeListBuilder.create().texOffs(156, 16).addBox(0.00F, -0.52F, 0.0F, 2.00F, 1.0F, 11.57F),
            PartPose.offsetAndRotation(-11.00F, 0.0F, 1.40F, 0.0F, 1.255F, 0.0F));
        leftWing.addOrReplaceChild("plate2",
            CubeListBuilder.create().texOffs(187, 16).addBox(-3.50F, -0.54F, 0.0F, 4.00F, 1.0F, 7.80F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -3.80F, 0.0F, 0.000F, 0.0F));
        leftWing.addOrReplaceChild("plate3",
            CubeListBuilder.create().texOffs(214, 16).addBox(-6.50F, -0.56F, 0.0F, 3.00F, 1.0F, 5.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -2.00F, 0.0F, 0.000F, 0.0F));
        leftWing.addOrReplaceChild("plate4",
            CubeListBuilder.create().texOffs(233, 16).addBox(-8.70F, -0.58F, 0.0F, 2.20F, 1.0F, 2.60F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -0.20F, 0.0F, 0.000F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float flap = Mth.sin(age * 0.14F) * (e.onGround() ? 0.04F : 0.3F);
        root.getChild("body").getChild("right_wing").zRot = flap;
        root.getChild("body").getChild("left_wing").zRot = -flap;
        double dy = e.getY() - e.yOld, flat = Math.hypot(e.getX() - e.xOld, e.getZ() - e.zOld);
        root.getChild("body").xRot = e.isInWater() && flat + Math.abs(dy) > 0.005
            ? Mth.clamp((float) -Math.atan2(dy, flat), -0.5F, 0.5F) : 0F;
        float speed = e.isInWater() ? 0.18F : 0.9F;
        float power = e.isInWater() && e.onGround() ? 0.2F : 1F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
