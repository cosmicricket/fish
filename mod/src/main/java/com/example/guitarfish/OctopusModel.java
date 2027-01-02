package com.example.guitarfish;

import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

// the giant Pacific octopus: drifting and settling as Hybrid Aquatic's octopus does, with its own upright jet
class OctopusModel extends HierarchicalModel<GiantOctopus> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, octopus, body, head, mantle, left_eye, left_tentacle_1, left_tentacle_tip_1, left_tentacle_4, left_tentacle_tip_4, left_tentacle_2, left_tentacle_tip_2, left_tentacle_3, left_tentacle_tip_3, right_eye, right_tentacle_1, right_tentacle_tip_1, right_tentacle_4, right_tentacle_tip_4, right_tentacle_2, right_tentacle_tip_2, right_tentacle_3, right_tentacle_tip_3;

    OctopusModel(ModelPart root) {
        this.root = root;
        octopus = root.getChild("octopus");
        body = root.getChild("octopus").getChild("body");
        head = root.getChild("octopus").getChild("body").getChild("head");
        mantle = root.getChild("octopus").getChild("body").getChild("head").getChild("mantle");
        left_eye = root.getChild("octopus").getChild("body").getChild("head").getChild("left_eye");
        left_tentacle_1 = root.getChild("octopus").getChild("body").getChild("left_tentacle_1");
        left_tentacle_tip_1 = root.getChild("octopus").getChild("body").getChild("left_tentacle_1").getChild("left_tentacle_tip_1");
        left_tentacle_4 = root.getChild("octopus").getChild("body").getChild("left_tentacle_4");
        left_tentacle_tip_4 = root.getChild("octopus").getChild("body").getChild("left_tentacle_4").getChild("left_tentacle_tip_4");
        left_tentacle_2 = root.getChild("octopus").getChild("body").getChild("left_tentacle_2");
        left_tentacle_tip_2 = root.getChild("octopus").getChild("body").getChild("left_tentacle_2").getChild("left_tentacle_tip_2");
        left_tentacle_3 = root.getChild("octopus").getChild("body").getChild("left_tentacle_3");
        left_tentacle_tip_3 = root.getChild("octopus").getChild("body").getChild("left_tentacle_3").getChild("left_tentacle_tip_3");
        right_eye = root.getChild("octopus").getChild("body").getChild("head").getChild("right_eye");
        right_tentacle_1 = root.getChild("octopus").getChild("body").getChild("right_tentacle_1");
        right_tentacle_tip_1 = root.getChild("octopus").getChild("body").getChild("right_tentacle_1").getChild("right_tentacle_tip_1");
        right_tentacle_4 = root.getChild("octopus").getChild("body").getChild("right_tentacle_4");
        right_tentacle_tip_4 = root.getChild("octopus").getChild("body").getChild("right_tentacle_4").getChild("right_tentacle_tip_4");
        right_tentacle_2 = root.getChild("octopus").getChild("body").getChild("right_tentacle_2");
        right_tentacle_tip_2 = root.getChild("octopus").getChild("body").getChild("right_tentacle_2").getChild("right_tentacle_tip_2");
        right_tentacle_3 = root.getChild("octopus").getChild("body").getChild("right_tentacle_3");
        right_tentacle_tip_3 = root.getChild("octopus").getChild("body").getChild("right_tentacle_3").getChild("right_tentacle_tip_3");
    }

    static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition octopus = mesh.getRoot().addOrReplaceChild("octopus", CubeListBuilder.create(),
                PartPose.offset(0F, 22F, 0F));
        PartDefinition body = octopus.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offset(0F, 0F, 0F));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3F, -4F, -3F, 6F, 5F, 5F)
                .texOffs(32, 29).addBox(-1F, -5F, 1F, 1F, 1F, 1F)
                .texOffs(36, 29).addBox(0F, -5F, -1F, 1F, 1F, 1F)
                .texOffs(80, 15).addBox(3F, -2F, 0F, 2F, 3F, 3F),
                PartPose.offset(0F, 0F, -1F));
        PartDefinition mantle = head.addOrReplaceChild("mantle", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4F, -6F, 1F, 8F, 7F, 8F)
                .texOffs(64, 15).addBox(-3F, -5F, 9F, 6F, 5F, 2F)
                .texOffs(40, 29).addBox(-2F, -7F, 3F, 1F, 1F, 1F)
                .texOffs(44, 29).addBox(2F, -7F, 6F, 1F, 1F, 1F)
                .texOffs(48, 29).addBox(-1F, -7F, 7F, 1F, 1F, 1F)
                .texOffs(52, 29).addBox(-4F, -7F, 3F, 1F, 1F, 1F)
                .texOffs(56, 29).addBox(3F, -7F, 8F, 1F, 1F, 1F)
                .texOffs(60, 29).addBox(1F, -7F, 2F, 1F, 1F, 1F)
                .texOffs(64, 29).addBox(-3F, -7F, 8F, 1F, 1F, 1F)
                .texOffs(68, 29).addBox(4F, -5F, 4F, 1F, 1F, 1F)
                .texOffs(72, 29).addBox(4F, -3F, 7F, 1F, 1F, 1F)
                .texOffs(76, 29).addBox(-5F, -4F, 6F, 1F, 1F, 1F)
                .texOffs(80, 29).addBox(-5F, -1F, 3F, 1F, 1F, 1F)
                .texOffs(84, 29).addBox(0F, -6F, 11F, 1F, 1F, 1F)
                .texOffs(88, 29).addBox(2F, -3F, 11F, 1F, 1F, 1F)
                .texOffs(92, 29).addBox(-3F, -2F, 11F, 1F, 1F, 1F),
                PartPose.offset(0F, -1F, 1F));
        PartDefinition left_eye = head.addOrReplaceChild("left_eye", CubeListBuilder.create()
                .texOffs(36, 23).addBox(0F, -2F, -2F, 2F, 2F, 3F, new CubeDeformation(0.050F))
                .texOffs(96, 29).addBox(0F, -3F, -1F, 1F, 1F, 1F)
                .texOffs(100, 29).addBox(1F, -3F, 0F, 1F, 1F, 1F),
                PartPose.offset(2F, -2F, -1F));
        PartDefinition left_tentacle_1 = body.addOrReplaceChild("left_tentacle_1", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1F, -1F, -6F, 3F, 3F, 6F, new CubeDeformation(0.050F)),
                PartPose.offsetAndRotation(1F, 0F, -1F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        PartDefinition left_tentacle_tip_1 = left_tentacle_1.addOrReplaceChild("left_tentacle_tip_1", CubeListBuilder.create()
                .texOffs(0, 15).addBox(-0.5F, -1.2F, -6F, 2F, 2F, 6F)
                .texOffs(56, 23).addBox(0F, -0.5F, -9F, 1F, 1F, 3F)
                .texOffs(104, 29).addBox(0F, -1.5F, -9F, 1F, 1F, 1F),
                PartPose.offset(0F, 1F, -6F));
        PartDefinition left_tentacle_4 = body.addOrReplaceChild("left_tentacle_4", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1F, -1F, 0F, 3F, 3F, 6F, new CubeDeformation(0.050F)),
                PartPose.offsetAndRotation(1F, 0F, 1F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        PartDefinition left_tentacle_tip_4 = left_tentacle_4.addOrReplaceChild("left_tentacle_tip_4", CubeListBuilder.create()
                .texOffs(16, 15).addBox(-0.5F, -1.2F, 0F, 2F, 2F, 6F)
                .texOffs(64, 23).addBox(0F, -0.5F, 6F, 1F, 1F, 3F)
                .texOffs(108, 29).addBox(0F, -1.5F, 8F, 1F, 1F, 1F),
                PartPose.offset(0F, 1F, 6F));
        PartDefinition left_tentacle_2 = body.addOrReplaceChild("left_tentacle_2", CubeListBuilder.create()
                .texOffs(90, 15).addBox(0F, -1F, -2F, 6F, 3F, 3F),
                PartPose.offsetAndRotation(1F, 0F, -1F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        PartDefinition left_tentacle_tip_2 = left_tentacle_2.addOrReplaceChild("left_tentacle_tip_2", CubeListBuilder.create()
                .texOffs(72, 23).addBox(0F, -1.2F, -1.5F, 6F, 2F, 2F)
                .texOffs(112, 29).addBox(6F, -0.5F, -1F, 3F, 1F, 1F)
                .texOffs(120, 29).addBox(8F, -1.5F, -1F, 1F, 1F, 1F),
                PartPose.offset(6F, 1F, 0F));
        PartDefinition left_tentacle_3 = body.addOrReplaceChild("left_tentacle_3", CubeListBuilder.create()
                .texOffs(108, 15).addBox(0F, -1F, -1F, 6F, 3F, 3F),
                PartPose.offsetAndRotation(1F, 0F, 1F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        PartDefinition left_tentacle_tip_3 = left_tentacle_3.addOrReplaceChild("left_tentacle_tip_3", CubeListBuilder.create()
                .texOffs(88, 23).addBox(0F, -1.2F, -0.5F, 6F, 2F, 2F)
                .texOffs(0, 33).addBox(6F, -0.5F, 0F, 3F, 1F, 1F)
                .texOffs(8, 33).addBox(8F, -1.5F, 0F, 1F, 1F, 1F),
                PartPose.offset(6F, 1F, 0F));
        PartDefinition right_eye = head.addOrReplaceChild("right_eye", CubeListBuilder.create()
                .texOffs(46, 23).addBox(-2F, -2F, -2F, 2F, 2F, 3F, new CubeDeformation(0.050F))
                .texOffs(12, 33).addBox(-1F, -3F, -1F, 1F, 1F, 1F)
                .texOffs(16, 33).addBox(-2F, -3F, 0F, 1F, 1F, 1F),
                PartPose.offset(-2F, -2F, -1F));
        PartDefinition right_tentacle_1 = body.addOrReplaceChild("right_tentacle_1", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-2F, -1F, -6F, 3F, 3F, 6F, new CubeDeformation(0.050F)),
                PartPose.offsetAndRotation(-1F, 0F, -1F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        PartDefinition right_tentacle_tip_1 = right_tentacle_1.addOrReplaceChild("right_tentacle_tip_1", CubeListBuilder.create()
                .texOffs(32, 15).addBox(-1.5F, -1.2F, -6F, 2F, 2F, 6F)
                .texOffs(104, 23).addBox(-1F, -0.5F, -9F, 1F, 1F, 3F)
                .texOffs(20, 33).addBox(-1F, -1.5F, -9F, 1F, 1F, 1F),
                PartPose.offset(0F, 1F, -6F));
        PartDefinition right_tentacle_4 = body.addOrReplaceChild("right_tentacle_4", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2F, -1F, 0F, 3F, 3F, 6F, new CubeDeformation(0.050F)),
                PartPose.offsetAndRotation(-1F, 0F, 1F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        PartDefinition right_tentacle_tip_4 = right_tentacle_4.addOrReplaceChild("right_tentacle_tip_4", CubeListBuilder.create()
                .texOffs(48, 15).addBox(-1.5F, -1.2F, 0F, 2F, 2F, 6F)
                .texOffs(112, 23).addBox(-1F, -0.5F, 6F, 1F, 1F, 3F)
                .texOffs(24, 33).addBox(-1F, -1.5F, 8F, 1F, 1F, 1F),
                PartPose.offset(0F, 1F, 6F));
        PartDefinition right_tentacle_2 = body.addOrReplaceChild("right_tentacle_2", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-6F, -1F, -2F, 6F, 3F, 3F),
                PartPose.offsetAndRotation(-1F, 0F, -1F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        PartDefinition right_tentacle_tip_2 = right_tentacle_2.addOrReplaceChild("right_tentacle_tip_2", CubeListBuilder.create()
                .texOffs(0, 29).addBox(-6F, -1.2F, -1.5F, 6F, 2F, 2F)
                .texOffs(28, 33).addBox(-9F, -0.5F, -1F, 3F, 1F, 1F)
                .texOffs(36, 33).addBox(-9F, -1.5F, -1F, 1F, 1F, 1F),
                PartPose.offset(-6F, 1F, 0F));
        PartDefinition right_tentacle_3 = body.addOrReplaceChild("right_tentacle_3", CubeListBuilder.create()
                .texOffs(18, 23).addBox(-6F, -1F, -1F, 6F, 3F, 3F),
                PartPose.offsetAndRotation(-1F, 0F, 1F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        PartDefinition right_tentacle_tip_3 = right_tentacle_3.addOrReplaceChild("right_tentacle_tip_3", CubeListBuilder.create()
                .texOffs(16, 29).addBox(-6F, -1.2F, -0.5F, 6F, 2F, 2F)
                .texOffs(40, 33).addBox(-9F, -0.5F, 0F, 3F, 1F, 1F)
                .texOffs(48, 33).addBox(-9F, -1.5F, 0F, 1F, 1F, 1F),
                PartPose.offset(-6F, 1F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    private static float sin(float degrees) { return Mth.sin(degrees * DEG); }

    private static float cos(float degrees) { return Mth.cos(degrees * DEG); }

    private static void turn(ModelPart part, float w, float x, float y, float z) {
        part.xRot += x * w * DEG;
        part.yRot += y * w * DEG;
        part.zRot += z * w * DEG;
    }

    // pose files measure y upward, model parts downward
    private static void shift(ModelPart part, float w, float x, float y, float z) {
        part.x += x * w;
        part.y -= y * w;
        part.z += z * w;
    }

    private void drift(float t, float w) {
        turn(left_tentacle_1, w, 42.5F+cos(t*45F*1F-80F)*10F, 0F, 0F);
        shift(left_tentacle_1, w, -0.25F, 0F, -0.5F);
        turn(left_tentacle_2, w, 11.25F, 0F, 42.5F+cos(t*45F*1F-80F)*10F);
        shift(left_tentacle_2, w, 0.5F, 0F, 0.25F);
        turn(left_tentacle_4, w, -42.5F+cos(t*45F*1F-80F)*-10F, 0F, 0F);
        shift(left_tentacle_4, w, -0.25F, 0F, 0.5F);
        shift(body, w, 0F, 5F+sin(t*45F*1F-80F)*1F, 0F);
        shift(head, w, 0F, sin(t*45F*1F-80F)*0.25F, 0F);
        turn(mantle, w, cos(t*45F*1F-80F)*-10F, 0F, sin(t*45F*1.5F)*-2.5F);
        turn(right_eye, w, 0F, 0F, 5F+cos(t*45F*1F-80F)*-5F);
        turn(left_eye, w, 0F, 0F, -5F+cos(t*45F*1F-80F)*5F);
        turn(left_tentacle_tip_1, w, 5F+sin(t*45F*1F-80F)*15F, 0F, 0F);
        turn(right_tentacle_1, w, 42.5F+cos(t*45F*1F-80F)*10F, 0F, 0F);
        shift(right_tentacle_1, w, 0.25F, 0F, -0.5F);
        turn(right_tentacle_tip_1, w, 5F+sin(t*45F*1F-80F)*15F, 0F, 0F);
        turn(right_tentacle_2, w, 11.25F, 0F, -42.5F+cos(t*45F*1F-80F)*-10F);
        shift(right_tentacle_2, w, -0.5F, 0F, 0.25F);
        turn(right_tentacle_4, w, -42.5F+cos(t*45F*1F-80F)*-10F, 0F, 0F);
        shift(right_tentacle_4, w, 0.25F, 0F, 0.5F);
        turn(left_tentacle_tip_2, w, 0F, 0F, 5F+sin(t*45F*1F-80F)*15F);
        turn(right_tentacle_tip_2, w, 0F, 0F, -5F+sin(t*45F*1F-80F)*-15F);
        turn(left_tentacle_3, w, -11.25F, 0F, 42.5F+cos(t*45F*1F-80F)*10F);
        shift(left_tentacle_3, w, 0.5F, 0F, 0.25F);
        turn(left_tentacle_tip_3, w, 0F, 0F, 5F+sin(t*45F*1F-80F)*15F);
        turn(right_tentacle_3, w, -11.25F, 0F, -42.5F+cos(t*45F*1F-80F)*-10F);
        shift(right_tentacle_3, w, -0.5F, 0F, 0.25F);
        turn(right_tentacle_tip_3, w, 0F, 0F, -5F+sin(t*45F*1F-80F)*-15F);
        turn(left_tentacle_tip_4, w, -5F+sin(t*45F*1F-80F)*-15F, 0F, 0F);
        turn(right_tentacle_tip_4, w, -5F+sin(t*45F*1F-80F)*-15F, 0F, 0F);
    }

    private void settle(float t, float w) {
        turn(left_tentacle_1, w, 42.5F+cos(t*15F*1.5F)*2.5F, cos(t*15F*1.5F)*5F, 0F);
        shift(left_tentacle_1, w, -0.25F, 0F, -0.5F);
        turn(left_tentacle_2, w, 12.56853F, cos(t*15F*1.5F)*-5F, 43.857F+cos(t*15F*1.5F)*-2.5F);
        shift(left_tentacle_2, w, 0.5F, 0F, 0.25F);
        turn(left_tentacle_4, w, -42.5F+cos(t*15F*1.5F)*-2.5F, cos(t*15F*1.5F)*-5F, 0F);
        shift(left_tentacle_4, w, -0.25F, 0F, 0.5F);
        shift(body, w, 0F, 2F, -1F);
        shift(head, w, 0F, sin(t*45F*1F-80F)*0.25F, 0F);
        turn(mantle, w, cos(t*45F*1F-80F)*-5F, 0F, sin(t*45F*1.5F)*-2.5F);
        turn(right_eye, w, 0F, 0F, 5F+sin(t*5F*1.5F)*-15F);
        turn(left_eye, w, 0F, 0F, -5F+sin(t*5F*1.5F)*15F);
        turn(left_tentacle_tip_1, w, -47.5F+sin(t*15F*1.5F)*2.5F, -5F+sin(t*15F*1.5F)*10F, 0F);
        turn(right_tentacle_1, w, 42.5F+cos(t*15F*1.5F)*-2.5F, cos(t*15F*1.5F)*-5F, 0F);
        shift(right_tentacle_1, w, 0.25F, 0F, -0.5F);
        turn(right_tentacle_tip_1, w, -47.5F+sin(t*15F*1.5F)*-2.5F, 5F+sin(t*15F*1.5F)*-10F, 0F);
        turn(right_tentacle_2, w, 12.56853F, cos(t*15F*1.5F)*5F, -43.857F+cos(t*15F*1.5F)*-2.5F);
        shift(right_tentacle_2, w, -0.5F, 0F, 0.25F);
        turn(right_tentacle_4, w, -42.5F+cos(t*15F*1.5F)*2.5F, cos(t*15F*1.5F)*5F, 0F);
        shift(right_tentacle_4, w, 0.25F, 0F, 0.5F);
        turn(left_tentacle_tip_2, w, -3.54001F, 3.5333F+sin(t*15F*1.5F)*-10F, -47.6092F+sin(t*15F*1.5F)*-2.5F);
        turn(right_tentacle_tip_2, w, -3.54001F, -3.5333F+sin(t*15F*1.5F)*10F, 45.10922F);
        turn(left_tentacle_3, w, -15.0685F+cos(t*15F*1.5F)*2.5F, cos(t*15F*1.5F)*5F, 46.35707F);
        shift(left_tentacle_3, w, 0.5F, 0F, -0.25F);
        turn(left_tentacle_tip_3, w, 3.54001F, -3.5333F+sin(t*15F*1.5F)*10F, -47.6092F+sin(t*15F*1.5F)*2.5F);
        turn(right_tentacle_3, w, -13.4428F+cos(t*15F*1.5F)*-2.5F, cos(t*15F*1.5F)*-5F, -45.47171F);
        shift(right_tentacle_3, w, -0.5F, 0F, -0.25F);
        turn(right_tentacle_tip_3, w, 3.54001F, 3.5333F+sin(t*15F*1.5F)*-10F, 47.6092F+sin(t*15F*1.5F)*2.5F);
        turn(left_tentacle_tip_4, w, 47.5F+sin(t*15F*1.5F)*-2.5F, 5F+sin(t*15F*1.5F)*-10F, 0F);
        turn(right_tentacle_tip_4, w, 47.5F+sin(t*15F*1.5F)*2.5F, -5F+sin(t*15F*1.5F)*10F, 0F);
    }

    private void jet(float t, float w) {
        turn(body, w, 0F, 180F, 0F);
        shift(body, w, 0F, 4F+sin(t*180F)*0.5F, 0F);
        turn(mantle, w, cos(t*180F)*4F, 0F, 0F);
        turn(left_tentacle_1, w, 6F+cos(t*180F-30F)*6F, 16F+cos(t*180F)*5F, 0F);
        shift(left_tentacle_1, w, 0F, 0F, 0F);
        turn(left_tentacle_tip_1, w, sin(t*180F-85F)*14F, 0F, 0F);
        turn(left_tentacle_2, w, 0F+cos(t*180F-60F)*6F, 78F+cos(t*180F)*5F, 0F);
        shift(left_tentacle_2, w, 0F, 0.6F, 0F);
        turn(left_tentacle_tip_2, w, 0F, 0F, sin(t*180F-110F)*14F);
        turn(left_tentacle_3, w, -4F+cos(t*180F-90F)*6F, 104F+cos(t*180F)*5F, 0F);
        shift(left_tentacle_3, w, 0F, -0.4F, 0F);
        turn(left_tentacle_tip_3, w, 0F, 0F, sin(t*180F-135F)*14F);
        turn(left_tentacle_4, w, 8F+cos(t*180F-120F)*6F, 170F+cos(t*180F)*5F, 0F);
        shift(left_tentacle_4, w, 0F, -1.2F, 0F);
        turn(left_tentacle_tip_4, w, sin(t*180F-160F)*-14F, 0F, 0F);
        turn(right_tentacle_1, w, 6F+cos(t*180F-30F)*6F, -16F+cos(t*180F)*-5F, 0F);
        shift(right_tentacle_1, w, 0F, 0F, 0F);
        turn(right_tentacle_tip_1, w, sin(t*180F-85F)*14F, 0F, 0F);
        turn(right_tentacle_2, w, 0F+cos(t*180F-60F)*6F, -78F+cos(t*180F)*-5F, 0F);
        shift(right_tentacle_2, w, 0F, 0.6F, 0F);
        turn(right_tentacle_tip_2, w, 0F, 0F, sin(t*180F-110F)*14F);
        turn(right_tentacle_3, w, -4F+cos(t*180F-90F)*6F, -104F+cos(t*180F)*-5F, 0F);
        shift(right_tentacle_3, w, 0F, -0.4F, 0F);
        turn(right_tentacle_tip_3, w, 0F, 0F, sin(t*180F-135F)*14F);
        turn(right_tentacle_4, w, 8F+cos(t*180F-120F)*6F, -170F+cos(t*180F)*-5F, 0F);
        shift(right_tentacle_4, w, 0F, -1.2F, 0F);
        turn(right_tentacle_tip_4, w, sin(t*180F-160F)*-14F, 0F, 0F);
    }

    @Override
    public void setupAnim(GiantOctopus octopus, float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float t = age / 20.0F;
        if (octopus.cling() != null) {
            settle(t, 1.0F);
            return;
        }
        float swim = octopus.swimAmount(age - octopus.tickCount);
        drift(t, 1.0F - swim);
        jet(t, swim);
    }
}
