package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BlueGlaucusModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public BlueGlaucusModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -1.000F, 99.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 900.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, -11.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(15, 0).addBox(-2.500F, -1.000F, -2.000F, 5.000F, 2.000F, 4.000F, new CubeDeformation(0.003F, 0.202F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.200F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(34, 0).addBox(-2.500F, -1.500F, -3.000F, 5.000F, 3.000F, 6.000F, new CubeDeformation(0.006F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.300F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(57, 0).addBox(-2.000F, -1.000F, -2.500F, 4.000F, 2.000F, 5.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.200F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(76, 0).addBox(-1.500F, -1.000F, -2.500F, 3.000F, 2.000F, 5.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, 7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(93, 0).addBox(-1.000F, -1.000F, -2.000F, 2.000F, 2.000F, 4.000F, new CubeDeformation(0.015F, -0.243F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.750F, 12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(106, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.500F, 16.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(117, 0).addBox(0.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(2.000F, -1.000F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(128, 0).addBox(-0.166F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.163F, -0.149F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.500F, -8.000F, 0.0000F, 0.7854F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(147, 0).addBox(-0.065F, -0.850F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(-0.059F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.850F, -8.000F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(168, 0).addBox(-0.149F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(-0.140F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.500F, -8.000F, 0.0000F, 0.2618F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(191, 0).addBox(0.000F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.850F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(214, 0).addBox(-0.149F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(-0.134F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.500F, -8.000F, 0.0000F, -0.2618F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(0, 10).addBox(-0.065F, -0.850F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(-0.047F, -0.141F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.850F, -8.000F, 0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(21, 10).addBox(-0.166F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.166F, -0.150F, 0.050F)),
            PartPose.offsetAndRotation(4.200F, -0.500F, -8.000F, 0.0000F, -0.7854F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(40, 10).addBox(0.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(1.800F, -1.000F, 1.000F, 0.0000F, -0.3927F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(51, 10).addBox(0.111F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.117F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.500F, 1.842F, 0.0000F, 0.2618F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(66, 10).addBox(0.149F, -0.850F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(0.158F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.850F, 1.842F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(83, 10).addBox(-0.041F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.029F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.500F, 1.842F, 0.0000F, -0.2618F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(102, 10).addBox(-0.041F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.026F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.850F, 1.842F, 0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(121, 10).addBox(0.149F, -0.850F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(0.167F, -0.141F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.500F, 1.842F, 0.0000F, -0.7854F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(138, 10).addBox(0.111F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.111F, -0.150F, 0.050F)),
            PartPose.offsetAndRotation(3.833F, -0.850F, 1.842F, 0.0000F, -1.0472F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(153, 10).addBox(0.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(1.200F, -1.000F, 8.000F, 0.0000F, -0.7418F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(164, 10).addBox(-0.056F, -0.850F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(-0.050F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(2.822F, -0.500F, 9.486F, 0.0000F, -0.1745F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(177, 10).addBox(-0.069F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(-0.060F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(2.822F, -0.850F, 9.486F, 0.0000F, -0.5527F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(192, 10).addBox(-0.069F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(-0.057F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(2.822F, -0.500F, 9.486F, 0.0000F, -0.9308F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(207, 10).addBox(-0.056F, -0.850F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(-0.041F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(2.822F, -0.850F, 9.486F, 0.0000F, -1.3090F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(220, 10).addBox(-0.250F, -0.600F, -1.750F, 2.000F, 1.000F, 2.000F, new CubeDeformation(-0.232F, -0.091F, 0.250F)),
            PartPose.offsetAndRotation(1.000F, -1.500F, -13.000F, 0.0000F, 0.4363F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(229, 10).addBox(-3.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(-2.000F, -1.000F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(0, 14).addBox(-7.834F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.163F, -0.149F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.500F, -8.000F, 0.0000F, -0.7854F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(19, 14).addBox(-8.935F, -0.850F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(-0.059F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.850F, -8.000F, 0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(40, 14).addBox(-9.851F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(-0.140F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.500F, -8.000F, 0.0000F, -0.2618F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(63, 14).addBox(-10.000F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.850F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(86, 14).addBox(-9.851F, -0.850F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(-0.134F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.500F, -8.000F, 0.0000F, 0.2618F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(109, 14).addBox(-8.935F, -0.850F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(-0.047F, -0.141F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.850F, -8.000F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(130, 14).addBox(-7.834F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.166F, -0.150F, 0.050F)),
            PartPose.offsetAndRotation(-4.200F, -0.500F, -8.000F, 0.0000F, 0.7854F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(149, 14).addBox(-3.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(-1.800F, -1.000F, 1.000F, 0.0000F, 0.3927F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(160, 14).addBox(-6.111F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.117F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.500F, 1.842F, 0.0000F, -0.2618F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(175, 14).addBox(-7.149F, -0.850F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(0.158F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.850F, 1.842F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(192, 14).addBox(-7.959F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.029F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.500F, 1.842F, 0.0000F, 0.2618F, 0.0000F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(211, 14).addBox(-7.959F, -0.850F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(-0.026F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.850F, 1.842F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(230, 14).addBox(-7.149F, -0.850F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(0.167F, -0.141F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.500F, 1.842F, 0.0000F, 0.7854F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(0, 18).addBox(-6.111F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.111F, -0.150F, 0.050F)),
            PartPose.offsetAndRotation(-3.833F, -0.850F, 1.842F, 0.0000F, 1.0472F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(15, 18).addBox(-3.000F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(-1.200F, -1.000F, 8.000F, 0.0000F, 0.7418F, 0.0000F));
        body.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(26, 18).addBox(-4.944F, -0.850F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(-0.050F, -0.147F, 0.050F)),
            PartPose.offsetAndRotation(-2.822F, -0.500F, 9.486F, 0.0000F, 0.1745F, 0.0000F));
        body.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(39, 18).addBox(-5.931F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(-0.060F, -0.146F, 0.050F)),
            PartPose.offsetAndRotation(-2.822F, -0.850F, 9.486F, 0.0000F, 0.5527F, 0.0000F));
        body.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(54, 18).addBox(-5.931F, -0.850F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(-0.057F, -0.144F, 0.050F)),
            PartPose.offsetAndRotation(-2.822F, -0.500F, 9.486F, 0.0000F, 0.9308F, 0.0000F));
        body.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(69, 18).addBox(-4.944F, -0.850F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(-0.041F, -0.143F, 0.050F)),
            PartPose.offsetAndRotation(-2.822F, -0.850F, 9.486F, 0.0000F, 1.3090F, 0.0000F));
        body.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(82, 18).addBox(-1.750F, -0.600F, -1.750F, 2.000F, 1.000F, 2.000F, new CubeDeformation(-0.232F, -0.091F, 0.250F)),
            PartPose.offsetAndRotation(-1.000F, -1.500F, -13.000F, 0.0000F, -0.4363F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
