package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FuguModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public FuguModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.202F, 6.332F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.221F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.518F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -2.000F, -1.000F, 4.000F, 4.000F, 2.000F, new CubeDeformation(0.250F, 0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.526F, -15.790F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(13, 0).addBox(-3.500F, -3.500F, -1.500F, 7.000F, 7.000F, 3.000F, new CubeDeformation(-0.247F, -0.249F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.026F, -13.290F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(34, 0).addBox(-4.000F, -4.000F, -2.500F, 8.000F, 8.000F, 5.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.026F, -9.290F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(61, 0).addBox(-4.000F, -3.500F, -2.500F, 8.000F, 7.000F, 5.000F, new CubeDeformation(0.009F, 0.105F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.176F, -4.290F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(88, 0).addBox(-3.000F, -3.000F, -2.500F, 6.000F, 6.000F, 5.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.276F, 0.710F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(111, 0).addBox(-2.000F, -2.500F, -2.000F, 4.000F, 5.000F, 4.000F, new CubeDeformation(0.015F, -0.243F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.026F, 5.210F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(128, 0).addBox(-1.000F, -1.500F, -2.000F, 2.000F, 3.000F, 4.000F, new CubeDeformation(0.218F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.325F, 2.878F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(141, 0).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.076F, -17.090F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(152, 0).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.197F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.676F, -17.090F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(163, 0).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.094F, -0.197F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -4.876F, -16.940F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(172, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(0.009F, 0.104F, 0.200F)),
            PartPose.offsetAndRotation(3.300F, -7.376F, -12.690F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(181, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.200F)),
            PartPose.offsetAndRotation(3.950F, -7.376F, -13.090F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(186, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.335F, 0.008F, -0.100F)),
            PartPose.offsetAndRotation(3.950F, -7.376F, -11.990F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(191, 0).addBox(-2.500F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.182F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(4.810F, -3.561F, -4.440F, -0.2601F, -0.8801F, 0.3324F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(210, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(0.000F, 0.100F, 0.200F)),
            PartPose.offsetAndRotation(-3.300F, -7.376F, -12.690F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(219, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.347F, 0.002F, 0.200F)),
            PartPose.offsetAndRotation(-3.950F, -7.376F, -13.090F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(224, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(-3.950F, -7.376F, -11.990F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(229, 0).addBox(-2.500F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.191F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(-4.810F, -3.561F, -4.440F, -0.2601F, 0.8801F, -0.3324F));
        tail3.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(0, 14).addBox(-0.500F, -2.500F, -2.500F, 1.000F, 5.000F, 5.000F, new CubeDeformation(-0.088F, -0.194F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -0.677F, 0.265F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(13, 14).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.085F, 0.008F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -11.173F, 0.521F, -0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(22, 14).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.082F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.082F, 1.076F, 0.5934F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.25F) * 0.04F;
        tail2.yRot = Mth.sin(age * 0.25F - 0.8F) * 0.1F;
        tail3.yRot = Mth.sin(age * 0.25F - 1.6F) * 0.2F;
    }
}
