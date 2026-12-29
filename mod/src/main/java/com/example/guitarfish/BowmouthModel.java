package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BowmouthModel extends HierarchicalModel<Bowmouth> {
    private final ModelPart root, tail1, tail2, tail3;

    public BowmouthModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -1.00F, -18F, 8F, 2F, 3F).texOffs(22, 0).addBox(-5F, -2.00F, -15F, 10F, 3F, 3F).texOffs(48, 0).addBox(-6F, -3.00F, -12F, 12F, 4F, 3F).texOffs(78, 0).addBox(-6F, -4.00F, -9F, 12F, 5F, 3F).texOffs(108, 0).addBox(-6F, -5.00F, -6F, 12F, 6F, 4F).texOffs(140, 0).addBox(-6F, -6.00F, -2F, 12F, 7F, 8F).texOffs(180, 0).addBox(-9F, -0.50F, -19F, 18F, 0F, 13F).texOffs(0, 15).addBox(-18F, 0.00F, -8F, 36F, 0F, 16F).texOffs(104, 15).addBox(-10F, 0.40F, 8F, 20F, 0F, 8F).texOffs(160, 15).addBox(-5F, -4.00F, -12F, 1F, 1F, 3F).texOffs(168, 15).addBox(4F, -4.00F, -12F, 1F, 1F, 3F).texOffs(176, 15).addBox(-1F, -7.00F, -2F, 2F, 1F, 8F), PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(196, 15).addBox(-4F, -5.00F, 0F, 8F, 6F, 7F).texOffs(226, 15).addBox(0F, -14.00F, 2F, 0F, 9F, 9F), PartPose.offset(0F, 0F, 6F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 33).addBox(-2.5F, -4.00F, 0F, 5F, 4F, 10F).texOffs(30, 33).addBox(0F, -11.00F, 4F, 0F, 7F, 7F), PartPose.offset(0F, 0F, 7F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(45, 33).addBox(0F, -10.00F, -1F, 0F, 15F, 11F), PartPose.offset(0F, 0F, 10F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Bowmouth e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.25F : 0.9F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.18F;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.25F;
    }
}
