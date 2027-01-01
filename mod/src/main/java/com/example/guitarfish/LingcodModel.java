package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// big mouthed and long backed, built at the same pixel size as the haddock
public class LingcodModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public LingcodModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 22.5F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0F, 0F, 1F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0F, 0F, 4F));
        body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -3F, -7F, 4F, 3F, 3F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("upper", CubeListBuilder.create()
            .texOffs(14, 0).addBox(-1.5F, -3F, -8F, 3F, 2F, 1F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("lower", CubeListBuilder.create()
            .texOffs(22, 0).addBox(-1.5F, -1F, -8.5F, 3F, 1F, 1.5F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-1.5F, -3F, -4F, 3F, 3F, 5F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(48, 0).addBox(-1F, -3F, 0F, 2F, 2.5F, 4F), PartPose.offset(0F, 0F, 0F));
        tail2.addOrReplaceChild("stalk", CubeListBuilder.create()
            .texOffs(0, 8).addBox(-0.5F, -2.5F, 0F, 1F, 1.5F, 2F), PartPose.offset(0F, 0F, 0F));
        tail2.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(6, 8).addBox(0F, -3.5F, 2F, 0F, 3.5F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("d1", CubeListBuilder.create()
            .texOffs(10, 8).addBox(0F, -5F, -4F, 0F, 2F, 4F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("d2", CubeListBuilder.create()
            .texOffs(18, 8).addBox(0F, -4.5F, -0.5F, 0F, 1.5F, 5F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("a1", CubeListBuilder.create()
            .texOffs(28, 8).addBox(0F, -0.5F, 0F, 0F, 1F, 4F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pec_l", CubeListBuilder.create()
            .texOffs(36, 8).addBox(2.05F, -2F, -4F, 0F, 2.5F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pec_r", CubeListBuilder.create()
            .texOffs(40, 8).addBox(-2.05F, -2F, -4F, 0F, 2.5F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pel_l", CubeListBuilder.create()
            .texOffs(44, 8).addBox(1F, 0F, -5F, 0F, 1F, 1F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pel_r", CubeListBuilder.create()
            .texOffs(46, 8).addBox(-1F, 0F, -5F, 0F, 1F, 1F), PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = -Mth.sin(age * 0.22F) * 0.14F;
        tail2.yRot = -Mth.sin(age * 0.22F - 0.9F) * 0.22F;
    }
}
