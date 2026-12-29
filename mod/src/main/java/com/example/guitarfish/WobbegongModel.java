package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WobbegongModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[2];

    public WobbegongModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.509F, 4.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 16.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -1.000F, -0.500F, 10.000F, 2.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -32.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(23, 0).addBox(-6.000F, -1.000F, -0.500F, 12.000F, 2.000F, 1.000F, new CubeDeformation(0.003F, 0.202F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -31.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(50, 0).addBox(-6.000F, -1.000F, -0.500F, 12.000F, 2.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -30.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(77, 0).addBox(-7.000F, -1.000F, -0.500F, 14.000F, 2.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -29.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(108, 0).addBox(-8.000F, -1.000F, -0.500F, 16.000F, 2.000F, 1.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -28.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(143, 0).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.015F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -27.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(182, 0).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -26.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(0, 4).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -25.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(39, 4).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.003F, 0.202F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(78, 4).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -23.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(117, 4).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -22.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(156, 4).addBox(-10.000F, -1.000F, -0.500F, 20.000F, 2.000F, 1.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(199, 4).addBox(-10.000F, -1.000F, -0.500F, 20.000F, 2.000F, 1.000F, new CubeDeformation(0.015F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -20.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(0, 8).addBox(-10.000F, -1.000F, -0.500F, 20.000F, 2.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(43, 8).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(82, 8).addBox(-9.000F, -1.000F, -0.500F, 18.000F, 2.000F, 1.000F, new CubeDeformation(0.003F, 0.202F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -17.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(121, 8).addBox(-8.000F, -1.000F, -0.500F, 16.000F, 2.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -16.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(156, 8).addBox(-8.000F, -1.000F, -0.500F, 16.000F, 2.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(191, 8).addBox(-8.000F, -1.000F, -0.500F, 16.000F, 2.000F, 1.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(0, 12).addBox(-7.000F, -1.000F, -0.500F, 14.000F, 2.000F, 1.000F, new CubeDeformation(0.015F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -13.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(31, 12).addBox(-7.000F, -1.000F, -0.500F, 14.000F, 2.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.200F, -12.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(62, 12).addBox(0.000F, -2.200F, 0.000F, 2.000F, 2.000F, 11.000F, new CubeDeformation(0.000F, 0.220F, 0.000F)),
            PartPose.offsetAndRotation(5.500F, -1.000F, -33.000F, 0.0000F, -1.5708F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(89, 12).addBox(-0.000F, -2.200F, -0.137F, 2.000F, 2.000F, 7.000F, new CubeDeformation(0.003F, 0.242F, -0.137F)),
            PartPose.offsetAndRotation(-5.500F, -1.000F, -33.000F, 0.0000F, -0.7328F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(108, 12).addBox(-0.000F, -2.700F, 0.031F, 2.000F, 3.000F, 8.000F, new CubeDeformation(0.006F, -0.237F, 0.031F)),
            PartPose.offsetAndRotation(-10.000F, -1.000F, -28.000F, 0.0000F, -0.1244F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(129, 12).addBox(-0.000F, -2.200F, -0.228F, 2.000F, 2.000F, 9.000F, new CubeDeformation(0.009F, 0.224F, -0.228F)),
            PartPose.offsetAndRotation(-11.000F, -1.000F, -20.000F, 0.0000F, 0.3588F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(152, 12).addBox(-0.000F, -2.200F, 0.000F, 2.000F, 2.000F, 16.000F, new CubeDeformation(0.012F, 0.246F, 0.000F)),
            PartPose.offsetAndRotation(-8.000F, -1.000F, -12.000F, 0.0000F, 1.5708F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(189, 12).addBox(0.000F, -2.700F, -0.228F, 2.000F, 3.000F, 9.000F, new CubeDeformation(0.015F, -0.232F, -0.228F)),
            PartPose.offsetAndRotation(8.000F, -1.000F, -12.000F, 3.1416F, 0.3588F, 3.1416F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(212, 12).addBox(0.000F, -2.200F, 0.031F, 2.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, 0.229F, 0.031F)),
            PartPose.offsetAndRotation(11.000F, -1.000F, -20.000F, 3.1416F, -0.1244F, 3.1416F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(233, 12).addBox(0.000F, -2.200F, -0.137F, 2.000F, 2.000F, 7.000F, new CubeDeformation(0.000F, 0.240F, -0.137F)),
            PartPose.offsetAndRotation(10.000F, -1.000F, -28.000F, 3.1416F, -0.7328F, 3.1416F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(0, 31).addBox(-7.000F, -0.500F, -8.500F, 14.000F, 1.000F, 17.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.100F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(63, 31).addBox(-4.500F, -0.500F, -6.500F, 9.000F, 1.000F, 13.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.300F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(108, 31).addBox(-7.000F, -2.500F, -5.000F, 14.000F, 5.000F, 10.000F, new CubeDeformation(0.009F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.300F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(157, 31).addBox(-5.500F, -2.000F, -4.000F, 11.000F, 4.000F, 8.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.200F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(196, 31).addBox(-4.000F, -2.000F, -4.000F, 8.000F, 4.000F, 8.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.309F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(229, 31).addBox(-2.500F, -1.500F, -4.000F, 5.000F, 3.000F, 8.000F, new CubeDeformation(0.218F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.309F, 12.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(0, 50).addBox(-1.500F, -1.500F, -3.500F, 3.000F, 3.000F, 7.000F, new CubeDeformation(0.200F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.309F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(21, 50).addBox(-1.000F, -1.000F, -3.000F, 2.000F, 2.000F, 6.000F, new CubeDeformation(0.003F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.409F, 10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(38, 50).addBox(-0.500F, -0.500F, -5.000F, 15.000F, 1.000F, 12.000F, new CubeDeformation(0.006F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(6.500F, -1.800F, -12.000F, 0.0000F, -0.4887F, 0.0000F));
        seg1.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(93, 50).addBox(-0.500F, -0.550F, -3.000F, 11.000F, 1.000F, 9.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(4.500F, 1.909F, -1.000F, 0.0000F, -0.5934F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(134, 50).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(0.212F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(5.200F, -5.300F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(145, 50).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(6.500F, -5.500F, -26.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(150, 50).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(6.500F, -5.500F, -25.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(155, 50).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.200F, -0.350F, 0.000F)),
            PartPose.offsetAndRotation(5.700F, -3.550F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(162, 50).addBox(-14.500F, -0.500F, -5.000F, 15.000F, 1.000F, 12.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(-6.500F, -1.800F, -12.000F, 0.0000F, 0.4887F, 0.0000F));
        seg1.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(0, 64).addBox(-10.500F, -0.550F, -3.000F, 11.000F, 1.000F, 9.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-4.500F, 1.909F, -1.000F, 0.0000F, 0.5934F, 0.0000F));
        body.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(41, 64).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(0.209F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-5.200F, -5.300F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(52, 64).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-6.500F, -5.500F, -26.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(57, 64).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-6.500F, -5.500F, -25.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(62, 64).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.218F, -0.341F, 0.000F)),
            PartPose.offsetAndRotation(-5.700F, -3.550F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p49",
            CubeListBuilder.create().texOffs(69, 64).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.050F, -0.100F, 0.200F)),
            PartPose.offsetAndRotation(4.600F, -1.900F, -33.000F, 3.1416F, -0.0000F, 3.1416F));
        body.addOrReplaceChild("p50",
            CubeListBuilder.create().texOffs(78, 64).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.098F, 0.020F)),
            PartPose.offsetAndRotation(4.600F, -1.900F, -34.530F, 3.1416F, 0.6632F, 3.1416F));
        body.addOrReplaceChild("p51",
            CubeListBuilder.create().texOffs(85, 64).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, -0.150F)),
            PartPose.offsetAndRotation(4.600F, -1.900F, -35.040F, 3.1416F, -0.6632F, 3.1416F));
        body.addOrReplaceChild("p52",
            CubeListBuilder.create().texOffs(92, 64).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.041F, -0.095F, 0.200F)),
            PartPose.offsetAndRotation(2.300F, -1.900F, -33.000F, 3.1416F, -0.0000F, 3.1416F));
        body.addOrReplaceChild("p53",
            CubeListBuilder.create().texOffs(101, 64).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.038F, -0.094F, 0.020F)),
            PartPose.offsetAndRotation(2.300F, -1.900F, -34.530F, 3.1416F, 0.6632F, 3.1416F));
        body.addOrReplaceChild("p54",
            CubeListBuilder.create().texOffs(108, 64).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.092F, -0.150F)),
            PartPose.offsetAndRotation(2.300F, -1.900F, -35.040F, 3.1416F, -0.6632F, 3.1416F));
        body.addOrReplaceChild("p55",
            CubeListBuilder.create().texOffs(115, 64).addBox(-0.500F, -0.500F, -0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.032F, -0.091F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -1.900F, -33.000F, 3.1416F, -0.0000F, 3.1416F));
        body.addOrReplaceChild("p56",
            CubeListBuilder.create().texOffs(124, 64).addBox(-0.500F, -0.500F, -0.220F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.100F, -0.220F)),
            PartPose.offsetAndRotation(0.000F, -1.900F, -34.170F, 3.1416F, 0.6632F, 3.1416F));
        body.addOrReplaceChild("p57",
            CubeListBuilder.create().texOffs(131, 64).addBox(-0.500F, -0.500F, 0.150F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.047F, -0.098F, 0.150F)),
            PartPose.offsetAndRotation(0.000F, -1.900F, -34.560F, 3.1416F, -0.6632F, 3.1416F));
        body.addOrReplaceChild("p58",
            CubeListBuilder.create().texOffs(136, 64).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.044F, -0.097F, 0.200F)),
            PartPose.offsetAndRotation(-2.300F, -1.900F, -33.000F, 3.1416F, -0.0000F, 3.1416F));
        body.addOrReplaceChild("p59",
            CubeListBuilder.create().texOffs(145, 64).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.041F, -0.095F, 0.020F)),
            PartPose.offsetAndRotation(-2.300F, -1.900F, -34.530F, 3.1416F, 0.6632F, 3.1416F));
        body.addOrReplaceChild("p60",
            CubeListBuilder.create().texOffs(152, 64).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.038F, -0.094F, -0.150F)),
            PartPose.offsetAndRotation(-2.300F, -1.900F, -35.040F, 3.1416F, -0.6632F, 3.1416F));
        body.addOrReplaceChild("p61",
            CubeListBuilder.create().texOffs(159, 64).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.035F, -0.092F, 0.200F)),
            PartPose.offsetAndRotation(-4.600F, -1.900F, -33.000F, 3.1416F, -0.0000F, 3.1416F));
        body.addOrReplaceChild("p62",
            CubeListBuilder.create().texOffs(168, 64).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.091F, 0.020F)),
            PartPose.offsetAndRotation(-4.600F, -1.900F, -34.530F, 3.1416F, 0.6632F, 3.1416F));
        body.addOrReplaceChild("p63",
            CubeListBuilder.create().texOffs(175, 64).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.100F, -0.150F)),
            PartPose.offsetAndRotation(-4.600F, -1.900F, -35.040F, 3.1416F, -0.6632F, 3.1416F));
        body.addOrReplaceChild("p64",
            CubeListBuilder.create().texOffs(182, 64).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.047F, -0.098F, -0.100F)),
            PartPose.offsetAndRotation(6.800F, -1.900F, -31.600F, 3.1416F, 0.7330F, 3.1416F));
        body.addOrReplaceChild("p65",
            CubeListBuilder.create().texOffs(193, 64).addBox(-0.500F, -0.500F, 0.140F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, 0.140F)),
            PartPose.offsetAndRotation(7.944F, -1.900F, -32.871F, 3.1416F, 1.3963F, 3.1416F));
        body.addOrReplaceChild("p66",
            CubeListBuilder.create().texOffs(200, 64).addBox(-0.500F, -0.500F, -0.050F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.041F, -0.095F, -0.050F)),
            PartPose.offsetAndRotation(8.326F, -1.900F, -33.294F, 3.1416F, 0.0698F, 3.1416F));
        body.addOrReplaceChild("p67",
            CubeListBuilder.create().texOffs(207, 64).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.038F, -0.094F, 0.200F)),
            PartPose.offsetAndRotation(9.000F, -1.900F, -29.200F, 3.1416F, 0.8378F, 3.1416F));
        body.addOrReplaceChild("p68",
            CubeListBuilder.create().texOffs(216, 64).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.092F, 0.020F)),
            PartPose.offsetAndRotation(10.137F, -1.900F, -30.224F, 3.1416F, 1.5010F, 3.1416F));
        body.addOrReplaceChild("p69",
            CubeListBuilder.create().texOffs(223, 64).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.091F, -0.150F)),
            PartPose.offsetAndRotation(10.516F, -1.900F, -30.565F, 3.1416F, 0.1745F, 3.1416F));
        body.addOrReplaceChild("p70",
            CubeListBuilder.create().texOffs(230, 64).addBox(-0.500F, -0.500F, -0.200F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.050F, -0.100F, -0.200F)),
            PartPose.offsetAndRotation(10.300F, -1.900F, -25.000F, 3.1416F, 1.4661F, 3.1416F));
        body.addOrReplaceChild("p71",
            CubeListBuilder.create().texOffs(241, 64).addBox(-0.500F, -0.500F, 0.080F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.098F, 0.080F)),
            PartPose.offsetAndRotation(11.911F, -1.900F, -25.169F, 0.0000F, 1.0123F, 0.0000F));
        body.addOrReplaceChild("p72",
            CubeListBuilder.create().texOffs(248, 64).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, -0.100F)),
            PartPose.offsetAndRotation(12.448F, -1.900F, -25.226F, 3.1416F, 0.8029F, 3.1416F));
        body.addOrReplaceChild("p73",
            CubeListBuilder.create().texOffs(0, 75).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.041F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(10.700F, -1.900F, -22.000F, 3.1416F, 1.5359F, 3.1416F));
        body.addOrReplaceChild("p74",
            CubeListBuilder.create().texOffs(9, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.038F, -0.094F, -0.100F)),
            PartPose.offsetAndRotation(12.049F, -1.900F, -22.047F, 0.0000F, 0.9425F, 0.0000F));
        body.addOrReplaceChild("p75",
            CubeListBuilder.create().texOffs(16, 75).addBox(-0.500F, -0.500F, -0.250F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.092F, -0.250F)),
            PartPose.offsetAndRotation(12.499F, -1.900F, -22.063F, 3.1416F, 0.8727F, 3.1416F));
        body.addOrReplaceChild("p76",
            CubeListBuilder.create().texOffs(23, 75).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.032F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(10.400F, -1.900F, -18.500F, 0.0000F, 1.3090F, 0.0000F));
        body.addOrReplaceChild("p77",
            CubeListBuilder.create().texOffs(32, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.100F, -0.100F)),
            PartPose.offsetAndRotation(11.704F, -1.900F, -18.151F, 0.0000F, 0.6458F, 0.0000F));
        body.addOrReplaceChild("p78",
            CubeListBuilder.create().texOffs(39, 75).addBox(-0.500F, -0.500F, -0.250F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.098F, -0.250F)),
            PartPose.offsetAndRotation(12.139F, -1.900F, -18.034F, 3.1416F, 1.1694F, 3.1416F));
        body.addOrReplaceChild("p79",
            CubeListBuilder.create().texOffs(46, 75).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, 0.200F)),
            PartPose.offsetAndRotation(9.200F, -1.900F, -15.000F, 0.0000F, 1.0821F, 0.0000F));
        body.addOrReplaceChild("p80",
            CubeListBuilder.create().texOffs(53, 75).addBox(-0.500F, -0.500F, 0.220F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.041F, -0.095F, 0.220F)),
            PartPose.offsetAndRotation(10.154F, -1.900F, -14.493F, 0.0000F, 0.4189F, 0.0000F));
        body.addOrReplaceChild("p81",
            CubeListBuilder.create().texOffs(58, 75).addBox(-0.500F, -0.500F, 0.100F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.038F, -0.094F, 0.100F)),
            PartPose.offsetAndRotation(10.471F, -1.900F, -14.324F, 3.1416F, 1.3963F, 3.1416F));
        body.addOrReplaceChild("p82",
            CubeListBuilder.create().texOffs(63, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.035F, -0.092F, -0.100F)),
            PartPose.offsetAndRotation(-6.800F, -1.900F, -31.600F, 3.1416F, -0.7330F, 3.1416F));
        body.addOrReplaceChild("p83",
            CubeListBuilder.create().texOffs(74, 75).addBox(-0.500F, -0.500F, 0.140F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.091F, 0.140F)),
            PartPose.offsetAndRotation(-7.944F, -1.900F, -32.871F, 3.1416F, -0.0698F, 3.1416F));
        body.addOrReplaceChild("p84",
            CubeListBuilder.create().texOffs(81, 75).addBox(-0.500F, -0.500F, -0.050F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.100F, -0.050F)),
            PartPose.offsetAndRotation(-8.326F, -1.900F, -33.294F, 3.1416F, -1.3963F, 3.1416F));
        body.addOrReplaceChild("p85",
            CubeListBuilder.create().texOffs(88, 75).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.047F, -0.098F, 0.200F)),
            PartPose.offsetAndRotation(-9.000F, -1.900F, -29.200F, 3.1416F, -0.8378F, 3.1416F));
        body.addOrReplaceChild("p86",
            CubeListBuilder.create().texOffs(97, 75).addBox(-0.500F, -0.500F, 0.020F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, 0.020F)),
            PartPose.offsetAndRotation(-10.137F, -1.900F, -30.224F, 3.1416F, -0.1745F, 3.1416F));
        body.addOrReplaceChild("p87",
            CubeListBuilder.create().texOffs(104, 75).addBox(-0.500F, -0.500F, -0.150F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.041F, -0.095F, -0.150F)),
            PartPose.offsetAndRotation(-10.516F, -1.900F, -30.565F, 3.1416F, -1.5010F, 3.1416F));
        body.addOrReplaceChild("p88",
            CubeListBuilder.create().texOffs(111, 75).addBox(-0.500F, -0.500F, -0.200F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.038F, -0.094F, -0.200F)),
            PartPose.offsetAndRotation(-10.300F, -1.900F, -25.000F, 3.1416F, -1.4661F, 3.1416F));
        body.addOrReplaceChild("p89",
            CubeListBuilder.create().texOffs(122, 75).addBox(-0.500F, -0.500F, 0.080F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.092F, 0.080F)),
            PartPose.offsetAndRotation(-11.911F, -1.900F, -25.169F, 3.1416F, -0.8029F, 3.1416F));
        body.addOrReplaceChild("p90",
            CubeListBuilder.create().texOffs(129, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.091F, -0.100F)),
            PartPose.offsetAndRotation(-12.448F, -1.900F, -25.226F, 0.0000F, -1.0123F, 0.0000F));
        body.addOrReplaceChild("p91",
            CubeListBuilder.create().texOffs(136, 75).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.050F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(-10.700F, -1.900F, -22.000F, 3.1416F, -1.5359F, 3.1416F));
        body.addOrReplaceChild("p92",
            CubeListBuilder.create().texOffs(145, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.047F, -0.098F, -0.100F)),
            PartPose.offsetAndRotation(-12.049F, -1.900F, -22.047F, 3.1416F, -0.8727F, 3.1416F));
        body.addOrReplaceChild("p93",
            CubeListBuilder.create().texOffs(152, 75).addBox(-0.500F, -0.500F, -0.250F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.044F, -0.097F, -0.250F)),
            PartPose.offsetAndRotation(-12.499F, -1.900F, -22.063F, 0.0000F, -0.9425F, 0.0000F));
        body.addOrReplaceChild("p94",
            CubeListBuilder.create().texOffs(159, 75).addBox(-0.500F, -0.500F, 0.000F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.041F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(-10.400F, -1.900F, -18.500F, 0.0000F, -1.3090F, 0.0000F));
        body.addOrReplaceChild("p95",
            CubeListBuilder.create().texOffs(168, 75).addBox(-0.500F, -0.500F, -0.100F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.038F, -0.094F, -0.100F)),
            PartPose.offsetAndRotation(-11.704F, -1.900F, -18.151F, 3.1416F, -1.1694F, 3.1416F));
        body.addOrReplaceChild("p96",
            CubeListBuilder.create().texOffs(175, 75).addBox(-0.500F, -0.500F, -0.250F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.035F, -0.092F, -0.250F)),
            PartPose.offsetAndRotation(-12.139F, -1.900F, -18.034F, 0.0000F, -0.6458F, 0.0000F));
        body.addOrReplaceChild("p97",
            CubeListBuilder.create().texOffs(182, 75).addBox(-0.500F, -0.500F, 0.200F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.032F, -0.091F, 0.200F)),
            PartPose.offsetAndRotation(-9.200F, -1.900F, -15.000F, 0.0000F, -1.0821F, 0.0000F));
        body.addOrReplaceChild("p98",
            CubeListBuilder.create().texOffs(189, 75).addBox(-0.500F, -0.500F, 0.220F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.050F, -0.100F, 0.220F)),
            PartPose.offsetAndRotation(-10.154F, -1.900F, -14.493F, 3.1416F, -1.3963F, 3.1416F));
        body.addOrReplaceChild("p99",
            CubeListBuilder.create().texOffs(194, 75).addBox(-0.500F, -0.500F, 0.100F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.047F, -0.098F, 0.100F)),
            PartPose.offsetAndRotation(-10.471F, -1.900F, -14.324F, 0.0000F, -0.4189F, 0.0000F));
        body.addOrReplaceChild("p100",
            CubeListBuilder.create().texOffs(199, 75).addBox(-4.000F, -0.500F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, -0.147F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -1.950F, -33.150F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p101",
            CubeListBuilder.create().texOffs(218, 75).addBox(-0.500F, -7.500F, -3.000F, 1.000F, 8.000F, 7.000F, new CubeDeformation(0.109F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.991F, 1.000F, -0.5934F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p102",
            CubeListBuilder.create().texOffs(235, 75).addBox(-0.500F, -6.600F, -2.000F, 1.000F, 7.000F, 6.000F, new CubeDeformation(0.062F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.491F, 11.000F, -0.5934F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p103",
            CubeListBuilder.create().texOffs(0, 91).addBox(-0.500F, -3.800F, -1.000F, 1.000F, 5.000F, 8.000F, new CubeDeformation(0.015F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.509F, 12.000F, 0.2443F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p104",
            CubeListBuilder.create().texOffs(19, 91).addBox(-0.500F, -1.500F, -2.000F, 1.000F, 3.000F, 4.000F, new CubeDeformation(-0.032F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.209F, 14.000F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a steady easy swim from the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.1F - i * 0.8F) * (0.08F + i * 0.08F);
        }
    }
}
