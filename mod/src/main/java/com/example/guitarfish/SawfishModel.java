package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SawfishModel extends HierarchicalModel<Bowmouth> {
    private final ModelPart root, tail1, tail2, tail3;

    public SawfishModel(ModelPart root) {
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
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -0.500F, -9.000F, 5.000F, 1.000F, 18.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.500F, -25.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(47, 0).addBox(-5.000F, -0.500F, -8.500F, 10.000F, 1.000F, 17.000F, new CubeDeformation(0.000F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.500F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(102, 0).addBox(-6.000F, -2.000F, -9.000F, 12.000F, 4.000F, 18.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 23).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.260F, 0.500F, -1.742F, -0.0000F, -0.6500F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(45, 23).addBox(-7.500F, -0.500F, -3.500F, 15.000F, 1.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.260F, 0.500F, -1.742F, 0.0000F, 0.6500F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(90, 23).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(4.178F, 0.700F, 14.408F, -0.0000F, -0.6500F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(119, 23).addBox(-5.000F, -0.500F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-4.178F, 0.700F, 14.408F, 0.0000F, 0.6500F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(185, 23).addBox(-2.500F, -1.000F, -1.500F, 5.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, -14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(202, 23).addBox(-3.000F, -1.000F, -2.000F, 6.000F, 2.000F, 4.000F, new CubeDeformation(0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.020F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(223, 23).addBox(-5.000F, -1.500F, -1.500F, 10.000F, 3.000F, 3.000F, new CubeDeformation(-0.100F, 0.000F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, -7.400F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(0, 42).addBox(-2.000F, -1.000F, -8.000F, 4.000F, 2.000F, 16.000F, new CubeDeformation(-0.100F, -0.030F, -0.049F)),
            PartPose.offsetAndRotation(-2.373F, 0.000F, -13.326F, -0.0000F, -0.2251F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(41, 42).addBox(-2.000F, -1.000F, -8.000F, 4.000F, 2.000F, 16.000F, new CubeDeformation(-0.100F, -0.030F, -0.049F)),
            PartPose.offsetAndRotation(2.373F, 0.000F, -13.326F, 0.0000F, 0.2251F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(82, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.020F, -0.000F)),
            PartPose.offsetAndRotation(-4.649F, -0.500F, -11.900F, -0.0000F, -0.2251F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(87, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.020F, -0.000F)),
            PartPose.offsetAndRotation(-4.878F, -0.500F, -10.900F, -0.0000F, -0.2251F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(92, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.020F, -0.000F)),
            PartPose.offsetAndRotation(4.649F, -0.500F, -11.900F, 0.0000F, 0.2251F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(97, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.250F, -0.020F, -0.000F)),
            PartPose.offsetAndRotation(4.878F, -0.500F, -10.900F, 0.0000F, 0.2251F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(125, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(-6.020F, -0.350F, -5.550F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(130, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(-6.020F, -0.350F, -3.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(135, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(-6.020F, -0.350F, -2.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(140, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(6.020F, -0.350F, -5.550F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(145, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(6.020F, -0.350F, -3.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(150, 42).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.380F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(6.020F, -0.350F, -2.350F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(163, 0).addBox(-4.000F, -2.000F, -4.000F, 8.000F, 4.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 9.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(148, 23).addBox(-1.000F, -5.000F, -2.500F, 2.000F, 10.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.824F, 11.221F, -0.7000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(196, 0).addBox(-3.000F, -1.500F, -3.500F, 6.000F, 3.000F, 7.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, 8.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(163, 23).addBox(-1.000F, -2.000F, -1.000F, 2.000F, 4.000F, 2.000F, new CubeDeformation(-0.200F, 0.200F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -2.983F, 9.417F, -0.7000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(223, 0).addBox(-1.500F, -1.000F, -1.500F, 3.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.500F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(172, 23).addBox(-1.000F, -7.000F, -2.000F, 2.000F, 14.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.420F, 11.259F, -0.8500F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(102, 42).addBox(-1.000F, -1.000F, -4.500F, 2.000F, 2.000F, 9.000F, new CubeDeformation(0.000F, 0.200F, -0.155F)),
            PartPose.offsetAndRotation(0.000F, -0.875F, 10.300F, -0.1443F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Bowmouth e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
