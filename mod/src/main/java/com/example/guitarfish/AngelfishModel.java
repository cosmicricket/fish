package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// tall and thin, sculling with the tail
public class AngelfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, rear;

    public AngelfishModel(ModelPart root) {
        this.root = root;
        this.rear = root.getChild("rear");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("front", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -2.5F, 0F, 1F, 4F, 4F),
            PartPose.offsetAndRotation(-0.5F, 21.5F, -2F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("fin_b", CubeListBuilder.create()
            .texOffs(8, 8).addBox(-1F, 1.5F, -2F, 0F, 3F, 4F),
            PartPose.offsetAndRotation(-0.5F, -0.5F, 2.5F, 0F, 3.1416F, 0F));
        PartDefinition b2 = b0.addOrReplaceChild("fin_t", CubeListBuilder.create()
            .texOffs(0, 8).addBox(-1F, -4.5F, -2F, 0F, 3F, 4F),
            PartPose.offsetAndRotation(-0.5F, -0.5F, 2.5F, 0F, 3.1416F, 0F));
        PartDefinition b3 = b0.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(10, 4).addBox(-0.5F, -1.5F, -1F, 1F, 3F, 1F),
            PartPose.offsetAndRotation(0.5F, -0.5F, 0F, 0F, 0F, 0F));
        PartDefinition b4 = b3.addOrReplaceChild("cube_r1", CubeListBuilder.create()
            .texOffs(10, 0).addBox(1.97F, -0.9697F, -0.9697F, 1.06F, 2F, 2F),
            PartPose.offsetAndRotation(-2.5F, 0F, -1F, 0.7854F, 0F, 0F));
        PartDefinition b5 = b3.addOrReplaceChild("fin_l", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-0.0793F, -1.5F, -0.1152F, 3F, 2F, 0F),
            PartPose.offsetAndRotation(0.5F, 1.5F, -0.5F, -1.5708F, -0.1745F, 1.2217F));
        PartDefinition b6 = b3.addOrReplaceChild("fin_r", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-2.9207F, -1.5F, -0.1152F, 3F, 2F, 0F),
            PartPose.offsetAndRotation(-0.5F, 1.5F, -0.5F, -1.5708F, 0.1745F, -1.2217F));
        PartDefinition b7 = root.addOrReplaceChild("rear", CubeListBuilder.create()
            .texOffs(14, 4).addBox(-0.5F, -1F, 0F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 21F, 2F, 0F, 0F, 0F));
        PartDefinition b8 = b7.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 15).addBox(0F, -1.5F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        rear.yRot = Mth.sin(age * 0.2F) * 0.2F;
    }
}
