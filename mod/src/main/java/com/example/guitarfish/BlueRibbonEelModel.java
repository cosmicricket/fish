package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BlueRibbonEelModel extends MorayModel {
    public BlueRibbonEelModel(ModelPart root) {
        super(root, new String[] { "body/torso/segment_1", "body/torso/segment_1/segment_2", "body/torso/segment_1/segment_2/segment_3", "body/torso/segment_1/segment_2/segment_3/segment_4", "body/torso/segment_1/segment_2/segment_3/segment_4/tail", "body/torso/segment_1/segment_2/segment_3/segment_4/tail/tail_fin", "body/torso/segment_1/head" },
                new float[] { 16F, 24F, 31F, 38F, 44F, 50F }, 1.15F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21F, -11F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("segment_1", CubeListBuilder.create()
            .texOffs(20, 12).addBox(-1.5F, -1F, -5F, 3F, 3F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("dorsal_fin_1", CubeListBuilder.create()
            .texOffs(36, 0).addBox(0F, -1F, -4F, 0F, 1F, 5F),
            PartPose.offsetAndRotation(0F, -1F, -1F, 0F, 0F, 0F));
        PartDefinition b4 = b2.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(36, 7).addBox(-1F, -1F, -3F, 2F, 2F, 3F)
            .texOffs(22, 10).addBox(1.05F, -0.25F, -1.5F, 0F, 1F, 1F)
            .texOffs(22, 10).addBox(-1.05F, -0.25F, -1.5F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(14, 23).addBox(-1.66421F, -2F, -2.57843F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, -0.7854F, 0F));
        b4.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(14, 23).addBox(0.66421F, -2F, -2.57843F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0.7854F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("mouth", CubeListBuilder.create()
            .texOffs(38, 21).addBox(-1F, 0F, -3F, 2F, 1F, 3F),
            PartPose.offsetAndRotation(0F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b6 = b5.addOrReplaceChild("item", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0.7854F, 0F));
        PartDefinition b7 = b2.addOrReplaceChild("segment_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, -1.5F, 0F, 3F, 4F, 7F),
            PartPose.offsetAndRotation(0F, -0.5F, 0F, 0F, 0F, 0F));
        PartDefinition b8 = b7.addOrReplaceChild("dorsal_fin_2", CubeListBuilder.create()
            .texOffs(0, 23).addBox(0F, -1F, -3.5F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, -1.5F, 3.5F, 0F, 0F, 0F));
        PartDefinition b9 = b7.addOrReplaceChild("segment_3", CubeListBuilder.create()
            .texOffs(0, 12).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, -0.5F, 7F, 0F, 0F, 0F));
        PartDefinition b10 = b9.addOrReplaceChild("dorsal_fin_3", CubeListBuilder.create()
            .texOffs(22, 0).addBox(0F, -1F, -3.5F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, -1F, 3.5F, 0F, 0F, 0F));
        PartDefinition b11 = b9.addOrReplaceChild("segment_4", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, 0F, 7F, 0F, 0F, 0F));
        PartDefinition b12 = b11.addOrReplaceChild("anal_fin_1", CubeListBuilder.create()
            .texOffs(14, 30).addBox(0F, 0F, -3.5F, 0F, 2F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 3.5F, 0F, 0F, 0F));
        PartDefinition b13 = b11.addOrReplaceChild("dorsal_fin_5", CubeListBuilder.create()
            .texOffs(44, 64).addBox(0F, -1F, -3.5F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, -1F, 3.5F, 0F, 0F, 0F));
        PartDefinition b14 = b11.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(20, 21).addBox(-0.5F, 0F, 0F, 1F, 2F, 7F),
            PartPose.offsetAndRotation(0F, -1F, 7F, 0F, 0F, 0F));
        PartDefinition b15 = b14.addOrReplaceChild("anal_fin_2", CubeListBuilder.create()
            .texOffs(28, 30).addBox(0F, -1F, -4.5F, 0F, 4F, 5F),
            PartPose.offsetAndRotation(0F, 1F, 4.5F, 0F, 0F, 0F));
        PartDefinition b16 = b14.addOrReplaceChild("dorsal_fin_4", CubeListBuilder.create()
            .texOffs(0, 33).addBox(0F, -1F, -4.5F, 0F, 1F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 4.5F, 0F, 0F, 0F));
        PartDefinition b17 = b14.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(38, 12).addBox(0F, -2F, 0F, 0F, 5F, 4F),
            PartPose.offsetAndRotation(0F, 1F, 5F, 0F, 0F, 0F));
        PartDefinition b18 = b9.addOrReplaceChild("anal_fin_segment_3", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
        PartDefinition b19 = b7.addOrReplaceChild("anal_fin_segment_2", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, 0F));
        PartDefinition b20 = b2.addOrReplaceChild("anal_fin_segment_1", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 5F),
            PartPose.offsetAndRotation(0F, 2F, -5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 128);
    }
}
