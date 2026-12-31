package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class NurseSharkModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public NurseSharkModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -7.024F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.155F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.155F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -4.000F, -4.000F, 9.000F, 8.000F, 8.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.424F, -17.435F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(35, 0).addBox(-4.000F, -3.500F, -5.500F, 8.000F, 7.000F, 11.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.174F, -7.935F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(74, 0).addBox(-3.000F, -3.000F, -4.500F, 6.000F, 6.000F, 9.000F, new CubeDeformation(0.006F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.449F, 2.065F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(105, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 4.000F, 6.000F, new CubeDeformation(0.009F, 0.105F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.249F, 1.410F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(126, 0).addBox(-1.500F, -1.500F, -2.000F, 3.000F, 3.000F, 4.000F, new CubeDeformation(-0.238F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.149F, 6.410F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(141, 0).addBox(-4.000F, -2.500F, -2.000F, 8.000F, 5.000F, 4.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.174F, -23.435F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(166, 0).addBox(-3.000F, -1.500F, -1.000F, 6.000F, 3.000F, 2.000F, new CubeDeformation(0.018F, 0.209F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -4.374F, -26.235F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(183, 0).addBox(-4.000F, -1.000F, -2.500F, 8.000F, 2.000F, 5.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.026F, -22.784F, 0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(210, 0).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.103F, -0.324F, -0.400F)),
            PartPose.offsetAndRotation(0.000F, -4.249F, -27.085F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(217, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.194F, -0.097F, -0.200F)),
            PartPose.offsetAndRotation(2.300F, -2.374F, -26.435F, -0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(222, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.191F, -0.096F, -0.200F)),
            PartPose.offsetAndRotation(-2.300F, -2.374F, -26.435F, -0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(227, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.448F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(4.540F, -6.974F, -20.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(232, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.445F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(4.540F, -6.974F, -19.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(237, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.442F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-4.540F, -6.974F, -20.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(242, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.460F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-4.540F, -6.974F, -19.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(247, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.467F, -0.098F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -6.074F, -17.610F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(0, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.464F, -0.222F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -5.949F, -16.310F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(5, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.461F, 0.155F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -5.824F, -15.010F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(10, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.458F, 0.031F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -5.699F, -13.710F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(15, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.455F, -0.092F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -6.074F, -17.610F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(20, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.452F, -0.216F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -5.949F, -16.310F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(25, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.470F, 0.150F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -5.824F, -15.010F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q22",
            CubeListBuilder.create().texOffs(30, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.467F, 0.027F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -5.699F, -13.710F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q23",
            CubeListBuilder.create().texOffs(35, 19).addBox(-3.500F, -0.500F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, 0.003F, 0.250F)),
            PartPose.offsetAndRotation(6.250F, -2.279F, -10.667F, -0.3433F, -0.4941F, 0.6459F));
        body.addOrReplaceChild("q24",
            CubeListBuilder.create().texOffs(58, 19).addBox(-3.500F, -0.500F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.009F, 0.004F, 0.250F)),
            PartPose.offsetAndRotation(-6.250F, -2.279F, -10.667F, -0.3433F, 0.4941F, -0.6459F));
        tail1.addOrReplaceChild("q25",
            CubeListBuilder.create().texOffs(81, 19).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.188F, -0.044F, -0.100F)),
            PartPose.offsetAndRotation(4.006F, 4.138F, 2.696F, -0.3859F, -0.5090F, 0.6950F));
        tail1.addOrReplaceChild("q26",
            CubeListBuilder.create().texOffs(96, 19).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, -0.043F, -0.100F)),
            PartPose.offsetAndRotation(-4.006F, 4.138F, 2.696F, -0.3859F, 0.5090F, -0.6950F));
        body.addOrReplaceChild("q27",
            CubeListBuilder.create().texOffs(111, 19).addBox(-0.500F, -3.500F, -2.500F, 1.000F, 7.000F, 5.000F, new CubeDeformation(0.018F, 0.009F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -11.455F, -3.469F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q28",
            CubeListBuilder.create().texOffs(124, 19).addBox(-0.500F, -2.500F, -1.500F, 1.000F, 5.000F, 3.000F, new CubeDeformation(-0.050F, 0.000F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.489F, 6.285F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q29",
            CubeListBuilder.create().texOffs(133, 19).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.097F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.569F, 7.371F, -0.7679F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q30",
            CubeListBuilder.create().texOffs(142, 19).addBox(-0.500F, -1.500F, -6.500F, 1.000F, 3.000F, 13.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.975F, 4.646F, 0.5934F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q31",
            CubeListBuilder.create().texOffs(171, 19).addBox(-0.500F, -1.500F, -3.000F, 1.000F, 3.000F, 6.000F, new CubeDeformation(-0.041F, -0.195F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.660F, 1.769F, -0.6632F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.09F) * 0.07F;
        tail2.yRot = Mth.sin(age * 0.09F - 0.8F) * 0.11F;
        tail3.yRot = Mth.sin(age * 0.09F - 1.6F) * 0.17F;
    }
}
