package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class GreenAbaloneModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;

    GreenAbaloneModel(ModelPart root) { this.root = root; }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {}

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5F, -2F, -4F, 10F, 1F, 8F)
            .texOffs(37, 0).addBox(-3F, -2F, -6F, 6F, 1F, 2F)
            .texOffs(54, 0).addBox(-3F, -2F, 4F, 6F, 1F, 2F)
            .texOffs(71, 0).addBox(-4F, -3F, -4F, 8F, 1F, 8F)
            .texOffs(104, 0).addBox(-3F, -3F, -5F, 6F, 1F, 1F)
            .texOffs(0, 10).addBox(-3F, -3F, 4F, 6F, 1F, 1F)
            .texOffs(15, 10).addBox(-3F, -4F, -1F, 5F, 1F, 4F)
            .texOffs(34, 10).addBox(-2F, -4F, -2F, 3F, 1F, 1F)
            .texOffs(43, 10).addBox(-2F, -4F, 3F, 3F, 1F, 1F)
            .texOffs(52, 10).addBox(-6F, -1F, -5F, 12F, 1F, 10F)
            .texOffs(97, 10).addBox(-4F, -1F, -7F, 8F, 1F, 2F)
            .texOffs(97, 10).addBox(-4F, -1F, 5F, 8F, 1F, 2F)
            .texOffs(0, 22).addBox(-4F, 0F, -4F, 8F, 1F, 8F)
            .texOffs(33, 22).addBox(-3F, 0F, -5F, 6F, 1F, 1F)
            .texOffs(33, 22).addBox(-3F, 0F, 4F, 6F, 1F, 1F)
            .texOffs(48, 22).addBox(0F, -3F, -6F, 1F, 1F, 1F)
            .texOffs(48, 22).addBox(2F, -4F, -4F, 1F, 1F, 1F)
            .texOffs(48, 22).addBox(3F, -4F, -2F, 1F, 1F, 1F)
            .texOffs(48, 22).addBox(3F, -4F, 0F, 1F, 1F, 1F)
            .texOffs(48, 22).addBox(3F, -4F, 2F, 1F, 1F, 1F)
            .texOffs(53, 22).addBox(3.5F, -5F, -2F, 0F, 1F, 1F)
            .texOffs(53, 22).addBox(3.5F, -5F, 0F, 0F, 1F, 1F)
            .texOffs(56, 22).addBox(-8F, -0.5F, -3F, 2F, 0F, 1F)
            .texOffs(63, 22).addBox(-8F, -0.5F, 2F, 2F, 0F, 1F)
            .texOffs(63, 22).addBox(6F, -0.5F, -3F, 2F, 0F, 1F)
            .texOffs(56, 22).addBox(6F, -0.5F, 2F, 2F, 0F, 1F)
            .texOffs(70, 22).addBox(-3F, -0.5F, 7F, 1F, 0F, 2F)
            .texOffs(77, 22).addBox(2F, -0.5F, 7F, 1F, 0F, 2F)
            .texOffs(70, 22).addBox(-2F, -0.5F, -9F, 1F, 0F, 2F, new CubeDeformation(0.025F))
            .texOffs(84, 22).addBox(-2F, -1.5F, -7.5F, 1F, 1F, 1F)
            .texOffs(70, 22).addBox(0F, -0.5F, -9F, 1F, 0F, 2F, new CubeDeformation(0.025F))
            .texOffs(84, 22).addBox(0F, -1.5F, -7.5F, 1F, 1F, 1F),
            PartPose.offset(0F, 23F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
