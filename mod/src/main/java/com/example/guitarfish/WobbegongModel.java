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
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -7.196F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.436F, 12.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -1.500F, -3.000F, 8.000F, 3.000F, 6.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.886F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(29, 0).addBox(-6.000F, -2.000F, -6.000F, 12.000F, 4.000F, 12.000F, new CubeDeformation(0.003F, -0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.086F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(78, 0).addBox(-3.500F, -1.000F, -3.500F, 7.000F, 2.000F, 7.000F, new CubeDeformation(0.106F, -0.097F, -0.176F)),
            PartPose.offsetAndRotation(0.000F, -5.469F, -22.556F, 0.2742F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(107, 0).addBox(-5.500F, -1.000F, -5.500F, 11.000F, 2.000F, 11.000F, new CubeDeformation(-0.091F, -0.165F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.366F, -14.900F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(152, 0).addBox(-3.000F, -1.500F, -8.000F, 6.000F, 3.000F, 16.000F, new CubeDeformation(0.012F, 0.206F, 0.096F)),
            PartPose.offsetAndRotation(4.595F, -4.156F, -17.403F, 0.0000F, 0.4471F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(197, 0).addBox(-2.500F, -1.500F, -6.000F, 5.000F, 3.000F, 12.000F, new CubeDeformation(0.015F, 0.232F, -0.169F)),
            PartPose.offsetAndRotation(6.285F, -4.161F, -7.343F, -0.0000F, -0.3869F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 20).addBox(-2.500F, -0.500F, -5.000F, 5.000F, 1.000F, 10.000F, new CubeDeformation(-0.182F, 0.184F, 0.189F)),
            PartPose.offsetAndRotation(5.317F, -6.431F, -15.725F, 0.0000F, 0.4378F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(31, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.100F, -0.325F, 0.000F)),
            PartPose.offsetAndRotation(6.400F, -7.461F, -16.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(36, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.103F, -0.324F, 0.000F)),
            PartPose.offsetAndRotation(6.400F, -7.461F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(41, 20).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.369F, 0.203F, -0.275F)),
            PartPose.offsetAndRotation(10.425F, -4.436F, -10.375F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(46, 20).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.366F, 0.205F, -0.275F)),
            PartPose.offsetAndRotation(9.975F, -4.436F, -9.175F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(51, 20).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.363F, 0.206F, -0.275F)),
            PartPose.offsetAndRotation(9.525F, -4.436F, -7.975F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(56, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.115F, -0.192F, -0.150F)),
            PartPose.offsetAndRotation(5.791F, -2.536F, -23.773F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(63, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.191F, -0.200F)),
            PartPose.offsetAndRotation(6.831F, -2.486F, -23.625F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(70, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.100F, -0.200F, -0.150F)),
            PartPose.offsetAndRotation(6.991F, -2.536F, -21.273F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(77, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.199F, -0.200F)),
            PartPose.offsetAndRotation(8.031F, -2.486F, -21.125F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(84, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.106F, -0.197F, -0.150F)),
            PartPose.offsetAndRotation(8.191F, -2.536F, -18.773F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(91, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.041F, -0.196F, -0.200F)),
            PartPose.offsetAndRotation(9.231F, -2.486F, -18.625F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(98, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.112F, -0.194F, -0.150F)),
            PartPose.offsetAndRotation(9.391F, -2.536F, -16.273F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(105, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.193F, -0.200F)),
            PartPose.offsetAndRotation(10.431F, -2.486F, -16.125F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(112, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.118F, -0.191F, -0.150F)),
            PartPose.offsetAndRotation(10.591F, -2.536F, -13.773F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(119, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.200F, -0.200F)),
            PartPose.offsetAndRotation(11.631F, -2.486F, -13.625F, -0.0000F, -0.1414F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(126, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.103F, -0.198F, -0.150F)),
            PartPose.offsetAndRotation(11.467F, -2.536F, -11.130F, -0.0000F, -0.5498F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(133, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.197F, -0.200F)),
            PartPose.offsetAndRotation(12.363F, -2.486F, -10.581F, -0.0000F, -0.5498F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(140, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.141F, -0.195F, -0.050F)),
            PartPose.offsetAndRotation(1.400F, -2.636F, -26.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(147, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.212F, -0.194F, -0.150F)),
            PartPose.offsetAndRotation(1.400F, -2.586F, -27.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(152, 20).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.135F, -0.192F, -0.050F)),
            PartPose.offsetAndRotation(3.800F, -2.636F, -25.850F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(159, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.218F, -0.191F, -0.150F)),
            PartPose.offsetAndRotation(3.800F, -2.586F, -26.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(164, 20).addBox(-6.500F, -0.500F, -4.500F, 13.000F, 1.000F, 9.000F, new CubeDeformation(-0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(12.253F, -3.436F, -1.957F, -0.0000F, -0.5934F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(209, 20).addBox(-4.000F, -0.500F, -3.000F, 8.000F, 1.000F, 6.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(6.163F, -3.236F, 10.807F, -0.0000F, -0.6283F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(0, 32).addBox(-3.000F, -1.500F, -8.000F, 6.000F, 3.000F, 16.000F, new CubeDeformation(0.006F, 0.203F, 0.096F)),
            PartPose.offsetAndRotation(-4.595F, -4.136F, -17.403F, -0.0000F, -0.4471F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(45, 32).addBox(-2.500F, -1.500F, -6.000F, 5.000F, 3.000F, 12.000F, new CubeDeformation(0.009F, 0.230F, -0.169F)),
            PartPose.offsetAndRotation(-6.285F, -4.141F, -7.343F, 0.0000F, 0.3869F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(80, 32).addBox(-2.500F, -0.500F, -5.000F, 5.000F, 1.000F, 10.000F, new CubeDeformation(-0.188F, 0.181F, 0.189F)),
            PartPose.offsetAndRotation(-5.317F, -6.411F, -15.725F, -0.0000F, -0.4378F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(111, 32).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.115F, -0.317F, 0.000F)),
            PartPose.offsetAndRotation(-6.400F, -7.461F, -16.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(116, 32).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.118F, -0.316F, 0.000F)),
            PartPose.offsetAndRotation(-6.400F, -7.461F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(121, 32).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.375F, 0.200F, -0.275F)),
            PartPose.offsetAndRotation(-10.425F, -4.436F, -10.375F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(126, 32).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.372F, 0.202F, -0.275F)),
            PartPose.offsetAndRotation(-9.975F, -4.436F, -9.175F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(131, 32).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.369F, 0.203F, -0.275F)),
            PartPose.offsetAndRotation(-9.525F, -4.436F, -7.975F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(136, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.109F, -0.195F, -0.150F)),
            PartPose.offsetAndRotation(-5.791F, -2.536F, -23.773F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(143, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.038F, -0.194F, -0.200F)),
            PartPose.offsetAndRotation(-6.831F, -2.486F, -23.625F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(150, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.115F, -0.192F, -0.150F)),
            PartPose.offsetAndRotation(-6.991F, -2.536F, -21.273F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(157, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.191F, -0.200F)),
            PartPose.offsetAndRotation(-8.031F, -2.486F, -21.125F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(164, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.100F, -0.200F, -0.150F)),
            PartPose.offsetAndRotation(-8.191F, -2.536F, -18.773F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(171, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.199F, -0.200F)),
            PartPose.offsetAndRotation(-9.231F, -2.486F, -18.625F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(178, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.106F, -0.197F, -0.150F)),
            PartPose.offsetAndRotation(-9.391F, -2.536F, -16.273F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(185, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.041F, -0.196F, -0.200F)),
            PartPose.offsetAndRotation(-10.431F, -2.486F, -16.125F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(192, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.112F, -0.194F, -0.150F)),
            PartPose.offsetAndRotation(-10.591F, -2.536F, -13.773F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(199, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.193F, -0.200F)),
            PartPose.offsetAndRotation(-11.631F, -2.486F, -13.625F, 0.0000F, 0.1414F, 0.0000F));
        body.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(206, 32).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.118F, -0.191F, -0.150F)),
            PartPose.offsetAndRotation(-11.467F, -2.536F, -11.130F, 0.0000F, 0.5498F, 0.0000F));
        body.addOrReplaceChild("p49",
            CubeListBuilder.create().texOffs(213, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.200F, -0.200F)),
            PartPose.offsetAndRotation(-12.363F, -2.486F, -10.581F, 0.0000F, 0.5498F, 0.0000F));
        body.addOrReplaceChild("p50",
            CubeListBuilder.create().texOffs(220, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.147F, -0.198F, -0.050F)),
            PartPose.offsetAndRotation(-1.400F, -2.636F, -26.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p51",
            CubeListBuilder.create().texOffs(227, 32).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.206F, -0.197F, -0.150F)),
            PartPose.offsetAndRotation(-1.400F, -2.586F, -27.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p52",
            CubeListBuilder.create().texOffs(232, 32).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.141F, -0.195F, -0.050F)),
            PartPose.offsetAndRotation(-3.800F, -2.636F, -25.850F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p53",
            CubeListBuilder.create().texOffs(239, 32).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.212F, -0.194F, -0.150F)),
            PartPose.offsetAndRotation(-3.800F, -2.586F, -26.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p54",
            CubeListBuilder.create().texOffs(0, 52).addBox(-6.500F, -0.500F, -4.500F, 13.000F, 1.000F, 9.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-12.253F, -3.436F, -1.957F, 0.0000F, 0.5934F, 0.0000F));
        body.addOrReplaceChild("p55",
            CubeListBuilder.create().texOffs(45, 52).addBox(-4.000F, -0.500F, -3.000F, 8.000F, 1.000F, 6.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-6.163F, -3.236F, 10.807F, 0.0000F, 0.6283F, 0.0000F));
        body.addOrReplaceChild("p56",
            CubeListBuilder.create().texOffs(74, 52).addBox(-6.500F, -2.500F, -4.500F, 13.000F, 5.000F, 9.000F, new CubeDeformation(-0.100F, 0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.636F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p57",
            CubeListBuilder.create().texOffs(119, 52).addBox(-5.500F, -2.500F, -3.000F, 11.000F, 5.000F, 6.000F, new CubeDeformation(0.103F, -0.198F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.636F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p58",
            CubeListBuilder.create().texOffs(154, 52).addBox(-4.500F, -2.000F, -3.500F, 9.000F, 4.000F, 7.000F, new CubeDeformation(-0.094F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.636F, 8.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p59",
            CubeListBuilder.create().texOffs(187, 52).addBox(-3.000F, -2.000F, -3.500F, 6.000F, 4.000F, 7.000F, new CubeDeformation(-0.191F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.700F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p62",
            CubeListBuilder.create().texOffs(0, 67).addBox(-0.500F, -4.000F, -2.500F, 1.000F, 8.000F, 5.000F, new CubeDeformation(0.118F, 0.009F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -1.727F, 3.463F, -0.6283F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p60",
            CubeListBuilder.create().texOffs(214, 52).addBox(-2.000F, -1.500F, -3.000F, 4.000F, 3.000F, 6.000F, new CubeDeformation(-0.088F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.700F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p63",
            CubeListBuilder.create().texOffs(13, 67).addBox(-0.500F, -3.500F, -2.500F, 1.000F, 7.000F, 5.000F, new CubeDeformation(0.100F, 0.000F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -1.123F, 4.869F, -0.6283F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p61",
            CubeListBuilder.create().texOffs(235, 52).addBox(-1.000F, -1.000F, -3.000F, 2.000F, 2.000F, 6.000F, new CubeDeformation(0.215F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.700F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p64",
            CubeListBuilder.create().texOffs(26, 67).addBox(-0.500F, -2.000F, -4.500F, 1.000F, 4.000F, 9.000F, new CubeDeformation(0.103F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.751F, 5.503F, -0.1222F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p65",
            CubeListBuilder.create().texOffs(47, 67).addBox(-0.500F, -1.500F, -3.500F, 1.000F, 3.000F, 7.000F, new CubeDeformation(0.006F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.077F, 11.320F, -0.2269F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p66",
            CubeListBuilder.create().texOffs(64, 67).addBox(-0.500F, -1.000F, -4.000F, 1.000F, 2.000F, 8.000F, new CubeDeformation(-0.041F, -0.095F, 0.148F)),
            PartPose.offsetAndRotation(0.000F, 4.468F, 3.761F, -0.2684F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // the same easy tail swing as the bowmouth
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
