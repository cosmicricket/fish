package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

class TideSnailModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;

    TideSnailModel(ModelPart root) { this.root = root; }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {}

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -8F, 0F, 4F, 7F, 6F)
            .texOffs(21, 0).addBox(-2F, -8F, -3F, 4F, 4F, 3F)
            .texOffs(36, 0).addBox(-1.5F, -4F, -2F, 3F, 3F, 2F)
            .texOffs(47, 0).addBox(-1.5F, -3F, -5F, 3F, 2F, 3F)
            .texOffs(60, 0).addBox(-1.5F, -4F, -7F, 0F, 2F, 2F)
            .texOffs(60, 0).addBox(1.5F, -4F, -7F, 0F, 2F, 2F)
            .texOffs(65, 0).addBox(-2.5F, -1F, -1F, 5F, 1F, 8F)
            .texOffs(92, 0).addBox(-2F, -1F, -6F, 4F, 1F, 5F),
            PartPose.offset(0F, 24F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
