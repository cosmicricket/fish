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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.407F, -6.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 5.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 5.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-0.500F, -0.500F, -3.500F, 1.000F, 1.000F, 7.000F, new CubeDeformation(0.200F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.800F, -15.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(17, 0).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(-0.197F, -0.049F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -3.150F, -19.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(26, 0).addBox(-1.500F, -1.500F, -3.000F, 3.000F, 3.000F, 6.000F, new CubeDeformation(-0.194F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.700F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(45, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(0.009F, 0.154F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.750F, -12.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(52, 0).addBox(-1.000F, -1.500F, -3.000F, 2.000F, 3.000F, 6.000F, new CubeDeformation(0.212F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.707F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(69, 0).addBox(-1.000F, -1.500F, -3.000F, 2.000F, 3.000F, 6.000F, new CubeDeformation(0.215F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.707F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(86, 0).addBox(-1.000F, -1.500F, -2.000F, 2.000F, 3.000F, 4.000F, new CubeDeformation(0.218F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.707F, 2.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(99, 0).addBox(-1.000F, -1.000F, -0.500F, 2.000F, 2.000F, 1.000F, new CubeDeformation(-0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.707F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(106, 0).addBox(-1.000F, -1.000F, -2.500F, 2.000F, 2.000F, 5.000F, new CubeDeformation(-0.197F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.707F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(121, 0).addBox(-0.500F, -1.000F, -1.000F, 1.000F, 2.000F, 2.000F, new CubeDeformation(0.056F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.758F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(128, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.291F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.807F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(137, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.288F, -0.044F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -1.343F, 3.750F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(144, 0).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.285F, -0.042F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, 2.957F, 3.750F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(151, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.282F, 0.009F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 0.807F, 5.750F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(158, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, 0.200F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.807F, 3.700F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(163, 0).addBox(-0.500F, -1.000F, -2.500F, 1.000F, 2.000F, 5.000F, new CubeDeformation(-0.297F, -0.099F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.293F, 1.500F, 0.2793F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(176, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.394F, 0.203F, 0.100F)),
            PartPose.offsetAndRotation(1.400F, -3.100F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(181, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.391F, 0.204F, 0.000F)),
            PartPose.offsetAndRotation(1.400F, -3.100F, -8.900F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(186, 0).addBox(-0.450F, -1.000F, 0.200F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.338F, -0.194F, 0.200F)),
            PartPose.offsetAndRotation(1.300F, 0.907F, 0.000F, 0.0000F, 0.5236F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(193, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.385F, 0.207F, 0.100F)),
            PartPose.offsetAndRotation(-1.400F, -3.100F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.382F, 0.209F, 0.000F)),
            PartPose.offsetAndRotation(-1.400F, -3.100F, -8.900F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(203, 0).addBox(-0.550F, -1.000F, 0.200F, 1.000F, 2.000F, 2.000F, new CubeDeformation(-0.350F, -0.200F, 0.200F)),
            PartPose.offsetAndRotation(-1.300F, 0.907F, 0.000F, 0.0000F, -0.5236F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave running back to the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.12F - i * 0.85F) * (0.03F + i * 0.02F);
        }
    }
}
