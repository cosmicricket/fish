package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GoliathTigerfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GoliathTigerfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.033F, 1.454F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.945F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.072F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -3.000F, -4.500F, 4.000F, 6.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.207F, -2.043F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(27, 0).addBox(-1.500F, -2.500F, -2.500F, 3.000F, 5.000F, 5.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.174F, 3.503F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(44, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.674F, 2.558F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(55, 0).addBox(-2.000F, -2.500F, -2.000F, 4.000F, 5.000F, 4.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.207F, -8.543F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(72, 0).addBox(-1.500F, -1.000F, -1.000F, 3.000F, 2.000F, 2.000F, new CubeDeformation(0.112F, 0.156F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.357F, -11.793F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(83, 0).addBox(-1.500F, -1.000F, -1.000F, 3.000F, 2.000F, 2.000F, new CubeDeformation(-0.185F, -0.193F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.007F, -13.793F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(94, 0).addBox(-1.500F, -0.500F, -1.500F, 3.000F, 1.000F, 3.000F, new CubeDeformation(-0.082F, 0.159F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.770F, -11.792F, -0.2443F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(107, 0).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.100F, 0.250F, -0.275F)),
            PartPose.offsetAndRotation(0.000F, -4.557F, -10.718F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(114, 0).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.097F, 0.201F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -3.631F, 0.197F, -0.6981F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(123, 0).addBox(-0.500F, -1.000F, -1.500F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.144F, 0.103F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 2.954F, 2.164F, -0.7679F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(132, 0).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.091F, 0.104F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -3.115F, 1.143F, 0.6981F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(147, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.088F, 0.106F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 1.567F, 1.052F, -0.6632F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(160, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.235F, -0.018F, -0.225F)),
            PartPose.offsetAndRotation(1.400F, -4.832F, -14.068F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(165, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.232F, -0.016F, -0.225F)),
            PartPose.offsetAndRotation(1.400F, -4.832F, -12.768F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(170, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.025F, -0.225F)),
            PartPose.offsetAndRotation(1.400F, -4.832F, -11.468F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(175, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.247F, -0.024F, -0.225F)),
            PartPose.offsetAndRotation(1.400F, -3.832F, -12.868F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(180, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.244F, -0.022F, -0.225F)),
            PartPose.offsetAndRotation(1.400F, -4.182F, -11.568F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(185, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.191F, 0.204F, 0.200F)),
            PartPose.offsetAndRotation(2.757F, -3.804F, -4.627F, -0.4189F, 0.2793F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(196, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.188F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(1.300F, -1.389F, -2.036F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(205, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.445F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -6.307F, -9.043F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(210, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.442F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(2.040F, -6.307F, -10.043F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(215, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.025F, -0.225F)),
            PartPose.offsetAndRotation(-1.400F, -4.832F, -14.068F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q22",
            CubeListBuilder.create().texOffs(220, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.247F, -0.024F, -0.225F)),
            PartPose.offsetAndRotation(-1.400F, -4.832F, -12.768F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q23",
            CubeListBuilder.create().texOffs(225, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.244F, -0.022F, -0.225F)),
            PartPose.offsetAndRotation(-1.400F, -4.832F, -11.468F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q24",
            CubeListBuilder.create().texOffs(230, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.241F, -0.021F, -0.225F)),
            PartPose.offsetAndRotation(-1.400F, -3.832F, -12.868F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q25",
            CubeListBuilder.create().texOffs(235, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.238F, -0.019F, -0.225F)),
            PartPose.offsetAndRotation(-1.400F, -4.182F, -11.568F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q26",
            CubeListBuilder.create().texOffs(240, 0).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.185F, 0.207F, 0.200F)),
            PartPose.offsetAndRotation(-2.757F, -3.804F, -4.627F, -0.4189F, -0.2793F, 0.0000F));
        body.addOrReplaceChild("q27",
            CubeListBuilder.create().texOffs(0, 16).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.182F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-1.300F, -1.389F, -2.036F, -0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q28",
            CubeListBuilder.create().texOffs(9, 16).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.460F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -6.307F, -9.043F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q29",
            CubeListBuilder.create().texOffs(14, 16).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.457F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-2.040F, -6.307F, -10.043F, 0.0000F, -0.0000F, 0.0000F));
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
