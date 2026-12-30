package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class OrangutanBabyLayer {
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
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -6.000F, -4.000F, 10.000F, 9.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.000F, 0.000F, -0.2094F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(39, 0).addBox(-0.700F, 0.000F, -2.000F, 4.000F, 8.000F, 4.000F, new CubeDeformation(-0.197F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 0.000F, 0.0000F, -0.0000F, -0.1745F));
        arm_l.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(56, 0).addBox(-1.500F, -0.200F, -2.500F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(2.000F, 5.000F, -1.000F, -0.1745F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(71, 0).addBox(-2.000F, -1.000F, -2.500F, 4.000F, 2.000F, 5.000F, new CubeDeformation(-0.191F, -0.196F, -0.200F)),
            PartPose.offsetAndRotation(2.000F, 11.200F, -2.700F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(90, 0).addBox(-1.800F, -1.000F, -2.000F, 4.000F, 5.000F, 6.000F, new CubeDeformation(0.212F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.500F, 0.500F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(0, 19).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 2.000F, 6.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.800F, 5.500F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(21, 19).addBox(-3.300F, 0.000F, -2.000F, 4.000F, 8.000F, 4.000F, new CubeDeformation(-0.182F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 0.000F, 0.0000F, -0.0000F, 0.1745F));
        arm_r.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(38, 19).addBox(-1.500F, -0.200F, -2.500F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-2.000F, 5.000F, -1.000F, -0.1745F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(53, 19).addBox(-2.000F, -1.000F, -2.500F, 4.000F, 2.000F, 5.000F, new CubeDeformation(-0.197F, -0.199F, -0.200F)),
            PartPose.offsetAndRotation(-2.000F, 11.200F, -2.700F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(72, 19).addBox(-2.200F, -1.000F, -2.000F, 4.000F, 5.000F, 6.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.500F, 0.500F, 0.000F, 0.3142F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(93, 19).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 2.000F, 6.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-0.800F, 5.500F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 32).addBox(-5.500F, -5.500F, -4.000F, 11.000F, 11.000F, 8.000F, new CubeDeformation(0.012F, 0.006F, 0.250F)),
            PartPose.offsetAndRotation(-0.000F, -17.500F, -3.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(39, 32).addBox(-4.000F, -0.500F, -3.000F, 8.000F, 1.000F, 6.000F, new CubeDeformation(0.215F, 0.207F, 0.250F)),
            PartPose.offsetAndRotation(-0.000F, -23.300F, -3.750F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(68, 32).addBox(-1.000F, -1.500F, -0.500F, 2.000F, 3.000F, 1.000F, new CubeDeformation(-0.182F, -0.191F, 0.100F)),
            PartPose.offsetAndRotation(0.700F, -5.900F, -0.900F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(75, 32).addBox(-1.000F, -1.500F, -0.500F, 2.000F, 3.000F, 1.000F, new CubeDeformation(-0.200F, -0.200F, 0.100F)),
            PartPose.offsetAndRotation(-0.700F, -5.900F, -0.900F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(82, 32).addBox(-4.500F, -4.500F, -0.500F, 9.000F, 9.000F, 1.000F, new CubeDeformation(-0.097F, 0.101F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -4.400F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(103, 32).addBox(-4.500F, -0.500F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(-0.094F, 0.153F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.650F, -6.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(0, 52).addBox(-1.500F, -1.500F, -0.500F, 3.000F, 3.000F, 1.000F, new CubeDeformation(0.059F, -0.196F, -0.350F)),
            PartPose.offsetAndRotation(1.900F, -6.100F, -6.300F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(9, 52).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.212F, -0.244F, -0.350F)),
            PartPose.offsetAndRotation(1.900F, -6.050F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(16, 52).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.015F, -0.243F, -0.400F)),
            PartPose.offsetAndRotation(2.600F, -6.050F, -6.700F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(21, 52).addBox(-1.500F, -1.500F, -0.500F, 3.000F, 3.000F, 1.000F, new CubeDeformation(0.068F, -0.191F, -0.350F)),
            PartPose.offsetAndRotation(-1.900F, -6.100F, -6.300F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(30, 52).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.200F, -0.250F, -0.350F)),
            PartPose.offsetAndRotation(-1.900F, -6.050F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(37, 52).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.003F, -0.249F, -0.400F)),
            PartPose.offsetAndRotation(-2.600F, -6.050F, -6.700F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(42, 52).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(0.156F, -0.097F, -0.150F)),
            PartPose.offsetAndRotation(-0.000F, -5.000F, -6.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(47, 52).addBox(-3.500F, -2.000F, -1.000F, 7.000F, 4.000F, 2.000F, new CubeDeformation(0.009F, -0.046F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -2.350F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(66, 52).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.038F, -0.144F, -0.350F)),
            PartPose.offsetAndRotation(0.850F, -3.050F, -8.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(71, 52).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.035F, -0.143F, -0.350F)),
            PartPose.offsetAndRotation(-0.850F, -3.050F, -8.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(76, 52).addBox(-2.500F, -0.500F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(0.218F, -0.241F, -0.350F)),
            PartPose.offsetAndRotation(-0.000F, -1.550F, -8.050F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(89, 52).addBox(-3.000F, -1.000F, -0.500F, 6.000F, 2.000F, 1.000F, new CubeDeformation(-0.200F, -0.250F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, 0.250F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
