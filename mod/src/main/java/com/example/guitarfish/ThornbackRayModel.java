package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// Hybrid Aquatic's square stingray shape, with a thornback's diamond and thorns painted on
public class ThornbackRayModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail, leftFront, leftBack, rightFront, rightBack;

    public ThornbackRayModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("tail");
        this.leftFront = root.getChild("left_front");
        this.leftBack = root.getChild("left_back");
        this.rightFront = root.getChild("right_front");
        this.rightBack = root.getChild("right_back");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3F, -0.5F, -5F, 6F, 1F, 8F)
            .texOffs(29, 0).addBox(-2F, -1.5F, -4F, 4F, 1F, 3F)
            .texOffs(44, 0).addBox(1.5F, -1.5F, -4F, 1F, 1F, 1F, new CubeDeformation(0.025F))
            .texOffs(49, 0).addBox(-2.5F, -1.5F, -4F, 1F, 1F, 1F, new CubeDeformation(0.025F))
            .texOffs(54, 0).addBox(-1F, -0.5F, -7F, 2F, 1F, 2F)
            .texOffs(63, 0).addBox(0F, -1.5F, -1F, 0F, 1F, 1F)
            .texOffs(66, 0).addBox(0F, -1.5F, 1F, 0F, 1F, 1F)
            .texOffs(69, 0).addBox(2F, -1.5F, -2F, 0F, 1F, 1F, new CubeDeformation(0.025F))
            .texOffs(72, 0).addBox(-2F, -1.5F, -2F, 0F, 1F, 1F, new CubeDeformation(0.025F)),
            PartPose.offset(0F, 23F, 0F));
        root.addOrReplaceChild("left_front", CubeListBuilder.create()
            .texOffs(75, 0).addBox(-1F, 0F, -2.5F, 7F, 0F, 5F),
            PartPose.offset(2F, 23F, -2.5F));
        root.addOrReplaceChild("left_back", CubeListBuilder.create()
            .texOffs(100, 0).addBox(-1F, 0F, -2.5F, 7F, 0F, 5F),
            PartPose.offset(2F, 23F, 2.5F));
        root.addOrReplaceChild("right_front", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-6F, 0F, -2.5F, 7F, 0F, 5F),
            PartPose.offset(-2F, 23F, -2.5F));
        root.addOrReplaceChild("right_back", CubeListBuilder.create()
            .texOffs(25, 10).addBox(-6F, 0F, -2.5F, 7F, 0F, 5F),
            PartPose.offset(-2F, 23F, 2.5F));
        root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(50, 10).addBox(-0.5F, -0.5F, 0F, 1F, 1F, 8F)
            .texOffs(69, 10).addBox(-0.5F, 0F, 8F, 1F, 0F, 3F)
            .texOffs(78, 10).addBox(0F, -2.5F, 5F, 0F, 2F, 2F)
            .texOffs(83, 10).addBox(0F, -1.5F, 8F, 0F, 1F, 2F, new CubeDeformation(0.025F))
            .texOffs(88, 10).addBox(0F, -1F, 9F, 0F, 2F, 2F)
            .texOffs(93, 10).addBox(0F, -1.5F, 0F, 0F, 1F, 1F)
            .texOffs(96, 10).addBox(0F, -1.5F, 2F, 0F, 1F, 1F)
            .texOffs(99, 10).addBox(0F, -1.5F, 4F, 0F, 1F, 1F)
            .texOffs(102, 10).addBox(0F, -1.5F, 7F, 0F, 1F, 1F),
            PartPose.offset(0F, 23F, 3F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow ripple down each wing, a little stronger while it is moving
        float strength = 0.07F + Math.min(amount, 1.0F) * 0.08F;
        float front = Mth.sin(age * 0.16F) * strength;
        float back = Mth.sin(age * 0.16F - 1.2F) * strength;
        leftFront.zRot = -front;
        rightFront.zRot = front;
        leftBack.zRot = -back;
        rightBack.zRot = back;
        tail.yRot = Mth.sin(age * 0.09F) * 0.1F;
    }
}
