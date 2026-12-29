package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TarponModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public TarponModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 1; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.309F, 16.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -3.000F, -2.000F, 6.000F, 6.000F, 4.000F, new CubeDeformation(-0.250F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.052F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-3.500F, -4.000F, -2.000F, 7.000F, 8.000F, 4.000F, new CubeDeformation(-0.247F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.802F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(44, 0).addBox(-4.000F, -5.000F, -2.000F, 8.000F, 10.000F, 4.000F, new CubeDeformation(-0.244F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.302F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(69, 0).addBox(-4.000F, -6.000F, -2.000F, 8.000F, 12.000F, 4.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(94, 0).addBox(-4.000F, -6.500F, -2.000F, 8.000F, 13.000F, 4.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(119, 0).addBox(-4.500F, -7.000F, -2.000F, 9.000F, 14.000F, 4.000F, new CubeDeformation(-0.235F, -0.242F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(146, 0).addBox(-4.000F, -6.500F, -2.000F, 8.000F, 13.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.802F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(171, 0).addBox(-4.000F, -6.000F, -2.000F, 8.000F, 12.000F, 4.000F, new CubeDeformation(0.000F, 0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(196, 0).addBox(-4.000F, -6.000F, -2.000F, 8.000F, 12.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.802F, 9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(221, 0).addBox(-3.500F, -5.500F, -2.000F, 7.000F, 11.000F, 4.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, 13.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 19).addBox(-3.000F, -4.500F, -0.500F, 6.000F, 9.000F, 1.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.052F, 15.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(15, 19).addBox(-3.000F, -4.500F, -1.500F, 6.000F, 9.000F, 3.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.743F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(34, 19).addBox(-2.500F, -4.000F, -2.000F, 5.000F, 8.000F, 4.000F, new CubeDeformation(0.015F, -0.243F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.743F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(53, 19).addBox(-2.000F, -3.500F, -2.000F, 4.000F, 7.000F, 4.000F, new CubeDeformation(0.018F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.743F, 9.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(70, 19).addBox(-1.500F, -3.000F, -2.000F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.493F, 13.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(85, 19).addBox(-1.500F, -3.000F, -2.000F, 3.000F, 6.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.493F, 17.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(100, 19).addBox(-1.500F, -3.000F, -0.500F, 3.000F, 6.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.493F, 19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(109, 19).addBox(-2.000F, -1.000F, -6.400F, 4.000F, 2.000F, 8.000F, new CubeDeformation(0.209F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.802F, -21.000F, -0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(134, 19).addBox(2.250F, -0.450F, -3.000F, 1.000F, 1.000F, 6.000F, new CubeDeformation(-0.338F, -0.144F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.202F, -22.600F, -0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(149, 19).addBox(-3.250F, -0.450F, -3.000F, 1.000F, 1.000F, 6.000F, new CubeDeformation(-0.335F, -0.143F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.202F, -22.600F, -0.4189F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(164, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(3.420F, -12.102F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(169, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(3.420F, -12.102F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(174, 19).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.372F, -0.198F, -0.150F)),
            PartPose.offsetAndRotation(4.145F, -9.602F, -12.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(179, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.369F, 0.003F, -0.150F)),
            PartPose.offsetAndRotation(3.895F, -11.902F, -13.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(184, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.341F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-3.420F, -12.102F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(189, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-3.420F, -12.102F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(194, 19).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.360F, -0.192F, -0.150F)),
            PartPose.offsetAndRotation(-4.145F, -9.602F, -12.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(199, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.357F, 0.009F, -0.150F)),
            PartPose.offsetAndRotation(-3.895F, -11.902F, -13.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(204, 19).addBox(-0.500F, -2.000F, -4.000F, 1.000F, 4.000F, 8.000F, new CubeDeformation(-0.150F, 0.024F, 0.039F)),
            PartPose.offsetAndRotation(0.000F, -18.462F, 1.040F, 0.7188F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(223, 19).addBox(-0.500F, -1.000F, -4.000F, 1.000F, 2.000F, 8.000F, new CubeDeformation(-0.147F, -0.170F, -0.197F)),
            PartPose.offsetAndRotation(0.000F, -16.554F, 3.800F, 0.0400F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(0, 32).addBox(-0.500F, -1.500F, -3.000F, 1.000F, 3.000F, 6.000F, new CubeDeformation(-0.144F, -0.117F, 0.064F)),
            PartPose.offsetAndRotation(0.000F, 1.027F, 0.660F, -0.5191F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(15, 32).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 6.000F, new CubeDeformation(-0.141F, 0.148F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -1.101F, 6.040F, 0.1974F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(30, 32).addBox(-0.500F, -2.000F, -7.000F, 1.000F, 4.000F, 14.000F, new CubeDeformation(0.012F, -0.154F, 0.110F)),
            PartPose.offsetAndRotation(0.000F, -8.979F, 23.080F, 0.5450F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(61, 32).addBox(-0.500F, -2.000F, -7.000F, 1.000F, 4.000F, 14.000F, new CubeDeformation(0.015F, -0.152F, 0.071F)),
            PartPose.offsetAndRotation(0.000F, 0.117F, 23.080F, -0.5358F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(92, 32).addBox(-0.160F, -0.800F, -1.000F, 5.000F, 1.000F, 2.000F, new CubeDeformation(-0.142F, -0.191F, 0.144F)),
            PartPose.offsetAndRotation(4.100F, -5.002F, -10.000F, -0.2854F, -0.4869F, 0.5600F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(107, 32).addBox(-4.840F, -0.800F, -1.000F, 5.000F, 1.000F, 2.000F, new CubeDeformation(-0.160F, -0.200F, 0.144F)),
            PartPose.offsetAndRotation(-4.100F, -5.002F, -10.000F, -0.2854F, 0.4869F, -0.5600F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(122, 32).addBox(0.060F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.063F, -0.199F, -0.120F)),
            PartPose.offsetAndRotation(3.800F, -4.202F, 4.000F, -0.3819F, -0.4891F, 0.7073F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(133, 32).addBox(-3.060F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.066F, -0.197F, -0.120F)),
            PartPose.offsetAndRotation(-3.800F, -4.202F, 4.000F, -0.3819F, 0.4891F, -0.7073F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one bend near the tail, a steady easy beat
        chain[0].yRot = Mth.sin(age * 0.11F) * 0.17F;
    }
}
