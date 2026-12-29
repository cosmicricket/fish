package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WelsCatfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[5];

    public WelsCatfishModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 5; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -7.047F, -2.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 16.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 11.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-7.500F, -5.000F, -4.000F, 15.000F, 10.000F, 8.000F, new CubeDeformation(0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.546F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(47, 0).addBox(-9.000F, -6.500F, -10.000F, 18.000F, 13.000F, 20.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.146F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(124, 0).addBox(-7.500F, -6.000F, -6.500F, 15.000F, 12.000F, 13.000F, new CubeDeformation(-0.094F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.399F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(181, 0).addBox(-5.500F, -5.000F, -1.500F, 11.000F, 10.000F, 3.000F, new CubeDeformation(0.109F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.599F, 14.500F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(210, 0).addBox(-5.500F, -5.000F, -4.000F, 11.000F, 10.000F, 8.000F, new CubeDeformation(0.112F, 0.106F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.599F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(0, 34).addBox(-4.000F, -4.000F, -1.500F, 8.000F, 8.000F, 3.000F, new CubeDeformation(-0.185F, -0.093F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.999F, 9.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(23, 34).addBox(-4.000F, -4.000F, -3.500F, 8.000F, 8.000F, 7.000F, new CubeDeformation(-0.182F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.999F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(54, 34).addBox(-2.500F, -3.000F, -1.500F, 5.000F, 6.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 8.500F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(71, 34).addBox(-2.500F, -3.000F, -3.000F, 5.000F, 6.000F, 6.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(94, 34).addBox(-1.500F, -2.000F, -1.000F, 3.000F, 4.000F, 2.000F, new CubeDeformation(0.106F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(105, 34).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(0.109F, 0.205F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(122, 34).addBox(-7.000F, -2.000F, -0.500F, 14.000F, 4.000F, 1.000F, new CubeDeformation(-0.188F, -0.194F, -0.350F)),
            PartPose.offsetAndRotation(0.000F, -8.946F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(153, 34).addBox(-5.500F, -1.000F, -0.500F, 11.000F, 2.000F, 1.000F, new CubeDeformation(0.115F, 0.108F, -0.400F)),
            PartPose.offsetAndRotation(0.000F, -8.846F, -30.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(178, 34).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(7.695F, -10.246F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(183, 34).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, -0.200F, -0.250F)),
            PartPose.offsetAndRotation(8.600F, -9.446F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(194, 34).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.197F, -0.198F, -0.250F)),
            PartPose.offsetAndRotation(10.100F, -7.946F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(199, 34).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.194F, -0.197F, -0.250F)),
            PartPose.offsetAndRotation(11.100F, -6.446F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(208, 34).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.191F, 0.204F, -0.250F)),
            PartPose.offsetAndRotation(12.100F, -7.346F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(213, 34).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.188F, 0.206F, -0.250F)),
            PartPose.offsetAndRotation(7.900F, -11.946F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(218, 34).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.215F, -0.193F, -0.250F)),
            PartPose.offsetAndRotation(8.800F, -12.846F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(225, 34).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.182F, -0.191F, -0.250F)),
            PartPose.offsetAndRotation(7.100F, -6.246F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(230, 34).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, -0.200F, -0.250F)),
            PartPose.offsetAndRotation(8.300F, -5.246F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(0, 50).addBox(0.000F, -0.750F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.003F, -0.248F, 0.100F)),
            PartPose.offsetAndRotation(9.000F, -6.346F, -15.000F, -0.2299F, -0.5136F, 0.4446F));
        seg1.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(23, 50).addBox(0.000F, -0.750F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.006F, -0.247F, -0.100F)),
            PartPose.offsetAndRotation(6.800F, 1.501F, 8.000F, -0.3368F, -0.5198F, 0.6139F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(38, 50).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.416F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-7.695F, -10.246F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(43, 50).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(-0.188F, -0.194F, -0.250F)),
            PartPose.offsetAndRotation(-8.600F, -9.446F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(54, 50).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.185F, -0.192F, -0.250F)),
            PartPose.offsetAndRotation(-10.100F, -7.946F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(59, 50).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(-0.182F, -0.191F, -0.250F)),
            PartPose.offsetAndRotation(-11.100F, -6.446F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(68, 50).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.200F, 0.200F, -0.250F)),
            PartPose.offsetAndRotation(-12.100F, -7.346F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(73, 50).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.197F, 0.202F, -0.250F)),
            PartPose.offsetAndRotation(-7.900F, -11.946F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(78, 50).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.206F, -0.197F, -0.250F)),
            PartPose.offsetAndRotation(-8.800F, -12.846F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(85, 50).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.191F, -0.196F, -0.250F)),
            PartPose.offsetAndRotation(-7.100F, -6.246F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(90, 50).addBox(-1.500F, -0.500F, -0.500F, 3.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, -0.194F, -0.250F)),
            PartPose.offsetAndRotation(-8.300F, -5.246F, -30.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(99, 50).addBox(-7.000F, -0.750F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, -0.242F, 0.100F)),
            PartPose.offsetAndRotation(-9.000F, -6.346F, -15.000F, -0.2299F, 0.5136F, -0.4446F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(122, 50).addBox(-4.000F, -0.750F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, -0.241F, -0.100F)),
            PartPose.offsetAndRotation(-6.800F, 1.501F, 8.000F, -0.3368F, 0.5198F, -0.6139F));
        seg1.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(137, 50).addBox(-0.500F, -3.000F, -2.500F, 1.000F, 6.000F, 5.000F, new CubeDeformation(-0.100F, -0.100F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 3.191F, 14.000F, 0.1292F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(150, 50).addBox(-0.500F, -3.500F, -6.000F, 1.000F, 7.000F, 12.000F, new CubeDeformation(-0.097F, 0.002F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 2.816F, 5.500F, 0.1292F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(177, 50).addBox(-0.500F, -3.500F, -5.500F, 1.000F, 7.000F, 11.000F, new CubeDeformation(-0.094F, -0.097F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, 1.351F, 5.000F, 0.1292F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(202, 50).addBox(-0.500F, -3.000F, -4.500F, 1.000F, 6.000F, 9.000F, new CubeDeformation(-0.091F, 0.205F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -0.019F, 4.000F, 0.1292F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(223, 50).addBox(-0.500F, -3.000F, -3.000F, 1.000F, 6.000F, 6.000F, new CubeDeformation(-0.088F, 0.006F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -1.064F, 2.500F, 0.1292F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(238, 50).addBox(-0.500F, -3.000F, -3.000F, 1.000F, 6.000F, 6.000F, new CubeDeformation(0.015F, -0.193F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.899F, 5.250F, 0.1396F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(0, 70).addBox(-0.500F, -2.000F, -5.500F, 1.000F, 4.000F, 11.000F, new CubeDeformation(-0.032F, 0.209F, 0.232F)),
            PartPose.offsetAndRotation(0.000F, 2.386F, 9.133F, -0.4129F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave running back to the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.09F - i * 0.85F) * (0.04F + i * 0.03F);
        }
    }
}
