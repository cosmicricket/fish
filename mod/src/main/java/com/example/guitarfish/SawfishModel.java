package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SawfishModel extends HierarchicalModel<Bowmouth> {
    private final ModelPart root, tail1, tail2, tail3;

    public SawfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.50F, 0.00F, -34.00F, 5.00F, 1.00F, 18F).texOffs(46, 0).addBox(-5.00F, 0.40F, -33.00F, 10.00F, 0.20F, 17F).texOffs(100, 0).addBox(-4.00F, -1.00F, -16.00F, 8.00F, 2.00F, 3F).texOffs(122, 0).addBox(-5.00F, -1.00F, -13.00F, 10.00F, 2.00F, 4F).texOffs(150, 0).addBox(-6.00F, -2.00F, -9.00F, 12.00F, 3.00F, 3F).texOffs(180, 0).addBox(-6.00F, -3.00F, -6.00F, 12.00F, 4.00F, 13F),
            PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1",
            CubeListBuilder.create().texOffs(0, 19).addBox(-4.00F, -3.00F, 0.00F, 8.00F, 4.00F, 8F),
            PartPose.offset(0F, 0F, 7F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2",
            CubeListBuilder.create().texOffs(32, 19).addBox(-3.00F, -2.00F, 0.00F, 6.00F, 3.00F, 7F),
            PartPose.offset(0F, 0F, 8F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3",
            CubeListBuilder.create().texOffs(58, 19).addBox(-1.50F, -1.50F, 0.00F, 3.00F, 2.00F, 3F),
            PartPose.offset(0F, 0F, 7F));
        body.addOrReplaceChild("fin0",
            CubeListBuilder.create().texOffs(0, 33).addBox(-2.00F, -0.50F, 0.00F, 15.0F, 1.0F, 7.0F),
            PartPose.offsetAndRotation(3.00F, 0.50F, -8.00F, 0.00F, -0.65F, 0.0F));
        body.addOrReplaceChild("fin1",
            CubeListBuilder.create().texOffs(45, 33).addBox(-13.00F, -0.50F, 0.00F, 15.0F, 1.0F, 7.0F),
            PartPose.offsetAndRotation(-3.00F, 0.50F, -8.00F, 0.00F, 0.65F, 0.0F));
        body.addOrReplaceChild("fin2",
            CubeListBuilder.create().texOffs(90, 33).addBox(-2.00F, -0.50F, 0.00F, 10.0F, 1.0F, 4.0F),
            PartPose.offsetAndRotation(3.00F, 0.70F, 6.00F, 0.00F, -0.65F, 0.0F));
        body.addOrReplaceChild("fin3",
            CubeListBuilder.create().texOffs(119, 33).addBox(-8.00F, -0.50F, 0.00F, 10.0F, 1.0F, 4.0F),
            PartPose.offsetAndRotation(-3.00F, 0.70F, 6.00F, 0.00F, 0.65F, 0.0F));
        tail1.addOrReplaceChild("fin4",
            CubeListBuilder.create().texOffs(148, 33).addBox(-1.00F, -10.00F, -2.50F, 2.0F, 10.0F, 5.0F),
            PartPose.offsetAndRotation(0.00F, -1.00F, 3.00F, -0.70F, 0.00F, 0.0F));
        tail2.addOrReplaceChild("fin5",
            CubeListBuilder.create().texOffs(163, 33).addBox(-1.00F, -8.00F, -2.00F, 2.0F, 8.0F, 4.0F),
            PartPose.offsetAndRotation(0.00F, -0.50F, 3.00F, -0.70F, 0.00F, 0.0F));
        tail3.addOrReplaceChild("fin6",
            CubeListBuilder.create().texOffs(176, 33).addBox(-1.00F, -14.00F, -2.00F, 2.0F, 14.0F, 4.0F),
            PartPose.offsetAndRotation(0.00F, 1.00F, 1.00F, -0.85F, 0.00F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Bowmouth e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = e.isInWater() ? 0.18F : 0.9F;
        float power = e.isInWater() && e.onGround() ? 0.2F : 1F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
