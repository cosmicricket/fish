package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

// Hybrid Aquatic's Dungeness crab, moving the way theirs does: sideways
class MidCrabModel extends HierarchicalModel<MidCrab> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, crustacean, body, left_claw, right_claw, left_leg_1, left_leg_2, left_leg_3, left_leg_4, right_leg_1, right_leg_2, right_leg_3, right_leg_4;

    MidCrabModel(ModelPart root) {
        this.root = root;
        crustacean = root.getChild("crustacean");
        body = root.getChild("crustacean").getChild("body");
        left_claw = root.getChild("crustacean").getChild("body").getChild("left_claw");
        right_claw = root.getChild("crustacean").getChild("body").getChild("right_claw");
        left_leg_1 = root.getChild("crustacean").getChild("body").getChild("left_leg_1");
        left_leg_2 = root.getChild("crustacean").getChild("body").getChild("left_leg_2");
        left_leg_3 = root.getChild("crustacean").getChild("body").getChild("left_leg_3");
        left_leg_4 = root.getChild("crustacean").getChild("body").getChild("left_leg_4");
        right_leg_1 = root.getChild("crustacean").getChild("body").getChild("right_leg_1");
        right_leg_2 = root.getChild("crustacean").getChild("body").getChild("right_leg_2");
        right_leg_3 = root.getChild("crustacean").getChild("body").getChild("right_leg_3");
        right_leg_4 = root.getChild("crustacean").getChild("body").getChild("right_leg_4");
    }

    static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition crustacean = mesh.getRoot().addOrReplaceChild("crustacean", CubeListBuilder.create(),
                PartPose.offset(0F, 23F, 0F));
        PartDefinition body = crustacean.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -2F, -2.08775F, 6F, 2F, 4F).texOffs(0, 6).addBox(1.75F, -1.25F, -2.58775F, 2F, 0F, 4F).mirror().texOffs(0, 6).addBox(-3.75F, -1.25F, -2.58775F, 2F, 0F, 4F).mirror(false).texOffs(0, 10).addBox(-2F, -2F, 1.91225F, 4F, 2F, 1F).texOffs(6, 13).addBox(0.25F, -2.25F, -2.1F, 1F, 1F, 0F).texOffs(8, 13).addBox(-1.25F, -2.25F, -2.1F, 1F, 1F, 0F),
                PartPose.offset(0F, 0F, 0F));
        PartDefinition left_claw = body.addOrReplaceChild("left_claw", CubeListBuilder.create().texOffs(12, 6).addBox(-2.92678F, -0.5F, -0.46967F, 3F, 1F, 1F, new CubeDeformation(0.025F)).texOffs(0, 13).addBox(-3.42678F, -0.5F, -0.46967F, 2F, 1F, 1F),
                PartPose.offsetAndRotation(3.5F, -0.5F, -1.83775F, 0F * DEG, -45F * DEG, 0F * DEG));
        PartDefinition right_claw = body.addOrReplaceChild("right_claw", CubeListBuilder.create().mirror().texOffs(12, 6).addBox(-0.07322F, -0.5F, -0.46967F, 3F, 1F, 1F, new CubeDeformation(0.025F)).mirror(false).mirror().texOffs(0, 13).addBox(1.42678F, -0.5F, -0.46967F, 2F, 1F, 1F).mirror(false),
                PartPose.offsetAndRotation(-3.5F, -0.5F, -1.83775F, 0F * DEG, 45F * DEG, 0F * DEG));
        PartDefinition left_leg_1 = body.addOrReplaceChild("left_leg_1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.75F, 0F, -1.08775F, 0F * DEG, 0F * DEG, -45F * DEG));
        left_leg_1.addOrReplaceChild("left_leg_1_0", CubeListBuilder.create().texOffs(10, 12).addBox(2.6266F, 1.43971F, -0.46143F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.75F, 0F, 1.08775F, -29.37831F * DEG, 11.61568F * DEG, -27.5863F * DEG));
        PartDefinition right_leg_1 = body.addOrReplaceChild("right_leg_1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.75F, 0F, -1.08775F, 0F * DEG, 0F * DEG, 45F * DEG));
        right_leg_1.addOrReplaceChild("right_leg_1_0", CubeListBuilder.create().texOffs(10, 12).addBox(-3.6266F, 1.43971F, -0.46143F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.75F, 0F, 1.08775F, -29.37831F * DEG, -11.61568F * DEG, 27.5863F * DEG));
        PartDefinition left_leg_2 = body.addOrReplaceChild("left_leg_2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.75F, 0F, -0.43775F, 28.86746F * DEG, -26.56681F * DEG, -48.47262F * DEG));
        left_leg_2.addOrReplaceChild("left_leg_2_0", CubeListBuilder.create().texOffs(10, 12).addBox(2.44417F, 1.23515F, 0.09338F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.75F, 0F, 0.43775F, -29.80089F * DEG, 10.38107F * DEG, -29.8009F * DEG));
        PartDefinition right_leg_2 = body.addOrReplaceChild("right_leg_2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.75F, 0F, -0.43775F, 28.86746F * DEG, 26.56681F * DEG, 48.47262F * DEG));
        right_leg_2.addOrReplaceChild("right_leg_2_0", CubeListBuilder.create().texOffs(10, 12).addBox(-3.44417F, 1.23515F, 0.09338F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.75F, 0F, 0.43775F, -29.80089F * DEG, -10.38107F * DEG, 29.8009F * DEG));
        PartDefinition left_leg_3 = body.addOrReplaceChild("left_leg_3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.75F, 0F, 0.51225F, 54.44645F * DEG, -36.84209F * DEG, -68.57388F * DEG));
        left_leg_3.addOrReplaceChild("left_leg_3_0", CubeListBuilder.create().texOffs(10, 12).addBox(2.35414F, 0.46746F, 0.90426F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.75F, 0F, -0.51225F, -28.38106F * DEG, 14.03181F * DEG, -23.0964F * DEG));
        PartDefinition right_leg_3 = body.addOrReplaceChild("right_leg_3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.75F, 0F, 0.51225F, 54.44645F * DEG, 36.84209F * DEG, 68.57388F * DEG));
        right_leg_3.addOrReplaceChild("right_leg_3_0", CubeListBuilder.create().texOffs(10, 12).addBox(-3.35414F, 0.46746F, 0.90426F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.75F, 0F, -0.51225F, -28.38106F * DEG, -14.03181F * DEG, 23.0964F * DEG));
        PartDefinition left_leg_4 = body.addOrReplaceChild("left_leg_4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.75F, 0.1F, 1.08775F, 24.14867F * DEG, -20.70481F * DEG, -54.00717F * DEG));
        left_leg_4.addOrReplaceChild("left_leg_4_0", CubeListBuilder.create().texOffs(10, 12).addBox(2.70402F, 1.29075F, -0.57393F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(-2.75F, -0.1F, -1.08775F, 28.38106F * DEG, -14.03181F * DEG, -23.0964F * DEG));
        PartDefinition right_leg_4 = body.addOrReplaceChild("right_leg_4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.75F, 0.1F, 1.08775F, 24.14867F * DEG, 20.70481F * DEG, 54.00717F * DEG));
        right_leg_4.addOrReplaceChild("right_leg_4_0", CubeListBuilder.create().texOffs(10, 12).addBox(-3.70402F, 1.29075F, -0.57393F, 1F, 3F, 1F),
                PartPose.offsetAndRotation(2.75F, -0.1F, -1.08775F, 28.38106F * DEG, 14.03181F * DEG, 23.0964F * DEG));
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    public ModelPart root() { return root; }

    private static float sin(float degrees) { return Mth.sin(degrees * DEG); }

    private static float cos(float degrees) { return Mth.cos(degrees * DEG); }

    // how far a leg lifts: only the positive half of the swing
    private static float lift(float degrees) { return Mth.clamp(sin(degrees) * 17, 0, 17); }

    private static void turn(ModelPart part, float x, float y, float z) {
        part.xRot += x * DEG;
        part.yRot += y * DEG;
        part.zRot += z * DEG;
    }

    // straight lines between key frames given as time, value, time, value
    private static float along(float t, float... k) {
        for (int i = 2; i < k.length; i += 2) {
            if (t <= k[i]) return Mth.lerp((t - k[i - 2]) / (k[i] - k[i - 2]), k[i - 1], k[i + 1]);
        }
        return k[k.length - 1];
    }

    private void legsRoll(float z) {
        for (ModelPart leg : new ModelPart[] {left_leg_1, left_leg_2, left_leg_3, left_leg_4}) turn(leg, 0, 0, z);
        for (ModelPart leg : new ModelPart[] {right_leg_1, right_leg_2, right_leg_3, right_leg_4}) turn(leg, 0, 0, -z);
    }

    @Override
    public void setupAnim(MidCrab crab, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        if (crab.isNoAi()) {
            turn(body, 0, -90, 0);
            return;
        }
        float s = age / 20.0F;
        boolean emerging = crab.tickCount < 20;
        boolean digging = !emerging && crab.isDigging();
        boolean dancing = !emerging && !digging && crab.isDancing();
        boolean walking = amount > 0.01F;

        if (dancing) {
            float a = s * 360.0F;
            legsRoll(sin(a - 160) * 10);
            turn(right_leg_2, 0, 2.5F, 0);
        } else if (digging) {
            legsRoll(-sin(s * 270.0F) * 2);
        } else if (walking) {
            float a = s * 450.0F;
            turn(left_leg_1, -7.5F, sin(a - 60) * 10, -lift(a + 40));
            turn(left_leg_2, 4.93978F, 12.4533F + sin(a - 110) * 10, 1.0824F - lift(a - 50));
            turn(left_leg_3, 7.5F, sin(a - 150) * 10, -lift(a - 100));
            turn(left_leg_4, 7.50001F, sin(a - 220) * 10, -lift(a - 150));
            turn(right_leg_1, 7.36895F, -7.2186F - sin(a - 110) * 10, -2.0106F + lift(a - 10));
            turn(right_leg_2, 4.99527F, -0.2178F - sin(a - 160) * 10, 2.4905F + lift(a - 100));
            turn(right_leg_3, 8.48171F, -0.5244F - sin(a - 210) * 10, 7.6341F + lift(a - 160));
            turn(right_leg_4, 5, -sin(a - 280) * 10, lift(a - 210));
            left_leg_4.y -= 0.25F;
            right_leg_4.y -= 0.25F;
        } else {
            legsRoll(-sin(s * 270.0F) * 2);
        }

        if (emerging) {
            float done = s;      // one second, up out of the sand
            turn(crustacean, 0, -90, -90 + 90 * done);
            crustacean.y += 6 * (1 - done);
            turn(body, 0, 15 * done - cos(s * 720) * 15, 0);
            turn(right_claw, -cos(s * 720) * 30, 0, 0);
            turn(left_claw, cos(s * 720) * 30, 0, 0);
        } else if (digging) {
            float a = s * 270.0F, b = s * 540.0F;
            turn(body, 0, -90, 0);
            body.y += sin(a) * 0.1F;
            turn(left_claw, -sin(b) * 35, 0, sin(a - 140) * 3);
            turn(right_claw, sin(b) * 35, 0, sin(a - 140) * 3);
            left_claw.y -= cos(b - 140);
            right_claw.y += cos(b - 140);
        } else if (dancing) {
            float a = s * 360.0F;
            turn(body, 0, -90, 0);
            body.x += sin(a - 170) * 0.5F;
            body.y -= sin(a - 160) * 0.5F;
            turn(left_claw, 56.4348F + sin(a - 160) * 40, -63.7378F - sin(a - 160) * 50, -103.3858F - sin(a - 160) * 30);
            left_claw.y -= 1;
            turn(right_claw, -sin(a - 140) * 20, sin(a - 180) * 20, 0);
        } else if (walking) {
            float a = s * 450.0F;
            turn(body, -124.2882F + sin(a - 80) * 0.5F, -89.0583F + sin(a - 60) * 2, 124.7789F + sin(a - 160) * 2);
            body.y += sin(a - 40) * 0.1F;
            body.z += sin(a - 160) * 0.2F;
            turn(left_claw, 0, -sin(a - 240) * 4, 0);
            turn(right_claw, 0, -sin(a - 180) * 5, 0);
        } else {
            float a = s * 270.0F;
            turn(body, 0, -90, 0);
            body.y += sin(a) * 0.1F;
            turn(left_claw, -sin(a) * 2, 0, sin(a - 140) * 3);
            turn(right_claw, -sin(a + 20) * 2, 0, -sin(a - 90) * 3);
        }

        if (attackTime > 0) {
            float t = attackTime * 0.8333F;
            turn(left_claw, 0, 0, along(t, 0, 0, 0.1667F, -32.5F, 0.2917F, -62.5F, 0.3333F, -10, 0.75F, 0, 0.8333F, 0));
            turn(right_claw, 0, 0, along(t, 0, 0, 0.1667F, 30, 0.3333F, 0, 0.8333F, 0));
        }
    }
}
