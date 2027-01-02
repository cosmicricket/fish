package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SalmonidModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1;

    public SalmonidModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
    }

    // dorado keeps the head half a pixel lower than the back
    public SalmonidModel(ModelPart root, boolean stepped) {
        this(root);
        if (stepped) root.getChild("body").getChild("head").y = 0.5F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 20.000F, -8.000F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("front", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, -2.5F, 0F, 3F, 5F, 8F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(22, 0).addBox(-1F, -2.5F, -3F, 2F, 4F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("topfront", CubeListBuilder.create().texOffs(2, 1).addBox(0F, 0F, 0F, 0F, 2F, 3F, new CubeDeformation(0.025F)),
            PartPose.offsetAndRotation(0F, -4.5F, 5F, 0F, 0F, 0.00000F));
        body.addOrReplaceChild("rfin", CubeListBuilder.create().texOffs(-4, 0).addBox(-2F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(-1.5F, 1.5F, 0F, 0F, 0F, -0.78540F));
        body.addOrReplaceChild("lfin", CubeListBuilder.create().texOffs(0, 0).addBox(0F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(1.5F, 1.5F, 0F, 0F, 0F, 0.78540F));
        tail1.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 13).addBox(-1.5F, -2.5F, 0F, 3F, 5F, 8F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0.00000F));
        tail1.addOrReplaceChild("tailfin", CubeListBuilder.create().texOffs(20, 10).addBox(0F, -2.5F, 0F, 0F, 5F, 6F),
            PartPose.offsetAndRotation(0F, 0F, 8F, 0F, 0F, 0.00000F));
        tail1.addOrReplaceChild("topback", CubeListBuilder.create().texOffs(0, 2).addBox(0F, 0F, 0F, 0F, 2F, 4F),
            PartPose.offsetAndRotation(0F, -4.5F, -1F, 0F, 0F, 0.00000F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = -Mth.sin(age * 0.25F) * 0.12F;
    }
}
