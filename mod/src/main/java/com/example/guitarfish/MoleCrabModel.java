package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// a mole crab: it walks tail first and digs itself in tail first
public class MoleCrabModel extends HierarchicalModel<MoleCrab> {
    private static final String[] LEGS = { "leg_r0", "leg_r1", "leg_r2", "leg_l0", "leg_l1", "leg_l2" };
    private final ModelPart root, body;
    private final ModelPart[] legs = new ModelPart[LEGS.length];
    private float partial;

    public MoleCrabModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        for (int i = 0; i < LEGS.length; i++) legs[i] = body.getChild(LEGS[i]);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -2F, -3F, 4F, 3F, 5F)
            .texOffs(18, 0).addBox(-1F, -3F, -2F, 2F, 1F, 3F)
            .texOffs(28, 0).addBox(-1.5F, -1F, -4F, 3F, 2F, 1F)
            .texOffs(36, 0).addBox(-1.5F, -1F, 2F, 3F, 2F, 1F)
            .texOffs(44, 0).addBox(-1F, -0.5F, 3F, 2F, 2F, 1F)
            .texOffs(50, 0).addBox(-0.5F, 1F, 2.5F, 1F, 1F, 2F)
            .texOffs(12, 8).addBox(0.5F, -1F, -5F, 1F, 1F, 1F)
            .texOffs(34, 8).addBox(-1.5F, -1F, -5F, 1F, 1F, 1F),
            PartPose.offset(0F, 22F, 0F));
        body.addOrReplaceChild("leg_r0", CubeListBuilder.create().texOffs(56, 0).addBox(0.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(1.5F, 0F, -2.0F));
        body.addOrReplaceChild("leg_r1", CubeListBuilder.create().texOffs(0, 8).addBox(0.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(1.5F, 0F, 0.0F));
        body.addOrReplaceChild("leg_r2", CubeListBuilder.create().texOffs(6, 8).addBox(0.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(1.5F, 0F, 1.5F));
        body.addOrReplaceChild("leg_l0", CubeListBuilder.create().texOffs(16, 8).addBox(-2.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(-1.5F, 0F, -2.0F));
        body.addOrReplaceChild("leg_l1", CubeListBuilder.create().texOffs(22, 8).addBox(-2.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(-1.5F, 0F, 0.0F));
        body.addOrReplaceChild("leg_l2", CubeListBuilder.create().texOffs(28, 8).addBox(-2.0F, 0.75F, -0.5F, 2F, 1F, 1F), PartPose.offset(-1.5F, 0F, 1.5F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void prepareMobModel(MoleCrab crab, float swing, float amount, float partialTick) { partial = partialTick; }

    @Override
    public void setupAnim(MoleCrab crab, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float down = crab.buried(partial);                    // 0 out on the sand, 1 dug in
        float busy = Mth.sin(down * Mth.PI);                  // only while going in or coming out
        // turned round, so that it leads with its tail
        body.yRot = Mth.PI;
        // rear end first: nose up, then the whole animal sinks until only the top of the head shows
        body.xRot = -0.6F * Math.min(1.0F, down * 2.0F);
        body.y += 4.2F * down;
        body.zRot = Mth.sin(age * 1.7F) * 0.28F * busy;
        for (int i = 0; i < legs.length; i++) {
            float side = i < 3 ? 1.0F : -1.0F;
            legs[i].yRot = Mth.sin(age * 2.2F + i * 2.0F) * 0.9F * busy
                    + Mth.cos(swing * 2.5F + i * 2.0F) * 0.6F * amount * side * (1.0F - down);
        }
    }
}
