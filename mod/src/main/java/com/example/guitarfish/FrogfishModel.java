package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FrogfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public FrogfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.220F, 1.920F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 1.920F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 1.920F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -3.500F, -3.500F, 6.000F, 7.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.100F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(27, 0).addBox(-3.000F, -2.000F, -1.500F, 6.000F, 4.000F, 3.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.600F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(46, 0).addBox(-3.000F, -1.000F, -1.500F, 6.000F, 2.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.600F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(65, 0).addBox(-2.500F, -0.500F, -1.000F, 5.000F, 1.000F, 2.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.100F, -6.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(80, 0).addBox(-2.000F, -2.500F, -1.000F, 4.000F, 5.000F, 2.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.120F, 1.080F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(93, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.120F, 0.660F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(98, 0).addBox(-0.500F, -2.500F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.120F, 1.660F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(103, 0).addBox(-0.500F, -3.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.120F, 0.740F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(108, 0).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.120F, 1.740F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(113, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.100F, -1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(124, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.100F, -1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(131, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.100F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(136, 0).addBox(-1.000F, -0.500F, -1.000F, 2.000F, 1.000F, 2.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.100F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(145, 0).addBox(-1.500F, -0.500F, -1.500F, 3.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(3.819F, -1.526F, -1.500F, 0.0000F, -0.0000F, 0.6109F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(158, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.000F, -0.500F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(169, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.467F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(3.030F, -5.100F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(174, 0).addBox(-1.500F, -0.500F, -1.500F, 3.000F, 1.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-3.819F, -1.526F, -1.500F, -0.0000F, -0.0000F, -0.6109F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(187, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -0.500F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.458F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-3.030F, -5.100F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.08F) * 0.04F;
        tail2.yRot = Mth.sin(age * 0.08F - 0.8F) * 0.07F;
        tail3.yRot = Mth.sin(age * 0.08F - 1.6F) * 0.1F;
    }
}
