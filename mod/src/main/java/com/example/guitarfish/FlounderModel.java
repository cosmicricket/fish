package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// flat on the sand: the body and side fringes ripple, no higher than a pixel
public class FlounderModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, rear, left, right;

    public FlounderModel(ModelPart root) {
        this.root = root;
        this.rear = root.getChild("rear");
        this.left = root.getChild("front").getChild("fin_l");
        this.right = root.getChild("front").getChild("fin_r");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p0 = root.addOrReplaceChild("front", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5F, -0.5F, -8F, 7F, 1F, 8F),
            PartPose.offsetAndRotation(0F, 23F, 3F, 0F, 0F, 0F));
        PartDefinition p1 = p0.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(22, 13).addBox(-2.5F, -0.5F, -1F, 5F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, -8F, 0F, 0F, 0F));
        PartDefinition p2 = p0.addOrReplaceChild("fin_l", CubeListBuilder.create()
            .texOffs(0, 9).addBox(0F, 0F, -4F, 3F, 0F, 8F),
            PartPose.offsetAndRotation(3.5F, 0F, -4F, 0F, 0F, 0F));
        PartDefinition p3 = p0.addOrReplaceChild("fin_r", CubeListBuilder.create()
            .texOffs(0, 17).addBox(-3F, 0F, -4F, 3F, 0F, 8F),
            PartPose.offsetAndRotation(-3.5F, 0F, -4F, 0F, 0F, 0F));
        PartDefinition p4 = p0.addOrReplaceChild("fin_top", CubeListBuilder.create()
            .texOffs(22, 15).addBox(-1F, 0F, 0F, 2F, 0F, 3F),
            PartPose.offsetAndRotation(0F, -0.5F, -6F, 0.3491F, 0F, 0F));
        PartDefinition p5 = root.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(22, 9).addBox(-3.5F, 0F, 0F, 7F, 0F, 4F),
            PartPose.offsetAndRotation(0F, 23F, 3F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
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
