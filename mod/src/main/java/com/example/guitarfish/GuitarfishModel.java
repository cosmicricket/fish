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
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 22.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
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
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 256).addBox(-2.000F, -1.000F, -11.000F, 4.000F, 2.000F, 22.000F, new CubeDeformation(0.150F, -0.250F, -0.186F)),
            PartPose.offsetAndRotation(4.228F, 0.496F, -9.553F, 0.0000F, 0.4424F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(53, 256).addBox(-4.500F, -1.000F, -3.000F, 9.000F, 2.000F, 6.000F, new CubeDeformation(0.000F, -0.250F, 0.250F)),
            PartPose.offsetAndRotation(6.000F, 0.492F, 1.250F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(84, 256).addBox(-2.000F, -1.000F, -11.000F, 4.000F, 2.000F, 22.000F, new CubeDeformation(0.150F, -0.250F, -0.186F)),
            PartPose.offsetAndRotation(-4.228F, 0.488F, -9.553F, -0.0000F, -0.4424F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(137, 256).addBox(-4.500F, -1.000F, -3.000F, 9.000F, 2.000F, 6.000F, new CubeDeformation(0.000F, -0.250F, 0.250F)),
            PartPose.offsetAndRotation(-6.000F, 0.484F, 1.250F, -0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(168, 256).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(-0.250F, -0.250F, -0.125F)),
            PartPose.offsetAndRotation(0.000F, 0.480F, -21.625F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(177, 256).addBox(-2.000F, -1.000F, -1.000F, 4.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, -0.250F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.476F, -19.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(190, 256).addBox(-2.000F, -1.000F, -1.000F, 4.000F, 2.000F, 2.000F, new CubeDeformation(0.100F, -0.250F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, 0.472F, -18.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(203, 256).addBox(-3.000F, -1.000F, -2.500F, 6.000F, 2.000F, 5.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.468F, -14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(226, 256).addBox(-4.500F, -1.000F, -2.000F, 9.000F, 2.000F, 4.000F, new CubeDeformation(0.100F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.464F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(0, 281).addBox(-6.500F, -1.000F, -2.500F, 13.000F, 2.000F, 5.000F, new CubeDeformation(-0.100F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.460F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(37, 281).addBox(-6.500F, -1.000F, -2.000F, 13.000F, 2.000F, 4.000F, new CubeDeformation(0.100F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.456F, -1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(72, 281).addBox(-4.500F, -1.000F, -1.500F, 9.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.452F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 512);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.15F) * 0.07F;
        tail2.yRot = Mth.sin(age * 0.15F - 0.8F) * 0.105F;
        tail3.yRot = Mth.sin(age * 0.15F - 1.6F) * 0.154F;
    }
}
