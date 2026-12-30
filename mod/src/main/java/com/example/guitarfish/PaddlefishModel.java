package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PaddlefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[2];

    public PaddlefishModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 2; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -9.986F, 8.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 13.000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(61, 0).addBox(-1.500F, -1.000F, -3.000F, 3.000F, 2.000F, 6.000F, new CubeDeformation(-0.006F, -0.096F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -11.606F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(80, 0).addBox(-2.500F, -2.000F, -2.000F, 5.000F, 4.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.986F, -20.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(99, 0).addBox(-3.500F, -3.500F, -2.500F, 7.000F, 7.000F, 5.000F, new CubeDeformation(0.015F, -0.143F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.336F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(124, 0).addBox(-4.500F, -4.500F, -3.000F, 9.000F, 9.000F, 6.000F, new CubeDeformation(0.003F, 0.159F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -9.656F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(155, 0).addBox(-5.000F, -5.500F, -3.500F, 10.000F, 11.000F, 7.000F, new CubeDeformation(-0.015F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -9.206F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(190, 0).addBox(-5.000F, -6.000F, -4.500F, 10.000F, 12.000F, 9.000F, new CubeDeformation(0.203F, 0.201F, 0.122F)),
            PartPose.offsetAndRotation(0.000F, -9.086F, 4.622F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(0, 22).addBox(-4.500F, -5.500F, -4.000F, 9.000F, 11.000F, 8.000F, new CubeDeformation(0.006F, 0.103F, 0.038F)),
            PartPose.offsetAndRotation(0.000F, 0.500F, 2.962F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(35, 22).addBox(-3.500F, -4.500F, -3.500F, 7.000F, 9.000F, 7.000F, new CubeDeformation(-0.106F, -0.095F, -0.093F)),
            PartPose.offsetAndRotation(0.015F, -0.120F, 10.407F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(64, 22).addBox(-2.500F, -3.000F, -3.000F, 5.000F, 6.000F, 6.000F, new CubeDeformation(-0.203F, 0.106F, -0.225F)),
            PartPose.offsetAndRotation(0.015F, -0.620F, 2.225F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(87, 22).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(-0.085F, 0.208F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, 7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(104, 22).addBox(-3.000F, -0.400F, -7.000F, 6.000F, 1.000F, 9.000F, new CubeDeformation(0.218F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.486F, -10.000F, -0.1920F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(135, 22).addBox(-3.000F, -0.500F, -3.500F, 6.000F, 1.000F, 7.000F, new CubeDeformation(-0.100F, -0.050F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.236F, -13.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(162, 22).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.337F, 0.051F, 0.050F)),
            PartPose.offsetAndRotation(3.740F, -10.956F, -16.450F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(167, 22).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.334F, 0.053F, 0.050F)),
            PartPose.offsetAndRotation(3.740F, -10.956F, -15.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(172, 22).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.331F, 0.054F, 0.050F)),
            PartPose.offsetAndRotation(-3.710F, -10.956F, -16.450F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(177, 22).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.328F, 0.056F, 0.050F)),
            PartPose.offsetAndRotation(-3.710F, -10.956F, -15.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(182, 22).addBox(-0.500F, -2.500F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(-0.425F, 0.007F, -0.150F)),
            PartPose.offsetAndRotation(4.590F, -8.506F, -6.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(187, 22).addBox(-0.500F, -1.200F, -0.400F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.332F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(4.600F, -8.486F, -6.000F, 0.1745F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(202, 22).addBox(0.050F, -0.400F, -1.750F, 6.000F, 1.000F, 4.000F, new CubeDeformation(0.250F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(4.000F, -4.486F, -3.000F, -0.3753F, -0.6035F, 0.6068F));
        seg1.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(223, 22).addBox(-0.200F, -0.300F, -1.250F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.003F, -0.098F, -0.250F)),
            PartPose.offsetAndRotation(3.000F, 6.100F, 1.000F, -0.3972F, -0.5904F, 0.6459F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(240, 22).addBox(-0.500F, -2.500F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(-0.434F, 0.003F, -0.150F)),
            PartPose.offsetAndRotation(-4.560F, -8.506F, -6.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(0, 42).addBox(-0.500F, -1.200F, -0.400F, 1.000F, 2.000F, 6.000F, new CubeDeformation(-0.341F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(-4.600F, -8.486F, -6.000F, 0.1745F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(15, 42).addBox(-6.550F, -0.400F, -1.750F, 7.000F, 1.000F, 4.000F, new CubeDeformation(-0.238F, 0.006F, 0.250F)),
            PartPose.offsetAndRotation(-4.000F, -4.486F, -3.000F, -0.3753F, 0.6035F, -0.6068F));
        seg1.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(38, 42).addBox(-3.800F, -0.300F, -1.250F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, -0.092F, -0.250F)),
            PartPose.offsetAndRotation(-3.000F, 6.100F, 1.000F, -0.3972F, 0.5904F, -0.6459F));
        seg1.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(55, 42).addBox(-0.500F, -7.000F, -2.250F, 1.000F, 8.000F, 6.000F, new CubeDeformation(0.068F, 0.009F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -4.500F, 7.000F, -0.7330F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(70, 42).addBox(-0.500F, -1.000F, -2.000F, 1.000F, 6.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 5.000F, 7.000F, 0.7679F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(83, 42).addBox(-0.500F, -14.500F, -1.250F, 1.000F, 15.000F, 4.000F, new CubeDeformation(0.103F, 0.002F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -2.000F, 10.500F, -0.6981F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(94, 42).addBox(-0.500F, -0.750F, -1.250F, 1.000F, 10.000F, 4.000F, new CubeDeformation(0.056F, -0.247F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 10.500F, 0.8029F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("paddle0",
            CubeListBuilder.create().texOffs(0, 100).addBox(-2.000F, -0.500F, -10.000F, 4.000F, 1.000F, 20.000F, new CubeDeformation(0.000F, -0.050F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -11.620F, -33.400F, 0.0F, 0.0000F, 0.0F));
        body.addOrReplaceChild("paddle1",
            CubeListBuilder.create().texOffs(49, 100).addBox(-1.000F, -0.500F, -8.000F, 2.000F, 1.000F, 16.000F, new CubeDeformation(-0.150F, -0.080F, -0.204F)),
            PartPose.offsetAndRotation(1.605F, -11.620F, -31.843F, 0.0F, 3.0324F, 0.0F));
        body.addOrReplaceChild("paddle2",
            CubeListBuilder.create().texOffs(86, 100).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(-0.050F, -0.120F, 0.074F)),
            PartPose.offsetAndRotation(1.383F, -11.620F, -41.262F, 0.0F, -2.7214F, 0.0F));
        body.addOrReplaceChild("paddle3",
            CubeListBuilder.create().texOffs(101, 100).addBox(-1.000F, -0.500F, -8.000F, 2.000F, 1.000F, 16.000F, new CubeDeformation(-0.150F, -0.100F, -0.204F)),
            PartPose.offsetAndRotation(-1.605F, -11.620F, -31.843F, 0.0F, -3.0324F, 0.0F));
        body.addOrReplaceChild("paddle4",
            CubeListBuilder.create().texOffs(138, 100).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(-0.050F, -0.140F, 0.074F)),
            PartPose.offsetAndRotation(-1.383F, -11.620F, -41.262F, 0.0F, 2.7214F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave that rolls down the whole body
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.1F - i * 0.8F) * (0.08F + i * 0.07F);
        }
    }
}
