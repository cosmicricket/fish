package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class TarponModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public TarponModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(15, 0).addBox(-2.500F, -9.000F, -8.000F, 5F, 7F, 10F)
            .texOffs(46, 0).addBox(0.000F, -15.000F, -3.000F, 0F, 6F, 6F)
            .texOffs(80, 0).addBox(-2.000F, -9.000F, -13.000F, 4F, 5F, 5F)
            .texOffs(15, 22).addBox(-2.000F, -5.000F, -14.000F, 4F, 3F, 6F, new CubeDeformation(0.025F))
            .texOffs(49, 22).addBox(0.000F, -2.000F, -4.000F, 0F, 2F, 4F)
            .texOffs(58, 22).addBox(-2.000F, -9.000F, -15.000F, 4F, 3F, 2F)
            .texOffs(71, 22).addBox(-2.000F, -6.000F, -16.000F, 4F, 3F, 2F)
            .texOffs(84, 22).addBox(-2.000F, -7.000F, -17.000F, 4F, 2F, 1F)
            .texOffs(95, 22).addBox(-7.500F, -2.000F, -8.000F, 5F, 0F, 3F)
            .texOffs(112, 22).addBox(2.500F, -2.000F, -8.000F, 5F, 0F, 3F),
            PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
            .texOffs(59, 0).addBox(-2.000F, -8.000F, 0.000F, 4F, 5F, 6F)
            .texOffs(99, 0).addBox(0.000F, -9.000F, 1.000F, 0F, 1F, 9F, new CubeDeformation(0.025F))
            .texOffs(0, 22).addBox(0.000F, -3.000F, 0.000F, 0F, 3F, 7F),
            PartPose.offset(0F, 0F, 2.000F));
        tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.000F, -12.000F, 3.000F, 0F, 14F, 7F)
            .texOffs(36, 22).addBox(-1.000F, -7.000F, 0.000F, 2F, 3F, 4F),
            PartPose.offset(0F, 0F, 6.000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail1.yRot = Mth.sin(age * 0.16F) * 0.07F;
        tail2.yRot = Mth.sin(age * 0.16F - 1.0F) * 0.14F;
    }
}
