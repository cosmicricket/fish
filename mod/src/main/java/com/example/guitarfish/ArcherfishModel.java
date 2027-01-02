package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ArcherfishModel extends HierarchicalModel<Archerfish> {
    private final ModelPart root, tail;

    public ArcherfishModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("body").getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 22F, 0F));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0F, 0F, 6F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.00F, -9.00F, -3.00F, 4.00F, 7.00F, 6.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(22, 0).addBox(-1.50F, -8.00F, 3.00F, 3.00F, 5.00F, 3.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(36, 0).addBox(-2.02F, -8.00F, -5.00F, 4.00F, 4.00F, 2.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(50, 0).addBox(-1.50F, -7.40F, -7.00F, 3.00F, 2.00F, 3.00F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(64, 0).addBox(-1.50F, 0.00F, 0.00F, 3.00F, 2.00F, 5.00F, new CubeDeformation(0.025F)),
            PartPose.offsetAndRotation(0F, -5.60F, -8.00F, 0.273F, 0F, 0F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(82, 0).addBox(-1.50F, -2.00F, 0.00F, 3.00F, 2.00F, 7.00F),
            PartPose.offsetAndRotation(0F, -4.40F, -8.00F, -0.722F, 0F, 0F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(104, 0).addBox(-0.01F, -12.00F, 0.50F, 0.02F, 4.50F, 6.50F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(0, 15).addBox(-0.01F, -4.00F, 0.00F, 0.02F, 5.00F, 7.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(17, 15).addBox(-1.01F, -2.50F, -2.00F, 0.02F, 2.50F, 2.50F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(25, 15).addBox(0.99F, -2.50F, -2.00F, 0.02F, 2.50F, 2.50F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(33, 15).addBox(-2.13F, -6.00F, -1.00F, 0.02F, 2.00F, 3.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(42, 15).addBox(2.11F, -6.00F, -1.00F, 0.02F, 2.00F, 3.00F),
            PartPose.offsetAndRotation(0F, 2.00F, 0.00F, 0.000F, 0F, 0F));
        tail.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(51, 15).addBox(-1.00F, -7.00F, 6.00F, 2.00F, 3.00F, 2.00F),
            PartPose.offsetAndRotation(0F, 2.00F, -6.00F, 0.000F, 0F, 0F));
        tail.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(61, 15).addBox(-0.01F, -9.00F, 7.50F, 0.02F, 7.00F, 4.50F),
            PartPose.offsetAndRotation(0F, 2.00F, -6.00F, 0.000F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Archerfish e, float swing, float amount, float age, float yaw, float pitch) {
        // no tail wiggle: it is small enough to just glide
    }
}
