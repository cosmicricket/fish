package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class NarwhalModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public NarwhalModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -2.494F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.139F, 3.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 6.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -4.500F, -4.500F, 10.000F, 9.000F, 9.000F, new CubeDeformation(-0.200F, -0.100F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -6.139F, -14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(39, 0).addBox(-5.000F, -4.500F, -6.500F, 10.000F, 9.000F, 13.000F, new CubeDeformation(0.203F, -0.098F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -6.139F, -3.200F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(140, 0).addBox(-2.500F, -1.000F, -2.000F, 5.000F, 2.000F, 4.000F, new CubeDeformation(-0.088F, -0.194F, -0.000F)),
            PartPose.offsetAndRotation(6.299F, -2.108F, -5.371F, -0.2796F, -0.3395F, 0.7115F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(184, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.434F, -0.011F, -0.020F)),
            PartPose.offsetAndRotation(4.864F, -5.419F, -14.720F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(189, 0).addBox(-2.500F, -1.000F, -2.000F, 5.000F, 2.000F, 4.000F, new CubeDeformation(-0.100F, -0.200F, -0.000F)),
            PartPose.offsetAndRotation(-6.299F, -2.108F, -5.371F, -0.2796F, 0.3395F, -0.7115F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(233, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.446F, -0.017F, -0.020F)),
            PartPose.offsetAndRotation(-4.864F, -5.419F, -14.720F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 23).addBox(-0.500F, -0.500F, -5.000F, 1.000F, 1.000F, 10.000F, new CubeDeformation(0.229F, 0.225F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -5.659F, -23.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(23, 23).addBox(-0.500F, -0.500F, -5.000F, 1.000F, 1.000F, 10.000F, new CubeDeformation(-0.088F, -0.094F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -5.659F, -33.600F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(86, 0).addBox(-4.000F, -3.000F, -3.500F, 8.000F, 6.000F, 7.000F, new CubeDeformation(0.006F, 0.203F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, 0.400F, 3.800F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(117, 0).addBox(-2.500F, -1.500F, -3.000F, 5.000F, 3.000F, 6.000F, new CubeDeformation(-0.091F, 0.105F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.400F, 3.600F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(159, 0).addBox(-3.500F, -0.500F, -2.500F, 7.000F, 1.000F, 5.000F, new CubeDeformation(0.115F, 0.107F, -0.100F)),
            PartPose.offsetAndRotation(2.638F, 0.600F, 3.726F, -0.0000F, -0.4189F, 0.0000F));
        tail3.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(208, 0).addBox(-3.500F, -0.500F, -2.500F, 7.000F, 1.000F, 5.000F, new CubeDeformation(0.128F, 0.126F, -0.075F)),
            PartPose.offsetAndRotation(-2.638F, 0.600F, 3.726F, 0.0000F, 0.4189F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.11F;
        tail1.xRot = Mth.sin(age * speed) * 0.06F;
        tail2.xRot = Mth.sin(age * speed - 0.9F) * 0.11F;
        tail3.xRot = Mth.sin(age * speed - 1.8F) * 0.18F;
    }
}
