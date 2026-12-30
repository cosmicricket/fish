package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class GilaMonsterLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -2.500F, -8.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-4.000F, 0.000F, -5.700F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(4.000F, 0.000F, -5.700F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-4.000F, 0.000F, 5.100F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(4.000F, 0.000F, 5.100F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, -2.800F, 7.000F));
        head.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -2.000F, -3.000F, 6.000F, 4.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.100F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(25, 0).addBox(-4.000F, -2.000F, -1.500F, 8.000F, 4.000F, 3.000F, new CubeDeformation(0.003F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -2.900F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(48, 0).addBox(-5.000F, -2.500F, -5.000F, 10.000F, 5.000F, 10.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -3.500F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(89, 0).addBox(-4.000F, -2.000F, -1.000F, 8.000F, 4.000F, 2.000F, new CubeDeformation(0.009F, 0.105F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -3.000F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(0, 16).addBox(-2.000F, -1.500F, -2.500F, 4.000F, 3.000F, 5.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.100F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(19, 16).addBox(-2.000F, -1.500F, -2.500F, 4.000F, 3.000F, 5.000F, new CubeDeformation(-0.185F, -0.093F, 0.100F)),
            PartPose.offsetAndRotation(-0.000F, -0.100F, 7.600F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(38, 16).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(0.118F, -0.091F, 0.200F)),
            PartPose.offsetAndRotation(1.900F, -1.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(53, 16).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, 0.150F, 0.200F)),
            PartPose.offsetAndRotation(4.400F, -0.650F, -1.800F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(68, 16).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(0.103F, -0.099F, 0.200F)),
            PartPose.offsetAndRotation(1.900F, -1.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(83, 16).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, 0.153F, 0.200F)),
            PartPose.offsetAndRotation(4.400F, -0.650F, 1.800F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(98, 16).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(0.109F, -0.096F, 0.200F)),
            PartPose.offsetAndRotation(-1.900F, -1.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(113, 16).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.188F, 0.156F, 0.200F)),
            PartPose.offsetAndRotation(-4.400F, -0.650F, -1.800F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(0, 25).addBox(-2.000F, -1.000F, -1.500F, 4.000F, 2.000F, 3.000F, new CubeDeformation(0.115F, -0.093F, 0.200F)),
            PartPose.offsetAndRotation(-1.900F, -1.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(15, 25).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.182F, 0.159F, 0.200F)),
            PartPose.offsetAndRotation(-4.400F, -0.650F, 1.800F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
