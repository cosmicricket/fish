package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class WolfEelModel extends MorayModel {
    public WolfEelModel(ModelPart root) {
        super(root, new String[] { "body/torso/segment_1", "body/torso/segment_1/segment_2", "body/torso/segment_1/segment_2/segment_3", "body/torso/segment_1/segment_2/segment_3/segment_4", "body/torso/head" },
                new float[] { 9F, 18F, 27F, 34F }, 0.9F);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offset(0F, 22.5F, -6.5F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -3F, -4F, 4F, 5F, 4F)
            .texOffs(17, 0).addBox(-2F, -1F, -5F, 4F, 2F, 1F)
            .texOffs(28, 0).addBox(-1.5F, 2F, -4.5F, 3F, 1F, 3F)
            .texOffs(41, 0).addBox(0F, -4F, -2F, 0F, 1F, 2F),
            PartPose.offset(0F, -2F, -5F));
        PartDefinition b3 = b1.addOrReplaceChild("segment_1", CubeListBuilder.create()
            .texOffs(46, 0).addBox(-1.5F, -2F, 0F, 3F, 4F, 5F)
            .texOffs(63, 0).addBox(0F, -3F, 0F, 0F, 1F, 5F),
            PartPose.offset(0F, -2F, -5F));
        b3.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(74, 0).addBox(0F, -2.5F, 0F, 0F, 5F, 5F),
            PartPose.offsetAndRotation(1.6F, 1F, 0F, 0F, 0.4887F, 0F));
        b3.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(74, 0).addBox(0F, -2.5F, 0F, 0F, 5F, 5F),
            PartPose.offsetAndRotation(-1.6F, 1F, 0F, 0F, -0.4887F, 0F));
        PartDefinition b4 = b3.addOrReplaceChild("segment_2", CubeListBuilder.create()
            .texOffs(85, 0).addBox(-1.5F, -2F, 0F, 3F, 4F, 5F)
            .texOffs(102, 0).addBox(-1F, -1.5F, 5F, 2F, 3F, 2F)
            .texOffs(111, 0).addBox(0F, -3F, 0F, 0F, 1F, 5F)
            .texOffs(122, 0).addBox(0F, -3.5F, 5F, 0F, 2F, 2F)
            .texOffs(0, 11).addBox(0F, 2F, 2F, 0F, 1F, 3F)
            .texOffs(41, 0).addBox(0F, 1.5F, 5F, 0F, 1F, 2F),
            PartPose.offset(0F, 0F, 5F));
        PartDefinition b5 = b4.addOrReplaceChild("segment_3", CubeListBuilder.create()
            .texOffs(7, 11).addBox(-1F, -1.5F, 0F, 2F, 3F, 3F)
            .texOffs(18, 11).addBox(-1F, -1.5F, 3F, 2F, 3F, 4F)
            .texOffs(31, 11).addBox(0F, -3.5F, 0F, 0F, 2F, 7F)
            .texOffs(46, 11).addBox(0F, 1.5F, 0F, 0F, 1F, 7F),
            PartPose.offset(0F, 0F, 7F));
        PartDefinition b6 = b5.addOrReplaceChild("segment_4", CubeListBuilder.create()
            .texOffs(61, 11).addBox(-1F, -1.5F, 0F, 2F, 3F, 1F)
            .texOffs(68, 11).addBox(-0.5F, -1F, 1F, 1F, 2F, 5F)
            .texOffs(81, 11).addBox(0F, -3.5F, 0F, 0F, 2F, 1F)
            .texOffs(84, 11).addBox(0F, -3F, 1F, 0F, 2F, 5F)
            .texOffs(95, 11).addBox(0F, 1.5F, 0F, 0F, 1F, 1F)
            .texOffs(111, 0).addBox(0F, 1F, 1F, 0F, 1F, 5F)
            .texOffs(98, 11).addBox(0F, -2F, 6F, 0F, 4F, 3F),
            PartPose.offset(0F, 0F, 7F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
