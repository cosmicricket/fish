package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuitarfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GuitarfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1F, 0.00F, -22F, 2F, 1F, 4F).texOffs(12, 0).addBox(-2F, -1.00F, -18F, 4F, 2F, 4F).texOffs(28, 0).addBox(-3F, -2.00F, -14F, 6F, 3F, 6F).texOffs(52, 0).addBox(-4F, -3.00F, -8F, 8F, 4F, 8F).texOffs(84, 0).addBox(-4F, -4.00F, 0F, 8F, 5F, 7F).texOffs(114, 0).addBox(-11F, 0.50F, -24F, 22F, 0F, 29F).texOffs(0, 30).addBox(-8F, 0.60F, 5F, 16F, 0F, 8F), PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(48, 30).addBox(-3F, -3.00F, 0F, 6F, 4F, 9F).texOffs(78, 30).addBox(0F, -10.00F, 1F, 0F, 7F, 8F), PartPose.offset(0F, 0F, 7F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(95, 30).addBox(-2F, -2.00F, 0F, 4F, 3F, 8F).texOffs(119, 30).addBox(0F, -8.00F, 0F, 0F, 6F, 7F), PartPose.offset(0F, 0F, 9F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(134, 30).addBox(0F, -7.00F, -2F, 0F, 11F, 10F), PartPose.offset(0F, 0F, 8F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.25F : 0.9F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.18F;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.25F;
    }
}
