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

// Hybrid Aquatic's hermit crab without a shell, walking and fidgeting the same way
class ShoreCrabModel extends HierarchicalModel<ShoreCrab> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, body, torso, left_claw, right_claw, left_leg_1, left_leg_2, left_leg_3, right_leg_1, right_leg_2, right_leg_3;

    ShoreCrabModel(ModelPart root) {
        this.root = root;
        body = root.getChild("crustacean").getChild("body");
        torso = root.getChild("crustacean").getChild("body").getChild("torso");
        left_claw = root.getChild("crustacean").getChild("body").getChild("torso").getChild("head").getChild("left_claw");
        right_claw = root.getChild("crustacean").getChild("body").getChild("torso").getChild("head").getChild("right_claw");
        left_leg_1 = root.getChild("crustacean").getChild("body").getChild("left_leg_1");
        left_leg_2 = root.getChild("crustacean").getChild("body").getChild("left_leg_2");
        left_leg_3 = root.getChild("crustacean").getChild("body").getChild("left_leg_3");
        right_leg_1 = root.getChild("crustacean").getChild("body").getChild("right_leg_1");
        right_leg_2 = root.getChild("crustacean").getChild("body").getChild("right_leg_2");
        right_leg_3 = root.getChild("crustacean").getChild("body").getChild("right_leg_3");
    }

    static LayerDefinition createLayer() { return LayerDefinition.create(mesh(), 16, 16); }

    static MeshDefinition mesh() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition crustacean = mesh.getRoot().addOrReplaceChild("crustacean", CubeListBuilder.create(),
                PartPose.offset(0F, 23.5F, 0.25F));
        PartDefinition body = crustacean.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offset(0F, 0.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create(),
                PartPose.offset(0F, -2.0F, 1.25F));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -0.25F, 0.0F, 3F, 2F, 3F).texOffs(4, 8).addBox(0.0F, -0.25F, -1.0F, 1F, 1F, 1F),
                PartPose.offset(-0.5F, 0.25F, -3.0F));
        head.addOrReplaceChild("head_0", CubeListBuilder.create().mirror().texOffs(4, 7).addBox(-0.5F, 0.0F, -0.75F, 2F, 0F, 1F).mirror(false),
                PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        head.addOrReplaceChild("head_1", CubeListBuilder.create().texOffs(4, 7).addBox(-1.5F, 0.0F, -0.75F, 2F, 0F, 1F, new CubeDeformation(0.025F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        PartDefinition left_claw = head.addOrReplaceChild("left_claw", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.0F, 0.5F, 0.0F, 0F * DEG, 22.5F * DEG, 0F * DEG));
        left_claw.addOrReplaceChild("left_claw_0", CubeListBuilder.create().mirror().texOffs(0, 7).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F).mirror(false),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 22.5F * DEG, 0F * DEG, 0F * DEG));
        PartDefinition right_claw = head.addOrReplaceChild("right_claw", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.0F, 0.5F, 0.0F, 0F * DEG, -22.5F * DEG, 0F * DEG));
        right_claw.addOrReplaceChild("right_claw_0", CubeListBuilder.create().texOffs(0, 7).addBox(0.0F, 0.0F, -2.0F, 0F, 2F, 2F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 22.5F * DEG, 0F * DEG, 0F * DEG));
        PartDefinition shell = torso.addOrReplaceChild("shell", CubeListBuilder.create(),
                PartPose.offset(0F, 1.25F, -2.0F));
        PartDefinition left_leg_1 = body.addOrReplaceChild("left_leg_1", CubeListBuilder.create().texOffs(0, 5).addBox(0F, -1.0F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(1F, -0.25F, -1.25F, 0F * DEG, 22.5F * DEG, 22.5F * DEG));
        PartDefinition right_leg_1 = body.addOrReplaceChild("right_leg_1", CubeListBuilder.create().mirror().texOffs(0, 5).addBox(-3F, -1.0F, -0.5F, 3F, 1F, 1F).mirror(false),
                PartPose.offsetAndRotation(-1F, -0.25F, -1.25F, 0F * DEG, -22.5F * DEG, -22.5F * DEG));
        PartDefinition left_leg_2 = body.addOrReplaceChild("left_leg_2", CubeListBuilder.create().texOffs(0, 5).addBox(0F, -1.0F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(1F, -0.25F, -0.5F, 0F * DEG, 0F * DEG, 22.5F * DEG));
        PartDefinition right_leg_2 = body.addOrReplaceChild("right_leg_2", CubeListBuilder.create().mirror().texOffs(0, 5).addBox(-3F, -1.0F, -0.5F, 3F, 1F, 1F).mirror(false),
                PartPose.offsetAndRotation(-1F, -0.25F, -0.5F, 0F * DEG, 0F * DEG, -22.5F * DEG));
        PartDefinition left_leg_3 = body.addOrReplaceChild("left_leg_3", CubeListBuilder.create().texOffs(0, 5).addBox(0F, -1.0F, -0.5F, 3F, 1F, 1F),
                PartPose.offsetAndRotation(1F, -0.25F, 0.5F, 0F * DEG, -22.5F * DEG, 22.5F * DEG));
        PartDefinition right_leg_3 = body.addOrReplaceChild("right_leg_3", CubeListBuilder.create().mirror().texOffs(0, 5).addBox(-3F, -1.0F, -0.5F, 3F, 1F, 1F).mirror(false),
                PartPose.offsetAndRotation(-1F, -0.25F, 0.5F, 0F * DEG, 22.5F * DEG, -22.5F * DEG));
        return mesh;
    }

    @Override
    public ModelPart root() { return root; }

    private static float sin(float degrees) { return Mth.sin(degrees * DEG); }

    private static void turn(ModelPart part, float x, float y, float z) {
        part.xRot += x * DEG;
        part.yRot += y * DEG;
        part.zRot += z * DEG;
    }

    @Override
    public void setupAnim(ShoreCrab crab, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        if (crab.isNoAi()) return;
        float t = age / 20.0F;
        if (amount > 0.01F) {
            float a = t * 450.0F, slow = t * 225.0F;
            turn(left_leg_1, 1.3377F - sin(a - 60) * 10, 17.2732F + sin(a - 60) * 7, 3.1202F - Mth.clamp(sin(a + 40) * 25, 0, 25));
            turn(left_leg_2, -0.0339F + sin(a - 80) * 7, 2.4859F - sin(a - 80) * 7, -0.2669F - Mth.clamp(-sin(a + 20) * 25, 0, 25));
            turn(left_leg_3, 0.3366F - sin(a - 110) * 7, 0.0785F + sin(a - 110) * 7, -0.5915F - Mth.clamp(sin(a - 10) * 25, 0, 25));
            turn(right_leg_1, 1.3377F - sin(a - 110) * 10, -17.2732F - sin(a - 110) * 7, -3.1202F + Mth.clamp(sin(a - 10) * 25, 0, 25));
            turn(right_leg_2, -0.0339F + sin(a - 130) * 7, -2.4859F + sin(a - 130) * 7, 0.2669F + Mth.clamp(-sin(a - 30) * 25, 0, 25));
            turn(right_leg_3, 0.3366F - sin(a - 160) * 7, -0.0785F - sin(a - 160) * 7, 0.5915F + Mth.clamp(sin(a - 60) * 25, 0, 25));
            turn(torso, -sin(a) * 1.5F, -sin(slow - 80) * 1.5F, -sin(slow - 180) * 1.5F);
            turn(left_claw, 0, -sin(a - 140) * 4, 0);
            turn(right_claw, 0, -sin(a - 190) * 4, 0);
        } else {
            float b = t * 270.0F;
            turn(body, -sin(b - 80) * 0.8F, 0, 0);
            turn(left_claw, -sin(b + 40) * 3, -sin(b - 50) * 3, 0);
            turn(right_claw, -sin(b + 10) * 3, -sin(b - 140) * 3, 0);
            float lift = sin(b - 80) * 0.8F;
            turn(left_leg_1, 2.5F + lift, 0, -sin(b) * 2);
            turn(left_leg_2, 5.0F + lift, 0, -2.5F - sin(b - 10) * 2);
            turn(left_leg_3, 7.5F + lift, 0, -5.0F - sin(b - 20) * 2);
            turn(right_leg_1, lift, 0, -2.5F + sin(b) * 2);
            turn(right_leg_2, 2.5F + lift, 0, sin(b - 10) * 2);
            turn(right_leg_3, 5.0F + lift, 0, 5.0F + sin(b - 20) * 2);
        }
    }
}
