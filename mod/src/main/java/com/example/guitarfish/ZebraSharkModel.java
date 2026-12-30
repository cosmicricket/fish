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
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -16.500F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -7.773F, 9.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 11.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-6.500F, -4.000F, -4.500F, 13.000F, 8.000F, 9.000F, new CubeDeformation(-0.100F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.373F, -16.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(45, 0).addBox(-5.000F, -2.000F, -2.500F, 10.000F, 4.000F, 5.000F, new CubeDeformation(-0.097F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.573F, -23.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(76, 0).addBox(-3.500F, -1.500F, -0.500F, 7.000F, 3.000F, 1.000F, new CubeDeformation(0.106F, -0.197F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -6.473F, -26.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(93, 0).addBox(-5.000F, -0.500F, -1.500F, 10.000F, 1.000F, 3.000F, new CubeDeformation(-0.191F, 0.005F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -4.373F, -22.400F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(120, 0).addBox(-5.000F, -1.500F, -4.000F, 10.000F, 3.000F, 8.000F, new CubeDeformation(-0.088F, -0.194F, -0.176F)),
            PartPose.offsetAndRotation(0.000F, -9.350F, -21.889F, 0.4461F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(157, 0).addBox(-6.000F, -1.000F, -4.000F, 12.000F, 2.000F, 8.000F, new CubeDeformation(-0.085F, 0.207F, -0.012F)),
            PartPose.offsetAndRotation(0.000F, -11.435F, -15.285F, 0.1384F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(198, 0).addBox(-4.500F, -1.000F, -3.000F, 9.000F, 2.000F, 6.000F, new CubeDeformation(0.218F, -0.191F, 0.125F)),
            PartPose.offsetAndRotation(0.000F, -3.630F, -23.224F, -0.2838F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(229, 0).addBox(-1.000F, -2.500F, -2.500F, 2.000F, 5.000F, 5.000F, new CubeDeformation(-0.200F, 0.000F, -0.030F)),
            PartPose.offsetAndRotation(4.890F, -7.273F, -23.110F, 0.0000F, 0.3089F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(0, 18).addBox(-1.000F, -2.500F, -2.500F, 2.000F, 5.000F, 5.000F, new CubeDeformation(-0.197F, 0.002F, -0.030F)),
            PartPose.offsetAndRotation(-4.890F, -7.273F, -23.110F, -0.0000F, -0.3089F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(15, 18).addBox(-6.500F, -5.000F, -6.500F, 13.000F, 10.000F, 13.000F, new CubeDeformation(-0.194F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.073F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(68, 18).addBox(-5.000F, -4.500F, -4.000F, 10.000F, 9.000F, 8.000F, new CubeDeformation(0.209F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.873F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(105, 18).addBox(-4.000F, -1.000F, -6.500F, 8.000F, 2.000F, 13.000F, new CubeDeformation(0.212F, 0.006F, 0.076F)),
            PartPose.offsetAndRotation(0.000F, -11.285F, 6.348F, -0.1526F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(245, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.297F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(6.550F, -8.573F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(250, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.294F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(6.550F, -8.573F, -17.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(0, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.416F, 0.105F, -0.275F)),
            PartPose.offsetAndRotation(6.425F, -7.273F, -13.275F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(5, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.413F, -0.044F, -0.275F)),
            PartPose.offsetAndRotation(6.425F, -7.123F, -11.475F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(10, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.410F, -0.192F, -0.275F)),
            PartPose.offsetAndRotation(6.425F, -6.973F, -9.675F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(15, 42).addBox(-6.500F, -0.500F, -4.500F, 13.000F, 1.000F, 9.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(10.085F, -2.693F, -2.718F, -0.1950F, -0.4891F, 0.3979F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(81, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.297F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-6.550F, -8.573F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(86, 42).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.294F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-6.550F, -8.573F, -17.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(91, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.416F, 0.105F, -0.275F)),
            PartPose.offsetAndRotation(-6.425F, -7.273F, -13.275F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(96, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.413F, -0.044F, -0.275F)),
            PartPose.offsetAndRotation(-6.425F, -7.123F, -11.475F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(101, 42).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.410F, -0.192F, -0.275F)),
            PartPose.offsetAndRotation(-6.425F, -6.973F, -9.675F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(106, 42).addBox(-6.500F, -0.500F, -4.500F, 13.000F, 1.000F, 9.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-10.085F, -2.693F, -2.718F, -0.1950F, 0.4891F, -0.3979F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(172, 42).addBox(-2.500F, -0.500F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.248F, -0.300F)),
            PartPose.offsetAndRotation(0.000F, -5.423F, -26.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(185, 42).addBox(-0.500F, -4.000F, -2.500F, 1.000F, 8.000F, 5.000F, new CubeDeformation(0.056F, 0.053F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -14.768F, -0.594F, -0.7330F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(148, 18).addBox(-3.500F, -3.500F, -5.000F, 7.000F, 7.000F, 10.000F, new CubeDeformation(0.215F, -0.043F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.150F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(60, 42).addBox(-3.000F, -0.500F, -2.000F, 6.000F, 1.000F, 4.000F, new CubeDeformation(0.250F, -0.000F, 0.250F)),
            PartPose.offsetAndRotation(4.952F, 4.529F, 3.420F, -0.2875F, -0.5266F, 0.5318F));
        tail1.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(151, 42).addBox(-3.000F, -0.500F, -2.000F, 6.000F, 1.000F, 4.000F, new CubeDeformation(0.250F, -0.000F, 0.250F)),
            PartPose.offsetAndRotation(-4.952F, 4.529F, 3.420F, -0.2875F, 0.5266F, -0.5318F));
        tail1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(198, 42).addBox(-0.500F, -3.000F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(0.009F, -0.046F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -4.543F, 3.907F, -0.7679F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(183, 18).addBox(-2.500F, -2.500F, -5.500F, 5.000F, 5.000F, 11.000F, new CubeDeformation(-0.082F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.200F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(209, 42).addBox(-0.500F, -1.500F, -2.000F, 1.000F, 3.000F, 4.000F, new CubeDeformation(-0.038F, -0.194F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.205F, 2.326F, -0.5934F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(216, 18).addBox(-1.500F, -2.000F, -5.500F, 3.000F, 4.000F, 11.000F, new CubeDeformation(0.000F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.100F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(220, 42).addBox(-0.500F, -2.000F, -8.000F, 1.000F, 4.000F, 16.000F, new CubeDeformation(0.215F, -0.192F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.100F, 17.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(0, 63).addBox(-0.500F, -1.000F, -6.500F, 1.000F, 2.000F, 13.000F, new CubeDeformation(0.068F, 0.209F, 0.019F)),
            PartPose.offsetAndRotation(0.000F, 2.596F, 9.408F, -0.0768F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(29, 63).addBox(-0.500F, -1.000F, -6.500F, 1.000F, 2.000F, 13.000F, new CubeDeformation(0.060F, 0.100F, -0.123F)),
            PartPose.offsetAndRotation(0.000F, 1.977F, 21.871F, 0.1559F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(58, 63).addBox(-0.500F, -0.500F, -7.000F, 1.000F, 1.000F, 14.000F, new CubeDeformation(0.003F, 0.102F, 0.006F)),
            PartPose.offsetAndRotation(0.000F, -1.501F, 7.026F, 0.0428F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(89, 63).addBox(-0.500F, -1.000F, -3.500F, 1.000F, 2.000F, 7.000F, new CubeDeformation(-0.044F, -0.097F, 0.069F)),
            PartPose.offsetAndRotation(0.000F, -0.317F, 26.323F, -0.1974F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(106, 63).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.091F, -0.046F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.250F, 27.000F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // swims with a slow wave toward the tail
        tail1.yRot = Mth.sin(age * 0.09F) * 0.08F;
        tail2.yRot = Mth.sin(age * 0.09F - 0.8F) * 0.12F;
        tail3.yRot = Mth.sin(age * 0.09F - 1.6F) * 0.18F;
    }
}
