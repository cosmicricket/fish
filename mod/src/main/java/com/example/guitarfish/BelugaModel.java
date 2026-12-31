package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BelugaModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public BelugaModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 2.607F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -8.790F, 3.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -5.000F, -5.000F, 10.000F, 10.000F, 10.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.790F, -16.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(41, 0).addBox(-5.500F, -3.500F, -1.500F, 11.000F, 7.000F, 3.000F, new CubeDeformation(-0.097F, 0.152F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.940F, -22.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(70, 0).addBox(-5.500F, -1.500F, -2.500F, 11.000F, 3.000F, 5.000F, new CubeDeformation(-0.094F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.890F, -22.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(103, 0).addBox(-5.000F, -1.000F, -5.500F, 10.000F, 2.000F, 11.000F, new CubeDeformation(-0.191F, -0.195F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.890F, -17.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(146, 0).addBox(-6.500F, -6.500F, -7.500F, 13.000F, 13.000F, 15.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.790F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 29).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.257F, 0.009F, -0.250F)),
            PartPose.offsetAndRotation(5.225F, -10.790F, -16.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(11, 29).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.425F, 0.200F, 0.200F)),
            PartPose.offsetAndRotation(5.095F, -9.390F, -16.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(16, 29).addBox(-1.000F, -4.500F, -2.500F, 2.000F, 9.000F, 5.000F, new CubeDeformation(-0.197F, -0.248F, 0.250F)),
            PartPose.offsetAndRotation(8.895F, -4.683F, -8.337F, -0.3968F, -0.2932F, -0.6039F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(56, 29).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.266F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(-5.225F, -10.790F, -16.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(67, 29).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.413F, 0.206F, 0.200F)),
            PartPose.offsetAndRotation(-5.095F, -9.390F, -16.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(72, 29).addBox(-1.000F, -4.500F, -3.000F, 2.000F, 9.000F, 6.000F, new CubeDeformation(-0.185F, -0.242F, -0.250F)),
            PartPose.offsetAndRotation(-8.895F, -4.683F, -8.337F, -0.3968F, 0.2932F, 0.6039F));
        tail2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(203, 0).addBox(-5.000F, -4.500F, -5.500F, 10.000F, 9.000F, 11.000F, new CubeDeformation(0.015F, -0.243F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.750F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(31, 29).addBox(-4.000F, -0.500F, -2.000F, 8.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(4.334F, -0.100F, 3.426F, -0.0000F, -0.3840F, 0.0000F));
        tail3.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(89, 29).addBox(-4.000F, -0.500F, -2.000F, 8.000F, 1.000F, 4.000F, new CubeDeformation(0.018F, 0.109F, 0.000F)),
            PartPose.offsetAndRotation(-4.334F, -0.100F, 3.426F, 0.0000F, 0.3840F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.11F;
        tail1.xRot = Mth.sin(age * speed) * 0.06F;
        tail2.xRot = Mth.sin(age * speed - 0.9F) * 0.11F;
        tail3.xRot = Mth.sin(age * speed - 1.8F) * 0.18F;
    }
}
