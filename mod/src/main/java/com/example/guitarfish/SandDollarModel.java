package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SandDollarModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public SandDollarModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -1.000F, 99.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 900.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -0.500F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -8.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(15, 0).addBox(-5.000F, -0.500F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(38, 0).addBox(-6.000F, -0.500F, -0.500F, 12.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(65, 0).addBox(-3.000F, -0.500F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(80, 0).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(111, 0).addBox(-4.000F, -0.500F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(130, 0).addBox(-8.000F, -0.500F, -0.500F, 16.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(165, 0).addBox(-5.000F, -0.500F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(188, 0).addBox(-8.000F, -0.500F, -0.500F, 16.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(223, 0).addBox(-6.000F, -0.500F, -0.500F, 12.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 3).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(39, 3).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(70, 3).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.207F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(109, 3).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(140, 3).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(179, 3).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(210, 3).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(0, 6).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(31, 6).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(70, 6).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(101, 6).addBox(-9.000F, -0.500F, -0.500F, 18.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(140, 6).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(171, 6).addBox(-8.000F, -0.500F, -0.500F, 16.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(206, 6).addBox(-6.000F, -0.500F, -0.500F, 12.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(0, 9).addBox(-8.000F, -0.500F, -0.500F, 16.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(35, 9).addBox(-5.000F, -0.500F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(58, 9).addBox(-7.000F, -0.500F, -0.500F, 14.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.207F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(89, 9).addBox(-4.000F, -0.500F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(108, 9).addBox(-6.000F, -0.500F, -0.500F, 12.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(135, 9).addBox(-3.000F, -0.500F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.700F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(150, 9).addBox(-5.000F, -0.500F, -0.500F, 10.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(173, 9).addBox(-3.000F, -0.500F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.700F, 8.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
