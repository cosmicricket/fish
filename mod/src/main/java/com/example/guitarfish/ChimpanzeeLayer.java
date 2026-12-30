package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class ChimpanzeeLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -22.000F, -6.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-9.500F, -24.000F, -6.000F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(9.500F, -24.000F, -6.000F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-5.000F, -11.000F, 4.000F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(5.000F, -11.000F, 4.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-7.000F, -10.000F, -6.000F, 14.000F, 12.000F, 12.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -11.000F, 2.000F, -0.3491F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(53, 0).addBox(-8.000F, -6.000F, -5.000F, 16.000F, 11.000F, 10.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -20.000F, -3.000F, -0.2793F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(0, 25).addBox(-3.000F, -1.000F, -3.500F, 6.000F, 13.000F, 7.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.500F, -1.000F, 0.000F, 0.0000F, -0.0000F, -0.1222F));
        arm_l.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(27, 25).addBox(-3.000F, -1.000F, -2.900F, 6.000F, 13.000F, 6.000F, new CubeDeformation(-0.191F, 0.005F, 0.100F)),
            PartPose.offsetAndRotation(1.500F, 10.000F, -2.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(52, 25).addBox(-2.500F, -1.000F, -3.500F, 5.000F, 2.000F, 7.000F, new CubeDeformation(0.112F, 0.206F, -0.200F)),
            PartPose.offsetAndRotation(1.500F, 22.800F, -3.300F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(77, 25).addBox(-2.900F, -2.000F, -4.250F, 6.000F, 8.000F, 8.000F, new CubeDeformation(0.015F, 0.008F, -0.250F)),
            PartPose.offsetAndRotation(0.500F, 1.000F, 1.000F, 0.3491F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(106, 25).addBox(-2.500F, -3.000F, -2.500F, 5.000F, 6.000F, 5.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.600F, 6.200F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(0, 46).addBox(-2.500F, -1.000F, -4.000F, 5.000F, 2.000F, 8.000F, new CubeDeformation(0.000F, 0.100F, -0.250F)),
            PartPose.offsetAndRotation(0.600F, 9.900F, -3.250F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(27, 46).addBox(-3.000F, -1.000F, -3.500F, 6.000F, 13.000F, 7.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.500F, -1.000F, 0.000F, 0.0000F, -0.0000F, 0.1222F));
        arm_r.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(54, 46).addBox(-3.000F, -1.000F, -2.900F, 6.000F, 13.000F, 6.000F, new CubeDeformation(-0.194F, 0.003F, 0.100F)),
            PartPose.offsetAndRotation(-1.500F, 10.000F, -2.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(79, 46).addBox(-2.500F, -1.000F, -3.500F, 5.000F, 2.000F, 7.000F, new CubeDeformation(0.109F, 0.204F, -0.200F)),
            PartPose.offsetAndRotation(-1.500F, 22.800F, -3.300F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 67).addBox(-3.100F, -2.000F, -4.250F, 6.000F, 8.000F, 8.000F, new CubeDeformation(0.012F, 0.006F, -0.250F)),
            PartPose.offsetAndRotation(-0.500F, 1.000F, 1.000F, 0.3491F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(29, 67).addBox(-2.500F, -3.000F, -2.500F, 5.000F, 6.000F, 5.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.600F, 6.200F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(50, 67).addBox(-2.500F, -1.000F, -4.000F, 5.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, 0.109F, -0.250F)),
            PartPose.offsetAndRotation(-0.600F, 9.900F, -3.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(77, 67).addBox(-6.000F, -6.000F, -4.500F, 12.000F, 12.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -26.000F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(0, 89).addBox(-4.500F, -1.000F, -3.500F, 9.000F, 2.000F, 7.000F, new CubeDeformation(0.103F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -32.200F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(33, 89).addBox(-1.500F, -2.500F, -0.500F, 3.000F, 5.000F, 1.000F, new CubeDeformation(0.206F, 0.203F, 0.200F)),
            PartPose.offsetAndRotation(7.500F, -4.700F, -4.700F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(42, 89).addBox(-1.000F, -1.500F, -0.500F, 2.000F, 3.000F, 1.000F, new CubeDeformation(-0.191F, 0.105F, -0.350F)),
            PartPose.offsetAndRotation(7.400F, -4.600F, -5.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(49, 89).addBox(-1.500F, -2.500F, -0.500F, 3.000F, 5.000F, 1.000F, new CubeDeformation(0.212F, 0.206F, 0.200F)),
            PartPose.offsetAndRotation(-7.500F, -4.700F, -4.700F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(58, 89).addBox(-1.000F, -1.500F, -0.500F, 2.000F, 3.000F, 1.000F, new CubeDeformation(-0.185F, 0.108F, -0.350F)),
            PartPose.offsetAndRotation(-7.400F, -4.600F, -5.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(65, 89).addBox(-5.000F, -5.500F, -1.000F, 10.000F, 11.000F, 2.000F, new CubeDeformation(-0.182F, -0.191F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -3.300F, -8.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(90, 89).addBox(-5.000F, -1.000F, -1.000F, 10.000F, 2.000F, 2.000F, new CubeDeformation(0.200F, 0.000F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, -7.600F, -9.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(115, 89).addBox(-1.500F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F, new CubeDeformation(-0.197F, -0.249F, -0.350F)),
            PartPose.offsetAndRotation(2.000F, -5.550F, -9.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(0, 103).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.056F, -0.247F, -0.400F)),
            PartPose.offsetAndRotation(2.750F, -5.550F, -9.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(5, 103).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.091F, -0.196F, -0.350F)),
            PartPose.offsetAndRotation(2.000F, -4.200F, -9.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(14, 103).addBox(-1.500F, -1.000F, -0.500F, 3.000F, 2.000F, 1.000F, new CubeDeformation(-0.188F, -0.244F, -0.350F)),
            PartPose.offsetAndRotation(-2.000F, -5.550F, -9.450F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(23, 103).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.065F, -0.243F, -0.400F)),
            PartPose.offsetAndRotation(-2.750F, -5.550F, -9.650F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(28, 103).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.082F, -0.191F, -0.350F)),
            PartPose.offsetAndRotation(-2.000F, -4.200F, -9.550F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(37, 103).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 4.000F, 1.000F, new CubeDeformation(0.000F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, -9.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(44, 103).addBox(-4.000F, -2.500F, -1.500F, 8.000F, 5.000F, 3.000F, new CubeDeformation(0.203F, 0.002F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, -10.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(67, 103).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, -0.097F, -0.350F)),
            PartPose.offsetAndRotation(0.900F, -2.300F, -11.900F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(72, 103).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, -0.095F, -0.350F)),
            PartPose.offsetAndRotation(-0.900F, -2.300F, -11.900F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(77, 103).addBox(-3.500F, -0.500F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(-0.088F, -0.194F, -0.350F)),
            PartPose.offsetAndRotation(-0.000F, -0.300F, -11.850F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(94, 103).addBox(-3.500F, -1.000F, -1.000F, 7.000F, 2.000F, 2.000F, new CubeDeformation(-0.085F, -0.093F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, 2.100F, -9.900F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
