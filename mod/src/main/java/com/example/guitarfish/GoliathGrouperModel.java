package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GoliathGrouperModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GoliathGrouperModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.00F, -5.00F, -27.00F, 10.00F, 2.00F, 8F).texOffs(36, 0).addBox(-4.50F, -3.00F, -25.50F, 9.00F, 3.00F, 8F).texOffs(70, 0).addBox(-5.00F, -9.00F, -26.00F, 10.00F, 4.00F, 4F).texOffs(98, 0).addBox(-5.00F, -10.00F, -23.00F, 10.00F, 9.00F, 6F).texOffs(130, 0).addBox(-5.50F, -12.00F, -17.00F, 11.00F, 13.00F, 5F).texOffs(162, 0).addBox(-5.70F, -11.00F, -23.00F, 1.00F, 3.00F, 3F).texOffs(170, 0).addBox(4.70F, -11.00F, -23.00F, 1.00F, 3.00F, 3F).texOffs(178, 0).addBox(-6.00F, -16.00F, -12.00F, 12.00F, 18.00F, 14F).texOffs(0, 32).addBox(-5.50F, -14.00F, 2.00F, 11.00F, 15.00F, 6F).texOffs(34, 32).addBox(-0.10F, -21.00F, -9.00F, 0.20F, 6.00F, 14F).texOffs(63, 32).addBox(-4.10F, 1.00F, -13.00F, 0.20F, 5.00F, 8F).texOffs(80, 32).addBox(3.90F, 1.00F, -13.00F, 0.20F, 5.00F, 8F),
            PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1",
            CubeListBuilder.create().texOffs(97, 32).addBox(-4.00F, -12.00F, 0.00F, 8.00F, 11.00F, 9F).texOffs(131, 32).addBox(-0.10F, -19.00F, -1.00F, 0.20F, 8.00F, 11F).texOffs(154, 32).addBox(-0.10F, -2.00F, 1.00F, 0.20F, 6.00F, 9F),
            PartPose.offset(0F, 0F, 8F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2",
            CubeListBuilder.create().texOffs(173, 32).addBox(-2.50F, -10.00F, 0.00F, 5.00F, 7.00F, 7F),
            PartPose.offset(0F, 0F, 9F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3",
            CubeListBuilder.create().texOffs(197, 32).addBox(-0.10F, -14.00F, -1.00F, 0.20F, 15.00F, 11F),
            PartPose.offset(0F, 0F, 7F));
        body.addOrReplaceChild("side_fin0",
            CubeListBuilder.create().texOffs(0, 60).addBox(-0.10F, -5.00F, 0.0F, 0.20F, 10.0F, 11.0F),
            PartPose.offsetAndRotation(5.80F, -5.00F, -11.00F, 0.0F, 0.750F, 0.0F));
        body.addOrReplaceChild("side_fin1",
            CubeListBuilder.create().texOffs(26, 60).addBox(-0.10F, -5.00F, 0.0F, 0.20F, 10.0F, 11.0F),
            PartPose.offsetAndRotation(-5.80F, -5.00F, -11.00F, 0.0F, -0.750F, 0.0F));
        body.addOrReplaceChild("slope0",
            CubeListBuilder.create().texOffs(0, 83).addBox(-4.50F, 0.00F, 0.0F, 9.0F, 4.0F, 8.0F),
            PartPose.offsetAndRotation(0.0F, -9.00F, -26.00F, 0.644F, 0.0F, 0.0F));
        body.addOrReplaceChild("slope1",
            CubeListBuilder.create().texOffs(35, 83).addBox(-4.50F, 0.00F, 0.0F, 9.0F, 5.0F, 10.0F),
            PartPose.offsetAndRotation(0.0F, -13.50F, -20.00F, 0.301F, 0.0F, 0.0F));
        body.addOrReplaceChild("slope2",
            CubeListBuilder.create().texOffs(74, 83).addBox(-3.50F, 0.00F, 0.0F, 7.0F, 4.0F, 11.0F),
            PartPose.offsetAndRotation(0.0F, -16.00F, 1.00F, -0.381F, 0.0F, 0.0F));
        body.addOrReplaceChild("slope3",
            CubeListBuilder.create().texOffs(111, 83).addBox(-5.00F, -2.00F, 0.0F, 10.0F, 2.0F, 11.0F),
            PartPose.offsetAndRotation(0.0F, 0.20F, -26.80F, -0.165F, 0.0F, 0.0F));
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
