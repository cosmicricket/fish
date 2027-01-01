package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// the shape of Koopa's ocellated river ray, in a black diamond coat
public class BlackDiamondRayModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail;

    public BlackDiamondRayModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4F, -2F, -5F, 8F, 2F, 9F)
            .texOffs(0, 13).addBox(-4F, -1F, -7F, 8F, 1F, 2F)
            .texOffs(0, 19).addBox(-6F, -1F, -6F, 2F, 1F, 11F)
            .texOffs(16, 16).addBox(4F, -1F, -6F, 2F, 1F, 11F)
            .texOffs(26, 0).addBox(-4F, -1F, 4F, 3F, 1F, 2F)
            .texOffs(26, 4).addBox(1F, -1F, 4F, 3F, 1F, 2F),
            PartPose.offset(0F, 24F, 0F));
        root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(29, 5).addBox(-0.5F, -1.5F, 0F, 1F, 1F, 9F),
            PartPose.offset(0F, 24F, 4F));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail.yRot = Mth.sin(age * 0.1F) * 0.12F;
    }
}
