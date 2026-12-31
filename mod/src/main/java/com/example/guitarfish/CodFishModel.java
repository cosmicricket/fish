package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CodFishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1;

    public CodFishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 22.000F, -2.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 7.000F));
        body.addOrReplaceChild("main", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -2F, 0F, 2F, 4F, 7F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(11, 0).addBox(-1F, -2F, -3F, 2F, 4F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -2F, -1F, 2F, 3F, 1F),
            PartPose.offsetAndRotation(0F, 0F, -3F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("rfin", CubeListBuilder.create().texOffs(22, 1).addBox(-2F, 0F, -1F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(-1F, 1F, 0F, 0F, 0F, -0.78540F));
        body.addOrReplaceChild("lfin", CubeListBuilder.create().texOffs(22, 4).addBox(0F, 0F, -1F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(1F, 1F, 0F, 0F, 0F, 0.78540F));
        body.addOrReplaceChild("topfin", CubeListBuilder.create().texOffs(20, -6).addBox(0F, -1F, -1F, 0F, 1F, 6F),
            PartPose.offsetAndRotation(0F, -2F, 0F, 0F, 0F, 0.00000F));
        tail1.addOrReplaceChild("tailfin", CubeListBuilder.create().texOffs(22, 3).addBox(0F, -2F, 0F, 0F, 4F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = -Mth.sin(age * 0.3F) * 0.25F;
    }
}
