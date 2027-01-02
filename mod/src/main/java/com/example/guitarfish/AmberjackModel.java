package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class AmberjackModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public AmberjackModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = root.getChild("body").getChild("tail1").getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.000F, -9.000F, -9.500F, 6F, 9F, 11F)
            .texOffs(94, 0).addBox(-2.000F, -7.500F, -14.500F, 4F, 5F, 5F)
            .texOffs(11, 21).addBox(0.000F, -11.000F, -7.000F, 0F, 2F, 6F)
            .texOffs(24, 21).addBox(-2.000F, -2.500F, -13.500F, 4F, 2F, 4F)
            .texOffs(41, 21).addBox(0.000F, 0.000F, -7.000F, 0F, 2F, 3F)
            .texOffs(48, 21).addBox(-7.000F, -2.500F, -7.000F, 4F, 0F, 3F)
            .texOffs(63, 21).addBox(3.000F, -2.500F, -7.000F, 4F, 0F, 3F),
            PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create()
            .texOffs(50, 0).addBox(-2.000F, -8.000F, 0.000F, 4F, 7F, 7F)
            .texOffs(73, 0).addBox(0.000F, -12.000F, -1.500F, 0F, 4F, 10F)
            .texOffs(113, 0).addBox(0.000F, -1.000F, 0.500F, 0F, 3F, 7F),
            PartPose.offset(0F, 0F, 1.500F));
        tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
            .texOffs(35, 0).addBox(0.000F, -11.000F, 1.500F, 0F, 13F, 7F)
            .texOffs(0, 21).addBox(-1.000F, -7.000F, 0.000F, 2F, 5F, 3F),
            PartPose.offset(0F, 0F, 7.000F));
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
