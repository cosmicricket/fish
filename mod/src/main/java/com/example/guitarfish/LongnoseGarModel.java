package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class LongnoseGarModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public LongnoseGarModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -2.827F, 0.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 5.400F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.800F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.500F, -2.000F, -4.000F, 3.000F, 4.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.283F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(23, 0).addBox(-1.500F, -2.000F, -4.000F, 3.000F, 4.000F, 8.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.456F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(46, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.456F, 4.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(57, 0).addBox(-1.500F, -1.500F, -1.500F, 3.000F, 3.000F, 3.000F, new CubeDeformation(-0.241F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.283F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(70, 0).addBox(-1.000F, -1.000F, -2.000F, 2.000F, 2.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.283F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(83, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.475F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-0.010F, -0.456F, 1.300F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(88, 0).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.472F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.010F, -0.456F, 3.300F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(97, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.490F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.010F, -2.956F, 0.600F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(108, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.487F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.010F, 2.044F, 0.600F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(119, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.484F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.010F, 2.044F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(128, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.481F, -0.246F, 0.000F)),
            PartPose.offsetAndRotation(1.560F, -1.279F, -5.825F, 0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(133, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.453F, -0.219F, 0.025F)),
            PartPose.offsetAndRotation(1.560F, -1.279F, -4.625F, 0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(138, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.455F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(1.280F, -3.283F, -10.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(143, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.472F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(-1.560F, -1.279F, -5.825F, 0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(148, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.490F, 0.250F, 0.000F)),
            PartPose.offsetAndRotation(-1.560F, -1.279F, -4.625F, 0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(153, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.467F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-1.280F, -3.283F, -10.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.1F) * 0.05F;
        tail2.yRot = Mth.sin(age * 0.1F - 0.8F) * 0.08F;
        tail3.yRot = Mth.sin(age * 0.1F - 1.6F) * 0.12F;
    }
}
