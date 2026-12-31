package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CobiaModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public CobiaModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -4.985F, 1.444F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.908F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.042F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -2.500F, -4.500F, 4.000F, 5.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.523F, -1.935F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(27, 0).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.463F, 3.621F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(44, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.463F, 2.713F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(55, 0).addBox(-2.000F, -2.000F, -2.000F, 4.000F, 4.000F, 4.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.523F, -8.435F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(72, 0).addBox(-2.000F, -1.500F, -1.000F, 4.000F, 3.000F, 2.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.523F, -11.435F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(85, 0).addBox(-2.000F, -0.500F, -1.000F, 4.000F, 1.000F, 2.000F, new CubeDeformation(-0.235F, 0.107F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.023F, -13.185F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(98, 0).addBox(-2.000F, -0.500F, -1.000F, 4.000F, 1.000F, 2.000F, new CubeDeformation(-0.232F, 0.109F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.523F, -13.435F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(111, 0).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, -0.250F, -0.450F)),
            PartPose.offsetAndRotation(0.000F, -4.273F, -12.435F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(120, 0).addBox(-0.500F, -3.000F, -1.500F, 1.000F, 6.000F, 3.000F, new CubeDeformation(-0.097F, 0.002F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.929F, 0.589F, -0.6632F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(129, 0).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.144F, 0.053F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.670F, 3.598F, -0.0873F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(142, 0).addBox(-0.500F, -1.000F, -2.000F, 1.000F, 2.000F, 4.000F, new CubeDeformation(-0.141F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.892F, 3.720F, 0.1745F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(153, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.088F, 0.106F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -1.778F, 1.237F, 0.6632F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(166, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.085F, 0.008F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, 2.476F, 0.914F, -0.6283F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(179, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.232F, -0.191F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -7.072F, -5.072F, -0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(184, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.250F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -7.072F, -3.272F, -0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(189, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.247F, -0.198F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -7.072F, -1.472F, -0.6981F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(194, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.194F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(2.844F, -3.188F, -4.217F, -0.4189F, 0.2793F, -0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(207, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.191F, 0.205F, 0.000F)),
            PartPose.offsetAndRotation(1.300F, -1.389F, -2.375F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(216, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.448F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -5.123F, -10.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(221, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.445F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -5.123F, -11.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(226, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.182F, -0.191F, -0.000F)),
            PartPose.offsetAndRotation(-2.844F, -3.188F, -4.217F, -0.4189F, -0.2793F, 0.0000F));
        body.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(239, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, 0.200F, -0.000F)),
            PartPose.offsetAndRotation(-1.300F, -1.389F, -2.375F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q22",
            CubeListBuilder.create().texOffs(248, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.457F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -5.123F, -10.935F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q23",
            CubeListBuilder.create().texOffs(0, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.454F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -5.123F, -11.935F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.12F) * 0.06F;
        tail2.yRot = Mth.sin(age * 0.12F - 0.8F) * 0.1F;
        tail3.yRot = Mth.sin(age * 0.12F - 1.6F) * 0.15F;
    }
}
