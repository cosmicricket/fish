package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

// the clumps from the draft, one for each click count
class MusselModels {
    public static LayerDefinition floor1() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition floor2() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition floor3() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned43", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned44", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned45", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned46", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned47", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned48", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned49", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned50", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned51", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned52", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned53", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned54", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned55", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned56", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned57", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned58", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned59", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned60", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned61", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned62", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned63", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned64", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned65", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned66", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned67", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned68", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned69", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned70", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition floor4() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9959F, -2.4294F, -0.8356F, -0.8378F, -0.2094F, 0F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.092F, -2.1784F, 1.9345F, -0.6981F, -1.117F, 0F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.8029F, -2.8441F, -1.5419F, -1.0123F, -0.5934F, 0F));
        b0.addOrReplaceChild("turned43", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned44", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned45", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned46", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned47", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned48", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned49", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned50", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned51", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned52", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned53", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned54", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned55", CubeListBuilder.create()
            .texOffs(44, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned56", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8177F, -2.1134F, -3.9011F, -0.6283F, 0.2618F, 0F));
        b0.addOrReplaceChild("turned57", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned58", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned59", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned60", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned61", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned62", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned63", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned64", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned65", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned66", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned67", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned68", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned69", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned70", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(4.1895F, -2.764F, 1.479F, -0.9076F, -1.501F, 0F));
        b0.addOrReplaceChild("turned71", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned72", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned73", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned74", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned75", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned76", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned77", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned78", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned79", CubeListBuilder.create()
            .texOffs(180, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned80", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned81", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned82", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned83", CubeListBuilder.create()
            .texOffs(180, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned84", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-3.6309F, -1.95F, 0.6868F, -0.5236F, -1.2217F, 0F));
        b0.addOrReplaceChild("turned85", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned86", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned87", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned88", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned89", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned90", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned91", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned92", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned93", CubeListBuilder.create()
            .texOffs(189, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned94", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned95", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned96", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned97", CubeListBuilder.create()
            .texOffs(189, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        b0.addOrReplaceChild("turned98", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.1447F, -2.347F, 3.7912F, -0.6632F, -0.0349F, 0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition wall1() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition wall2() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(221, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(226, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition wall3() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(221, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(226, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned43", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned44", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned45", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned46", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned47", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned48", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned49", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned50", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned51", CubeListBuilder.create()
            .texOffs(247, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned52", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned53", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned54", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned55", CubeListBuilder.create()
            .texOffs(247, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned56", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned57", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned58", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned59", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned60", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned61", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned62", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned63", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned64", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned65", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned66", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned67", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned68", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned69", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned70", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition wall4() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("clump", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 0F));
        b0.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned7", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned8", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned9", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned10", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned11", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned12", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned13", CubeListBuilder.create()
            .texOffs(198, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned14", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(1.2557F, -2.4294F, 0.3365F, 2.3038F, -0.2269F, 3.1416F));
        b0.addOrReplaceChild("turned15", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned16", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned17", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned18", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned19", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned20", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned21", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned22", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned23", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned24", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned25", CubeListBuilder.create()
            .texOffs(207, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned26", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned27", CubeListBuilder.create()
            .texOffs(212, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned28", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-1.8072F, -2.1784F, -1.2918F, 2.4435F, 0.6807F, 3.1416F));
        b0.addOrReplaceChild("turned29", CubeListBuilder.create()
            .texOffs(221, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned30", CubeListBuilder.create()
            .texOffs(226, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned31", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned32", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned33", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned34", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned35", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned36", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned37", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned38", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned39", CubeListBuilder.create()
            .texOffs(233, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned40", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned41", CubeListBuilder.create()
            .texOffs(238, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned42", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.9823F, -2.8441F, 2.1593F, 2.1293F, 0.1571F, 3.1416F));
        b0.addOrReplaceChild("turned43", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned44", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned45", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned46", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned47", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned48", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned49", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned50", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned51", CubeListBuilder.create()
            .texOffs(247, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned52", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned53", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned54", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned55", CubeListBuilder.create()
            .texOffs(247, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned56", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.2961F, -2.1134F, 2.7674F, 2.5133F, -0.6981F, 3.1416F));
        b0.addOrReplaceChild("turned57", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned58", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned59", CubeListBuilder.create()
            .texOffs(72, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned60", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned61", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned62", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned63", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned64", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned65", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned66", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned67", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned68", CubeListBuilder.create()
            .texOffs(97, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned69", CubeListBuilder.create()
            .texOffs(104, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned70", CubeListBuilder.create()
            .texOffs(113, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-4.422F, -2.764F, 0.4302F, 2.234F, 1.0647F, 3.1416F));
        b0.addOrReplaceChild("turned71", CubeListBuilder.create()
            .texOffs(120, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned72", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned73", CubeListBuilder.create()
            .texOffs(132, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned74", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned75", CubeListBuilder.create()
            .texOffs(141, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned76", CubeListBuilder.create()
            .texOffs(125, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned77", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned78", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned79", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned80", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned81", CubeListBuilder.create()
            .texOffs(152, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned82", CubeListBuilder.create()
            .texOffs(157, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned83", CubeListBuilder.create()
            .texOffs(164, 0).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned84", CubeListBuilder.create()
            .texOffs(173, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(3.0005F, -1.95F, -2.1569F, 2.618F, 0.7854F, 3.1416F));
        b0.addOrReplaceChild("turned85", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1F, 2F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned86", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, 1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned87", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1.5F, -1F, 0F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned88", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -1F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned89", CubeListBuilder.create()
            .texOffs(21, 0).addBox(-2F, -1F, -2F, 4F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned90", CubeListBuilder.create()
            .texOffs(5, 0).addBox(-1F, -1F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned91", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, -2F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned92", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, -2F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned93", CubeListBuilder.create()
            .texOffs(0, 3).addBox(-1.5F, -2F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned94", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, -2F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned95", CubeListBuilder.create()
            .texOffs(32, 0).addBox(-0.5F, 0F, 0F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned96", CubeListBuilder.create()
            .texOffs(37, 0).addBox(-1F, 0F, -1F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned97", CubeListBuilder.create()
            .texOffs(0, 3).addBox(-1.5F, 0F, -2F, 3F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        b0.addOrReplaceChild("turned98", CubeListBuilder.create()
            .texOffs(53, 0).addBox(-1F, 0F, -3F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(-0.5647F, -2.347F, -3.9197F, 2.4784F, -0.4014F, 3.1416F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
