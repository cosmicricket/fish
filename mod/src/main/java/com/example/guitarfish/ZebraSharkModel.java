package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ZebraSharkModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public ZebraSharkModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
        this.tail3 = root.getChild("body").getChild("tail1").getChild("tail2").getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.596F, -3.091F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.273F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.655F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -4.000F, -4.000F, 9.000F, 8.000F, 8.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.483F, -21.159F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(35, 0).addBox(-4.000F, -3.500F, -5.500F, 8.000F, 7.000F, 11.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.233F, -11.659F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(74, 0).addBox(-3.000F, -3.000F, -4.500F, 6.000F, 6.000F, 9.000F, new CubeDeformation(0.006F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.963F, 1.432F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(105, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 4.000F, 6.000F, new CubeDeformation(0.009F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.763F, 8.932F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(126, 0).addBox(-1.500F, -1.500F, -2.000F, 3.000F, 3.000F, 4.000F, new CubeDeformation(-0.238F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.663F, 4.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(141, 0).addBox(-4.000F, -2.500F, -2.000F, 8.000F, 5.000F, 4.000F, new CubeDeformation(0.015F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.433F, -27.159F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(166, 0).addBox(-3.000F, -2.000F, -1.000F, 6.000F, 4.000F, 2.000F, new CubeDeformation(0.018F, -0.191F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -4.533F, -29.959F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(183, 0).addBox(-4.000F, -1.000F, -2.500F, 8.000F, 2.000F, 5.000F, new CubeDeformation(-0.100F, -0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.485F, -26.509F, 0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(210, 0).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.324F, -0.400F)),
            PartPose.offsetAndRotation(0.000F, -4.308F, -30.809F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(217, 0).addBox(-1.000F, -0.500F, -7.500F, 2.000F, 1.000F, 15.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.033F, -13.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(0, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.451F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(4.540F, -7.033F, -24.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q11",
            CubeListBuilder.create().texOffs(5, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.448F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(4.540F, -7.033F, -23.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q12",
            CubeListBuilder.create().texOffs(10, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.445F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-4.540F, -7.033F, -24.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q13",
            CubeListBuilder.create().texOffs(15, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.442F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-4.540F, -7.033F, -23.659F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q14",
            CubeListBuilder.create().texOffs(20, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.470F, -0.100F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -6.133F, -21.334F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q15",
            CubeListBuilder.create().texOffs(25, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.467F, -0.223F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -6.008F, -20.034F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q16",
            CubeListBuilder.create().texOffs(30, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.464F, 0.153F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -5.883F, -18.734F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q17",
            CubeListBuilder.create().texOffs(35, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.461F, 0.030F, -0.275F)),
            PartPose.offsetAndRotation(4.530F, -5.758F, -17.434F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q18",
            CubeListBuilder.create().texOffs(40, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.458F, -0.094F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -6.133F, -21.334F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q19",
            CubeListBuilder.create().texOffs(45, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.455F, -0.217F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -6.008F, -20.034F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q20",
            CubeListBuilder.create().texOffs(50, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.452F, 0.159F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -5.883F, -18.734F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q21",
            CubeListBuilder.create().texOffs(55, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.470F, 0.025F, -0.275F)),
            PartPose.offsetAndRotation(-4.530F, -5.758F, -17.434F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q22",
            CubeListBuilder.create().texOffs(60, 19).addBox(-4.000F, -0.500F, -2.500F, 8.000F, 1.000F, 5.000F, new CubeDeformation(-0.247F, 0.002F, -0.000F)),
            PartPose.offsetAndRotation(6.534F, -2.308F, -14.076F, -0.3028F, -0.4768F, 0.5977F));
        body.addOrReplaceChild("q23",
            CubeListBuilder.create().texOffs(87, 19).addBox(-4.000F, -0.500F, -2.500F, 8.000F, 1.000F, 5.000F, new CubeDeformation(-0.244F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-6.534F, -2.308F, -14.076F, -0.3028F, 0.4768F, -0.5977F));
        tail1.addOrReplaceChild("q24",
            CubeListBuilder.create().texOffs(114, 19).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.091F, -0.045F, 0.000F)),
            PartPose.offsetAndRotation(4.073F, 3.708F, 2.211F, -0.3859F, -0.5090F, 0.6950F));
        tail1.addOrReplaceChild("q25",
            CubeListBuilder.create().texOffs(129, 19).addBox(-2.000F, -0.500F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.088F, -0.044F, 0.000F)),
            PartPose.offsetAndRotation(-4.073F, 3.708F, 2.211F, -0.3859F, 0.5090F, -0.6950F));
        body.addOrReplaceChild("q26",
            CubeListBuilder.create().texOffs(144, 19).addBox(-0.500F, -3.000F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(0.015F, 0.007F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -10.924F, -9.301F, -0.7330F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q27",
            CubeListBuilder.create().texOffs(155, 19).addBox(-0.500F, -2.000F, -1.500F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.032F, 0.109F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.543F, 3.517F, -0.7330F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("q28",
            CubeListBuilder.create().texOffs(164, 19).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.100F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.011F, 6.806F, -0.7679F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q29",
            CubeListBuilder.create().texOffs(173, 19).addBox(-0.500F, -1.500F, -9.500F, 1.000F, 3.000F, 19.000F, new CubeDeformation(0.203F, 0.101F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.625F, 6.458F, 0.1047F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("q30",
            CubeListBuilder.create().texOffs(214, 19).addBox(-0.500F, -1.000F, -5.500F, 1.000F, 2.000F, 11.000F, new CubeDeformation(0.006F, 0.003F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.346F, 4.456F, -0.0698F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.09F) * 0.07F;
        tail2.yRot = Mth.sin(age * 0.09F - 0.8F) * 0.11F;
        tail3.yRot = Mth.sin(age * 0.09F - 1.6F) * 0.17F;
    }
}
