package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

// a little cone of checked whorls over a flat foot
class PeriwinkleModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;

    PeriwinkleModel(ModelPart root) { this.root = root; }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {}

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4F, -6F, -3F, 8F, 5F, 7F)
            .texOffs(30, 0).addBox(-3F, -8F, -2F, 6F, 2F, 5F)
            .texOffs(0, 12).addBox(-2F, -10F, -0.5F, 4F, 2F, 3F)
            .texOffs(16, 12).addBox(-1F, -11F, 0.5F, 2F, 1F, 2F)
            .texOffs(0, 20).addBox(-2.5F, -1F, -5F, 5F, 1F, 9F)
            .texOffs(32, 20).addBox(-1.5F, -3F, -6F, 3F, 2F, 3F)
            .texOffs(46, 20).addBox(-1.5F, -3F, -8F, 1F, 1F, 2F)
            .texOffs(46, 20).addBox(0.5F, -3F, -8F, 1F, 1F, 2F),
            PartPose.offset(0F, 24F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
