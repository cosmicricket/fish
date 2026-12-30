package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class ChimpanzeeBabyLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -13.000F, -3.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-5.000F, -12.000F, -4.000F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(5.000F, -12.000F, -4.000F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-3.500F, -6.500F, 2.000F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(3.500F, -6.500F, 2.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -5.000F, -4.000F, 9.000F, 8.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.000F, 0.000F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(37, 0).addBox(-1.500F, -1.500F, -0.500F, 3.000F, 3.000F, 1.000F, new CubeDeformation(0.103F, -0.198F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -8.300F, 5.300F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(46, 0).addBox(-0.800F, -1.000F, -2.100F, 3.000F, 8.000F, 4.000F, new CubeDeformation(0.206F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.0000F, -0.0000F, -0.1745F));
        arm_l.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(61, 0).addBox(-1.100F, -0.200F, -2.400F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.109F, 0.005F, -0.100F)),
            PartPose.offsetAndRotation(1.000F, 5.000F, -1.000F, -0.1745F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(76, 0).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 2.000F, 4.000F, new CubeDeformation(0.212F, -0.194F, 0.200F)),
            PartPose.offsetAndRotation(1.400F, 11.200F, -2.600F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(91, 0).addBox(-2.200F, -1.000F, -2.250F, 4.000F, 5.000F, 6.000F, new CubeDeformation(0.015F, 0.007F, -0.250F)),
            PartPose.offsetAndRotation(0.500F, 0.500F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 18).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 2.000F, 6.000F, new CubeDeformation(-0.182F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.400F, 5.500F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(21, 18).addBox(-2.200F, -1.000F, -2.100F, 3.000F, 8.000F, 4.000F, new CubeDeformation(0.200F, 0.000F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.0000F, -0.0000F, 0.1745F));
        arm_r.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(36, 18).addBox(-1.900F, -0.200F, -2.400F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.103F, 0.002F, -0.100F)),
            PartPose.offsetAndRotation(-1.000F, 5.000F, -1.000F, -0.1745F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(51, 18).addBox(-1.500F, -1.000F, -2.000F, 3.000F, 2.000F, 4.000F, new CubeDeformation(0.206F, -0.197F, 0.200F)),
            PartPose.offsetAndRotation(-1.400F, 11.200F, -2.600F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(66, 18).addBox(-1.800F, -1.000F, -2.250F, 4.000F, 5.000F, 6.000F, new CubeDeformation(0.009F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(-0.500F, 0.500F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(87, 18).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 2.000F, 6.000F, new CubeDeformation(-0.188F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.400F, 5.500F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(0, 31).addBox(-5.500F, -5.500F, -4.000F, 11.000F, 11.000F, 8.000F, new CubeDeformation(0.015F, -0.192F, 0.250F)),
            PartPose.offsetAndRotation(-0.000F, -16.300F, -3.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(39, 31).addBox(-4.000F, -0.500F, -3.000F, 8.000F, 1.000F, 6.000F, new CubeDeformation(0.218F, 0.209F, 0.250F)),
            PartPose.offsetAndRotation(-0.000F, -21.900F, -3.750F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(68, 31).addBox(-1.500F, -2.500F, -0.500F, 3.000F, 5.000F, 1.000F, new CubeDeformation(0.000F, -0.100F, 0.100F)),
            PartPose.offsetAndRotation(6.800F, -4.400F, -2.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(77, 31).addBox(-1.500F, -2.500F, -0.500F, 3.000F, 5.000F, 1.000F, new CubeDeformation(0.003F, -0.099F, 0.100F)),
            PartPose.offsetAndRotation(-6.800F, -4.400F, -2.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(86, 31).addBox(-4.500F, -4.500F, -0.500F, 9.000F, 9.000F, 1.000F, new CubeDeformation(-0.094F, 0.003F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -3.300F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(107, 31).addBox(-4.500F, -0.500F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.154F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.050F, -6.300F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(0, 51).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.212F, -0.244F, -0.350F)),
            PartPose.offsetAndRotation(1.900F, -4.750F, -6.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(7, 51).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.015F, -0.243F, -0.400F)),
            PartPose.offsetAndRotation(2.600F, -4.750F, -6.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(12, 51).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.218F, -0.241F, -0.350F)),
            PartPose.offsetAndRotation(-1.900F, -4.750F, -6.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(19, 51).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.000F, -0.250F, -0.400F)),
            PartPose.offsetAndRotation(-2.600F, -4.750F, -6.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(24, 51).addBox(-1.000F, -1.500F, -0.500F, 2.000F, 3.000F, 1.000F, new CubeDeformation(-0.197F, -0.099F, -0.150F)),
            PartPose.offsetAndRotation(-0.000F, -3.800F, -6.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(31, 51).addBox(-3.500F, -2.000F, -1.000F, 7.000F, 4.000F, 2.000F, new CubeDeformation(-0.094F, -0.047F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.150F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(50, 51).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.091F, -0.146F, -0.350F)),
            PartPose.offsetAndRotation(0.800F, -1.950F, -8.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(55, 51).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.088F, -0.144F, -0.350F)),
            PartPose.offsetAndRotation(-0.800F, -1.950F, -8.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(60, 51).addBox(-2.500F, -0.500F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(0.115F, -0.242F, -0.350F)),
            PartPose.offsetAndRotation(-0.000F, -0.450F, -8.050F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
