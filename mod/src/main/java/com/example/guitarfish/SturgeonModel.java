package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

/** drawn the way Tide draws its arapaima */
public class SturgeonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, head, rear, tail, fin;

    public SturgeonModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("front").getChild("head");
        this.rear = root.getChild("rear");
        this.tail = root.getChild("rear").getChild("tail");
        this.fin = root.getChild("rear").getChild("tail").getChild("fin");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -11F, -10F, 8F, 10F, 12F), PartPose.offset(0F, 24F, 0F));
        PartDefinition front = root.addOrReplaceChild("front", CubeListBuilder.create().texOffs(41, 0).addBox(-3.5F, -5F, -7F, 7F, 9F, 7F), PartPose.offset(0F, 19F, -10F));
        PartDefinition head = front.addOrReplaceChild("head", CubeListBuilder.create().texOffs(70, 0).addBox(-3F, -4F, -4F, 6F, 7F, 4F).texOffs(91, 0).addBox(-2.5F, -3F, -7F, 5F, 6F, 3F), PartPose.offset(0F, 0F, -7F));
        PartDefinition nose = head.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(108, 0).addBox(-2F, -1F, -2F, 4F, 4F, 2F).texOffs(0, 23).addBox(-1F, 0F, -7F, 2F, 2F, 5F).texOffs(15, 23).addBox(-1.5F, 3F, -2F, 3F, 2F, 0F), PartPose.offset(0F, 0F, -7F));
        PartDefinition rear = root.addOrReplaceChild("rear", CubeListBuilder.create().texOffs(22, 23).addBox(-3F, -4F, 0F, 6F, 8F, 13F).texOffs(0, 53).addBox(-0.50F, -5.00F, 5.00F, 1F, 1F, 6F, new CubeDeformation(0.06F)).texOffs(14, 53).addBox(-0.50F, -6.00F, 6.00F, 1F, 1F, 5F, new CubeDeformation(0.085F)).texOffs(26, 53).addBox(-0.50F, -7.00F, 7.00F, 1F, 1F, 4F, new CubeDeformation(0.06F)).texOffs(36, 53).addBox(-0.50F, 4.00F, 8.00F, 1F, 3F, 3F, new CubeDeformation(0.06F)).texOffs(44, 53).addBox(-0.50F, 4.00F, 6.00F, 1F, 2F, 2F, new CubeDeformation(0.085F)), PartPose.offset(0F, 18F, 2F));
        PartDefinition tail = rear.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(85, 23).addBox(-1.5F, -2F, 0F, 3F, 4F, 4F), PartPose.offset(0F, 0F, 13F));
        PartDefinition fin = tail.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(50, 53).addBox(-0.50F, -6.00F, 4.00F, 1F, 11F, 1F, new CubeDeformation(0.06F)).texOffs(54, 53).addBox(-0.50F, -2.00F, 5.00F, 1F, 7F, 1F, new CubeDeformation(0.085F)).texOffs(58, 53).addBox(-0.50F, -5.00F, 3.00F, 1F, 9F, 1F, new CubeDeformation(0.085F)).texOffs(0, 65).addBox(-0.50F, -3.00F, 1.00F, 1F, 6F, 2F, new CubeDeformation(0.06F)).texOffs(6, 65).addBox(-0.50F, -2.00F, 0.00F, 1F, 4F, 1F, new CubeDeformation(0.085F)).texOffs(10, 65).addBox(-0.50F, -4.00F, 2.00F, 1F, 1F, 1F, new CubeDeformation(0.110F)).texOffs(14, 65).addBox(-0.50F, -7.00F, 5.00F, 1F, 4F, 1F, new CubeDeformation(0.085F)).texOffs(18, 65).addBox(-0.50F, -7.00F, 6.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)).texOffs(22, 65).addBox(-0.50F, -8.00F, 7.00F, 1F, 3F, 1F, new CubeDeformation(0.085F)).texOffs(26, 65).addBox(-0.50F, -9.00F, 8.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)), PartPose.offset(0F, 0F, 3F));
        PartDefinition pecl = front.addOrReplaceChild("pecl", CubeListBuilder.create().texOffs(0, 48).addBox(-2.5F, 0F, 0F, 5F, 4F, 0F), PartPose.offsetAndRotation(3.5F, 3.5F, -3F, -0.6109F, -1.5708F, 0F));
        PartDefinition pecr = front.addOrReplaceChild("pecr", CubeListBuilder.create().texOffs(11, 48).addBox(-2.5F, 0F, 0F, 5F, 4F, 0F), PartPose.offsetAndRotation(-3.5F, 3.5F, -3F, -0.6109F, 1.5708F, 0F));
        PartDefinition pell = root.addOrReplaceChild("pell", CubeListBuilder.create().texOffs(22, 48).addBox(-2.0F, 0F, 0F, 4F, 3F, 0F), PartPose.offsetAndRotation(4F, 22F, 0F, -0.3491F, -1.5708F, 0F));
        PartDefinition pelr = root.addOrReplaceChild("pelr", CubeListBuilder.create().texOffs(31, 48).addBox(-2.0F, 0F, 0F, 4F, 3F, 0F), PartPose.offsetAndRotation(-4F, 22F, 0F, -0.3491F, 1.5708F, 0F));
        return LayerDefinition.create(mesh, 128, 96);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow easy wave toward the tail
        float t = age * 0.1F;
        head.yRot = Mth.sin(t + 0.8F) * 0.03F;
        rear.yRot = Mth.sin(t) * 0.07F;
        tail.yRot = Mth.sin(t - 0.8F) * 0.12F;
        fin.yRot = Mth.sin(t - 1.6F) * 0.18F;
    }
}
