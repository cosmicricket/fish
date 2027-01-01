package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// the chunky build, bristling, with a slow tail
public class PorcupinefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail;

    public PorcupinefishModel(ModelPart root) {
        this.root = root;
        this.tail = root.getChild("body").getChild("torso").getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21.5F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3F, -2.5F, -5F, 6F, 5F, 10F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-1F, -1.5F, 0F, 2F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 5F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(40, 0).addBox(0F, -2.5F, 0F, 0F, 5F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 2F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(46, 0).addBox(0F, -2F, 0F, 0F, 2F, 4F),
            PartPose.offsetAndRotation(0F, -2.5F, 0F, 0F, 0F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("anal_fin", CubeListBuilder.create()
            .texOffs(54, 0).addBox(0F, 0F, 0F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0F, 2.5F, 1F, 0F, 0F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-2F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, -1F, 0F, 0F, -0.5F));
        PartDefinition b7 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(68, 0).addBox(0F, 0F, 0F, 2F, 0F, 2F),
            PartPose.offsetAndRotation(3F, 1F, -1F, 0F, 0F, 0.5F));
        PartDefinition b8 = b1.addOrReplaceChild("spine0", CubeListBuilder.create()
            .texOffs(76, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, -1.8F, -2F, 0F, -0.7F, -0.5F));
        PartDefinition b9 = b1.addOrReplaceChild("spine1", CubeListBuilder.create()
            .texOffs(78, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, -0.6F, 0F, 0F, -0.7F, -0.5F));
        PartDefinition b10 = b1.addOrReplaceChild("spine2", CubeListBuilder.create()
            .texOffs(80, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, -1.8F, 2F, 0F, -0.7F, -0.5F));
        PartDefinition b11 = b1.addOrReplaceChild("spine3", CubeListBuilder.create()
            .texOffs(82, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, -0.6F, 3.6F, 0F, -0.7F, -0.5F));
        PartDefinition b12 = b1.addOrReplaceChild("spine4", CubeListBuilder.create()
            .texOffs(84, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, 0.8F, -2.6F, 0F, -0.7F, -0.5F));
        PartDefinition b13 = b1.addOrReplaceChild("spine5", CubeListBuilder.create()
            .texOffs(86, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, 0.8F, 1F, 0F, -0.7F, -0.5F));
        PartDefinition b14 = b1.addOrReplaceChild("spine6", CubeListBuilder.create()
            .texOffs(88, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, 0.8F, 3F, 0F, -0.7F, -0.5F));
        PartDefinition b15 = b1.addOrReplaceChild("spine7", CubeListBuilder.create()
            .texOffs(90, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, -2F, 0.2F, 0F, -0.7F, -0.5F));
        PartDefinition b16 = b1.addOrReplaceChild("spine8", CubeListBuilder.create()
            .texOffs(92, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-3F, 1.8F, -1F, 0F, -0.7F, -0.5F));
        PartDefinition b17 = b1.addOrReplaceChild("spine9", CubeListBuilder.create()
            .texOffs(94, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, -1.8F, -2F, 0F, 0.7F, 0.5F));
        PartDefinition b18 = b1.addOrReplaceChild("spine10", CubeListBuilder.create()
            .texOffs(96, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, -0.6F, 0F, 0F, 0.7F, 0.5F));
        PartDefinition b19 = b1.addOrReplaceChild("spine11", CubeListBuilder.create()
            .texOffs(98, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, -1.8F, 2F, 0F, 0.7F, 0.5F));
        PartDefinition b20 = b1.addOrReplaceChild("spine12", CubeListBuilder.create()
            .texOffs(100, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, -0.6F, 3.6F, 0F, 0.7F, 0.5F));
        PartDefinition b21 = b1.addOrReplaceChild("spine13", CubeListBuilder.create()
            .texOffs(102, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, 0.8F, -2.6F, 0F, 0.7F, 0.5F));
        PartDefinition b22 = b1.addOrReplaceChild("spine14", CubeListBuilder.create()
            .texOffs(104, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, 0.8F, 1F, 0F, 0.7F, 0.5F));
        PartDefinition b23 = b1.addOrReplaceChild("spine15", CubeListBuilder.create()
            .texOffs(106, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, 0.8F, 3F, 0F, 0.7F, 0.5F));
        PartDefinition b24 = b1.addOrReplaceChild("spine16", CubeListBuilder.create()
            .texOffs(108, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, -2F, 0.2F, 0F, 0.7F, 0.5F));
        PartDefinition b25 = b1.addOrReplaceChild("spine17", CubeListBuilder.create()
            .texOffs(110, 0).addBox(0F, -0.5F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(3F, 1.8F, -1F, 0F, 0.7F, 0.5F));
        PartDefinition b26 = b1.addOrReplaceChild("spine18", CubeListBuilder.create()
            .texOffs(112, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-2F, -2.5F, -4F, -0.6F, 0F, -0.35F));
        PartDefinition b27 = b1.addOrReplaceChild("spine19", CubeListBuilder.create()
            .texOffs(114, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(2F, -2.5F, -4F, -0.6F, 0F, 0.35F));
        PartDefinition b28 = b1.addOrReplaceChild("spine20", CubeListBuilder.create()
            .texOffs(116, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-1F, -2.5F, -2F, -0.6F, 0F, -0.35F));
        PartDefinition b29 = b1.addOrReplaceChild("spine21", CubeListBuilder.create()
            .texOffs(118, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(1.5F, -2.5F, -2F, -0.6F, 0F, 0.35F));
        PartDefinition b30 = b1.addOrReplaceChild("spine22", CubeListBuilder.create()
            .texOffs(120, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-2.2F, -2.5F, 0F, -0.6F, 0F, -0.35F));
        PartDefinition b31 = b1.addOrReplaceChild("spine23", CubeListBuilder.create()
            .texOffs(122, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(2.2F, -2.5F, 0F, -0.6F, 0F, 0.35F));
        PartDefinition b32 = b1.addOrReplaceChild("spine24", CubeListBuilder.create()
            .texOffs(124, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-1F, -2.5F, 2.6F, -0.6F, 0F, -0.35F));
        PartDefinition b33 = b1.addOrReplaceChild("spine25", CubeListBuilder.create()
            .texOffs(126, 0).addBox(0F, -1F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(1F, -2.5F, 3.6F, -0.6F, 0F, 0.35F));
        PartDefinition b34 = b1.addOrReplaceChild("spine26", CubeListBuilder.create()
            .texOffs(0, 15).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-1.5F, 2.5F, -2F, 0.6F, 0F, 0F));
        PartDefinition b35 = b1.addOrReplaceChild("spine27", CubeListBuilder.create()
            .texOffs(2, 15).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(1.5F, 2.5F, 0F, 0.6F, 0F, 0F));
        PartDefinition b36 = b1.addOrReplaceChild("spine28", CubeListBuilder.create()
            .texOffs(4, 15).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-1.5F, 2.5F, 2F, 0.6F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        tail.yRot = Mth.sin(age * 0.25F) * 0.18F;
    }
}
