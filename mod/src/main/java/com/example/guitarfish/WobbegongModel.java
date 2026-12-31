package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WobbegongModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public WobbegongModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.375F, -2.671F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.012F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.012F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -1.500F, -2.000F, 9.000F, 3.000F, 4.000F, new CubeDeformation(0.000F, -0.200F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.391F, -23.189F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(27, 0).addBox(-6.500F, -2.000F, -3.000F, 13.000F, 4.000F, 6.000F, new CubeDeformation(0.003F, -0.198F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.891F, -18.189F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(66, 0).addBox(-5.500F, -2.000F, -1.000F, 11.000F, 4.000F, 2.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.091F, -13.939F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(93, 0).addBox(-4.500F, -2.000F, -3.500F, 9.000F, 4.000F, 7.000F, new CubeDeformation(0.009F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.191F, -9.439F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(126, 0).addBox(-3.500F, -2.000F, -3.500F, 7.000F, 4.000F, 7.000F, new CubeDeformation(0.012F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.384F, 0.232F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(155, 0).addBox(-2.500F, -1.500F, -3.500F, 5.000F, 3.000F, 7.000F, new CubeDeformation(0.015F, 0.107F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.684F, 7.232F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(180, 0).addBox(-1.500F, -1.500F, -3.000F, 3.000F, 3.000F, 6.000F, new CubeDeformation(0.018F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.984F, 5.720F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(199, 0).addBox(-1.000F, -1.000F, -2.000F, 2.000F, 2.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.284F, 2.707F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(212, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.103F, 0.002F, -0.100F)),
            PartPose.offsetAndRotation(7.180F, -2.891F, -19.294F, 3.1416F, 1.3090F, 3.1416F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(219, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.106F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(7.200F, -2.891F, -16.139F, 0.0000F, 1.5708F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(226, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.109F, 0.005F, -0.100F)),
            PartPose.offsetAndRotation(5.324F, -2.891F, -23.363F, 3.1416F, 0.7854F, 3.1416F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(233, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.112F, 0.006F, -0.100F)),
            PartPose.offsetAndRotation(1.884F, -2.891F, -25.733F, 3.1416F, 0.1396F, 3.1416F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(0, 12).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(5.400F, -2.791F, -11.939F, -0.0000F, -0.6458F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(45, 12).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(4.000F, -2.891F, -2.739F, -0.0000F, -0.6458F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(74, 12).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.100F, 0.000F, -0.100F)),
            PartPose.offsetAndRotation(-7.180F, -2.891F, -19.294F, 3.1416F, -1.3090F, 3.1416F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(81, 12).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.103F, 0.002F, -0.100F)),
            PartPose.offsetAndRotation(-7.200F, -2.891F, -16.139F, -0.0000F, -1.5708F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(88, 12).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.106F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(-5.324F, -2.891F, -23.363F, 3.1416F, -0.7854F, 3.1416F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(95, 12).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.109F, 0.005F, -0.100F)),
            PartPose.offsetAndRotation(-1.884F, -2.891F, -25.733F, 3.1416F, -0.1396F, 3.1416F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(102, 12).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(0.012F, 0.006F, -0.000F)),
            PartPose.offsetAndRotation(-5.400F, -2.791F, -11.939F, 0.0000F, 0.6458F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(147, 12).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-4.000F, -2.891F, -2.739F, 0.0000F, 0.6458F, 0.0000F));
        tail1.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(176, 12).addBox(-0.500F, -3.500F, -2.000F, 1.000F, 7.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.580F, 5.579F, -0.6632F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(187, 12).addBox(-0.500F, -3.000F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(-0.050F, 0.000F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -1.734F, 3.560F, -0.6632F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q22",
            CubeListBuilder.create().texOffs(198, 12).addBox(-0.500F, -1.500F, -5.500F, 1.000F, 3.000F, 11.000F, new CubeDeformation(0.053F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.865F, 7.692F, 0.3840F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q23",
            CubeListBuilder.create().texOffs(223, 12).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.161F, 4.505F, -0.4538F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q24",
            CubeListBuilder.create().texOffs(238, 12).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.109F, -0.421F, 0.100F)),
            PartPose.offsetAndRotation(3.600F, -5.766F, -17.339F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q25",
            CubeListBuilder.create().texOffs(243, 12).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.112F, -0.419F, 0.100F)),
            PartPose.offsetAndRotation(-3.600F, -5.766F, -17.339F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.1F) * 0.06F;
        tail2.yRot = Mth.sin(age * 0.1F - 0.8F) * 0.1F;
        tail3.yRot = Mth.sin(age * 0.1F - 1.6F) * 0.14F;
    }
}
