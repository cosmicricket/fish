package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BichirModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[5];

    public BichirModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.748F, -8.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 5.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -1.000F, -1.500F, 5.000F, 2.000F, 3.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.038F, -14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(17, 0).addBox(-3.000F, -2.000F, -3.000F, 6.000F, 4.000F, 6.000F, new CubeDeformation(-0.012F, -0.198F, -0.141F)),
            PartPose.offsetAndRotation(0.015F, -3.458F, -10.141F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(42, 0).addBox(-2.500F, -2.500F, -4.500F, 5.000F, 5.000F, 9.000F, new CubeDeformation(0.106F, -0.097F, 0.122F)),
            PartPose.offsetAndRotation(0.000F, -0.090F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(71, 0).addBox(-2.500F, -2.500F, -3.500F, 5.000F, 5.000F, 7.000F, new CubeDeformation(0.134F, -0.070F, 0.147F)),
            PartPose.offsetAndRotation(0.000F, -0.090F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(96, 0).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 4.000F, 6.000F, new CubeDeformation(0.212F, 0.106F, 0.026F)),
            PartPose.offsetAndRotation(0.000F, -0.190F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(117, 0).addBox(-1.500F, -1.500F, -2.500F, 3.000F, 3.000F, 5.000F, new CubeDeformation(0.200F, 0.208F, -0.093F)),
            PartPose.offsetAndRotation(0.015F, -0.210F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(134, 0).addBox(-1.000F, -1.000F, -1.500F, 2.000F, 2.000F, 3.000F, new CubeDeformation(0.103F, 0.209F, 0.132F)),
            PartPose.offsetAndRotation(0.015F, -0.210F, 1.368F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(145, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.150F, 0.200F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.490F, 3.000F, -0.6632F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(150, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.147F, 0.202F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.490F, 6.000F, -0.6632F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(155, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.144F, 0.203F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.490F, 1.000F, -0.6632F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(160, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.141F, 0.204F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.490F, 4.000F, -0.6632F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(165, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.138F, 0.206F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.290F, 1.000F, -0.6632F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(170, 0).addBox(-0.500F, -1.700F, 0.200F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.135F, 0.208F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.290F, 4.000F, -0.6632F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(175, 0).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(-0.147F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -0.510F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(186, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.165F, -0.100F, -0.200F)),
            PartPose.offsetAndRotation(0.015F, -0.510F, 6.800F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(193, 0).addBox(-0.500F, -0.400F, -1.000F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.147F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.510F, 1.000F, 0.4887F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(202, 0).addBox(-0.000F, -0.900F, -0.500F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.006F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(2.600F, 0.510F, 1.000F, 0.0000F, -0.5236F, 0.0000F));
        seg1.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(211, 0).addBox(-0.250F, -0.500F, -2.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(-0.241F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(4.000F, 0.910F, 3.000F, -0.1799F, -0.4569F, 0.3910F));
        seg3.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(236, 0).addBox(-0.300F, -0.500F, -0.900F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.088F, -0.094F, 0.100F)),
            PartPose.offsetAndRotation(2.000F, 1.810F, 0.000F, -0.3300F, -0.5864F, 0.5542F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(251, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, -0.193F, 0.200F)),
            PartPose.offsetAndRotation(1.115F, -3.958F, -16.300F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(0, 15).addBox(-2.000F, -0.900F, -0.500F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.018F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(-2.600F, 0.510F, 1.000F, 0.0000F, 0.5236F, 0.0000F));
        seg1.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(9, 15).addBox(-5.750F, -0.500F, -2.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(-0.250F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-4.000F, 0.910F, 3.000F, -0.1799F, 0.4569F, -0.3910F));
        seg3.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(34, 15).addBox(-3.700F, -0.500F, -0.900F, 4.000F, 1.000F, 3.000F, new CubeDeformation(-0.097F, -0.098F, 0.100F)),
            PartPose.offsetAndRotation(-2.000F, 1.810F, 0.000F, -0.3300F, 0.5864F, -0.5542F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(49, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.209F, -0.197F, 0.200F)),
            PartPose.offsetAndRotation(-1.085F, -3.958F, -16.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(54, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.316F, 0.054F, 0.050F)),
            PartPose.offsetAndRotation(3.175F, -4.288F, -11.450F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(59, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.313F, 0.056F, 0.050F)),
            PartPose.offsetAndRotation(3.175F, -4.288F, -10.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(64, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.310F, 0.057F, 0.050F)),
            PartPose.offsetAndRotation(-3.175F, -4.288F, -11.450F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(69, 15).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.307F, 0.059F, 0.050F)),
            PartPose.offsetAndRotation(-3.175F, -4.288F, -10.350F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave that rolls down the whole body
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.12F - i * 0.9F) * (0.09F + i * 0.025F);
        }
    }
}
