package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class AmberjackModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public AmberjackModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -4.344F, 1.414F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.808F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.959F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -3.000F, -4.500F, 4.000F, 6.000F, 9.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.667F, -2.140F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(27, 0).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(0.003F, 0.152F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.422F, 3.446F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(44, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.572F, 2.639F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(55, 0).addBox(-2.000F, -2.500F, -2.000F, 4.000F, 5.000F, 4.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.867F, -8.640F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(72, 0).addBox(-1.500F, -1.500F, -1.000F, 3.000F, 3.000F, 2.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.917F, -11.640F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(83, 0).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.015F, 0.008F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -4.917F, -13.390F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(92, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(-0.082F, -0.141F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.667F, -12.340F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(103, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.529F, 0.375F, -0.6981F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(110, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.147F, 0.001F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 2.409F, 2.068F, -0.7679F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(117, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.094F, 0.003F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.808F, 1.248F, 0.6981F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(130, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.091F, -0.045F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 1.523F, 0.979F, -0.6632F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(143, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.188F, 0.156F, 0.100F)),
            PartPose.offsetAndRotation(2.727F, -3.408F, -4.831F, -0.4189F, 0.2793F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(154, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, 0.158F, -0.100F)),
            PartPose.offsetAndRotation(1.300F, -1.293F, -2.691F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(163, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.442F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -5.517F, -9.740F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(168, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.460F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -5.517F, -10.740F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(173, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.197F, 0.152F, 0.100F)),
            PartPose.offsetAndRotation(-2.727F, -3.408F, -4.831F, -0.4189F, -0.2793F, -0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(184, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, 0.153F, -0.100F)),
            PartPose.offsetAndRotation(-1.300F, -1.293F, -2.691F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(193, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.451F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -5.517F, -9.740F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.448F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -5.517F, -10.740F, 0.0000F, -0.0000F, 0.0000F));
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
