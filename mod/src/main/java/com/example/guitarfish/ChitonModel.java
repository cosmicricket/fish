package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ChitonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public ChitonModel(ModelPart root) {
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
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -1.000F, -1.000F, 9.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, -14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(23, 0).addBox(-6.500F, -1.000F, -1.000F, 13.000F, 2.000F, 2.000F, new CubeDeformation(0.003F, 0.102F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(54, 0).addBox(-7.500F, -1.000F, -2.000F, 15.000F, 2.000F, 4.000F, new CubeDeformation(0.006F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(93, 0).addBox(-8.000F, -1.000F, -7.000F, 16.000F, 2.000F, 14.000F, new CubeDeformation(0.009F, 0.105F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(154, 0).addBox(-7.500F, -1.000F, -2.000F, 15.000F, 2.000F, 4.000F, new CubeDeformation(0.012F, 0.106F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, 9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(193, 0).addBox(-6.500F, -1.000F, -1.000F, 13.000F, 2.000F, 2.000F, new CubeDeformation(0.015F, 0.108F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, 12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(224, 0).addBox(-4.500F, -1.000F, -1.000F, 9.000F, 2.000F, 2.000F, new CubeDeformation(0.018F, 0.109F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.100F, 14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(0, 17).addBox(-0.250F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(-0.250F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, -11.000F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(17, 17).addBox(-3.750F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(-0.247F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, -11.000F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(34, 17).addBox(-0.250F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.244F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, -7.800F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(53, 17).addBox(-4.750F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.241F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, -7.800F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(72, 17).addBox(-0.000F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, -4.600F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(91, 17).addBox(-5.000F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, 0.207F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, -4.600F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(110, 17).addBox(0.125F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.143F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, -1.400F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(129, 17).addBox(-5.125F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.125F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, -1.400F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(148, 17).addBox(0.125F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.128F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, 1.800F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(167, 17).addBox(-5.125F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.131F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, 1.800F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(186, 17).addBox(0.000F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.009F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, 5.000F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(205, 17).addBox(-5.000F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.800F, 5.000F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(224, 17).addBox(-0.250F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.235F, 0.207F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, 8.200F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(0, 23).addBox(-4.750F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.232F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, 8.200F, 0.1477F, 0.0535F, -0.3451F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(19, 23).addBox(-0.250F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(-0.250F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, 11.400F, 0.1477F, -0.0535F, 0.3451F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(36, 23).addBox(-3.750F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(-0.247F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.300F, 11.400F, 0.1477F, 0.0535F, -0.3451F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
