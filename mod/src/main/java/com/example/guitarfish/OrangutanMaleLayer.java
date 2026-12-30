package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class OrangutanMaleLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -22.000F, -6.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-10.000F, -25.000F, -6.000F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(10.000F, -25.000F, -6.000F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-5.500F, -11.000F, 4.000F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(5.500F, -11.000F, 4.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-8.000F, -12.000F, -7.000F, 16.000F, 14.000F, 11.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -12.000F, 2.000F, -0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(55, 0).addBox(-9.000F, -6.000F, -6.000F, 18.000F, 11.000F, 11.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -22.000F, -2.000F, -0.2443F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(114, 0).addBox(-6.000F, -4.500F, -4.500F, 12.000F, 9.000F, 9.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -12.500F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(157, 0).addBox(-3.750F, -2.000F, -3.750F, 8.000F, 14.000F, 8.000F, new CubeDeformation(-0.241F, 0.005F, 0.250F)),
            PartPose.offsetAndRotation(1.000F, -2.000F, 0.000F, 0.0000F, -0.0000F, -0.1222F));
        arm_l.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(190, 0).addBox(-3.000F, -2.000F, -4.000F, 7.000F, 15.000F, 8.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(2.000F, 10.000F, -2.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(221, 0).addBox(-3.000F, -1.000F, -4.000F, 6.000F, 2.000F, 8.000F, new CubeDeformation(0.215F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(2.500F, 23.800F, -3.600F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 26).addBox(-3.000F, -2.000F, -4.000F, 7.000F, 8.000F, 8.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.500F, 1.000F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(31, 26).addBox(-3.000F, -3.000F, -3.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(1.100F, 6.200F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(56, 26).addBox(-3.000F, -1.000F, -4.000F, 6.000F, 2.000F, 8.000F, new CubeDeformation(0.003F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(1.100F, 9.900F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(85, 26).addBox(-1.050F, -2.000F, -3.000F, 1.000F, 11.000F, 7.000F, new CubeDeformation(-0.044F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(4.000F, 4.000F, 3.000F, 0.2793F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(102, 26).addBox(-4.250F, -2.000F, -3.750F, 8.000F, 14.000F, 8.000F, new CubeDeformation(-0.241F, 0.005F, 0.250F)),
            PartPose.offsetAndRotation(-1.000F, -2.000F, 0.000F, 0.0000F, -0.0000F, 0.1222F));
        arm_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(135, 26).addBox(-4.000F, -2.000F, -4.000F, 7.000F, 15.000F, 8.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-2.000F, 10.000F, -2.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(166, 26).addBox(-3.000F, -1.000F, -4.000F, 6.000F, 2.000F, 8.000F, new CubeDeformation(0.215F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(-2.500F, 23.800F, -3.600F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(195, 26).addBox(-4.000F, -2.000F, -4.000F, 7.000F, 8.000F, 8.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.500F, 1.000F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(226, 26).addBox(-3.000F, -3.000F, -3.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-1.100F, 6.200F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(0, 50).addBox(-3.000F, -1.000F, -4.000F, 6.000F, 2.000F, 8.000F, new CubeDeformation(0.003F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(-1.100F, 9.900F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(29, 50).addBox(0.050F, -2.000F, -3.000F, 1.000F, 11.000F, 7.000F, new CubeDeformation(-0.044F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-4.000F, 4.000F, 3.000F, 0.2793F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(46, 50).addBox(-3.000F, -1.000F, -1.050F, 5.000F, 11.000F, 1.000F, new CubeDeformation(0.009F, 0.005F, -0.050F)),
            PartPose.offsetAndRotation(4.000F, -19.000F, 7.000F, 0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(59, 50).addBox(-3.000F, -1.000F, -1.050F, 5.000F, 11.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, -0.050F)),
            PartPose.offsetAndRotation(-3.000F, -19.000F, 7.000F, 0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(72, 50).addBox(-6.500F, -6.500F, -4.500F, 13.000F, 13.000F, 9.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -27.500F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(117, 50).addBox(-5.000F, -1.000F, -3.500F, 10.000F, 2.000F, 7.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -34.000F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(152, 50).addBox(-5.000F, -6.000F, -1.000F, 10.000F, 12.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -4.000F, -8.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(177, 50).addBox(-3.000F, -4.000F, -0.500F, 6.000F, 8.000F, 1.000F, new CubeDeformation(-0.197F, -0.199F, 0.200F)),
            PartPose.offsetAndRotation(6.400F, -7.600F, -8.300F, 0.0000F, -0.0000F, -0.5585F));
        head.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(192, 50).addBox(-3.000F, -4.000F, -0.500F, 6.000F, 8.000F, 1.000F, new CubeDeformation(-0.194F, -0.197F, 0.200F)),
            PartPose.offsetAndRotation(6.400F, -1.600F, -8.180F, 0.0000F, -0.0000F, 0.5585F));
        head.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(207, 50).addBox(-2.500F, -2.500F, -0.500F, 5.000F, 5.000F, 1.000F, new CubeDeformation(0.159F, -0.196F, 0.200F)),
            PartPose.offsetAndRotation(8.200F, -4.600F, -8.060F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(220, 50).addBox(-3.000F, -4.000F, -0.500F, 6.000F, 8.000F, 1.000F, new CubeDeformation(-0.188F, -0.194F, 0.200F)),
            PartPose.offsetAndRotation(-6.400F, -7.600F, -8.300F, 0.0000F, -0.0000F, 0.5585F));
        head.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(235, 50).addBox(-3.000F, -4.000F, -0.500F, 6.000F, 8.000F, 1.000F, new CubeDeformation(-0.185F, -0.193F, 0.200F)),
            PartPose.offsetAndRotation(-6.400F, -1.600F, -8.180F, 0.0000F, -0.0000F, -0.5585F));
        head.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(0, 73).addBox(-2.500F, -2.500F, -0.500F, 5.000F, 5.000F, 1.000F, new CubeDeformation(0.168F, -0.191F, 0.200F)),
            PartPose.offsetAndRotation(-8.200F, -4.600F, -8.060F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(13, 73).addBox(-7.000F, -2.000F, -0.500F, 14.000F, 4.000F, 1.000F, new CubeDeformation(-0.150F, -0.150F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -10.650F, -8.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(44, 73).addBox(-5.500F, -1.500F, -3.500F, 11.000F, 3.000F, 7.000F, new CubeDeformation(0.103F, -0.198F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -34.300F, -9.850F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(81, 73).addBox(-4.000F, -1.000F, -3.000F, 8.000F, 2.000F, 6.000F, new CubeDeformation(0.006F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -35.900F, -9.900F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(110, 73).addBox(-5.000F, -1.000F, -0.500F, 10.000F, 2.000F, 1.000F, new CubeDeformation(0.009F, -0.096F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.500F, -9.400F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(133, 73).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.188F, -0.144F, -0.100F)),
            PartPose.offsetAndRotation(2.400F, -7.950F, -9.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(144, 73).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.185F, -0.143F, -0.100F)),
            PartPose.offsetAndRotation(-2.400F, -7.950F, -9.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(155, 73).addBox(-1.500F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F, new CubeDeformation(-0.082F, -0.191F, -0.350F)),
            PartPose.offsetAndRotation(2.300F, -6.200F, -9.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(164, 73).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.100F, -0.200F, -0.400F)),
            PartPose.offsetAndRotation(3.100F, -6.200F, -9.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(169, 73).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.199F, -0.350F)),
            PartPose.offsetAndRotation(2.300F, -4.800F, -9.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(178, 73).addBox(-1.500F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F, new CubeDeformation(-0.094F, -0.197F, -0.350F)),
            PartPose.offsetAndRotation(-2.300F, -6.200F, -9.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(187, 73).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.109F, -0.196F, -0.400F)),
            PartPose.offsetAndRotation(-3.100F, -6.200F, -9.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(192, 73).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.194F, -0.350F)),
            PartPose.offsetAndRotation(-2.300F, -4.800F, -9.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(201, 73).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 4.000F, 1.000F, new CubeDeformation(-0.185F, -0.192F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, -5.200F, -9.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(208, 73).addBox(-4.000F, -2.500F, -1.000F, 8.000F, 5.000F, 2.000F, new CubeDeformation(0.218F, 0.009F, 0.100F)),
            PartPose.offsetAndRotation(-0.000F, -1.500F, -10.300F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(229, 73).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.050F, -0.050F, -0.350F)),
            PartPose.offsetAndRotation(1.000F, -2.450F, -11.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(234, 73).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.053F, -0.048F, -0.350F)),
            PartPose.offsetAndRotation(-1.000F, -2.450F, -11.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(239, 73).addBox(-3.500F, -0.500F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(-0.094F, -0.197F, -0.350F)),
            PartPose.offsetAndRotation(-0.000F, -0.500F, -11.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(0, 84).addBox(-3.500F, -1.000F, -1.000F, 7.000F, 2.000F, 2.000F, new CubeDeformation(0.109F, -0.096F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, 1.700F, -9.900F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(19, 84).addBox(-4.000F, -1.500F, -1.000F, 8.000F, 3.000F, 2.000F, new CubeDeformation(0.012F, 0.206F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, 3.900F, -8.200F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(40, 84).addBox(-0.500F, -0.200F, -0.300F, 1.000F, 4.000F, 1.000F, new CubeDeformation(0.015F, 0.208F, -0.100F)),
            PartPose.offsetAndRotation(3.600F, 1.000F, -10.400F, 0.0000F, -0.0000F, -0.2094F));
        head.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(45, 84).addBox(-0.500F, -0.200F, -0.300F, 1.000F, 4.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, -0.100F)),
            PartPose.offsetAndRotation(-3.600F, 1.000F, -10.400F, 0.0000F, -0.0000F, 0.2094F));
        return LayerDefinition.create(mesh, 256, 128);
    }
}
