package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class AlligatorGarModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public AlligatorGarModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.00F, -3.00F, -24.00F, 4.00F, 3.00F, 10F).texOffs(28, 0).addBox(-1.50F, 0.00F, -23.00F, 3.00F, 1.00F, 9F).texOffs(52, 0).addBox(-3.00F, -4.00F, -14.00F, 6.00F, 5.00F, 6F).texOffs(76, 0).addBox(-3.50F, -5.00F, -8.00F, 7.00F, 7.00F, 14F).texOffs(118, 0).addBox(-3.80F, -1.00F, -7.00F, 0.20F, 6.00F, 7F).texOffs(133, 0).addBox(3.60F, -1.00F, -7.00F, 0.20F, 6.00F, 7F).texOffs(148, 0).addBox(-3.80F, 0.00F, 3.00F, 0.20F, 4.00F, 5F).texOffs(159, 0).addBox(3.60F, 0.00F, 3.00F, 0.20F, 4.00F, 5F),
            PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1",
            CubeListBuilder.create().texOffs(170, 0).addBox(-3.00F, -4.50F, 0.00F, 6.00F, 6.00F, 8F).texOffs(198, 0).addBox(-0.10F, -8.50F, 1.00F, 0.20F, 4.00F, 7F).texOffs(213, 0).addBox(-0.10F, 1.00F, 2.00F, 0.20F, 4.00F, 6F),
            PartPose.offset(0F, 0F, 6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2",
            CubeListBuilder.create().texOffs(226, 0).addBox(-2.00F, -3.50F, 0.00F, 4.00F, 4.00F, 4F),
            PartPose.offset(0F, 0F, 8F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3",
            CubeListBuilder.create().texOffs(0, 21).addBox(-0.10F, -5.50F, -1.00F, 0.20F, 8.00F, 7F),
            PartPose.offset(0F, 0F, 4F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.18F : 0.9F;
        float power = e.isInWater() && e.onGround() ? 0.2F : 1F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
