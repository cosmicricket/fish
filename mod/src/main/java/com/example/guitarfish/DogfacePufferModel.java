package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// the chunky build with its dark muzzle and a slow tail
public class DogfacePufferModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail;

    public DogfacePufferModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("body").getChild("torso").getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21.5F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3F, -2.5F, -5F, 6F, 5F, 10F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-1F, -1.5F, 0F, 2F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 5F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(40, 0).addBox(0F, -2.5F, 0F, 0F, 5F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 2F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(46, 0).addBox(0F, -2F, 0F, 0F, 2F, 4F),
            PartPose.offsetAndRotation(0F, -2.5F, 0F, 0F, 0F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("anal_fin", CubeListBuilder.create()
            .texOffs(54, 0).addBox(0F, 0F, 0F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0F, 2.5F, 1F, 0F, 0F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-2F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, -1F, 0F, 0F, -0.5F));
        PartDefinition b7 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(68, 0).addBox(0F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(3F, 1F, -1F, 0F, 0F, 0.5F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail.yRot = Mth.sin(age * 0.25F) * 0.18F;
    }
}
