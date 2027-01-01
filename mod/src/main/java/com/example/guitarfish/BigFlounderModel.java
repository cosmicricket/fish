package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// flat on the sand: the body and side fringes ripple, no higher than a pixel
public class BigFlounderModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, rear, left, right;

    public BigFlounderModel(ModelPart root) {
        this.root = root;
        this.rear = root.getChild("rear");
        this.left = root.getChild("front").getChild("fin_l");
        this.right = root.getChild("front").getChild("fin_r");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p0 = root.addOrReplaceChild("front", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6F, -1F, -14F, 12F, 2F, 14F),
            PartPose.offsetAndRotation(0F, 23F, 5F, 0F, 0F, 0F));
        PartDefinition p1 = p0.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(54, 0).addBox(-4F, -1F, -2F, 8F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, -14F, 0F, 0F, 0F));
        PartDefinition p2 = p0.addOrReplaceChild("fin_l", CubeListBuilder.create()
            .texOffs(0, 18).addBox(0F, 0F, -7F, 5F, 0F, 14F),
            PartPose.offsetAndRotation(6F, 0F, -7F, 0F, 0F, 0F));
        PartDefinition p3 = p0.addOrReplaceChild("fin_r", CubeListBuilder.create()
            .texOffs(40, 18).addBox(-5F, 0F, -7F, 5F, 0F, 14F),
            PartPose.offsetAndRotation(-6F, 0F, -7F, 0F, 0F, 0F));
        PartDefinition p4 = p0.addOrReplaceChild("fin_top", CubeListBuilder.create()
            .texOffs(76, 0).addBox(-1.5F, 0F, 0F, 3F, 0F, 5F),
            PartPose.offsetAndRotation(0F, -1F, -11F, 0.3491F, 0F, 0F));
        PartDefinition p5 = root.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(0, 34).addBox(-6F, 0F, 0F, 12F, 0F, 7F),
            PartPose.offsetAndRotation(0F, 23F, 5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float move = Math.min(1.0F, amount * 6.0F);
        rear.xRot = Mth.sin(age * 0.25F) * (0.03F + 0.12F * move);
        float fringe = Mth.sin(age * 0.18F) * (0.04F + 0.08F * move);
        left.zRot = -Math.abs(fringe);
        right.zRot = Math.abs(fringe);
    }
}
