package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuitarfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GuitarfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 22.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.500F, -20.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(15, 0).addBox(-2.000F, -1.000F, -2.000F, 4.000F, 2.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, -16.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(32, 0).addBox(-3.000F, -1.500F, -3.000F, 6.000F, 3.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(57, 0).addBox(-4.000F, -2.000F, -4.000F, 8.000F, 4.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(90, 0).addBox(-4.000F, -2.500F, -3.500F, 8.000F, 5.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(177, 0).addBox(-5.000F, -0.500F, -2.500F, 10.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(2.102F, 0.600F, 12.404F, -0.0000F, -0.8500F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(208, 0).addBox(-5.000F, -0.500F, -2.500F, 10.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-2.102F, 0.600F, 12.404F, 0.0000F, 0.8500F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(24, 14).addBox(-0.500F, -0.500F, -12.500F, 1.000F, 1.000F, 25.000F, new CubeDeformation(0.100F, 0.000F, -0.210F)),
            PartPose.offsetAndRotation(5.306F, 0.480F, -10.411F, 0.0000F, 0.4150F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(77, 14).addBox(-0.500F, -0.500F, -12.500F, 1.000F, 1.000F, 25.000F, new CubeDeformation(0.100F, 0.000F, -0.210F)),
            PartPose.offsetAndRotation(-5.306F, 0.480F, -10.411F, -0.0000F, -0.4150F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(130, 14).addBox(-1.500F, -0.500F, -10.000F, 3.000F, 1.000F, 20.000F, new CubeDeformation(0.000F, 0.000F, 0.050F)),
            PartPose.offsetAndRotation(5.379F, 0.500F, -7.998F, 0.0000F, 0.4150F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(177, 14).addBox(-1.500F, -0.500F, -10.000F, 3.000F, 1.000F, 20.000F, new CubeDeformation(0.000F, 0.000F, 0.050F)),
            PartPose.offsetAndRotation(-5.379F, 0.500F, -7.998F, -0.0000F, -0.4150F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(224, 14).addBox(-3.000F, -0.500F, -3.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.470F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(0, 41).addBox(-5.500F, -0.500F, -3.000F, 11.000F, 1.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.460F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(35, 41).addBox(-8.000F, -0.500F, -2.500F, 16.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.450F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(78, 41).addBox(-6.500F, -0.500F, -1.000F, 13.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.490F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(109, 41).addBox(-4.000F, -0.500F, -1.000F, 8.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, 0.470F, 4.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(130, 41).addBox(-1.500F, -0.500F, -5.500F, 3.000F, 1.000F, 11.000F, new CubeDeformation(0.000F, 0.000F, -0.195F)),
            PartPose.offsetAndRotation(6.125F, 0.440F, 3.155F, -0.0000F, -0.7720F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(159, 41).addBox(-1.500F, -0.500F, -5.500F, 3.000F, 1.000F, 11.000F, new CubeDeformation(0.000F, 0.000F, -0.195F)),
            PartPose.offsetAndRotation(-6.125F, 0.440F, 3.155F, 0.0000F, 0.7720F, 0.0000F));
        tail1.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(121, 0).addBox(-3.000F, -2.000F, -4.500F, 6.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(239, 0).addBox(-1.000F, -3.500F, -2.000F, 2.000F, 7.000F, 4.000F, new CubeDeformation(-0.100F, -0.145F, -0.111F)),
            PartPose.offsetAndRotation(0.000F, -3.478F, 6.261F, -0.6609F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(152, 0).addBox(-2.000F, -1.500F, -4.000F, 4.000F, 3.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 14).addBox(-1.000F, -2.500F, -1.500F, 2.000F, 5.000F, 3.000F, new CubeDeformation(-0.150F, 0.197F, -0.124F)),
            PartPose.offsetAndRotation(0.000F, -2.758F, 4.855F, -0.6427F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(11, 14).addBox(-1.000F, -6.500F, -2.000F, 2.000F, 13.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.090F, 5.883F, -0.8500F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(188, 41).addBox(-1.000F, -1.000F, -4.500F, 2.000F, 2.000F, 9.000F, new CubeDeformation(0.000F, 0.100F, -0.127F)),
            PartPose.offsetAndRotation(0.000F, -0.650F, 3.150F, -0.1031F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
