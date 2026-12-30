package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BowmouthModel extends HierarchicalModel<Bowmouth> {
    private final ModelPart root, tail1, tail2, tail3;

    public BowmouthModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 22.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 1.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -1.000F, -1.000F, 6.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, -14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(17, 0).addBox(-4.000F, -1.500F, -1.000F, 8.000F, 3.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(38, 0).addBox(-5.000F, -2.000F, -1.500F, 10.000F, 4.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(65, 0).addBox(-5.000F, -2.500F, -1.500F, 10.000F, 5.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(92, 0).addBox(-5.000F, -3.000F, -3.000F, 10.000F, 6.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.000F, -2.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(125, 0).addBox(-7.000F, -0.500F, -3.500F, 14.000F, 1.000F, 7.000F, new CubeDeformation(0.000F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.300F, -12.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(168, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.225F, 0.125F)),
            PartPose.offsetAndRotation(-4.700F, -3.425F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(175, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.050F, -0.225F, 0.125F)),
            PartPose.offsetAndRotation(4.700F, -3.425F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(182, 0).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.500F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(15, 13).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(-0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.260F, 0.300F, -3.885F, -0.0000F, -0.6500F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(60, 13).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.260F, 0.300F, -3.885F, 0.0000F, 0.6500F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(105, 13).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(4.178F, 0.600F, 5.408F, -0.0000F, -0.6500F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(134, 13).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-4.178F, 0.600F, 5.408F, 0.0000F, 0.6500F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(204, 13).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.150F, -1.700F, -9.900F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(209, 13).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.150F, -1.700F, -8.900F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(214, 13).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.150F, -1.700F, -9.900F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(219, 13).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.150F, -1.700F, -8.900F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(197, 0).addBox(-3.500F, -2.500F, -3.000F, 7.000F, 5.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(163, 13).addBox(-1.000F, -5.000F, -2.500F, 2.000F, 10.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.824F, 6.221F, -0.7000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(224, 0).addBox(-2.500F, -2.000F, -3.500F, 5.000F, 4.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(178, 13).addBox(-1.000F, -4.000F, -2.000F, 2.000F, 8.000F, 4.000F, new CubeDeformation(0.000F, -0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.559F, 6.577F, -0.7000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 13).addBox(-1.500F, -1.500F, -2.000F, 3.000F, 3.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(191, 13).addBox(-1.000F, -6.500F, -2.000F, 2.000F, 13.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.290F, 6.883F, -0.8500F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(224, 13).addBox(-1.000F, -1.000F, -4.000F, 2.000F, 2.000F, 8.000F, new CubeDeformation(0.000F, -0.050F, 0.079F)),
            PartPose.offsetAndRotation(0.000F, -0.300F, 6.500F, -0.1974F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Bowmouth e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
