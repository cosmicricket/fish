package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GoliathGrouperModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, rear, tail;

    public GoliathGrouperModel(ModelPart root) {
        this.root = root;
        this.rear = root.getChild("rear");
        this.tail = this.rear.getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0F, -11.0F, -7.0F, 8.0F, 10.0F, 13.0F)
            .texOffs(90, 0).addBox(-3.5F, -11.0F, -13.0F, 7.0F, 10.0F, 6.0F)
            .texOffs(0, 24).addBox(-3.0F, -9.0F, -16.0F, 6.0F, 6.0F, 3.0F)
            .texOffs(19, 24).addBox(-3.0F, -3.0F, -16.0F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.025F))
            .texOffs(0, 44).addBox(-0.50F, -13.00F, -7.00F, 1F, 2F, 15F, new CubeDeformation(0.06F)).texOffs(32, 44).addBox(-0.50F, -12.00F, 8.00F, 1F, 1F, 1F, new CubeDeformation(0.085F)).texOffs(36, 44).addBox(-0.50F, -14.00F, -6.00F, 1F, 1F, 1F, new CubeDeformation(0.085F)).texOffs(40, 44).addBox(-0.50F, -14.00F, -4.00F, 1F, 1F, 1F, new CubeDeformation(0.085F)).texOffs(44, 44).addBox(-0.50F, -14.00F, -2.00F, 1F, 1F, 1F, new CubeDeformation(0.085F)).texOffs(48, 44).addBox(-0.50F, -14.00F, 0.00F, 1F, 1F, 1F, new CubeDeformation(0.085F)).texOffs(52, 44).addBox(-0.50F, -14.00F, 5.00F, 1F, 1F, 3F, new CubeDeformation(0.085F))
            .texOffs(18, 61).addBox(-0.50F, -3.00F, 7.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)).texOffs(22, 61).addBox(-0.50F, -2.00F, 8.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(26, 61).addBox(-0.50F, -3.00F, 6.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(30, 61).addBox(-0.50F, -2.00F, 9.00F, 1F, 1F, 1F, new CubeDeformation(0.06F)).texOffs(34, 61).addBox(-0.50F, -3.00F, 5.00F, 1F, 1F, 1F, new CubeDeformation(0.06F)),
            PartPose.offset(0F, 24F, 0F));
        PartDefinition rear = root.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(43, 0).addBox(-3.0F, -10.0F, 0.0F, 6.0F, 8.0F, 5.0F),
            PartPose.offset(0F, 24F, 6F));
        rear.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(66, 0).addBox(-2.0F, -8.0F, 0.0F, 4.0F, 4.0F, 3.0F)
            .texOffs(81, 0).addBox(-1.0F, -7.0F, 3.0F, 2.0F, 2.0F, 2.0F)
            .texOffs(0, 61).addBox(-0.50F, -10.00F, 7.00F, 1F, 8F, 2F, new CubeDeformation(0.06F)).texOffs(6, 61).addBox(-0.50F, -9.00F, 6.00F, 1F, 6F, 1F, new CubeDeformation(0.085F)).texOffs(10, 61).addBox(-0.50F, -9.00F, 9.00F, 1F, 6F, 1F, new CubeDeformation(0.085F)).texOffs(14, 61).addBox(-0.50F, -8.00F, 5.00F, 1F, 4F, 1F, new CubeDeformation(0.06F)),
            PartPose.offset(0F, 0F, 5F));
        root.addOrReplaceChild("a10", CubeListBuilder.create().texOffs(38, 61).addBox(-0.50F, 1.00F, 2.00F, 1F, 4F, 2F, new CubeDeformation(0.06F)).texOffs(44, 61).addBox(-0.50F, -0.00F, 1.00F, 1F, 4F, 1F, new CubeDeformation(0.085F)).texOffs(48, 61).addBox(-0.50F, 2.00F, 4.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(52, 61).addBox(-0.50F, -0.00F, 0.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)), PartPose.offsetAndRotation(4.1F, 17F, -7F, 0F, 0.45F, 0F));
        root.addOrReplaceChild("a11", CubeListBuilder.create().texOffs(56, 61).addBox(-0.50F, 1.00F, 2.00F, 1F, 4F, 2F, new CubeDeformation(0.06F)).texOffs(0, 71).addBox(-0.50F, -0.00F, 1.00F, 1F, 4F, 1F, new CubeDeformation(0.085F)).texOffs(4, 71).addBox(-0.50F, 2.00F, 4.00F, 1F, 2F, 1F, new CubeDeformation(0.085F)).texOffs(8, 71).addBox(-0.50F, -0.00F, 0.00F, 1F, 3F, 1F, new CubeDeformation(0.06F)), PartPose.offsetAndRotation(-4.1F, 17F, -7F, 0F, -0.45F, 0F));
        return LayerDefinition.create(mesh, 128, 96);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        rear.yRot = Mth.sin(age * 0.08F) * 0.055F;
        tail.yRot = Mth.sin(age * 0.08F - 1.0F) * 0.099F;
    }
}
