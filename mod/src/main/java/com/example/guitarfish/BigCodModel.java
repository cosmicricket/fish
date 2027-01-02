package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// the big cod: heavy head, stepped jaw and a chin whisker
public class BigCodModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public BigCodModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 21.5F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0F, 0F, 1F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0F, 0F, 4F));
        body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5F, -5F, -9F, 5F, 5F, 4F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("upper", CubeListBuilder.create()
            .texOffs(18, 0).addBox(-2F, -4.5F, -11F, 4F, 3F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("lower", CubeListBuilder.create()
            .texOffs(30, 0).addBox(-1.5F, -1.5F, -10.5F, 3F, 1.5F, 1.5F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(40, 0).addBox(-2.5F, -5.5F, -5F, 5F, 6F, 6F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(62, 0).addBox(-2F, -4.5F, 0F, 4F, 4F, 4F), PartPose.offset(0F, 0F, 0F));
        tail2.addOrReplaceChild("stalk", CubeListBuilder.create()
            .texOffs(78, 0).addBox(-1F, -3.5F, 0F, 2F, 2F, 3F), PartPose.offset(0F, 0F, 0F));
        tail2.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(88, 0).addBox(0F, -5F, 3F, 0F, 5F, 3F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("d1", CubeListBuilder.create()
            .texOffs(94, 0).addBox(0F, -8.5F, -4F, 0F, 3F, 3F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("d2", CubeListBuilder.create()
            .texOffs(100, 0).addBox(0F, -7.5F, 0F, 0F, 3F, 3F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("d3", CubeListBuilder.create()
            .texOffs(106, 0).addBox(0F, -6F, 2.5F, 0F, 2F, 3F, new CubeDeformation(0.025F)), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("a1", CubeListBuilder.create()
            .texOffs(112, 0).addBox(0F, -0.5F, 0F, 0F, 2F, 3F), PartPose.offset(0F, 0F, 0F));
        tail1.addOrReplaceChild("a2", CubeListBuilder.create()
            .texOffs(118, 0).addBox(0F, -1.5F, 3F, 0F, 2F, 3F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pec_l", CubeListBuilder.create()
            .texOffs(0, 12).addBox(2.55F, -2.5F, -5F, 0F, 2F, 4F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pec_r", CubeListBuilder.create()
            .texOffs(8, 12).addBox(-2.55F, -2.5F, -5F, 0F, 2F, 4F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pel_l", CubeListBuilder.create()
            .texOffs(16, 12).addBox(1.5F, 0.5F, -6F, 0F, 2F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("pel_r", CubeListBuilder.create()
            .texOffs(20, 12).addBox(-1.5F, 0.5F, -6F, 0F, 2F, 2F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("barbel", CubeListBuilder.create()
            .texOffs(24, 12).addBox(-0.5F, 0F, -10.6F, 1F, 1F, 1F), PartPose.offset(0F, 0F, 0F));
        body.addOrReplaceChild("barbel2", CubeListBuilder.create()
            .texOffs(28, 12).addBox(-0.5F, 1F, -11.6F, 1F, 1F, 1F), PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = -Mth.sin(age * 0.22F) * 0.14F;
        tail2.yRot = -Mth.sin(age * 0.22F - 0.9F) * 0.22F;
    }
}
