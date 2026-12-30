package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class LemurLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -12.000F, -7.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-2.700F, -9.000F, -5.800F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(2.700F, -9.000F, -5.800F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-3.500F, -10.000F, 2.300F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(3.500F, -10.000F, 2.300F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, -12.500F, 6.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -3.000F, -5.750F, 6.000F, 6.000F, 12.000F, new CubeDeformation(0.000F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(-0.000F, -10.000F, -1.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(37, 0).addBox(-2.500F, -3.600F, -4.000F, 5.000F, 1.000F, 9.000F, new CubeDeformation(0.103F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -10.000F, -1.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(66, 0).addBox(-2.500F, 1.800F, -6.400F, 5.000F, 2.000F, 10.000F, new CubeDeformation(-0.094F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -10.000F, -1.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(97, 0).addBox(-3.500F, -3.100F, -2.200F, 7.000F, 6.000F, 5.000F, new CubeDeformation(-0.091F, 0.005F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -11.500F, 4.000F, 0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(0, 19).addBox(-2.500F, -3.000F, -1.400F, 5.000F, 5.000F, 3.000F, new CubeDeformation(-0.088F, 0.006F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -10.000F, -7.000F, -0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(17, 19).addBox(-2.000F, -2.000F, -0.500F, 4.000F, 4.000F, 1.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.600F, -8.400F, -0.2094F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(28, 19).addBox(-1.000F, -0.200F, -1.000F, 2.000F, 8.000F, 2.000F, new CubeDeformation(0.118F, 0.209F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.0873F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(37, 19).addBox(-1.000F, -0.500F, -2.000F, 2.000F, 1.000F, 4.000F, new CubeDeformation(0.200F, 0.150F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 8.350F, -1.100F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(50, 19).addBox(-1.500F, -4.000F, -2.000F, 3.000F, 8.000F, 4.000F, new CubeDeformation(-0.197F, 0.202F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.800F, 0.000F, -0.6283F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(65, 19).addBox(-0.950F, -4.000F, -1.000F, 2.000F, 8.000F, 2.000F, new CubeDeformation(0.056F, -0.197F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 5.800F, 0.300F, 0.6632F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(74, 19).addBox(-1.500F, -0.500F, -3.000F, 3.000F, 1.000F, 6.000F, new CubeDeformation(-0.191F, 0.154F, 0.100F)),
            PartPose.offsetAndRotation(0.100F, 9.350F, 1.600F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(93, 19).addBox(-1.000F, -0.200F, -1.000F, 2.000F, 8.000F, 2.000F, new CubeDeformation(0.112F, 0.206F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.0873F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(102, 19).addBox(-1.000F, -0.500F, -2.000F, 2.000F, 1.000F, 4.000F, new CubeDeformation(0.215F, 0.157F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 8.350F, -1.100F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(0, 32).addBox(-1.500F, -4.000F, -2.000F, 3.000F, 8.000F, 4.000F, new CubeDeformation(-0.182F, 0.209F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.800F, 0.000F, -0.6283F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(15, 32).addBox(-1.050F, -4.000F, -1.000F, 2.000F, 8.000F, 2.000F, new CubeDeformation(0.050F, -0.200F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 5.800F, 0.300F, 0.6632F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(24, 32).addBox(-1.500F, -0.500F, -3.000F, 3.000F, 1.000F, 6.000F, new CubeDeformation(-0.197F, 0.151F, 0.100F)),
            PartPose.offsetAndRotation(-0.100F, 9.350F, 1.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(43, 32).addBox(-4.000F, -3.000F, -3.500F, 8.000F, 6.000F, 7.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.900F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(74, 32).addBox(-3.500F, -0.500F, -3.000F, 7.000F, 1.000F, 6.000F, new CubeDeformation(0.109F, -0.095F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -5.100F, -2.600F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(101, 32).addBox(-1.500F, -1.500F, -1.000F, 3.000F, 3.000F, 2.000F, new CubeDeformation(-0.188F, 0.206F, -0.100F)),
            PartPose.offsetAndRotation(2.700F, -6.400F, -3.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(112, 32).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.215F, 0.108F, -0.350F)),
            PartPose.offsetAndRotation(2.700F, -6.400F, -4.050F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(117, 32).addBox(-1.500F, -1.500F, -1.000F, 3.000F, 3.000F, 2.000F, new CubeDeformation(-0.182F, 0.209F, -0.100F)),
            PartPose.offsetAndRotation(-2.700F, -6.400F, -3.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(0, 46).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(0.200F, 0.100F, -0.350F)),
            PartPose.offsetAndRotation(-2.700F, -6.400F, -4.050F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(5, 46).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(-0.197F, 0.202F, -0.150F)),
            PartPose.offsetAndRotation(-0.000F, -0.300F, -7.250F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(20, 46).addBox(-1.500F, -1.000F, -1.000F, 3.000F, 2.000F, 2.000F, new CubeDeformation(-0.194F, -0.097F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -0.800F, -8.400F, 0.0000F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(31, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.159F, 0.154F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, 0.359F, -0.074F, 0.1509F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(44, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.182F, 0.176F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, -0.035F, 1.752F, 0.2742F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(57, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.165F, 0.157F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, -0.642F, 3.521F, 0.3874F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(70, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.188F, 0.179F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, -1.438F, 5.214F, 0.4910F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(83, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.150F, 0.150F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -2.396F, 6.820F, 0.5851F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(96, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.173F, 0.171F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -3.495F, 8.336F, 0.6694F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(109, 46).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.156F, 0.153F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -4.710F, 9.759F, 0.7435F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(0, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.179F, 0.174F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -6.020F, 11.097F, 0.8068F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(13, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.162F, 0.156F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -7.406F, 12.357F, 0.8587F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(26, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.185F, 0.177F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -8.848F, 13.553F, 0.8982F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(39, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.168F, 0.159F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -10.328F, 14.701F, 0.9237F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(52, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.170F, 0.170F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -11.828F, 15.824F, 0.9326F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(65, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.153F, 0.151F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -13.326F, 16.950F, 0.9203F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(78, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.176F, 0.173F, -0.113F)),
            PartPose.offsetAndRotation(-0.000F, -14.793F, 18.114F, 0.8793F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(91, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.159F, 0.154F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, -16.185F, 19.366F, 0.7974F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(104, 53).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(-0.018F, -0.024F, -0.114F)),
            PartPose.offsetAndRotation(-0.000F, -17.427F, 20.760F, 0.6586F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
