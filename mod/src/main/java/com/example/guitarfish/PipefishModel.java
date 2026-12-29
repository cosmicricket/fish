package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PipefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[5];

    public PipefishModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.509F, -4.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 4.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 2.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.500F, -7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(9, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.201F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.700F, -5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(16, 0).addBox(-0.500F, -1.000F, -2.000F, 1.000F, 2.000F, 4.000F, new CubeDeformation(0.006F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.909F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(27, 0).addBox(-0.500F, -1.000F, -1.500F, 1.000F, 2.000F, 3.000F, new CubeDeformation(0.009F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.909F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(36, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(0.012F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 1.909F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(43, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.085F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.009F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(52, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.332F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.009F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(59, 0).addBox(-0.500F, -1.000F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.350F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.009F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(64, 0).addBox(-0.500F, -0.500F, -1.500F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.347F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.709F, 0.500F, -0.1396F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(73, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.434F, -0.147F, -0.150F)),
            PartPose.offsetAndRotation(0.510F, -1.700F, -5.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(78, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.431F, -0.316F, -0.320F)),
            PartPose.offsetAndRotation(0.580F, -1.700F, -5.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(83, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.428F, -0.144F, -0.150F)),
            PartPose.offsetAndRotation(-0.510F, -1.700F, -5.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(88, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.425F, -0.312F, -0.320F)),
            PartPose.offsetAndRotation(-0.580F, -1.700F, -5.050F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave running back to the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.12F - i * 0.85F) * (0.035F + i * 0.022F);
        }
    }
}
