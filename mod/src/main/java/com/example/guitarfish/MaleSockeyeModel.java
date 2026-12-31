package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class MaleSockeyeModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1;

    public MaleSockeyeModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 20.000F, 0.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.500F));
        body.addOrReplaceChild("front", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.5F, -7.5F, 3F, 5F, 11F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("hump", CubeListBuilder.create().texOffs(30, 20).addBox(-1.5F, -3.5F, -4.5F, 3F, 1F, 8F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(56, 0).addBox(-1F, -2.0F, -10.5F, 2F, 4F, 3F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("snout", CubeListBuilder.create().texOffs(56, 8).addBox(-1F, -2.0F, -13.5F, 2F, 3F, 3F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(70, 0).addBox(0F, -5.5F, -2.5F, 0F, 2F, 5F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("bottomfin", CubeListBuilder.create().texOffs(94, 0).addBox(0F, 1.5F, 2.5F, 0F, 2F, 3F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("rfin", CubeListBuilder.create().texOffs(102, 0).addBox(-1.55F, 1.5F, -7.5F, 0F, 2F, 2F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        body.addOrReplaceChild("lfin", CubeListBuilder.create().texOffs(102, 0).addBox(1.55F, 1.5F, -7.5F, 0F, 2F, 2F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        tail1.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 20).addBox(-1.5F, -2.5F, 0F, 3F, 4F, 5F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        tail1.addOrReplaceChild("tailfin", CubeListBuilder.create().texOffs(82, 0).addBox(0F, -2.5F, 5F, 0F, 5F, 5F), PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = -Mth.sin(age * 0.25F) * 0.12F;
    }
}
