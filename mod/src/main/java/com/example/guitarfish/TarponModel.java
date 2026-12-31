package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TarponModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public TarponModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.079F, 1.757F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 5.973F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.919F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.500F, -2.500F, -3.000F, 3.000F, 5.000F, 6.000F, new CubeDeformation(0.000F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.007F, -12.131F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(19, 0).addBox(-1.500F, -2.500F, -1.000F, 3.000F, 5.000F, 2.000F, new CubeDeformation(0.083F, 0.152F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.057F, -10.131F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(30, 0).addBox(-1.500F, -1.000F, -1.000F, 3.000F, 2.000F, 2.000F, new CubeDeformation(-0.244F, -0.197F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -6.107F, -16.031F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(41, 0).addBox(-1.000F, -0.500F, -1.000F, 2.000F, 1.000F, 2.000F, new CubeDeformation(0.209F, 0.205F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -4.807F, -15.731F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(50, 0).addBox(-1.500F, -0.500F, -2.000F, 3.000F, 1.000F, 4.000F, new CubeDeformation(-0.088F, 0.156F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -4.590F, -15.674F, -0.4887F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(65, 0).addBox(-1.500F, -3.000F, -3.500F, 3.000F, 6.000F, 7.000F, new CubeDeformation(0.165F, 0.107F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.107F, -5.631F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(86, 0).addBox(-1.500F, -3.000F, -2.500F, 3.000F, 6.000F, 5.000F, new CubeDeformation(0.018F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.207F, 0.369F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(103, 0).addBox(-1.500F, -2.500F, -2.000F, 3.000F, 5.000F, 4.000F, new CubeDeformation(-0.100F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.227F, 3.112F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(118, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.203F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.327F, 0.639F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(129, 0).addBox(-1.000F, -1.000F, -1.500F, 2.000F, 2.000F, 3.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.427F, 3.639F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(140, 0).addBox(-0.500F, -2.000F, -1.000F, 1.000F, 4.000F, 2.000F, new CubeDeformation(-0.091F, 0.105F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -8.931F, -0.154F, -0.7679F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(147, 0).addBox(-0.500F, -1.000F, -1.500F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.138F, 0.006F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, 2.397F, 3.104F, -0.8029F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(156, 0).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.085F, 0.007F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -3.450F, 1.902F, 0.6981F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(171, 0).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.082F, 0.009F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 1.716F, 1.882F, -0.6632F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(186, 0).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.200F, 0.100F, -0.200F)),
            PartPose.offsetAndRotation(2.402F, -2.971F, -7.141F, -0.4189F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(199, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.197F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(1.200F, -1.336F, -1.111F, -0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(208, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.454F, 0.103F, 0.100F)),
            PartPose.offsetAndRotation(1.540F, -5.807F, -12.731F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(213, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.451F, 0.104F, 0.100F)),
            PartPose.offsetAndRotation(1.540F, -5.807F, -13.931F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(218, 0).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.188F, 0.106F, -0.200F)),
            PartPose.offsetAndRotation(-2.402F, -2.971F, -7.141F, -0.4189F, -0.2443F, -0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(231, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, 0.108F, 0.000F)),
            PartPose.offsetAndRotation(-1.200F, -1.336F, -1.111F, -0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(240, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.442F, 0.109F, 0.100F)),
            PartPose.offsetAndRotation(-1.540F, -5.807F, -12.731F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(245, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.460F, 0.100F, 0.100F)),
            PartPose.offsetAndRotation(-1.540F, -5.807F, -13.931F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.12F) * 0.06F;
        tail2.yRot = Mth.sin(age * 0.12F - 0.8F) * 0.1F;
        tail3.yRot = Mth.sin(age * 0.12F - 1.6F) * 0.15F;
    }
}
