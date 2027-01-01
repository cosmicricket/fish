package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// the lumpsucker's shape with horns and fins set back
public class BoxfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public BoxfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -4.680F, 0.653F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 1.698F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 1.567F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -3.500F, -1.500F, 6.000F, 7.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.900F, -2.970F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(19, 0).addBox(-2.000F, -0.500F, -1.000F, 4.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.900F, -2.470F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(32, 0).addBox(-2.500F, -2.500F, -1.000F, 5.000F, 5.000F, 2.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.900F, -5.470F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(47, 0).addBox(-2.500F, -3.000F, -0.500F, 5.000F, 6.000F, 1.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.400F, -0.970F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(60, 0).addBox(-2.000F, -2.500F, -0.500F, 4.000F, 5.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.900F, 0.030F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(71, 0).addBox(-2.000F, -2.000F, -0.500F, 4.000F, 4.000F, 1.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.780F, 0.377F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(82, 0).addBox(-1.500F, -1.500F, -0.500F, 3.000F, 3.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.780F, 1.377F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(91, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.780F, 0.679F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(98, 0).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.198F, -0.470F)),
            PartPose.offsetAndRotation(0.000F, -3.700F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(105, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.780F, 0.112F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(110, 0).addBox(-0.500F, -2.500F, -1.000F, 1.000F, 5.000F, 2.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.780F, 1.612F, 0.0000F, -0.0000F, 0.0000F));
        
        
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(133, 0).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, -0.291F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.200F, -2.970F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(148, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(-0.000F, -0.000F, 0.000F)),
            PartPose.offsetAndRotation(3.433F, -1.650F, -0.970F, 0.0000F, -0.0000F, 0.5236F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(159, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.467F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(2.530F, -4.900F, -4.970F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(164, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-3.433F, -1.650F, -0.970F, -0.0000F, -0.0000F, -0.5236F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(175, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.461F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-2.530F, -4.900F, -4.970F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("dorsal",
            CubeListBuilder.create().texOffs(186, 0).addBox(0F, -3F, 0F, 0F, 3F, 3F),
            PartPose.offsetAndRotation(0F, -5.9F, -0.6F, 0F, 0F, 0F));
        body.addOrReplaceChild("anal",
            CubeListBuilder.create().texOffs(198, 0).addBox(0F, 0F, 0F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0F, -1.6F, -0.6F, 0F, 0F, 0F));
        body.addOrReplaceChild("horn_l",
            CubeListBuilder.create().texOffs(210, 0).addBox(-0.5F, -2F, -0.5F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(2F, -7.4F, -4F, 0F, 0F, 0F));
        body.addOrReplaceChild("horn_r",
            CubeListBuilder.create().texOffs(215, 0).addBox(-0.5F, -2F, -0.5F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(-2F, -7.4F, -4F, 0F, 0F, 0F));
        body.addOrReplaceChild("knob",
            CubeListBuilder.create().texOffs(220, 0).addBox(-0.5F, -1F, -0.5F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(0F, -8.4F, -2.5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.3F) * 0.05F;
        tail2.yRot = Mth.sin(age * 0.3F - 0.8F) * 0.12F;
        tail3.yRot = Mth.sin(age * 0.3F - 1.6F) * 0.2F;
    }
}
