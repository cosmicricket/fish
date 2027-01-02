package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class GoldenGibbonLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -17.000F, -4.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-6.000F, -19.000F, -4.000F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(6.000F, -19.000F, -4.000F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-3.000F, -8.000F, 3.000F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(3.000F, -8.000F, 3.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -9.000F, -4.000F, 9.000F, 11.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.000F, 2.000F, 0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(33, 0).addBox(-3.500F, -7.000F, -4.500F, 7.000F, 8.000F, 1.000F, new CubeDeformation(-0.097F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.000F, 2.000F, 0.4189F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(50, 0).addBox(-1.600F, -1.000F, -2.000F, 4.000F, 11.000F, 4.000F, new CubeDeformation(-0.094F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.0000F, -0.0000F, -0.1396F));
        arm_l.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(67, 0).addBox(-2.200F, -0.600F, -2.100F, 4.000F, 9.000F, 4.000F, new CubeDeformation(-0.191F, 0.005F, -0.100F)),
            PartPose.offsetAndRotation(1.000F, 9.000F, -1.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(84, 0).addBox(-2.000F, -1.000F, -2.500F, 4.000F, 2.000F, 5.000F, new CubeDeformation(-0.163F, 0.031F, 0.025F)),
            PartPose.offsetAndRotation(0.800F, 18.000F, -1.900F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(103, 0).addBox(-1.800F, -1.000F, -2.000F, 4.000F, 6.000F, 5.000F, new CubeDeformation(-0.185F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.5236F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 19).addBox(-1.300F, -1.000F, -1.400F, 3.000F, 4.000F, 3.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, -0.3491F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(13, 19).addBox(-1.500F, -1.000F, -2.500F, 3.000F, 2.000F, 5.000F, new CubeDeformation(0.200F, -0.200F, 0.200F)),
            PartPose.offsetAndRotation(0.200F, 7.200F, -1.300F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(30, 19).addBox(-2.400F, -1.000F, -2.000F, 4.000F, 11.000F, 4.000F, new CubeDeformation(-0.097F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.0000F, -0.0000F, 0.1396F));
        arm_r.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(47, 19).addBox(-1.800F, -0.600F, -2.100F, 4.000F, 9.000F, 4.000F, new CubeDeformation(-0.194F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(-1.000F, 9.000F, -1.000F, -0.1047F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(64, 19).addBox(-2.000F, -1.000F, -2.500F, 4.000F, 2.000F, 5.000F, new CubeDeformation(-0.166F, 0.029F, 0.025F)),
            PartPose.offsetAndRotation(-0.800F, 18.000F, -1.900F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(83, 19).addBox(-2.200F, -1.000F, -2.000F, 4.000F, 6.000F, 5.000F, new CubeDeformation(-0.188F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.5236F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(102, 19).addBox(-1.700F, -1.000F, -1.400F, 3.000F, 4.000F, 3.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 4.000F, 0.000F, -0.3491F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(0, 35).addBox(-1.500F, -1.000F, -2.500F, 3.000F, 2.000F, 5.000F, new CubeDeformation(0.218F, -0.191F, 0.200F)),
            PartPose.offsetAndRotation(-0.200F, 7.200F, -1.300F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(17, 35).addBox(-4.000F, -4.000F, -4.000F, 8.000F, 8.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, -3.000F, -2.250F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(50, 35).addBox(-3.000F, -0.500F, -3.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(0.003F, 0.101F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -7.600F, -2.400F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
