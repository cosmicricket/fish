package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

/** Nurse shark on Hybrid Aquatic's hound shark shape, with its swim numbers. */
public class NurseSharkModel extends HierarchicalModel<Guitarfish> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, body, torso, torso_2, left_back_fin, right_back_fin, tail, tail_fin, head, mouth, left_fin, right_fin;

    public NurseSharkModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.torso = root.getChild("body").getChild("torso");
        this.torso_2 = root.getChild("body").getChild("torso").getChild("torso_2");
        this.left_back_fin = root.getChild("body").getChild("torso").getChild("torso_2").getChild("left_back_fin");
        this.right_back_fin = root.getChild("body").getChild("torso").getChild("torso_2").getChild("right_back_fin");
        this.tail = root.getChild("body").getChild("torso").getChild("torso_2").getChild("tail");
        this.tail_fin = root.getChild("body").getChild("torso").getChild("torso_2").getChild("tail").getChild("tail_fin");
        this.head = root.getChild("body").getChild("torso").getChild("head");
        this.mouth = root.getChild("body").getChild("torso").getChild("head").getChild("mouth");
        this.left_fin = root.getChild("body").getChild("torso").getChild("left_fin");
        this.right_fin = root.getChild("body").getChild("torso").getChild("right_fin");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition body = r.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.0000F, 20.6667F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5000F, -1.6667F, -5.0000F, 5.0000F, 4.0000F, 11.0000F).texOffs(46, 20).addBox(-0.5000F, -2.6667F, 1.0000F, 1.0000F, 1.0000F, 4.0000F).texOffs(0, 128).addBox(-0.5000F, -2.6667F, -1.0000F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.08F)).texOffs(16, 128).addBox(-0.5000F, -3.6667F, 0.0000F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.105F)).texOffs(30, 128).addBox(-0.5000F, -4.6667F, 2.0000F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.08F)),
            PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition torso_2 = torso.addOrReplaceChild("torso_2", CubeListBuilder.create().texOffs(0, 15).addBox(-2.0000F, -1.4000F, 0.0000F, 4.0000F, 3.0000F, 10.0000F).texOffs(36, 46).addBox(-0.5000F, -2.4000F, 5.0000F, 1.0000F, 1.0000F, 3.0000F).texOffs(38, 128).addBox(-0.5000F, -2.4000F, 4.0000F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.08F)).texOffs(52, 128).addBox(-0.5000F, -3.4000F, 5.0000F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.105F)).texOffs(0, 136).addBox(-0.5000F, -4.4000F, 7.0000F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.08F)).texOffs(16, 48).addBox(-0.5000F, 1.6000F, 7.0000F, 1.0000F, 1.0000F, 3.0000F).texOffs(6, 136).addBox(-0.5000F, 1.6000F, 6.0000F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.08F)),
            PartPose.offsetAndRotation(0.0000F, -0.1667F, 6.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition left_back_fin = torso_2.addOrReplaceChild("left_back_fin", CubeListBuilder.create().texOffs(46, 46).addBox(0.0000F, 0.0000F, 0.0000F, 1.0000F, 1.0000F, 2.0000F).texOffs(18, 136).addBox(0.0000F, -0.5000F, 0.0000F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.08F)).texOffs(28, 136).addBox(1.0000F, -0.5000F, 3.0000F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)).texOffs(34, 136).addBox(2.0000F, -0.5000F, 1.0000F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.130F)),
            PartPose.offsetAndRotation(2.0000F, 1.6000F, 0.0000F, 0.0000F, -0.2618F, 0.7854F));
        PartDefinition right_back_fin = torso_2.addOrReplaceChild("right_back_fin", CubeListBuilder.create().texOffs(46, 46).addBox(-1.0000F, 0.0000F, 0.0000F, 1.0000F, 1.0000F, 2.0000F).texOffs(40, 136).addBox(-3.0000F, -0.5000F, 1.0000F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.08F)).texOffs(50, 136).addBox(-3.0000F, -0.5000F, 3.0000F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)).texOffs(56, 136).addBox(-2.0000F, -0.5000F, 0.0000F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)),
            PartPose.offsetAndRotation(-2.0000F, 1.6000F, 0.0000F, 0.0000F, 0.2618F, -0.7854F));
        PartDefinition tail = torso_2.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 5).addBox(-1.5000F, -1.0000F, 0.0000F, 3.0000F, 2.0000F, 6.0000F),
            PartPose.offsetAndRotation(0.0000F, -0.3000F, 10.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition tail_fin = tail.addOrReplaceChild("tail_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.0000F, 0.0000F, 6.0000F, 0.0000F, 0.0000F, 0.0000F));
        tail_fin.addOrReplaceChild("tail_fin_0", CubeListBuilder.create().texOffs(36, 38).addBox(-0.2500F, -1.1538F, -0.4181F, 1.0000F, 2.0000F, 6.0000F),
            PartPose.offsetAndRotation(-0.2500F, 0.0000F, 0.0000F, 0.3927F, 0.0000F, 0.0000F));
        tail_fin.addOrReplaceChild("tail_fin_1", CubeListBuilder.create().texOffs(0, 143).addBox(-0.5000F, 0.5000F, -5.5000F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.08F)).texOffs(14, 143).addBox(-0.5000F, -0.5000F, 0.5000F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.105F)).texOffs(24, 143).addBox(-0.5000F, -0.5000F, -2.5000F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.130F)).texOffs(32, 143).addBox(-0.5000F, -1.5000F, 4.5000F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.08F)),
            PartPose.offsetAndRotation(0.0000F, -1.2422F, 3.9036F, 0.2094F, 0.0000F, 0.0000F));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 84).addBox(-3.5000F, -2.0000F, -4.0000F, 7.0000F, 3.0000F, 4.0000F).texOffs(32, 13).addBox(3.5100F, -0.5000F, -1.5000F, 0.0000F, 1.0000F, 1.0000F, new CubeDeformation(0.025F)).texOffs(32, 13).addBox(-3.5100F, -0.5000F, -1.5000F, 0.0000F, 1.0000F, 1.0000F, new CubeDeformation(0.025F)).texOffs(34, 92).addBox(-2.5000F, -1.0000F, -5.0000F, 5.0000F, 2.0000F, 1.0000F).texOffs(58, 92).addBox(1.0000F, 0.5000F, -5.0000F, 1.0000F, 2.0000F, 1.0000F, new CubeDeformation(0.025F)).texOffs(58, 92).addBox(-2.0000F, 0.5000F, -5.0000F, 1.0000F, 2.0000F, 1.0000F, new CubeDeformation(0.025F)),
            PartPose.offsetAndRotation(0.0000F, 0.4333F, -5.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition mouth = head.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(0, 44).addBox(-2.0000F, 0.0000F, -4.0000F, 4.0000F, 1.0000F, 4.0000F),
            PartPose.offsetAndRotation(0.0000F, 1.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition left_fin = torso.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(44, 33).addBox(0.0000F, 0.0000F, 0.0000F, 1.0000F, 1.0000F, 3.0000F).texOffs(42, 143).addBox(0.0000F, -0.5000F, 0.0000F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.08F)).texOffs(56, 143).addBox(2.0000F, -0.5000F, 4.0000F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)).texOffs(0, 151).addBox(3.0000F, -0.5000F, 1.0000F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.130F)).texOffs(8, 151).addBox(4.0000F, -0.5000F, 2.0000F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.08F)).texOffs(14, 151).addBox(5.0000F, -0.5000F, 3.0000F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)),
            PartPose.offsetAndRotation(2.5000F, 1.3333F, -4.0000F, 0.0000F, -0.3927F, 0.3927F));
        PartDefinition right_fin = torso.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(44, 33).addBox(-1.0000F, 0.0000F, 0.0000F, 1.0000F, 1.0000F, 3.0000F).texOffs(18, 151).addBox(-6.0000F, -0.5000F, 3.0000F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.08F)).texOffs(32, 151).addBox(-5.0000F, -0.5000F, 2.0000F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)).texOffs(44, 151).addBox(-5.0000F, -0.5000F, 4.0000F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)).texOffs(52, 151).addBox(-4.0000F, -0.5000F, 1.0000F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.08F)).texOffs(0, 155).addBox(-3.0000F, -0.5000F, 0.0000F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.105F)),
            PartPose.offsetAndRotation(-2.5000F, 1.3333F, -4.0000F, 0.0000F, 0.3927F, -0.3927F));
        return LayerDefinition.create(mesh, 64, 160);
    }

    @Override
    public ModelPart root() { return root; }

    /** sine with its angle in degrees, as the original animation is written */
    private static float s(float deg) { return Mth.sin(deg * DEG); }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float slow = age / 20.0F * 112.5F, fast = age / 20.0F * 225.0F;

        torso.xRot -= s(slow) * 3 * DEG;
        torso.yRot -= s(fast) * 8 * DEG;
        torso.zRot -= s(slow - 60) * 2 * DEG;
        torso.x -= s(fast + 80);
        torso.y += s(slow + 80);
        torso_2.yRot -= s(fast - 60) * 8 * DEG;
        tail.xRot -= s(slow - 60) * 3 * DEG;
        tail.yRot -= s(fast - 120) * 12 * DEG;
        tail_fin.xRot -= s(slow - 120) * 3 * DEG;
        tail_fin.yRot -= s(fast - 160) * 16 * DEG;
        left_fin.yRot += (-10 - s(fast - 60) * 3) * DEG;
        left_fin.zRot += s(slow - 60) * 6 * DEG;
        right_fin.yRot += (10 - s(fast - 60) * 3) * DEG;
        right_fin.zRot -= s(slow - 60) * 6 * DEG;
        head.xRot -= s(slow + 60) * 2 * DEG;
        head.yRot -= s(fast + 60) * 3 * DEG;
    }
}
