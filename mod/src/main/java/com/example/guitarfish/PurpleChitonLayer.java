package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class PurpleChitonLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -1.000F, -1.000F, 8.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-6.000F, -1.000F, -7.000F, 12.000F, 2.000F, 14.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(74, 0).addBox(-4.000F, -1.000F, -1.000F, 8.000F, 2.000F, 2.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, 8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(95, 0).addBox(-3.000F, -1.000F, -1.500F, 6.000F, 2.000F, 3.000F, new CubeDeformation(0.009F, 0.004F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.000F, -6.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(0, 17).addBox(-4.000F, -1.500F, -1.500F, 8.000F, 3.000F, 3.000F, new CubeDeformation(0.012F, -0.244F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.250F, -3.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(23, 17).addBox(-4.000F, -1.500F, -1.500F, 8.000F, 3.000F, 3.000F, new CubeDeformation(0.015F, 0.008F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.500F, -1.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(46, 17).addBox(-4.000F, -1.500F, -1.500F, 8.000F, 3.000F, 3.000F, new CubeDeformation(0.018F, 0.009F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.500F, 1.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(69, 17).addBox(-4.000F, -1.000F, -1.500F, 8.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, 0.250F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.250F, 3.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(92, 17).addBox(-3.000F, -1.000F, -1.500F, 6.000F, 2.000F, 3.000F, new CubeDeformation(0.003F, 0.002F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -2.000F, 6.300F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
