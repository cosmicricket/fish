package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CobiaModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public CobiaModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(13, 0).addBox(-3.000F, -7.000F, -10.000F, 6F, 5F, 10F)
            .texOffs(46, 0).addBox(-3.150F, -6.000F, -10.000F, 0F, 5F, 10F)
            .texOffs(67, 0).addBox(3.150F, -6.000F, -10.000F, 0F, 5F, 10F)
            .texOffs(19, 17).addBox(-3.000F, -6.000F, -14.000F, 6F, 3F, 4F)
            .texOffs(55, 17).addBox(0.000F, -8.000F, -6.000F, 0F, 1F, 6F)
            .texOffs(68, 17).addBox(-2.500F, -3.000F, -15.000F, 5F, 1F, 5F)
            .texOffs(102, 17).addBox(0.000F, -2.000F, -7.000F, 0F, 2F, 3F)
            .texOffs(109, 17).addBox(-2.000F, -5.000F, -16.000F, 4F, 2F, 2F),
            PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
            .texOffs(88, 0).addBox(0.000F, -9.000F, 0.000F, 0F, 3F, 11F)
            .texOffs(111, 0).addBox(0.000F, -2.000F, 1.000F, 0F, 2F, 8F)
            .texOffs(0, 17).addBox(-2.000F, -6.000F, 0.000F, 4F, 4F, 5F)
            .texOffs(40, 17).addBox(-1.500F, -6.000F, 5.000F, 3F, 3F, 4F),
            PartPose.offset(0F, 0F, 0.000F));
        tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0.000F, -9.000F, 3.000F, 0F, 10F, 6F)
            .texOffs(89, 17).addBox(-1.000F, -5.000F, 0.000F, 2F, 2F, 4F),
            PartPose.offset(0F, 0F, 9.000F));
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
