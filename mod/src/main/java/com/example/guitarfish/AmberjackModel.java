package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class AmberjackModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public AmberjackModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -4.617F, 9.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -2.500F, -2.000F, 6.000F, 5.000F, 4.000F, new CubeDeformation(-0.250F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.617F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-3.500F, -4.500F, -2.000F, 7.000F, 9.000F, 4.000F, new CubeDeformation(-0.247F, -0.248F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.867F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(44, 0).addBox(-4.000F, -5.500F, -2.000F, 8.000F, 11.000F, 4.000F, new CubeDeformation(-0.244F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.867F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(69, 0).addBox(-4.000F, -6.000F, -2.000F, 8.000F, 12.000F, 4.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.867F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(94, 0).addBox(-4.000F, -6.500F, -2.000F, 8.000F, 13.000F, 4.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.867F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(119, 0).addBox(-4.000F, -6.500F, -2.000F, 8.000F, 13.000F, 4.000F, new CubeDeformation(0.015F, -0.242F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.867F, -3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(144, 0).addBox(-4.000F, -6.000F, -2.000F, 8.000F, 12.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.617F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(169, 0).addBox(-3.500F, -5.500F, -2.000F, 7.000F, 11.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.617F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(192, 0).addBox(-3.000F, -4.500F, -1.000F, 6.000F, 9.000F, 2.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.617F, 8.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(209, 0).addBox(-3.000F, -4.500F, -1.000F, 6.000F, 9.000F, 2.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.000F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(226, 0).addBox(-2.500F, -3.500F, -2.000F, 5.000F, 7.000F, 4.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.000F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 18).addBox(-2.000F, -2.500F, -2.000F, 4.000F, 5.000F, 4.000F, new CubeDeformation(-0.238F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.000F, 8.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(17, 18).addBox(-1.500F, -2.000F, -2.000F, 3.000F, 4.000F, 4.000F, new CubeDeformation(-0.235F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.000F, 12.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(32, 18).addBox(-1.000F, -2.000F, -0.500F, 2.000F, 4.000F, 1.000F, new CubeDeformation(0.018F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.750F, 14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(39, 18).addBox(-2.000F, -1.000F, -3.000F, 4.000F, 2.000F, 6.000F, new CubeDeformation(-0.100F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.917F, -23.800F, -0.1396F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(60, 18).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.347F, -0.199F, 0.200F)),
            PartPose.offsetAndRotation(2.450F, -7.917F, -22.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(73, 18).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.344F, -0.197F, 0.200F)),
            PartPose.offsetAndRotation(-2.450F, -7.917F, -22.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(86, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.341F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(3.420F, -9.417F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(91, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(3.420F, -9.417F, -18.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(96, 18).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.360F, -0.192F, -0.150F)),
            PartPose.offsetAndRotation(4.145F, -7.817F, -12.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(101, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.357F, 0.009F, -0.150F)),
            PartPose.offsetAndRotation(3.895F, -9.617F, -13.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(106, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-3.420F, -9.417F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(111, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.347F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-3.420F, -9.417F, -18.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(116, 18).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.369F, -0.197F, -0.150F)),
            PartPose.offsetAndRotation(-4.145F, -7.817F, -12.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(121, 18).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.366F, 0.004F, -0.150F)),
            PartPose.offsetAndRotation(-3.895F, -9.617F, -13.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(126, 18).addBox(-0.500F, -1.500F, -2.500F, 1.000F, 3.000F, 5.000F, new CubeDeformation(-0.138F, -0.114F, -0.159F)),
            PartPose.offsetAndRotation(0.000F, -15.885F, -3.100F, 0.6240F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(139, 18).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.135F, -0.073F, 0.044F)),
            PartPose.offsetAndRotation(0.000F, -14.965F, 3.040F, -0.0500F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(154, 18).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(-0.132F, 0.153F, -0.125F)),
            PartPose.offsetAndRotation(0.000F, -8.540F, 1.800F, -0.1974F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(173, 18).addBox(-0.500F, -1.500F, -2.500F, 1.000F, 3.000F, 5.000F, new CubeDeformation(-0.150F, -0.212F, -0.244F)),
            PartPose.offsetAndRotation(0.000F, -2.301F, 6.900F, -0.5693F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(186, 18).addBox(-0.500F, -0.500F, -3.500F, 1.000F, 1.000F, 7.000F, new CubeDeformation(-0.147F, 0.100F, -0.198F)),
            PartPose.offsetAndRotation(0.000F, 0.016F, 2.730F, 0.2087F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(203, 18).addBox(-0.500F, -1.500F, -4.000F, 1.000F, 3.000F, 8.000F, new CubeDeformation(0.006F, -0.117F, -0.010F)),
            PartPose.offsetAndRotation(0.000F, -6.884F, 17.040F, 0.7045F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(222, 18).addBox(-0.500F, -1.500F, -4.000F, 1.000F, 3.000F, 8.000F, new CubeDeformation(0.009F, -0.115F, -0.010F)),
            PartPose.offsetAndRotation(0.000F, -0.716F, 17.040F, -0.7045F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(241, 18).addBox(-0.160F, -0.800F, -1.000F, 5.000F, 1.000F, 2.000F, new CubeDeformation(-0.148F, -0.194F, 0.144F)),
            PartPose.offsetAndRotation(4.000F, -6.717F, -10.000F, -0.2997F, -0.7376F, 0.4307F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(0, 30).addBox(-4.840F, -0.800F, -1.000F, 5.000F, 1.000F, 2.000F, new CubeDeformation(-0.145F, -0.193F, 0.144F)),
            PartPose.offsetAndRotation(-4.000F, -6.717F, -10.000F, -0.2997F, 0.7376F, -0.4307F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(15, 30).addBox(-0.096F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(-0.078F, -0.191F, -0.208F)),
            PartPose.offsetAndRotation(3.000F, -3.117F, -6.000F, -0.5208F, -0.6178F, 0.7805F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(26, 30).addBox(-2.904F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(-0.096F, -0.200F, -0.208F)),
            PartPose.offsetAndRotation(-3.000F, -3.117F, -6.000F, -0.5208F, 0.6178F, -0.7805F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one bend near the tail, a steady easy beat
        chain[0].yRot = Mth.sin(age * 0.13F) * 0.17F;
    }
}
