package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

class PenguinModel extends HierarchicalModel<Penguin> {
    private final ModelPart root, body, head, armR, armL, legR, legL, tail;

    PenguinModel(ModelPart root) {
        this.root = root;
        body = root.getChild("body");
        head = body.getChild("head");
        armR = body.getChild("arm_r");
        armL = body.getChild("arm_l");
        legR = body.getChild("leg_r");
        legL = body.getChild("leg_l");
        tail = body.getChild("tail");
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Penguin e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float a = Math.min(1F, amount * 3F);
        head.yRot = Mth.clamp(yaw, -35F, 35F) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(pitch, -20F, 20F) * Mth.DEG_TO_RAD;
        if (e.isInWater() && !e.onGround()) {
            // lies forward and rows with its flippers
            body.xRot = 1.25F;
            body.y -= 2.0F;
            body.z += 4.0F;
            head.xRot -= 1.05F;
            float flap = 0.55F + Mth.sin(age * 0.45F) * 0.5F;
            armR.zRot = flap;
            armL.zRot = -flap;
            legR.xRot = 0.6F + Mth.sin(age * 0.45F) * 0.25F;
            legL.xRot = 0.6F - Mth.sin(age * 0.45F) * 0.25F;
        } else {
            // waddle: rock from foot to foot
            float t = swing * 2.0F;
            body.zRot = Mth.sin(t) * 0.16F * a;
            head.zRot = -body.zRot * 0.6F;
            legR.xRot = Mth.cos(t) * 0.55F * a;
            legL.xRot = -legR.xRot;
            armR.zRot = 0.3F * a;
            armL.zRot = -0.3F * a;
            tail.yRot = Mth.sin(t) * 0.25F * a + Mth.sin(age * 0.06F) * 0.05F;
        }
    }
}
