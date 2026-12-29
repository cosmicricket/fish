package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PortJacksonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public PortJacksonModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -7.412F, 10.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -2.000F, -1.000F, 8.000F, 4.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -5.412F, -18.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-4.500F, -3.000F, -1.500F, 9.000F, 6.000F, 3.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.412F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(46, 0).addBox(-5.500F, -4.000F, -4.000F, 11.000F, 8.000F, 8.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.412F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(85, 0).addBox(-4.500F, -4.500F, -4.500F, 9.000F, 9.000F, 9.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.912F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(122, 0).addBox(-3.500F, -4.000F, -3.500F, 7.000F, 8.000F, 7.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.412F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(191, 0).addBox(-4.000F, -1.000F, -3.000F, 8.000F, 2.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.012F, -15.400F, 0.5585F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(220, 0).addBox(-1.500F, -1.000F, -3.000F, 3.000F, 2.000F, 6.000F, new CubeDeformation(-0.247F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(4.650F, -11.412F, -12.000F, 0.1396F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(239, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(5.600F, -8.912F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(244, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.341F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(5.600F, -8.912F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 19).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.428F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(5.560F, -5.312F, -14.500F, 0.1047F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(13, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.215F, 0.107F, -0.300F)),
            PartPose.offsetAndRotation(1.900F, -6.412F, -19.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(18, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.422F, 0.009F, -0.300F)),
            PartPose.offsetAndRotation(5.560F, -6.912F, -9.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(23, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.440F, -0.150F, -0.300F)),
            PartPose.offsetAndRotation(5.560F, -6.762F, -8.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(28, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.437F, 0.202F, -0.300F)),
            PartPose.offsetAndRotation(5.560F, -6.612F, -7.400F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(33, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.434F, 0.053F, -0.300F)),
            PartPose.offsetAndRotation(5.560F, -6.462F, -6.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(38, 19).addBox(-0.500F, -0.450F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.009F, 0.054F, 0.000F)),
            PartPose.offsetAndRotation(4.500F, -4.412F, -5.500F, -0.2678F, -0.5362F, 0.4928F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(84, 19).addBox(-1.500F, -1.000F, -3.000F, 3.000F, 2.000F, 6.000F, new CubeDeformation(-0.235F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-4.650F, -11.412F, -12.000F, 0.1396F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(103, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-5.600F, -8.912F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(108, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.600F, -8.912F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(113, 19).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.437F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(-5.560F, -5.312F, -14.500F, 0.1047F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(126, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.206F, 0.103F, -0.300F)),
            PartPose.offsetAndRotation(-1.900F, -6.412F, -19.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(131, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.431F, 0.004F, -0.300F)),
            PartPose.offsetAndRotation(-5.560F, -6.912F, -9.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(136, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.428F, -0.144F, -0.300F)),
            PartPose.offsetAndRotation(-5.560F, -6.762F, -8.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(141, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.425F, 0.208F, -0.300F)),
            PartPose.offsetAndRotation(-5.560F, -6.612F, -7.400F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(146, 19).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.422F, 0.059F, -0.300F)),
            PartPose.offsetAndRotation(-5.560F, -6.462F, -6.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(151, 19).addBox(-9.500F, -0.450F, -2.000F, 10.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, 0.050F, 0.000F)),
            PartPose.offsetAndRotation(-4.500F, -4.412F, -5.500F, -0.2678F, 0.5362F, -0.4928F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(197, 19).addBox(-0.500F, -7.750F, -2.000F, 1.000F, 10.000F, 4.000F, new CubeDeformation(0.106F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -11.412F, -0.500F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(151, 0).addBox(-2.500F, -3.000F, -3.000F, 5.000F, 6.000F, 6.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(67, 19).addBox(-0.750F, -0.350F, -1.050F, 6.000F, 1.000F, 2.000F, new CubeDeformation(-0.238F, -0.044F, 0.250F)),
            PartPose.offsetAndRotation(3.500F, 3.000F, -0.500F, -0.3300F, -0.5864F, 0.5542F));
        tail1.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(180, 19).addBox(-5.250F, -0.350F, -1.050F, 6.000F, 1.000F, 2.000F, new CubeDeformation(-0.247F, -0.048F, 0.250F)),
            PartPose.offsetAndRotation(-3.500F, 3.000F, -0.500F, -0.3300F, 0.5864F, -0.5542F));
        tail1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(208, 19).addBox(-0.500F, -5.000F, -1.500F, 1.000F, 7.000F, 3.000F, new CubeDeformation(0.059F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -3.000F, 1.000F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(217, 19).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 5.000F, 3.000F, new CubeDeformation(-0.088F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 1.000F, 4.000F, 0.7854F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(174, 0).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(226, 19).addBox(-0.500F, -10.750F, -2.050F, 1.000F, 12.000F, 4.000F, new CubeDeformation(0.115F, -0.242F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, -0.500F, 6.000F, -0.8727F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(237, 19).addBox(-0.500F, -1.250F, -1.800F, 1.000F, 7.000F, 3.000F, new CubeDeformation(0.068F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 6.000F, 0.7854F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.14F * power;
        tail2.yRot = Mth.sin(age * speed - 1.0F) * 0.224F * power;
    }
}
