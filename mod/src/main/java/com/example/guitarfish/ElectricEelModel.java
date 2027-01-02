package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class ElectricEelModel extends MorayModel {
    public ElectricEelModel(ModelPart root) {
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
        PartDefinition b3 = b2.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(36, 7).addBox(-1F, -1F, -3F, 2F, 2F, 3F)
            .texOffs(22, 10).addBox(1.05F, -0.25F, -1.5F, 0F, 1F, 1F)
            .texOffs(22, 10).addBox(-1.05F, -0.25F, -1.5F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, -5F, 0F, 0F, 0F));
        PartDefinition b4 = b3.addOrReplaceChild("mouth", CubeListBuilder.create()
            .texOffs(38, 21).addBox(-1F, 0F, -3F, 2F, 1F, 3F),
            PartPose.offsetAndRotation(0F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("item", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, -2F, 0F, 0.7854F, 0F));
        PartDefinition b6 = b2.addOrReplaceChild("segment_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, -1.5F, 0F, 3F, 4F, 7F),
            PartPose.offsetAndRotation(0F, -0.5F, 0F, 0F, 0F, 0F));
        PartDefinition b7 = b6.addOrReplaceChild("segment_3", CubeListBuilder.create()
            .texOffs(0, 12).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, -0.5F, 7F, 0F, 0F, 0F));
        PartDefinition b8 = b7.addOrReplaceChild("segment_4", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, 0F, 7F, 0F, 0F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("anal_fin_1", CubeListBuilder.create()
            .texOffs(14, 30).addBox(0F, 0F, -3.5F, 0F, 2F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 3.5F, 0F, 0F, 0F));
        PartDefinition b10 = b8.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(20, 21).addBox(-0.5F, 0F, 0F, 1F, 2F, 7F),
            PartPose.offsetAndRotation(0F, -1F, 7F, 0F, 0F, 0F));
        PartDefinition b11 = b10.addOrReplaceChild("anal_fin_2", CubeListBuilder.create()
            .texOffs(28, 30).addBox(0F, -1F, -4.5F, 0F, 4F, 5F),
            PartPose.offsetAndRotation(0F, 1F, 4.5F, 0F, 0F, 0F));
        PartDefinition b12 = b10.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(38, 12).addBox(0F, -2F, 0F, 0F, 5F, 4F),
            PartPose.offsetAndRotation(0F, 1F, 5F, 0F, 0F, 0F));
        PartDefinition b13 = b8.addOrReplaceChild("anal_fin_segment_4", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F, new CubeDeformation(0.025F)),
            PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
        PartDefinition b14 = b7.addOrReplaceChild("anal_fin_segment_3", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
        PartDefinition b15 = b6.addOrReplaceChild("anal_fin_segment_2", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, 0F));
        PartDefinition b16 = b2.addOrReplaceChild("anal_fin_segment_1", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 5F),
            PartPose.offsetAndRotation(0F, 2F, -5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 128);
    }
}
