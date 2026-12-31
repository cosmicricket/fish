package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SturgeonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[2];

    public SturgeonModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 2; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -9.492F, 7.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 13.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.500F, -4.000F, -2.500F, 11.000F, 8.000F, 5.000F, new CubeDeformation(0.100F, 0.060F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.118F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(33, 0).addBox(-6.500F, -5.500F, -4.000F, 13.000F, 11.000F, 8.000F, new CubeDeformation(-0.197F, -0.248F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.028F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(76, 0).addBox(-6.500F, -5.500F, -6.000F, 13.000F, 11.000F, 12.000F, new CubeDeformation(-0.194F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.378F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(127, 0).addBox(-5.000F, -5.000F, -4.500F, 10.000F, 10.000F, 9.000F, new CubeDeformation(-0.091F, -0.096F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(166, 0).addBox(-3.500F, -3.500F, -2.000F, 7.000F, 7.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 11.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(189, 0).addBox(-3.500F, -3.500F, -2.000F, 7.000F, 7.000F, 4.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(212, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 4.000F, 6.000F, new CubeDeformation(0.118F, 0.109F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(233, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.290F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(5.362F, -7.678F, -19.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(238, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.287F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(5.362F, -7.678F, -18.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(243, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.284F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-5.362F, -7.678F, -19.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(248, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.281F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-5.362F, -7.678F, -18.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.208F, -0.174F, -0.300F)),
            PartPose.offsetAndRotation(0.840F, -2.358F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.205F, -0.173F, -0.300F)),
            PartPose.offsetAndRotation(2.380F, -2.358F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(10, 24).addBox(-0.800F, -0.430F, -2.200F, 10.000F, 1.000F, 4.000F, new CubeDeformation(-0.082F, 0.139F, -0.200F)),
            PartPose.offsetAndRotation(5.600F, -3.478F, -9.000F, -0.2369F, -0.6255F, 0.3911F));
        seg1.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(39, 24).addBox(-0.540F, -0.500F, -0.800F, 5.000F, 1.000F, 2.000F, new CubeDeformation(0.160F, 0.060F, 0.200F)),
            PartPose.offsetAndRotation(4.200F, 5.874F, 4.000F, -0.2987F, -0.6800F, 0.4554F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.217F, -0.179F, -0.300F)),
            PartPose.offsetAndRotation(-0.840F, -2.358F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.214F, -0.177F, -0.300F)),
            PartPose.offsetAndRotation(-2.380F, -2.358F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(64, 24).addBox(-9.200F, -0.430F, -2.200F, 10.000F, 1.000F, 4.000F, new CubeDeformation(-0.091F, 0.134F, -0.200F)),
            PartPose.offsetAndRotation(-5.600F, -3.478F, -9.000F, -0.2369F, 0.6255F, -0.3911F));
        seg1.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(93, 24).addBox(-4.460F, -0.500F, -0.800F, 5.000F, 1.000F, 2.000F, new CubeDeformation(0.172F, 0.066F, 0.200F)),
            PartPose.offsetAndRotation(-4.200F, 5.874F, 4.000F, -0.2987F, 0.6800F, -0.4554F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(108, 24).addBox(-3.000F, -0.500F, -1.000F, 6.000F, 1.000F, 2.000F, new CubeDeformation(-0.185F, -0.143F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.128F, -17.250F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(125, 24).addBox(-1.000F, -4.820F, -2.750F, 2.000F, 6.000F, 6.000F, new CubeDeformation(-0.212F, 0.229F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -1.686F, 0.000F, -0.9076F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(142, 24).addBox(-0.500F, -0.600F, -0.800F, 1.000F, 4.000F, 3.000F, new CubeDeformation(0.130F, 0.240F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 3.914F, 2.000F, 0.8378F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(151, 24).addBox(-1.000F, -15.490F, -1.500F, 2.000F, 16.000F, 3.000F, new CubeDeformation(-0.227F, 0.051F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 10.000F, -1.0472F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(162, 24).addBox(-1.000F, -5.600F, -1.500F, 2.000F, 7.000F, 3.000F, new CubeDeformation(-0.154F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 9.000F, -0.7854F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(173, 24).addBox(-0.500F, -0.080F, -1.500F, 1.000F, 8.000F, 3.000F, new CubeDeformation(0.209F, -0.076F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.114F, 9.500F, 0.8378F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(182, 24).addBox(-3.500F, -2.000F, -2.000F, 7.000F, 4.000F, 4.000F, new CubeDeformation(0.012F, 0.246F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.138F, -20.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(205, 24).addBox(-2.000F, -1.500F, -2.000F, 4.000F, 3.000F, 4.000F, new CubeDeformation(-0.025F, -0.022F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.788F, -24.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(222, 24).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(-0.142F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.718F, -27.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(0, 44).addBox(-3.000F, -1.000F, -3.000F, 6.000F, 2.000F, 6.000F, new CubeDeformation(0.220F, -0.090F, 0.086F)),
            PartPose.offsetAndRotation(0.000F, -9.107F, -19.837F, 0.4709F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(25, 44).addBox(-1.500F, -0.500F, -3.500F, 3.000F, 1.000F, 7.000F, new CubeDeformation(0.183F, 0.201F, -0.051F)),
            PartPose.offsetAndRotation(0.000F, -6.773F, -25.816F, 0.3415F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(46, 44).addBox(-3.000F, -1.000F, -3.000F, 6.000F, 2.000F, 6.000F, new CubeDeformation(0.226F, -0.157F, -0.228F)),
            PartPose.offsetAndRotation(0.000F, -4.241F, -20.144F, -0.1266F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(71, 44).addBox(-1.500F, -0.500F, -3.500F, 3.000F, 1.000F, 7.000F, new CubeDeformation(0.189F, 0.134F, -0.175F)),
            PartPose.offsetAndRotation(0.000F, -5.074F, -25.917F, -0.2121F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(92, 44).addBox(-1.000F, -2.500F, -3.000F, 2.000F, 5.000F, 6.000F, new CubeDeformation(-0.218F, 0.026F, -0.196F)),
            PartPose.offsetAndRotation(-3.766F, -6.278F, -20.888F, 0.0000F, -0.3838F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(109, 44).addBox(-0.500F, -1.500F, -3.500F, 1.000F, 3.000F, 7.000F, new CubeDeformation(0.075F, -0.093F, -0.086F)),
            PartPose.offsetAndRotation(-1.715F, -5.998F, -26.195F, 0.0000F, -0.3560F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(126, 44).addBox(-1.000F, -2.500F, -3.000F, 2.000F, 5.000F, 6.000F, new CubeDeformation(-0.212F, 0.029F, -0.196F)),
            PartPose.offsetAndRotation(3.766F, -6.278F, -20.888F, 0.0000F, 0.3838F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(143, 44).addBox(-0.500F, -1.500F, -3.500F, 1.000F, 3.000F, 7.000F, new CubeDeformation(0.060F, -0.100F, -0.086F)),
            PartPose.offsetAndRotation(1.715F, -5.998F, -26.195F, 0.0000F, 0.3560F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(160, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.397F, 0.126F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -11.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(165, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.128F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -11.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(170, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.129F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -9.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(175, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.388F, 0.131F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -9.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(180, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.132F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -7.000F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(185, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.134F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -7.000F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(190, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.400F, 0.125F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -4.750F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(195, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.397F, 0.126F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -4.750F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(200, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.128F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -2.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(205, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.129F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -2.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(210, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.388F, 0.131F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, -0.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(215, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.132F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, -0.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(220, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.134F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, 2.000F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p49",
            CubeListBuilder.create().texOffs(225, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.400F, 0.125F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, 2.000F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p50",
            CubeListBuilder.create().texOffs(230, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.397F, 0.126F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, 4.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p51",
            CubeListBuilder.create().texOffs(235, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.128F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, 4.250F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p52",
            CubeListBuilder.create().texOffs(240, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.129F, 0.125F)),
            PartPose.offsetAndRotation(-6.360F, -8.578F, 6.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p53",
            CubeListBuilder.create().texOffs(245, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.388F, 0.131F, 0.125F)),
            PartPose.offsetAndRotation(6.360F, -8.578F, 6.500F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p54",
            CubeListBuilder.create().texOffs(250, 44).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.132F, 0.125F)),
            PartPose.offsetAndRotation(-4.960F, 0.914F, 1.750F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p55",
            CubeListBuilder.create().texOffs(0, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.134F, 0.125F)),
            PartPose.offsetAndRotation(4.960F, 0.914F, 1.750F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p56",
            CubeListBuilder.create().texOffs(5, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.400F, 0.125F, 0.125F)),
            PartPose.offsetAndRotation(-4.960F, 0.914F, 4.000F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p57",
            CubeListBuilder.create().texOffs(10, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.397F, 0.126F, 0.125F)),
            PartPose.offsetAndRotation(4.960F, 0.914F, 4.000F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p58",
            CubeListBuilder.create().texOffs(15, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.128F, 0.125F)),
            PartPose.offsetAndRotation(-4.960F, 0.914F, 6.250F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p59",
            CubeListBuilder.create().texOffs(20, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.129F, 0.125F)),
            PartPose.offsetAndRotation(4.960F, 0.914F, 6.250F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p60",
            CubeListBuilder.create().texOffs(25, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.388F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-4.960F, 0.914F, 8.500F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p61",
            CubeListBuilder.create().texOffs(30, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(4.960F, 0.914F, 8.500F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p62",
            CubeListBuilder.create().texOffs(35, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-3.560F, 0.914F, 10.750F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p63",
            CubeListBuilder.create().texOffs(40, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.400F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(3.560F, 0.914F, 10.750F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p64",
            CubeListBuilder.create().texOffs(45, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.397F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-3.560F, 0.914F, 13.000F, -0.7854F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p65",
            CubeListBuilder.create().texOffs(50, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(3.560F, 0.914F, 13.000F, -0.7854F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p66",
            CubeListBuilder.create().texOffs(55, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-3.560F, 0.914F, 2.250F, -0.7854F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p67",
            CubeListBuilder.create().texOffs(60, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.388F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(3.560F, 0.914F, 2.250F, -0.7854F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p68",
            CubeListBuilder.create().texOffs(65, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-2.160F, 0.914F, 4.500F, -0.7854F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p69",
            CubeListBuilder.create().texOffs(70, 56).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(2.160F, 0.914F, 4.500F, -0.7854F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a steady easy swim from the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.1F - i * 0.8F) * (0.08F + i * 0.06F);
        }
    }
}
