package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class CongerEelModel extends MorayModel {
    public CongerEelModel(ModelPart root) {
        super(root, new String[] { "body/torso/segment_1", "body/torso/segment_1/segment_2", "body/torso/segment_1/segment_2/segment_3", "body/torso/segment_1/segment_2/segment_3/segment_4", "body/torso/segment_1/segment_2/segment_3/segment_4/segment_5", "body/torso/segment_1/segment_2/segment_3/segment_4/segment_5/segment_6", "body/torso/segment_1/segment_2/segment_3/segment_4/segment_5/segment_6/tail", "body/torso/segment_1/segment_2/segment_3/segment_4/segment_5/segment_6/tail/tail_fin", "body/torso/segment_1/head" },
                new float[] { 14F, 19F, 24F, 29F, 34F, 39F, 44F, 50F }, 0.95F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21F, -18F, 0F, 0F, 0F));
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
        PartDefinition b9 = b8.addOrReplaceChild("segment_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, 0F, 7F, 0F, 0F, 0F));
        PartDefinition b10 = b9.addOrReplaceChild("segment_6", CubeListBuilder.create()
            .texOffs(0, 108).addBox(-1F, -1F, 0F, 2F, 3F, 7F),
            PartPose.offsetAndRotation(0F, 0F, 7F, 0F, 0F, 0F));
        PartDefinition b11 = b10.addOrReplaceChild("anal_fin_1", CubeListBuilder.create()
            .texOffs(14, 30).addBox(0F, 0F, -3.5F, 0F, 2F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 3.5F, 0F, 0F, 0F));
        PartDefinition b12 = b10.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(20, 21).addBox(-0.5F, 0F, 0F, 1F, 2F, 7F),
            PartPose.offsetAndRotation(0F, -1F, 7F, 0F, 0F, 0F));
        PartDefinition b13 = b12.addOrReplaceChild("anal_fin_2", CubeListBuilder.create()
            .texOffs(28, 30).addBox(0F, -1F, -4.5F, 0F, 4F, 5F),
            PartPose.offsetAndRotation(0F, 1F, 4.5F, 0F, 0F, 0F));
        PartDefinition b14 = b12.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(38, 12).addBox(0F, -2F, 0F, 0F, 5F, 4F),
            PartPose.offsetAndRotation(0F, 1F, 5F, 0F, 0F, 0F));
        PartDefinition b15 = b9.addOrReplaceChild("anal_fin_segment_5", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
        PartDefinition b16 = b8.addOrReplaceChild("anal_fin_segment_4", CubeListBuilder.create()
            .texOffs(0, 80).addBox(0F, 0F, 0F, 0F, 1F, 7F),
            PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 160);
    }
}
