package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

/** drawn the way Tide draws its arapaima */
public class PaddlefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, head, rear, tail, fin;

    public PaddlefishModel(ModelPart root) {
        this.root = root;
        this.head = root.getChild("front").getChild("head");
        this.rear = root.getChild("rear");
        this.tail = root.getChild("rear").getChild("tail");
        this.fin = root.getChild("rear").getChild("tail").getChild("fin");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -9F, -10F, 7F, 8F, 12F), PartPose.offset(0F, 24F, 0F));
        PartDefinition front = root.addOrReplaceChild("front", CubeListBuilder.create().texOffs(39, 0).addBox(-3F, -3F, -6F, 6F, 6F, 6F), PartPose.offset(0F, 19.5F, -10F));
        PartDefinition head = front.addOrReplaceChild("head", CubeListBuilder.create().texOffs(64, 0).addBox(-2F, -2F, -5F, 4F, 4F, 5F).texOffs(83, 0).addBox(-1.5F, -1F, -12F, 3F, 1F, 7F).texOffs(104, 0).addBox(-2.5F, -1F, -17F, 5F, 1F, 5F), PartPose.offset(0F, 0F, -6F));
        PartDefinition rear = root.addOrReplaceChild("rear", CubeListBuilder.create().texOffs(0, 21).addBox(-3F, -4F, 0F, 6F, 8F, 13F).texOffs(0, 44).addBox(-0.50F, -5.00F, 7.00F, 1F, 1F, 6F, new CubeDeformation(0.06F)).texOffs(14, 44).addBox(-0.50F, -6.00F, 8.00F, 1F, 1F, 5F, new CubeDeformation(0.085F)).texOffs(26, 44).addBox(-0.50F, -7.00F, 9.00F, 1F, 1F, 4F, new CubeDeformation(0.06F)).texOffs(36, 44).addBox(-0.50F, 4.00F, 9.00F, 1F, 3F, 4F, new CubeDeformation(0.06F)).texOffs(46, 44).addBox(-0.50F, 4.00F, 7.00F, 1F, 2F, 2F, new CubeDeformation(0.085F)), PartPose.offset(0F, 19F, 2F));
        PartDefinition tail = rear.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(65, 21).addBox(-1.5F, -2F, 0F, 3F, 4F, 3F), PartPose.offset(0F, -0.5F, 13F));
        PartDefinition fin = tail.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(52, 44).addBox(-0.50F, 2.00F, 6.00F, 1F, 5F, 2F, new CubeDeformation(0.06F)).texOffs(58, 44).addBox(-0.50F, 1.00F, 4.00F, 1F, 5F, 2F, new CubeDeformation(0.110F)).texOffs(0, 51).addBox(-0.50F, -5.00F, 3.00F, 1F, 10F, 1F, new CubeDeformation(0.085F)).texOffs(4, 51).addBox(-0.50F, -4.00F, 1.00F, 1F, 8F, 2F, new CubeDeformation(0.06F)).texOffs(10, 51).addBox(-0.50F, -3.00F, 0.00F, 1F, 6F, 1F, new CubeDeformation(0.085F)).texOffs(14, 51).addBox(-0.50F, -6.00F, 4.00F, 1F, 5F, 2F, new CubeDeformation(0.06F)).texOffs(20, 51).addBox(-0.50F, -7.00F, 6.00F, 1F, 5F, 2F, new CubeDeformation(0.085F)), PartPose.offset(0F, 0F, 2F));
        PartDefinition pecl = front.addOrReplaceChild("pecl", CubeListBuilder.create().texOffs(95, 21).addBox(-2.0F, 0F, 0F, 4F, 3F, 0F), PartPose.offsetAndRotation(3F, 2.5F, -2F, -0.6109F, -1.5708F, 0F));
        PartDefinition pecr = front.addOrReplaceChild("pecr", CubeListBuilder.create().texOffs(104, 21).addBox(-2.0F, 0F, 0F, 4F, 3F, 0F), PartPose.offsetAndRotation(-3F, 2.5F, -2F, -0.6109F, 1.5708F, 0F));
        PartDefinition pell = root.addOrReplaceChild("pell", CubeListBuilder.create().texOffs(113, 21).addBox(-1.5F, 0F, 0F, 3F, 3F, 0F), PartPose.offsetAndRotation(2.5F, 22F, 0F, -0.3491F, -1.5708F, 0F));
        PartDefinition pelr = root.addOrReplaceChild("pelr", CubeListBuilder.create().texOffs(120, 21).addBox(-1.5F, 0F, 0F, 3F, 3F, 0F), PartPose.offsetAndRotation(-2.5F, 22F, 0F, -0.3491F, 1.5708F, 0F));
        return LayerDefinition.create(mesh, 128, 64);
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
