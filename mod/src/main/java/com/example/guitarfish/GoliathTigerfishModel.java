package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GoliathTigerfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, rear, tail;

    public GoliathTigerfishModel(ModelPart root) {
        this.root = root;
        this.rear = root.getChild("rear");
        this.tail = this.rear.getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, -8.0F, -8.0F, 3.0F, 6.0F, 11.0F)
            .texOffs(55, 0).addBox(-1.0F, -6.0F, -13.0F, 2.0F, 3.0F, 5.0F)
            .texOffs(70, 0).addBox(-1.0F, -5.0F, -15.0F, 2.0F, 1.0F, 2.0F)
            .texOffs(79, 0).addBox(-1.0F, -3.0F, -14.0F, 2.0F, 1.0F, 5.0F)
            .texOffs(0, 27).addBox(-0.50F, -9.00F, -2.00F, 1F, 1F, 5F, new CubeDeformation(0.06F)).texOffs(12, 27).addBox(-0.50F, -10.00F, -1.00F, 1F, 1F, 5F, new CubeDeformation(0.085F)).texOffs(24, 27).addBox(-0.50F, -11.00F, 1.00F, 1F, 1F, 3F, new CubeDeformation(0.06F)),
            PartPose.offset(0F, 24F, 0F));
        PartDefinition rear = root.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(29, 0).addBox(-1.0F, -7.0F, 0.0F, 2.0F, 4.0F, 6.0F)
            .texOffs(0, 34).addBox(-0.50F, -4.00F, 2.00F, 1F, 3F, 2F, new CubeDeformation(0.06F)).texOffs(6, 34).addBox(-0.50F, -3.00F, 4.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(10, 34).addBox(-0.50F, -4.00F, 1.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(14, 34).addBox(-0.50F, -4.00F, 0.00F, 1F, 1F, 1F, new CubeDeformation(0.06F)),
            PartPose.offset(0F, 24F, 3F));
        rear.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(46, 0).addBox(-0.5F, -6.0F, 0.0F, 1.0F, 2.0F, 3.0F)
            .texOffs(32, 27).addBox(-0.50F, -4.00F, 5.00F, 1F, 3F, 1F, new CubeDeformation(0.085F)).texOffs(36, 27).addBox(-0.50F, -3.00F, 6.00F, 1F, 2F, 2F, new CubeDeformation(0.06F)).texOffs(42, 27).addBox(-0.50F, -8.00F, 4.00F, 1F, 6F, 1F, new CubeDeformation(0.06F)).texOffs(46, 27).addBox(-0.50F, -7.00F, 3.00F, 1F, 4F, 1F, new CubeDeformation(0.085F)).texOffs(50, 27).addBox(-0.50F, -6.00F, 2.00F, 1F, 2F, 1F, new CubeDeformation(0.06F)).texOffs(54, 27).addBox(-0.50F, -9.00F, 5.00F, 1F, 3F, 1F, new CubeDeformation(0.085F)).texOffs(58, 27).addBox(-0.50F, -9.00F, 6.00F, 1F, 2F, 2F, new CubeDeformation(0.06F)),
            PartPose.offset(0F, 0F, 6F));
        root.addOrReplaceChild("a9", CubeListBuilder.create().texOffs(18, 34).addBox(-0.50F, 1.00F, 2.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)).texOffs(22, 34).addBox(-0.50F, 2.00F, 3.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(26, 34).addBox(-0.50F, -0.00F, 1.00F, 1F, 3F, 1F, new CubeDeformation(0.085F)).texOffs(30, 34).addBox(-0.50F, -0.00F, 0.00F, 1F, 2F, 1F, new CubeDeformation(0.06F)), PartPose.offsetAndRotation(1.6F, 19F, -6F, 0F, 0.45F, 0F));
        root.addOrReplaceChild("a10", CubeListBuilder.create().texOffs(34, 34).addBox(-0.50F, 1.00F, 2.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)).texOffs(38, 34).addBox(-0.50F, 2.00F, 3.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(42, 34).addBox(-0.50F, -0.00F, 1.00F, 1F, 3F, 1F, new CubeDeformation(0.085F)).texOffs(46, 34).addBox(-0.50F, -0.00F, 0.00F, 1F, 2F, 1F, new CubeDeformation(0.06F)), PartPose.offsetAndRotation(-1.6F, 19F, -6F, 0F, -0.45F, 0F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        rear.yRot = Mth.sin(age * 0.12F) * 0.080F;
        tail.yRot = Mth.sin(age * 0.12F - 1.0F) * 0.144F;
    }
}
