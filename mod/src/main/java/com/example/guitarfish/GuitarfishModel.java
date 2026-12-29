package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuitarfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public GuitarfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-1.00F, 0.00F, -23.00F, 2.00F, 1.00F, 5F).texOffs(14, 0).addBox(-2.00F, -1.00F, -18.00F, 4.00F, 2.00F, 4F).texOffs(30, 0).addBox(-3.00F, -2.00F, -14.00F, 6.00F, 3.00F, 6F).texOffs(54, 0).addBox(-4.00F, -3.00F, -8.00F, 8.00F, 4.00F, 8F).texOffs(86, 0).addBox(-4.00F, -4.00F, 0.00F, 8.00F, 5.00F, 7F),
            PartPose.offset(0F, 22F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1",
            CubeListBuilder.create().texOffs(116, 0).addBox(-3.00F, -3.00F, 0.00F, 6.00F, 4.00F, 9F),
            PartPose.offset(0F, 0F, 7F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2",
            CubeListBuilder.create().texOffs(146, 0).addBox(-2.00F, -2.00F, 0.00F, 4.00F, 3.00F, 8F),
            PartPose.offset(0F, 0F, 9F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3",
            CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 8F));
        tail1.addOrReplaceChild("fin0",
            CubeListBuilder.create().texOffs(0, 15).addBox(-1.00F, -9.00F, -2.50F, 2.0F, 9.0F, 5.0F),
            PartPose.offsetAndRotation(0.00F, -1.00F, 4.00F, -0.70F, 0.00F, 0.0F));
        tail2.addOrReplaceChild("fin1",
            CubeListBuilder.create().texOffs(15, 15).addBox(-1.00F, -8.00F, -2.00F, 2.0F, 8.0F, 4.0F),
            PartPose.offsetAndRotation(0.00F, -0.50F, 3.00F, -0.70F, 0.00F, 0.0F));
        tail3.addOrReplaceChild("fin2",
            CubeListBuilder.create().texOffs(28, 15).addBox(-1.00F, -13.00F, -2.00F, 2.0F, 13.0F, 4.0F),
            PartPose.offsetAndRotation(0.00F, 0.50F, 1.00F, -0.85F, 0.00F, 0.0F));
        body.addOrReplaceChild("plate0",
            CubeListBuilder.create().texOffs(0, 34).addBox(-1.20F, -0.02F, 0.0F, 1.20F, 1.0F, 24.58F),
            PartPose.offsetAndRotation(0.90F, 0.0F, -21.90F, 0.0F, 0.415F, 0.0F));
        body.addOrReplaceChild("plate1",
            CubeListBuilder.create().texOffs(55, 34).addBox(0.00F, -0.02F, 0.0F, 1.20F, 1.0F, 24.58F),
            PartPose.offsetAndRotation(-0.90F, 0.0F, -21.90F, 0.0F, -0.415F, 0.0F));
        body.addOrReplaceChild("plate2",
            CubeListBuilder.create().texOffs(110, 34).addBox(-3.00F, 0.00F, 0.0F, 3.00F, 1.0F, 20.10F),
            PartPose.offsetAndRotation(2.70F, 0.0F, -17.80F, 0.0F, 0.415F, 0.0F));
        body.addOrReplaceChild("plate3",
            CubeListBuilder.create().texOffs(160, 34).addBox(0.00F, 0.00F, 0.0F, 3.00F, 1.0F, 20.10F),
            PartPose.offsetAndRotation(-2.70F, 0.0F, -17.80F, 0.0F, -0.415F, 0.0F));
        body.addOrReplaceChild("plate4",
            CubeListBuilder.create().texOffs(210, 34).addBox(-3.00F, -0.03F, 0.0F, 6.00F, 1.0F, 6.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -16.00F, 0.0F, 0.000F, 0.0F));
        body.addOrReplaceChild("plate5",
            CubeListBuilder.create().texOffs(0, 63).addBox(-5.50F, -0.04F, 0.0F, 11.00F, 1.0F, 6.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -10.00F, 0.0F, 0.000F, 0.0F));
        body.addOrReplaceChild("plate6",
            CubeListBuilder.create().texOffs(37, 63).addBox(-8.00F, -0.05F, 0.0F, 16.00F, 1.0F, 5.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, -4.00F, 0.0F, 0.000F, 0.0F));
        body.addOrReplaceChild("plate7",
            CubeListBuilder.create().texOffs(82, 63).addBox(-4.00F, -0.01F, 0.0F, 8.00F, 1.0F, 2.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, 1.00F, 0.0F, 0.000F, 0.0F));
        body.addOrReplaceChild("plate8",
            CubeListBuilder.create().texOffs(105, 63).addBox(-2.50F, -0.06F, 0.0F, 2.50F, 1.0F, 7.21F),
            PartPose.offsetAndRotation(10.90F, 0.0F, 0.90F, 0.0F, -1.275F, 0.0F));
        body.addOrReplaceChild("plate9",
            CubeListBuilder.create().texOffs(128, 63).addBox(0.00F, -0.06F, 0.0F, 2.50F, 1.0F, 7.21F),
            PartPose.offsetAndRotation(-10.90F, 0.0F, 0.90F, 0.0F, 1.275F, 0.0F));
        body.addOrReplaceChild("plate10",
            CubeListBuilder.create().texOffs(151, 63).addBox(-3.00F, -0.02F, 0.0F, 3.00F, 1.0F, 8.94F),
            PartPose.offsetAndRotation(4.00F, 0.0F, 5.00F, 0.0F, 0.464F, 0.0F));
        body.addOrReplaceChild("plate11",
            CubeListBuilder.create().texOffs(178, 63).addBox(0.00F, -0.02F, 0.0F, 3.00F, 1.0F, 8.94F),
            PartPose.offsetAndRotation(-4.00F, 0.0F, 5.00F, 0.0F, -0.464F, 0.0F));
        body.addOrReplaceChild("plate12",
            CubeListBuilder.create().texOffs(205, 63).addBox(-2.00F, -0.06F, 0.0F, 2.00F, 1.0F, 5.39F),
            PartPose.offsetAndRotation(8.00F, 0.0F, 13.00F, 0.0F, -1.951F, 0.0F));
        body.addOrReplaceChild("plate13",
            CubeListBuilder.create().texOffs(223, 63).addBox(0.00F, -0.06F, 0.0F, 2.00F, 1.0F, 5.39F),
            PartPose.offsetAndRotation(-8.00F, 0.0F, 13.00F, 0.0F, 1.951F, 0.0F));
        body.addOrReplaceChild("plate14",
            CubeListBuilder.create().texOffs(0, 76).addBox(-3.50F, -0.04F, 0.0F, 7.00F, 1.0F, 6.00F),
            PartPose.offsetAndRotation(0.00F, 0.0F, 5.00F, 0.0F, 0.000F, 0.0F));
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
