package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class EpauletteSharkModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3, frontLeft, frontRight, backLeft, backRight;

    public EpauletteSharkModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
        this.frontLeft = root.getChild("body").getChild("p7");
        this.frontRight = root.getChild("body").getChild("p10");
        this.backLeft = tail1.getChild("p8");
        this.backRight = tail1.getChild("p11");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -3.483F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.056F, 1.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -1.500F, -0.500F, 4.000F, 3.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.556F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(11, 0).addBox(-2.500F, -2.000F, -2.000F, 5.000F, 4.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.556F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(30, 0).addBox(-2.500F, -2.500F, -2.500F, 5.000F, 5.000F, 5.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.806F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(94, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(2.575F, -3.356F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(99, 0).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(3.922F, -0.905F, -0.679F, -0.1195F, -0.5110F, 0.2407F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(125, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.419F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-2.575F, -3.356F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(130, 0).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-3.922F, -0.905F, -0.679F, -0.1195F, 0.5110F, -0.2407F));
        tail1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(51, 0).addBox(-1.500F, -1.500F, -2.000F, 3.000F, 3.000F, 4.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.500F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(114, 0).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.001F, 0.250F)),
            PartPose.offsetAndRotation(2.522F, 4.042F, 1.933F, -0.1081F, -0.5490F, 0.2050F));
        tail1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(145, 0).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.012F, 0.006F, 0.250F)),
            PartPose.offsetAndRotation(-2.522F, 4.042F, 1.933F, -0.1081F, 0.5490F, -0.2050F));
        tail1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(156, 0).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(0.015F, -0.243F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -0.060F, 2.773F, -0.5934F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(66, 0).addBox(-1.000F, -1.000F, -2.500F, 2.000F, 2.000F, 5.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.700F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(81, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(0.015F, -0.242F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.750F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(165, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(0.018F, 0.009F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.837F, 0.047F, -0.5934F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(172, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(0.000F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.597F, 6.309F, 0.3142F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(185, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(0.003F, 0.001F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 3.814F, 6.125F, -0.2443F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    // a fin sweeps back along the ground, then lifts as it swings forward
    private static void step(ModelPart fin, float phase, float push, float side) {
        fin.yRot += Mth.sin(phase) * 0.7F * push * side;
        fin.zRot -= Math.max(0.0F, Mth.cos(phase)) * 0.45F * push * side;
    }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        if (!e.isInWater()) {
            // walking: opposite corners step together while the body swings side to side
            float stride = swing * 1.6F, push = Math.min(1.0F, amount * 3.0F);
            step(frontLeft, stride, push, 1.0F);
            step(backRight, stride, push, -1.0F);
            step(frontRight, stride + Mth.PI, push, -1.0F);
            step(backLeft, stride + Mth.PI, push, 1.0F);
            tail1.yRot = Mth.sin(stride) * 0.22F * push;
            tail2.yRot = Mth.sin(stride - 0.9F) * 0.25F * push;
            tail3.yRot = Mth.sin(stride - 1.8F) * 0.28F * push;
            return;
        }
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
