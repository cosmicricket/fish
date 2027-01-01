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
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -1F, -5.5F, 5F, 1F, 1F),
            PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(12, 0).addBox(-4.5F, -1F, -4.5F, 9F, 1F, 2F),
            PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(34, 0).addBox(-5.5F, -1F, -2.5F, 11F, 1F, 5F),
            PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(66, 0).addBox(-4.5F, -1F, 2.5F, 9F, 1F, 2F),
            PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(88, 0).addBox(-2.5F, -1F, 4.5F, 5F, 1F, 1F),
            PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
