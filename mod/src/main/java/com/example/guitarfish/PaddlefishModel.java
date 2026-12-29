package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PaddlefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public PaddlefishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.510F, 10.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -0.500F, -1.500F, 6.000F, 1.000F, 3.000F, new CubeDeformation(0.000F, 0.150F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -5.960F, -40.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(19, 0).addBox(-4.500F, -0.500F, -6.000F, 9.000F, 1.000F, 12.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -5.960F, -33.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(62, 0).addBox(-3.000F, -1.000F, -3.000F, 6.000F, 2.000F, 6.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -5.960F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(87, 0).addBox(-3.500F, -1.500F, -2.000F, 7.000F, 3.000F, 4.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.010F, -19.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(110, 0).addBox(-4.500F, -2.000F, -2.000F, 9.000F, 4.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.010F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(137, 0).addBox(-5.500F, -3.000F, -3.000F, 11.000F, 6.000F, 6.000F, new CubeDeformation(0.015F, -0.243F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.260F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(172, 0).addBox(-5.000F, -3.000F, -6.000F, 10.000F, 6.000F, 12.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.510F, -1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(217, 0).addBox(-4.000F, -2.500F, -4.500F, 8.000F, 5.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.210F, 9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(50, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.341F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(3.670F, -6.510F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(55, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(3.670F, -6.510F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(60, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-3.670F, -6.510F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(65, 19).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-3.670F, -6.510F, -18.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(70, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.440F, 0.000F, -0.200F)),
            PartPose.offsetAndRotation(5.580F, -6.010F, -10.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(75, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.437F, 0.002F, -0.200F)),
            PartPose.offsetAndRotation(5.580F, -6.010F, -9.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(80, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.434F, 0.003F, -0.200F)),
            PartPose.offsetAndRotation(5.580F, -6.010F, -7.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(85, 19).addBox(-0.400F, -0.500F, -3.500F, 8.000F, 1.000F, 7.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(5.000F, -4.010F, -4.500F, 0.0000F, -0.4887F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(135, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.425F, 0.008F, -0.200F)),
            PartPose.offsetAndRotation(-5.580F, -6.010F, -10.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(140, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.422F, 0.009F, -0.200F)),
            PartPose.offsetAndRotation(-5.580F, -6.010F, -9.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(145, 19).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.440F, 0.000F, -0.200F)),
            PartPose.offsetAndRotation(-5.580F, -6.010F, -7.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(150, 19).addBox(-7.600F, -0.500F, -3.500F, 8.000F, 1.000F, 7.000F, new CubeDeformation(0.003F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -4.010F, -4.500F, 0.0000F, 0.4887F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(200, 19).addBox(-2.500F, -0.500F, -2.000F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.010F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(0, 19).addBox(-3.000F, -2.000F, -4.000F, 6.000F, 4.000F, 8.000F, new CubeDeformation(-0.197F, -0.099F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.300F, 8.000F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(116, 19).addBox(-0.500F, -0.450F, -1.750F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, -0.044F, 0.250F)),
            PartPose.offsetAndRotation(3.500F, 2.200F, 0.000F, 0.0000F, -0.5934F, 0.0000F));
        tail1.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(181, 19).addBox(-4.500F, -0.450F, -1.750F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, -0.047F, 0.250F)),
            PartPose.offsetAndRotation(-3.500F, 2.200F, 0.000F, 0.0000F, 0.5934F, 0.0000F));
        tail1.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(219, 19).addBox(-0.500F, -7.000F, -2.000F, 1.000F, 9.000F, 4.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -2.000F, 0.000F, -0.7679F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(230, 19).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.035F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 2.000F, 6.000F, 0.7679F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(29, 19).addBox(-1.500F, -1.500F, -3.500F, 3.000F, 3.000F, 7.000F, new CubeDeformation(0.106F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.300F, 7.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(239, 19).addBox(-0.500F, -13.500F, -1.500F, 1.000F, 14.000F, 4.000F, new CubeDeformation(0.118F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 10.500F, -0.8727F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(0, 38).addBox(-0.500F, -1.000F, -1.750F, 1.000F, 8.000F, 4.000F, new CubeDeformation(0.050F, 0.000F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, 0.500F, 10.500F, 0.7854F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F * power;
        tail2.yRot = Mth.sin(age * speed - 1.0F) * 0.192F * power;
    }
}
