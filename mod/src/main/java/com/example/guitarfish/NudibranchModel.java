package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

// The same shape and texture layout as Hybrid Aquatic's nudibranch, moving the same way
class NudibranchModel extends HierarchicalModel<Nudibranch> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, body, gills, right, left;

    NudibranchModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        gills = body.getChild("gills");
        right = body.getChild("right_antennae");
        left = body.getChild("left_antennae");
    }

    static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 0.0F));
        PartDefinition gills = body.addOrReplaceChild("gills",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.065F, -1.004F, 3.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -1.55F, 1.5F, -7.5F * DEG, 0.0F, 0.0F));
        gills.addOrReplaceChild("frill",
                CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -0.5F, -0.5F, 2.0F, 2.0F, 2.0F),
                PartPose.offsetAndRotation(0.707F, -1.065F, 0.496F, 0.0F, -45.0F * DEG, 0.0F));
        body.addOrReplaceChild("main", CubeListBuilder.create()
                .texOffs(1, 14).addBox(-2.5F, -1.5F, -4.5F, 5.0F, 3.0F, 9.0F)
                .texOffs(1, 1).addBox(-4.0F, 0.5F, -6.0F, 8.0F, 0.0F, 12.0F),
                PartPose.offset(0.0F, -0.5F, 0.0F));
        body.addOrReplaceChild("right_antennae",
                CubeListBuilder.create().texOffs(0, 5).addBox(-0.5F, -3.0F, 0.5F, 1.0F, 3.0F, 0.0F),
                PartPose.offsetAndRotation(-1.0F, -1.5F, -4.0F, 0.0F, 0.0F, -15.0F * DEG));
        body.addOrReplaceChild("left_antennae",
                CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -3.0F, 0.5F, 1.0F, 3.0F, 0.0F),
                PartPose.offsetAndRotation(1.0F, -1.5F, -4.0F, 0.0F, 0.0F, 15.0F * DEG));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Nudibranch animal, float swing, float amount, float age, float yaw, float pitch) {
        float t = animal.isNoAi() ? 0.0F : age * 4.5F * DEG;
        float sin = Mth.sin(t), cos = Mth.cos(t);
        body.xRot = sin * 2.5F * DEG;
        gills.xRot = (-7.5F + sin * 10.0F) * DEG;
        gills.yRot = cos * 5.0F * DEG;
        gills.zRot = cos * 5.0F * DEG;
        right.xRot = left.xRot = cos * -10.0F * DEG;
        right.yRot = left.yRot = sin * 10.0F * DEG;
    }
}
