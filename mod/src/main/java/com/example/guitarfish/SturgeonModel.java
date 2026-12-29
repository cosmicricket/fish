package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SturgeonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[2];

    public SturgeonModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -8.389F, 7.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 13.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.500F, -1.000F, -1.000F, 3.000F, 2.000F, 2.000F, new CubeDeformation(0.100F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.277F, -25.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(11, 0).addBox(-2.500F, -1.500F, -1.500F, 5.000F, 3.000F, 3.000F, new CubeDeformation(-0.097F, -0.099F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.277F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(28, 0).addBox(-3.000F, -2.000F, -2.000F, 6.000F, 4.000F, 4.000F, new CubeDeformation(0.206F, 0.003F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.577F, -19.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(49, 0).addBox(-4.000F, -3.000F, -2.500F, 8.000F, 6.000F, 5.000F, new CubeDeformation(0.009F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.977F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(76, 0).addBox(-4.500F, -4.000F, -4.000F, 9.000F, 8.000F, 8.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.627F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(111, 0).addBox(-4.500F, -4.000F, -6.000F, 9.000F, 8.000F, 12.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.877F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(154, 0).addBox(-3.500F, -3.500F, -4.500F, 7.000F, 7.000F, 9.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.512F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(187, 0).addBox(-2.500F, -2.500F, -2.000F, 5.000F, 5.000F, 4.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.512F, 11.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(206, 0).addBox(-2.500F, -2.500F, -2.000F, 5.000F, 5.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.512F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(225, 0).addBox(-1.500F, -1.500F, -3.000F, 3.000F, 3.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.512F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 21).addBox(-3.000F, -1.000F, -3.500F, 6.000F, 2.000F, 7.000F, new CubeDeformation(-0.191F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.877F, -16.500F, 0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(27, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(3.370F, -6.377F, -20.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(32, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(3.370F, -6.377F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(37, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-3.370F, -6.377F, -20.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(42, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-3.370F, -6.377F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(47, 21).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.437F, -0.199F, -0.250F)),
            PartPose.offsetAndRotation(3.280F, -4.677F, -19.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(58, 21).addBox(-0.500F, -2.500F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(-0.434F, 0.003F, -0.250F)),
            PartPose.offsetAndRotation(4.610F, -6.377F, -11.250F, 0.3491F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(63, 21).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.291F, -0.196F, -0.300F)),
            PartPose.offsetAndRotation(0.600F, -2.577F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(68, 21).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.288F, -0.194F, -0.300F)),
            PartPose.offsetAndRotation(1.700F, -2.577F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(73, 21).addBox(-0.500F, -0.500F, -1.750F, 9.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, 0.007F, 0.250F)),
            PartPose.offsetAndRotation(4.000F, -3.377F, -9.000F, -0.2106F, -0.5212F, 0.4054F));
        seg1.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(100, 21).addBox(-0.750F, -0.550F, -1.500F, 6.000F, 1.000F, 3.000F, new CubeDeformation(-0.232F, -0.041F, 0.000F)),
            PartPose.offsetAndRotation(3.000F, 4.912F, 3.500F, -0.2657F, -0.5764F, 0.4632F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(119, 21).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.440F, -0.200F, -0.250F)),
            PartPose.offsetAndRotation(-3.280F, -4.677F, -19.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(130, 21).addBox(-0.500F, -2.500F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(-0.437F, 0.002F, -0.250F)),
            PartPose.offsetAndRotation(-4.610F, -6.377F, -11.250F, 0.3491F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(135, 21).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.294F, -0.197F, -0.300F)),
            PartPose.offsetAndRotation(-0.600F, -2.577F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(140, 21).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.291F, -0.196F, -0.300F)),
            PartPose.offsetAndRotation(-1.700F, -2.577F, -23.300F, -0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(145, 21).addBox(-8.500F, -0.500F, -1.750F, 9.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.250F)),
            PartPose.offsetAndRotation(-4.000F, -3.377F, -9.000F, -0.2106F, 0.5212F, -0.4054F));
        seg1.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(172, 21).addBox(-5.250F, -0.550F, -1.500F, 6.000F, 1.000F, 3.000F, new CubeDeformation(-0.235F, -0.042F, 0.000F)),
            PartPose.offsetAndRotation(-3.000F, 4.912F, 3.500F, -0.2657F, 0.5764F, -0.4632F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(191, 21).addBox(-2.000F, -0.500F, -1.000F, 4.000F, 1.000F, 2.000F, new CubeDeformation(0.018F, -0.241F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.127F, -17.250F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(204, 21).addBox(-0.500F, -7.500F, -1.750F, 1.000F, 9.000F, 4.000F, new CubeDeformation(0.100F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -0.988F, 10.000F, -0.7679F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(215, 21).addBox(-0.500F, -2.000F, -1.000F, 1.000F, 6.000F, 3.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.512F, -1.000F, 0.7330F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(224, 21).addBox(-0.500F, -12.500F, -1.750F, 1.000F, 13.000F, 4.000F, new CubeDeformation(0.106F, 0.003F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 1.012F, 9.500F, -0.8378F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(235, 21).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 8.000F, 3.000F, new CubeDeformation(0.059F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.512F, 9.500F, 0.7854F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a steady easy swim from the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.1F - i * 0.8F) * (0.08F + i * 0.06F);
        }
    }
}
