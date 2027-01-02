package com.example.guitarfish;

import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

// the three smaller octopuses, on Hybrid Aquatic's octopus shapes
class SmallOctopusLayers {
    static LayerDefinition commonOctopus() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("octopus", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 9).addBox(-2F, -2F, -1F, 4F, 3F, 4F),
            PartPose.offsetAndRotation(0F, 0F, -1F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("mantle", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5F, -3F, 0F, 5F, 4F, 5F),
            PartPose.offsetAndRotation(0F, -1F, 1F, 0F, 0F, 0F));
        PartDefinition b4 = b2.addOrReplaceChild("left_eye", CubeListBuilder.create()
            .texOffs(20, 6).addBox(0F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(12, 26).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(2F, -1F, -0.25F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 30).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(1F, -2F, 0F, 0F, 0F, 0.7854F));
        PartDefinition b5 = b2.addOrReplaceChild("right_eye", CubeListBuilder.create()
            .texOffs(20, 6).addBox(-1F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(12, 26).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(-2F, -1F, -0.25F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(0, 30).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(-1F, -2F, 0F, 0F, 0F, -0.7854F));
        PartDefinition b6 = b1.addOrReplaceChild("left_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -4F, 2F, 2F, 4F),
            PartPose.offsetAndRotation(1F, 0F, -1F, 0F, -0.3927F, 0F));
        PartDefinition b7 = b6.addOrReplaceChild("left_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(12, 16).addBox(-0.99F, -1.01F, -3.99F, 2F, 2F, 4F)
            .texOffs(28, 11).addBox(-0.99F, -1.99F, -3.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -4F, 0F, 0F, 0F));
        PartDefinition b8 = b1.addOrReplaceChild("left_tentacle_2", CubeListBuilder.create()
            .texOffs(0, 22).addBox(0F, 0F, -1F, 4F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(1F, 0F, -1F, 0F, 0.3927F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("left_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(12, 22).addBox(-0.01F, -1.01F, -1.01F, 4F, 2F, 2F)
            .texOffs(26, 6).addBox(2.98F, -2F, -1F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(4F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b10 = b1.addOrReplaceChild("left_tentacle_3", CubeListBuilder.create()
            .texOffs(24, 23).addBox(0F, 0F, -1F, 4F, 2F, 2F),
            PartPose.offsetAndRotation(1F, 0F, 1F, 0F, -0.3927F, 0F));
        PartDefinition b11 = b10.addOrReplaceChild("left_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-0.01F, -1.01F, -0.99F, 4F, 2F, 2F)
            .texOffs(26, 27).addBox(2.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(4F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b12 = b1.addOrReplaceChild("left_tentacle_4", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-1F, 0F, 0F, 2F, 2F, 4F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(1F, 0F, 1F, 0F, 0.3927F, 0F));
        PartDefinition b13 = b12.addOrReplaceChild("left_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-0.99F, -1.01F, -0.01F, 2F, 2F, 4F)
            .texOffs(28, 9).addBox(-0.99F, -1.99F, 2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 4F, 0F, 0F, 0F));
        PartDefinition b14 = b1.addOrReplaceChild("right_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -4F, 2F, 2F, 4F),
            PartPose.offsetAndRotation(-1F, 0F, -1F, 0F, 0.3927F, 0F));
        PartDefinition b15 = b14.addOrReplaceChild("right_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(12, 16).addBox(-1.01F, -1.01F, -3.99F, 2F, 2F, 4F)
            .texOffs(28, 11).addBox(-1.01F, -1.99F, -3.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -4F, 0F, 0F, 0F));
        PartDefinition b16 = b1.addOrReplaceChild("right_tentacle_2", CubeListBuilder.create()
            .texOffs(0, 22).addBox(-4F, 0F, -1F, 4F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-1F, 0F, -1F, 0F, -0.3927F, 0F));
        PartDefinition b17 = b16.addOrReplaceChild("right_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(12, 22).addBox(-3.99F, -1.01F, -1.01F, 4F, 2F, 2F)
            .texOffs(26, 6).addBox(-3.99F, -1.99F, -1.01F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-4F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b18 = b1.addOrReplaceChild("right_tentacle_3", CubeListBuilder.create()
            .texOffs(24, 15).addBox(-4F, 0F, -1F, 4F, 2F, 2F),
            PartPose.offsetAndRotation(-1F, 0F, 1F, 0F, 0.3927F, 0F));
        PartDefinition b19 = b18.addOrReplaceChild("right_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(24, 19).addBox(-3.99F, -1.01F, -0.99F, 4F, 2F, 2F)
            .texOffs(20, 27).addBox(-3.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-4F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b20 = b1.addOrReplaceChild("right_tentacle_4", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-1F, 0F, 0F, 2F, 2F, 4F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-1F, 0F, 1F, 0F, -0.3927F, 0F));
        PartDefinition b21 = b20.addOrReplaceChild("right_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-1.01F, -1.01F, -0.01F, 2F, 2F, 4F)
            .texOffs(28, 9).addBox(-1.01F, -1.99F, 2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 4F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    static LayerDefinition blueRingedOctopus() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("octopus", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 9).addBox(-2F, -2F, -1F, 4F, 3F, 4F),
            PartPose.offsetAndRotation(0F, 0F, -1F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("mantle", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5F, -3F, 0F, 5F, 4F, 5F),
            PartPose.offsetAndRotation(0F, -1F, 1F, 0F, 0F, 0F));
        PartDefinition b4 = b2.addOrReplaceChild("left_eye", CubeListBuilder.create()
            .texOffs(26, 9).addBox(0F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(10, 25).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(2F, -1F, -0.25F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 29).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(1F, -2F, 0F, 0F, 0F, 0.7854F));
        PartDefinition b5 = b2.addOrReplaceChild("right_eye", CubeListBuilder.create()
            .texOffs(26, 9).addBox(-1F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(10, 25).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(-2F, -1F, -0.25F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(12, 29).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(-1F, -2F, 0F, 0F, 0F, -0.7854F));
        PartDefinition b6 = b1.addOrReplaceChild("left_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -3F, 2F, 2F, 3F),
            PartPose.offsetAndRotation(0.75F, 0F, -1F, 0F, -0.3927F, 0F));
        PartDefinition b7 = b6.addOrReplaceChild("left_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-0.99F, -1.01F, -2.99F, 2F, 2F, 3F)
            .texOffs(26, 12).addBox(-0.99F, -1.99F, -2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -3F, 0F, 0F, 0F));
        PartDefinition b8 = b1.addOrReplaceChild("left_tentacle_2", CubeListBuilder.create()
            .texOffs(20, 5).addBox(0F, 0F, -1F, 3F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(1F, 0F, -0.75F, 0F, 0.3927F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("left_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(20, 14).addBox(-0.01F, -1.01F, -1.01F, 3F, 2F, 2F)
            .texOffs(18, 26).addBox(1.99F, -1.99F, -1.01F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b10 = b1.addOrReplaceChild("left_tentacle_3", CubeListBuilder.create()
            .texOffs(20, 18).addBox(0F, 0F, -1F, 3F, 2F, 2F),
            PartPose.offsetAndRotation(1F, 0F, 0.75F, 0F, -0.3927F, 0F));
        PartDefinition b11 = b10.addOrReplaceChild("left_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(0, 21).addBox(-0.01F, -1.01F, -0.99F, 3F, 2F, 2F)
            .texOffs(24, 26).addBox(1.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b12 = b1.addOrReplaceChild("left_tentacle_4", CubeListBuilder.create()
            .texOffs(10, 16).addBox(-1F, 0F, 0F, 2F, 2F, 3F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(0.75F, 0F, 1F, 0F, 0.3927F, 0F));
        PartDefinition b13 = b12.addOrReplaceChild("left_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-0.99F, -1.01F, -0.01F, 2F, 2F, 3F)
            .texOffs(6, 29).addBox(-0.99F, -1.99F, 1.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 3F, 0F, 0F, 0F));
        PartDefinition b14 = b1.addOrReplaceChild("right_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -3F, 2F, 2F, 3F),
            PartPose.offsetAndRotation(-0.75F, 0F, -1F, 0F, 0.3927F, 0F));
        PartDefinition b15 = b14.addOrReplaceChild("right_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-1.01F, -1.01F, -2.99F, 2F, 2F, 3F)
            .texOffs(26, 12).addBox(-1.01F, -1.99F, -2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -3F, 0F, 0F, 0F));
        PartDefinition b16 = b1.addOrReplaceChild("right_tentacle_2", CubeListBuilder.create()
            .texOffs(20, 5).addBox(-3F, 0F, -1F, 3F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-1F, 0F, -0.75F, 0F, -0.3927F, 0F));
        PartDefinition b17 = b16.addOrReplaceChild("right_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(10, 21).addBox(-2.99F, -1.01F, -1.01F, 3F, 2F, 2F)
            .texOffs(18, 26).addBox(-2.99F, -1.99F, -1.01F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b18 = b1.addOrReplaceChild("right_tentacle_3", CubeListBuilder.create()
            .texOffs(20, 22).addBox(-3F, 0F, -1F, 3F, 2F, 2F),
            PartPose.offsetAndRotation(-1F, 0F, 0.75F, 0F, 0.3927F, 0F));
        PartDefinition b19 = b18.addOrReplaceChild("right_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-2.99F, -1.01F, -0.99F, 3F, 2F, 2F)
            .texOffs(0, 29).addBox(-2.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b20 = b1.addOrReplaceChild("right_tentacle_4", CubeListBuilder.create()
            .texOffs(10, 16).addBox(-1F, 0F, 0F, 2F, 2F, 3F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-0.75F, 0F, 1F, 0F, -0.3927F, 0F));
        PartDefinition b21 = b20.addOrReplaceChild("right_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-1.01F, -1.01F, -0.01F, 2F, 2F, 3F)
            .texOffs(6, 29).addBox(-1.01F, -1.99F, 1.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 3F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 32, 32);
    }

    static LayerDefinition caribbeanReefOctopus() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("octopus", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 9).addBox(-2F, -2F, -1F, 4F, 3F, 4F),
            PartPose.offsetAndRotation(0F, 0F, -1F, 0F, 0F, 0F));
        PartDefinition b3 = b2.addOrReplaceChild("mantle", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5F, -3F, 0F, 5F, 4F, 5F),
            PartPose.offsetAndRotation(0F, -1F, 1F, 0F, 0F, 0F));
        PartDefinition b4 = b2.addOrReplaceChild("left_eye", CubeListBuilder.create()
            .texOffs(26, 9).addBox(0F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(10, 25).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(2F, -1F, -0.25F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 29).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(1F, -2F, 0F, 0F, 0F, 0.7854F));
        PartDefinition b5 = b2.addOrReplaceChild("right_eye", CubeListBuilder.create()
            .texOffs(26, 9).addBox(-1F, -1.5F, -1F, 1F, 1F, 2F, new CubeDeformation(0.050F))
            .texOffs(10, 25).addBox(-1F, -2F, -1F, 2F, 2F, 2F),
            PartPose.offsetAndRotation(-2F, -1F, -0.25F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(12, 29).addBox(0F, -0.5F, -1F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(-1F, -2F, 0F, 0F, 0F, -0.7854F));
        PartDefinition b6 = b1.addOrReplaceChild("left_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -3F, 2F, 2F, 3F),
            PartPose.offsetAndRotation(0.75F, 0F, -1F, 0F, -0.3927F, 0F));
        PartDefinition b7 = b6.addOrReplaceChild("left_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-0.99F, -1.01F, -2.99F, 2F, 2F, 3F)
            .texOffs(26, 12).addBox(-0.99F, -1.99F, -2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -3F, 0F, 0F, 0F));
        PartDefinition b8 = b1.addOrReplaceChild("left_tentacle_2", CubeListBuilder.create()
            .texOffs(20, 5).addBox(0F, 0F, -1F, 3F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(1F, 0F, -0.75F, 0F, 0.3927F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("left_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(20, 14).addBox(-0.01F, -1.01F, -1.01F, 3F, 2F, 2F)
            .texOffs(18, 26).addBox(1.99F, -1.99F, -1.01F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b10 = b1.addOrReplaceChild("left_tentacle_3", CubeListBuilder.create()
            .texOffs(20, 18).addBox(0F, 0F, -1F, 3F, 2F, 2F),
            PartPose.offsetAndRotation(1F, 0F, 0.75F, 0F, -0.3927F, 0F));
        PartDefinition b11 = b10.addOrReplaceChild("left_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(0, 21).addBox(-0.01F, -1.01F, -0.99F, 3F, 2F, 2F)
            .texOffs(24, 26).addBox(1.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b12 = b1.addOrReplaceChild("left_tentacle_4", CubeListBuilder.create()
            .texOffs(10, 16).addBox(-1F, 0F, 0F, 2F, 2F, 3F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(0.75F, 0F, 1F, 0F, 0.3927F, 0F));
        PartDefinition b13 = b12.addOrReplaceChild("left_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-0.99F, -1.01F, -0.01F, 2F, 2F, 3F)
            .texOffs(6, 29).addBox(-0.99F, -1.99F, 1.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 3F, 0F, 0F, 0F));
        PartDefinition b14 = b1.addOrReplaceChild("right_tentacle_1", CubeListBuilder.create()
            .texOffs(0, 16).addBox(-1F, 0F, -3F, 2F, 2F, 3F),
            PartPose.offsetAndRotation(-0.75F, 0F, -1F, 0F, 0.3927F, 0F));
        PartDefinition b15 = b14.addOrReplaceChild("right_tentacle_tip_1", CubeListBuilder.create()
            .texOffs(16, 9).addBox(-1.01F, -1.01F, -2.99F, 2F, 2F, 3F)
            .texOffs(26, 12).addBox(-1.01F, -1.99F, -2.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, -3F, 0F, 0F, 0F));
        PartDefinition b16 = b1.addOrReplaceChild("right_tentacle_2", CubeListBuilder.create()
            .texOffs(20, 5).addBox(-3F, 0F, -1F, 3F, 2F, 2F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-1F, 0F, -0.75F, 0F, -0.3927F, 0F));
        PartDefinition b17 = b16.addOrReplaceChild("right_tentacle_tip_2", CubeListBuilder.create()
            .texOffs(10, 21).addBox(-2.99F, -1.01F, -1.01F, 3F, 2F, 2F)
            .texOffs(18, 26).addBox(-2.99F, -1.99F, -1.01F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b18 = b1.addOrReplaceChild("right_tentacle_3", CubeListBuilder.create()
            .texOffs(20, 22).addBox(-3F, 0F, -1F, 3F, 2F, 2F),
            PartPose.offsetAndRotation(-1F, 0F, 0.75F, 0F, 0.3927F, 0F));
        PartDefinition b19 = b18.addOrReplaceChild("right_tentacle_tip_3", CubeListBuilder.create()
            .texOffs(0, 25).addBox(-2.99F, -1.01F, -0.99F, 3F, 2F, 2F)
            .texOffs(0, 29).addBox(-2.99F, -1.99F, -0.99F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(-3F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b20 = b1.addOrReplaceChild("right_tentacle_4", CubeListBuilder.create()
            .texOffs(10, 16).addBox(-1F, 0F, 0F, 2F, 2F, 3F, new CubeDeformation(0.050F)),
            PartPose.offsetAndRotation(-0.75F, 0F, 1F, 0F, -0.3927F, 0F));
        PartDefinition b21 = b20.addOrReplaceChild("right_tentacle_tip_4", CubeListBuilder.create()
            .texOffs(20, 0).addBox(-1.01F, -1.01F, -0.01F, 2F, 2F, 3F)
            .texOffs(6, 29).addBox(-1.01F, -1.99F, 1.99F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 1F, 3F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 32, 32);
    }
}
