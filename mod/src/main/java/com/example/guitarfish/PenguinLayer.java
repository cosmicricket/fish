package com.example.guitarfish;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class PenguinLayer {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.000F, -5.400F, -0.500F));
        PartDefinition arm_r = body.addOrReplaceChild("arm_r", CubeListBuilder.create(), PartPose.offset(-1.900F, -5.200F, 0.100F));
        PartDefinition arm_l = body.addOrReplaceChild("arm_l", CubeListBuilder.create(), PartPose.offset(1.900F, -5.200F, 0.100F));
        PartDefinition leg_r = body.addOrReplaceChild("leg_r", CubeListBuilder.create(), PartPose.offset(-0.950F, -1.000F, -0.600F));
        PartDefinition leg_l = body.addOrReplaceChild("leg_l", CubeListBuilder.create(), PartPose.offset(0.950F, -1.000F, -0.600F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.000F, -1.200F, 1.500F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -3.100F, -1.400F, 4.000F, 3.000F, 3.000F, new CubeDeformation(0.000F, 0.100F, 0.200F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 0.000F, 0.1047F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(15, 0).addBox(-1.500F, -2.100F, -1.650F, 3.000F, 2.000F, 3.000F, new CubeDeformation(0.153F, 0.102F, -0.050F)),
            PartPose.offsetAndRotation(-0.000F, -3.400F, 0.000F, 0.1571F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(28, 0).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, -0.147F, -0.050F)),
            PartPose.offsetAndRotation(-0.000F, -1.150F, -0.100F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(41, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.041F, -0.170F, 0.125F)),
            PartPose.offsetAndRotation(-0.000F, -0.725F, -2.125F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(46, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.428F, -0.119F, -0.125F)),
            PartPose.offsetAndRotation(1.560F, -1.325F, -0.475F, 0.0000F, -0.0000F, 0.0000F));
        arm_l.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(51, 0).addBox(-0.325F, 0.100F, -0.900F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.260F, 0.208F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.1366F, -0.0289F, -0.2075F));
        arm_l.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(58, 0).addBox(-0.065F, 0.100F, -1.040F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.447F, 0.209F, -0.340F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.1366F, -0.0289F, -0.2075F));
        leg_l.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(63, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.150F, -0.225F, 0.050F)),
            PartPose.offsetAndRotation(0.050F, 0.725F, -0.550F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(70, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.053F, -0.324F, -0.325F)),
            PartPose.offsetAndRotation(0.050F, 0.825F, -1.725F, 0.0000F, -0.0000F, 0.0000F));
        leg_l.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(75, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.194F, -0.197F, -0.100F)),
            PartPose.offsetAndRotation(-0.050F, 0.250F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        head.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(80, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.431F, -0.120F, -0.125F)),
            PartPose.offsetAndRotation(-1.560F, -1.325F, -0.475F, 0.0000F, -0.0000F, 0.0000F));
        arm_r.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(85, 0).addBox(-0.675F, 0.100F, -0.900F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.263F, 0.206F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.1366F, 0.0289F, 0.2075F));
        arm_r.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(92, 0).addBox(-0.935F, 0.100F, -1.040F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.450F, 0.208F, -0.340F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, -0.1366F, 0.0289F, 0.2075F));
        leg_r.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(97, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.168F, -0.216F, 0.050F)),
            PartPose.offsetAndRotation(-0.050F, 0.725F, -0.550F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(104, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.050F, -0.325F, -0.325F)),
            PartPose.offsetAndRotation(-0.050F, 0.825F, -1.725F, 0.0000F, -0.0000F, 0.0000F));
        leg_r.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(109, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.197F, -0.199F, -0.100F)),
            PartPose.offsetAndRotation(0.050F, 0.250F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        tail.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(114, 0).addBox(-1.000F, -0.500F, -0.250F, 2.000F, 1.000F, 2.000F, new CubeDeformation(-0.094F, -0.097F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 0.000F, -0.3840F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
