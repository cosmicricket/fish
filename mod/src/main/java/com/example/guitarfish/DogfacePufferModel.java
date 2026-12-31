package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class DogfacePufferModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public DogfacePufferModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.292F, 6.062F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.041F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.368F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.500F, -1.000F, 5.000F, 5.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.276F, -14.790F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(15, 0).addBox(-4.000F, -3.500F, -1.500F, 8.000F, 7.000F, 3.000F, new CubeDeformation(0.003F, 0.151F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.926F, -12.040F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(38, 0).addBox(-5.500F, -4.500F, -2.500F, 11.000F, 9.000F, 5.000F, new CubeDeformation(-0.244F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.276F, -8.040F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(71, 0).addBox(-5.500F, -4.500F, -2.000F, 11.000F, 9.000F, 4.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.276F, -3.540F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(102, 0).addBox(-4.500F, -3.500F, -2.000F, 9.000F, 7.000F, 4.000F, new CubeDeformation(-0.238F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.276F, 0.460F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(129, 0).addBox(-3.000F, -2.500F, -2.000F, 6.000F, 5.000F, 4.000F, new CubeDeformation(-0.235F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.276F, 4.460F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(150, 0).addBox(-2.000F, -2.000F, -2.000F, 4.000F, 4.000F, 4.000F, new CubeDeformation(-0.232F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.265F, 2.398F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(167, 0).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.076F, -16.340F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(178, 0).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.197F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.676F, -16.340F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(189, 0).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.094F, -0.197F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -4.876F, -16.190F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(0.009F, 0.104F, 0.200F)),
            PartPose.offsetAndRotation(4.100F, -7.376F, -11.840F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(207, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.200F)),
            PartPose.offsetAndRotation(4.750F, -7.376F, -12.240F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(212, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.335F, 0.008F, -0.100F)),
            PartPose.offsetAndRotation(4.750F, -7.376F, -11.140F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(217, 0).addBox(-2.500F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.182F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(6.310F, -3.561F, -1.190F, -0.2601F, -0.8801F, 0.3324F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(236, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.000F, 0.100F, 0.200F)),
            PartPose.offsetAndRotation(-4.100F, -7.376F, -11.840F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(245, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.347F, 0.002F, 0.200F)),
            PartPose.offsetAndRotation(-4.750F, -7.376F, -12.240F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(250, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, -0.100F)),
            PartPose.offsetAndRotation(-4.750F, -7.376F, -11.140F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(0, 15).addBox(-2.500F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(-0.191F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(-6.310F, -3.561F, -1.190F, -0.2601F, 0.8801F, -0.3324F));
        tail3.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(19, 15).addBox(-0.500F, -2.500F, -2.500F, 1.000F, 5.000F, 5.000F, new CubeDeformation(-0.088F, -0.194F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -0.587F, 0.115F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(32, 15).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.085F, 0.008F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -11.373F, 1.771F, -0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(41, 15).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.082F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.082F, 2.326F, 0.5934F, -0.0000F, 0.0000F));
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
