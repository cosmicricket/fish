package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

class ZooModel extends HierarchicalModel<ZooAnimal> {
    private final ModelPart root, head, armR, armL, legR, legL, tail;
    private final boolean sprawl;   // low reptile: legs sweep in an arc instead of swinging under the body

    ZooModel(ModelPart root, boolean sprawl) {
        this.root = root;
        this.sprawl = sprawl;
        ModelPart body = root.getChild("body");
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
    public void setupAnim(ZooAnimal e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float a = Math.min(1F, amount * 3F);
        head.yRot = Mth.clamp(yaw, -35F, 35F) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(pitch, -20F, 20F) * Mth.DEG_TO_RAD;
        if (sprawl) {
            float t = swing * 2.2F;
            sweep(armR, t, a, 1F);
            sweep(legL, t, a, -1F);
            sweep(armL, t + Mth.PI, a, -1F);
            sweep(legR, t + Mth.PI, a, 1F);
            tail.yRot = Mth.sin(t - 1.2F) * 0.22F * a + Mth.sin(age * 0.04F) * 0.05F;
        } else {
            float step = Mth.cos(swing * 1.2F) * 0.55F * a;
            armR.xRot = step;
            legL.xRot = step;
            armL.xRot = -step;
            legR.xRot = -step;
            tail.yRot = Mth.sin(age * 0.05F) * 0.14F;
            tail.xRot = Mth.sin(age * 0.031F) * 0.05F;
        }
    }

    private static void sweep(ModelPart leg, float t, float amount, float side) {
        leg.yRot = side * Mth.sin(t) * 0.45F * amount;
        leg.y -= Math.max(0F, Mth.cos(t)) * 0.7F * amount;
    }
}
