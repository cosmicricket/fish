package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TrumpetfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[6];

    public TrumpetfishModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 6; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -8.370F, -9.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.869F, -29.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(9, 0).addBox(-1.000F, -1.000F, -5.000F, 2.000F, 2.000F, 10.000F, new CubeDeformation(-0.247F, -0.249F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.869F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(34, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.119F, -16.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(45, 0).addBox(-1.500F, -2.000F, -3.000F, 3.000F, 4.000F, 6.000F, new CubeDeformation(0.009F, -0.246F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.119F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(64, 0).addBox(-2.000F, -2.000F, -4.500F, 4.000F, 4.000F, 9.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(91, 0).addBox(-2.000F, -2.000F, -4.000F, 4.000F, 4.000F, 8.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(116, 0).addBox(-2.000F, -2.000F, -2.500F, 4.000F, 4.000F, 5.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(135, 0).addBox(-1.500F, -1.500F, -1.000F, 3.000F, 3.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(146, 0).addBox(-1.500F, -1.500F, -3.500F, 3.000F, 3.000F, 7.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(167, 0).addBox(-1.000F, -1.000F, -3.000F, 2.000F, 2.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(184, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.341F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(1.650F, -6.869F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(191, 0).addBox(-0.700F, -1.000F, 0.000F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.288F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(2.000F, 3.001F, 1.000F, 0.0000F, -0.5236F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(200, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.335F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(-1.650F, -6.869F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(207, 0).addBox(-0.300F, -1.000F, 0.000F, 1.000F, 2.000F, 3.000F, new CubeDeformation(-0.282F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-2.000F, 3.001F, 1.000F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(216, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.250F, -0.100F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -4.169F, -29.300F, 0.4363F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(221, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.247F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 3.500F, -0.6109F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(226, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.244F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 6.500F, -0.6109F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(231, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.241F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 0.500F, -0.6109F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(236, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.238F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 3.500F, -0.6109F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(241, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.235F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 6.500F, -0.6109F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(246, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.232F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.099F, 1.500F, -0.6109F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(0, 14).addBox(-0.500F, -3.500F, -3.000F, 1.000F, 4.000F, 6.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.001F, 1.000F, -0.3840F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(15, 14).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 4.000F, 6.000F, new CubeDeformation(-0.097F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 4.001F, 1.000F, 0.3840F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(30, 14).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.094F, 0.003F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 5.750F, 0.0000F, -0.0000F, 0.0000F));
        seg6.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(35, 14).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(-0.091F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 1.750F, 0.0000F, -0.0000F, 0.0000F));
        seg6.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(46, 14).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.138F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg6.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(53, 14).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.285F, -0.292F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.501F, 7.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave running back to the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.1F - i * 0.85F) * (0.025F + i * 0.014F);
        }
    }
}
