package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class LumpsuckerModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public LumpsuckerModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -1.100F, 99.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 900.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -3.500F, -4.000F, 8.000F, 7.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(33, 0).addBox(-3.000F, -2.500F, -1.000F, 6.000F, 5.000F, 2.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.100F, -5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(50, 0).addBox(-3.000F, -2.500F, -1.000F, 6.000F, 5.000F, 2.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.600F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(67, 0).addBox(-1.500F, -1.500F, -1.000F, 3.000F, 3.000F, 2.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.600F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(78, 0).addBox(-3.000F, -0.500F, -3.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.600F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(103, 0).addBox(-3.000F, -0.500F, -3.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(0.015F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.800F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(128, 0).addBox(-1.500F, -0.500F, -2.000F, 3.000F, 1.000F, 4.000F, new CubeDeformation(0.018F, -0.291F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.320F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(143, 0).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, -3.000F, -6.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(150, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.600F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(155, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.600F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(160, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(4.100F, -6.600F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(165, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-4.100F, -6.600F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(170, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(4.100F, -5.600F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(175, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-4.100F, -5.600F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(180, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(4.100F, -3.600F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(185, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-4.100F, -3.600F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(190, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.600F, -4.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(195, 0).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.266F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(3.275F, -5.100F, -4.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(204, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.263F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(3.375F, -5.100F, -4.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(211, 0).addBox(-0.450F, -2.000F, 0.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(-0.285F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(4.200F, -3.100F, -1.500F, 0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(222, 0).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.257F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-3.275F, -5.100F, -4.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(231, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.275F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-3.375F, -5.100F, -4.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(238, 0).addBox(-0.550F, -2.000F, 0.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(-0.297F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-4.200F, -3.100F, -1.500F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(0, 16).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.194F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.700F, 3.000F, -0.4363F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(9, 16).addBox(-0.500F, -3.000F, -1.500F, 1.000F, 6.000F, 3.000F, new CubeDeformation(-0.191F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -5.100F, 9.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(18, 16).addBox(-0.500F, -1.000F, -1.500F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.188F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
