package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SandDollarModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public SandDollarModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -1.000F, 99.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 900.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 100.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -0.500F, -1.000F, 8.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, -6.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-6.000F, -0.500F, -1.000F, 12.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(50, 0).addBox(-7.000F, -0.500F, -3.000F, 14.000F, 1.000F, 6.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(91, 0).addBox(-6.000F, -0.500F, -1.000F, 12.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(120, 0).addBox(-4.000F, -0.500F, -1.000F, 8.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.700F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(141, 0).addBox(-5.000F, -0.500F, -4.000F, 10.000F, 1.000F, 8.000F, new CubeDeformation(0.000F, -0.150F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.750F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(178, 0).addBox(-3.000F, -0.500F, -3.000F, 6.000F, 1.000F, 6.000F, new CubeDeformation(0.000F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.350F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
