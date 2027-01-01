package com.example.guitarfish;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

// The shore crab's body with a shell on its back; the shells are generated from the approved drafts
class HermitCrabModel extends ShoreCrabModel {
    private final ModelPart shell;
    private final float size;

    HermitCrabModel(ModelPart root, float size) {
        super(root);
        this.size = size;
        shell = root.getChild("crustacean").getChild("body").getChild("torso").getChild("shell");
    }

    @Override
    public void setupAnim(ShoreCrab crab, float swing, float amount, float age, float yaw, float pitch) {
        super.setupAnim(crab, swing, amount, age, yaw, pitch);
        shell.xScale = size;
        shell.yScale = size;
        shell.zScale = size;
    }

    private static LayerDefinition withShell(CubeListBuilder cubes, float x, float y, float z) {
        MeshDefinition mesh = ShoreCrabModel.mesh();
        PartDefinition torso = mesh.getRoot().getChild("crustacean").getChild("body").getChild("torso");
        torso.addOrReplaceChild("shell", cubes, PartPose.offsetAndRotation(x, y, z, -12.5F * Mth.DEG_TO_RAD, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    static LayerDefinition hermitRedTurban() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2.5F, -4.75F, -0.5F, 6F, 5F, 6F)
                .texOffs(24, 16).addBox(-1.5F, -3.75F, -1.5F, 4F, 3F, 1F)
                .texOffs(34, 16).addBox(-1.5F, -3.75F, 5.5F, 4F, 3F, 1F)
                .texOffs(44, 16).addBox(-3.5F, -3.75F, 0.5F, 1F, 3F, 4F)
                .texOffs(54, 16).addBox(-1.5F, -5.75F, 0.5F, 4F, 1F, 4F)
                .texOffs(70, 16).addBox(-0.5F, -6.75F, 1.5F, 2F, 1F, 2F)
                .texOffs(78, 16).addBox(3.5F, -3.75F, 0.5F, 2F, 3F, 4F)
                .texOffs(90, 16).addBox(5.5F, -3.75F, 1.5F, 1F, 2F, 2F)
                .texOffs(96, 16).addBox(-1.5F, -0.25F, -2F, 5F, 1F, 3F)
                .texOffs(112, 16).addBox(-4.5F, -3.25F, 1.5F, 1F, 2F, 2F)
                .texOffs(118, 16).addBox(-1F, -6.75F, 0F, 1F, 1F, 1F)
                .texOffs(122, 16).addBox(2F, -6.75F, 4F, 1F, 1F, 1F)
                .texOffs(0, 27).addBox(4F, -4.75F, 3F, 1F, 1F, 1F)
                .texOffs(4, 27).addBox(-3F, -4.75F, 0F, 1F, 1F, 1F), -0.87F, 0.315F, -1.38F);
    }

    static LayerDefinition hermitWavyTurban() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-4.5F, -1.75F, -1F, 9F, 2F, 7F)
                .texOffs(32, 16).addBox(-3.5F, -3.75F, 0F, 7F, 2F, 5F)
                .texOffs(56, 16).addBox(-2.5F, -4.75F, 1F, 5F, 1F, 4F)
                .texOffs(74, 16).addBox(-1.5F, -5.75F, 1.5F, 3F, 1F, 3F)
                .texOffs(86, 16).addBox(-0.5F, -6.75F, 2F, 2F, 1F, 2F)
                .texOffs(94, 16).addBox(-5.5F, -0.75F, 0F, 1F, 1F, 1F)
                .texOffs(98, 16).addBox(-5.5F, -0.75F, 4F, 1F, 1F, 1F)
                .texOffs(102, 16).addBox(4.5F, -0.75F, 0F, 1F, 1F, 1F)
                .texOffs(106, 16).addBox(4.5F, -0.75F, 4F, 1F, 1F, 1F)
                .texOffs(110, 16).addBox(-3F, -0.75F, -2F, 1F, 1F, 1F)
                .texOffs(114, 16).addBox(2F, -0.75F, -2F, 1F, 1F, 1F), -0.87F, 0.315F, -1.08F);
    }

    static LayerDefinition hermitAnemone() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-3F, -2.75F, -0.5F, 8F, 3F, 6F)
                .texOffs(28, 16).addBox(-2F, -3.75F, 0.5F, 6F, 1F, 4F)
                .texOffs(48, 16).addBox(5F, -2.25F, 0.5F, 2F, 2F, 3F)
                .texOffs(58, 16).addBox(-4F, -2.25F, 1F, 1F, 2F, 3F)
                .texOffs(66, 16).addBox(-1.5F, -0.25F, -2F, 5F, 1F, 3F)
                .texOffs(82, 16).addBox(-2F, -4.75F, 1F, 2F, 1F, 2F)
                .texOffs(90, 16).addBox(-3F, -5.75F, 0F, 4F, 1F, 4F)
                .texOffs(106, 16).addBox(-2F, -6.75F, 1F, 2F, 1F, 2F)
                .texOffs(114, 16).addBox(-4F, -6.75F, 1F, 1F, 1F, 1F)
                .texOffs(118, 16).addBox(-4F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(122, 16).addBox(1F, -6.75F, 1F, 1F, 1F, 1F)
                .texOffs(0, 25).addBox(1F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(4, 25).addBox(-2F, -6.75F, -1F, 1F, 1F, 1F)
                .texOffs(8, 25).addBox(-1F, -6.75F, -1F, 1F, 1F, 1F)
                .texOffs(12, 25).addBox(-2F, -6.75F, 4F, 1F, 1F, 1F)
                .texOffs(16, 25).addBox(-1F, -6.75F, 4F, 1F, 1F, 1F)
                .texOffs(20, 25).addBox(-3F, -6.75F, 0F, 1F, 1F, 1F)
                .texOffs(24, 25).addBox(0F, -6.75F, 0F, 1F, 1F, 1F)
                .texOffs(28, 25).addBox(-3F, -6.75F, 3F, 1F, 1F, 1F)
                .texOffs(32, 25).addBox(0F, -6.75F, 3F, 1F, 1F, 1F)
                .texOffs(36, 25).addBox(2F, -4.75F, 4F, 2F, 1F, 2F)
                .texOffs(44, 25).addBox(1F, -5.75F, 3F, 4F, 1F, 4F)
                .texOffs(60, 25).addBox(2F, -6.75F, 4F, 2F, 1F, 2F)
                .texOffs(68, 25).addBox(0F, -6.75F, 4F, 1F, 1F, 1F)
                .texOffs(72, 25).addBox(0F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(76, 25).addBox(5F, -6.75F, 4F, 1F, 1F, 1F)
                .texOffs(80, 25).addBox(5F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(84, 25).addBox(2F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(88, 25).addBox(3F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(92, 25).addBox(2F, -6.75F, 7F, 1F, 1F, 1F)
                .texOffs(96, 25).addBox(3F, -6.75F, 7F, 1F, 1F, 1F)
                .texOffs(100, 25).addBox(1F, -6.75F, 3F, 1F, 1F, 1F)
                .texOffs(104, 25).addBox(4F, -6.75F, 3F, 1F, 1F, 1F)
                .texOffs(108, 25).addBox(1F, -6.75F, 6F, 1F, 1F, 1F)
                .texOffs(112, 25).addBox(4F, -6.75F, 6F, 1F, 1F, 1F)
                .texOffs(116, 25).addBox(-3F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(120, 25).addBox(-2F, -5.75F, 5F, 1F, 1F, 1F)
                .texOffs(124, 25).addBox(-3F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(0, 30).addBox(-2F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(4, 30).addBox(-3F, -4.75F, 6F, 1F, 1F, 1F)
                .texOffs(8, 30).addBox(4F, -4.75F, 2F, 1F, 1F, 1F)
                .texOffs(12, 30).addBox(3F, -5.75F, 2F, 1F, 1F, 1F)
                .texOffs(16, 30).addBox(5F, -4.75F, 2F, 1F, 1F, 1F)
                .texOffs(20, 30).addBox(4F, -4.75F, 3F, 1F, 1F, 1F)
                .texOffs(24, 30).addBox(3F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(28, 30).addBox(2F, -5.75F, 5F, 1F, 1F, 1F)
                .texOffs(32, 30).addBox(3F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(36, 30).addBox(4F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(40, 30).addBox(3F, -4.75F, 6F, 1F, 1F, 1F)
                .texOffs(44, 30).addBox(-3F, -4.75F, 0F, 1F, 1F, 1F)
                .texOffs(48, 30).addBox(-2F, -4.75F, 0F, 1F, 1F, 1F)
                .texOffs(52, 30).addBox(-3F, -4.75F, 1F, 1F, 1F, 1F)
                .texOffs(56, 30).addBox(-4F, -2.75F, 2F, 1F, 1F, 1F)
                .texOffs(60, 30).addBox(-4F, -1.75F, 2F, 1F, 1F, 1F)
                .texOffs(64, 30).addBox(5F, -2.75F, 4F, 1F, 1F, 1F)
                .texOffs(68, 30).addBox(5F, -1.75F, 4F, 1F, 1F, 1F)
                .texOffs(72, 30).addBox(5F, -0.75F, 4F, 1F, 1F, 1F)
                .texOffs(76, 30).addBox(-1F, -3.75F, -1F, 1F, 1F, 1F)
                .texOffs(80, 30).addBox(0F, -3.75F, -1F, 1F, 1F, 1F)
                .texOffs(84, 30).addBox(2F, -2.75F, -1F, 1F, 1F, 1F)
                .texOffs(88, 30).addBox(4F, -3.75F, 3F, 1F, 1F, 1F)
                .texOffs(92, 30).addBox(-3F, -3.75F, 3F, 1F, 1F, 1F), -0.87F, 0.315F, -1.58F);
    }

    static LayerDefinition hermitAnemoneRed() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-3F, -2.75F, -0.5F, 8F, 3F, 6F)
                .texOffs(28, 16).addBox(-2F, -3.75F, 0.5F, 6F, 1F, 4F)
                .texOffs(48, 16).addBox(5F, -2.25F, 0.5F, 2F, 2F, 3F)
                .texOffs(58, 16).addBox(-4F, -2.25F, 1F, 1F, 2F, 3F)
                .texOffs(66, 16).addBox(-1.5F, -0.25F, -2F, 5F, 1F, 3F)
                .texOffs(82, 16).addBox(1F, -4.75F, 4F, 2F, 1F, 2F)
                .texOffs(90, 16).addBox(1F, -5.75F, 4F, 2F, 1F, 2F)
                .texOffs(98, 16).addBox(1F, -6.75F, 4F, 2F, 1F, 2F)
                .texOffs(106, 16).addBox(0F, -7.75F, 4F, 1F, 1F, 1F)
                .texOffs(110, 16).addBox(0F, -8.75F, 4F, 1F, 1F, 1F)
                .texOffs(114, 16).addBox(3F, -8.75F, 5F, 1F, 2F, 1F)
                .texOffs(118, 16).addBox(3F, -9.75F, 5F, 1F, 1F, 1F)
                .texOffs(122, 16).addBox(1F, -7.75F, 3F, 1F, 1F, 1F)
                .texOffs(0, 25).addBox(1F, -8.75F, 3F, 1F, 1F, 1F)
                .texOffs(4, 25).addBox(2F, -8.75F, 6F, 1F, 2F, 1F)
                .texOffs(8, 25).addBox(2F, -9.75F, 6F, 1F, 1F, 1F)
                .texOffs(12, 25).addBox(0F, -7.75F, 6F, 1F, 1F, 1F)
                .texOffs(16, 25).addBox(0F, -8.75F, 6F, 1F, 1F, 1F)
                .texOffs(20, 25).addBox(3F, -7.75F, 3F, 1F, 1F, 1F)
                .texOffs(24, 25).addBox(3F, -8.75F, 3F, 1F, 1F, 1F)
                .texOffs(28, 25).addBox(1F, -8.75F, 4F, 1F, 2F, 1F)
                .texOffs(32, 25).addBox(1F, -9.75F, 4F, 1F, 1F, 1F)
                .texOffs(36, 25).addBox(2F, -7.75F, 5F, 1F, 1F, 1F)
                .texOffs(40, 25).addBox(2F, -8.75F, 5F, 1F, 1F, 1F)
                .texOffs(44, 25).addBox(-2F, -5.75F, 1F, 2F, 2F, 2F)
                .texOffs(52, 25).addBox(-2F, -6.75F, 1F, 1F, 1F, 1F)
                .texOffs(56, 25).addBox(-1F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(60, 25).addBox(-3F, -4.75F, 1F, 1F, 1F, 1F)
                .texOffs(64, 25).addBox(0F, -5.75F, 2F, 1F, 1F, 1F)
                .texOffs(68, 25).addBox(-2F, -5.75F, 0F, 1F, 1F, 1F)
                .texOffs(72, 25).addBox(-1F, -4.75F, 3F, 1F, 1F, 1F)
                .texOffs(76, 25).addBox(3F, -5.75F, 1F, 2F, 2F, 2F)
                .texOffs(84, 25).addBox(3F, -6.75F, 1F, 1F, 1F, 1F)
                .texOffs(88, 25).addBox(4F, -6.75F, 2F, 1F, 1F, 1F)
                .texOffs(92, 25).addBox(2F, -4.75F, 1F, 1F, 1F, 1F)
                .texOffs(96, 25).addBox(5F, -5.75F, 2F, 1F, 1F, 1F)
                .texOffs(100, 25).addBox(3F, -5.75F, 0F, 1F, 1F, 1F)
                .texOffs(104, 25).addBox(4F, -4.75F, 3F, 1F, 1F, 1F)
                .texOffs(108, 25).addBox(-3F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(112, 25).addBox(-2F, -5.75F, 5F, 1F, 1F, 1F)
                .texOffs(116, 25).addBox(-3F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(120, 25).addBox(-2F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(124, 25).addBox(-3F, -4.75F, 6F, 1F, 1F, 1F)
                .texOffs(0, 29).addBox(4F, -4.75F, 2F, 1F, 1F, 1F)
                .texOffs(4, 29).addBox(3F, -5.75F, 2F, 1F, 1F, 1F)
                .texOffs(8, 29).addBox(5F, -4.75F, 2F, 1F, 1F, 1F)
                .texOffs(12, 29).addBox(4F, -4.75F, 3F, 1F, 1F, 1F)
                .texOffs(16, 29).addBox(3F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(20, 29).addBox(2F, -5.75F, 5F, 1F, 1F, 1F)
                .texOffs(24, 29).addBox(3F, -6.75F, 5F, 1F, 1F, 1F)
                .texOffs(28, 29).addBox(4F, -4.75F, 5F, 1F, 1F, 1F)
                .texOffs(32, 29).addBox(3F, -4.75F, 6F, 1F, 1F, 1F)
                .texOffs(36, 29).addBox(-3F, -4.75F, 0F, 1F, 1F, 1F)
                .texOffs(40, 29).addBox(-2F, -4.75F, 0F, 1F, 1F, 1F)
                .texOffs(44, 29).addBox(-3F, -4.75F, 1F, 1F, 1F, 1F)
                .texOffs(48, 29).addBox(-4F, -2.75F, 2F, 1F, 1F, 1F)
                .texOffs(52, 29).addBox(-4F, -1.75F, 2F, 1F, 1F, 1F)
                .texOffs(56, 29).addBox(5F, -2.75F, 4F, 1F, 1F, 1F)
                .texOffs(60, 29).addBox(5F, -1.75F, 4F, 1F, 1F, 1F)
                .texOffs(64, 29).addBox(5F, -0.75F, 4F, 1F, 1F, 1F)
                .texOffs(68, 29).addBox(-1F, -3.75F, -1F, 1F, 1F, 1F)
                .texOffs(72, 29).addBox(0F, -3.75F, -1F, 1F, 1F, 1F)
                .texOffs(76, 29).addBox(2F, -2.75F, -1F, 1F, 1F, 1F)
                .texOffs(80, 29).addBox(4F, -3.75F, 3F, 1F, 1F, 1F)
                .texOffs(84, 29).addBox(-3F, -3.75F, 3F, 1F, 1F, 1F), -0.87F, 0.315F, -1.58F);
    }

    static LayerDefinition hermitNorrisTop() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-3.5F, -1.75F, -1F, 7F, 2F, 7F)
                .texOffs(28, 16).addBox(-2.5F, -3.75F, 0F, 5F, 2F, 5F)
                .texOffs(48, 16).addBox(-1.5F, -5.75F, 1F, 3F, 2F, 3F)
                .texOffs(60, 16).addBox(-0.5F, -7.75F, 1.5F, 2F, 2F, 2F)
                .texOffs(68, 16).addBox(0F, -8.75F, 2F, 1F, 1F, 1F)
                .texOffs(72, 16).addBox(-1.5F, -0.25F, -2F, 4F, 1F, 2F), -0.87F, 0.315F, -1.28F);
    }

    static LayerDefinition hermitTriton() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-2F, -4.75F, -1F, 5F, 5F, 5F)
                .texOffs(20, 16).addBox(3F, -2.75F, 0F, 2F, 3F, 3F)
                .texOffs(30, 16).addBox(5F, -1.75F, 1F, 1F, 2F, 2F)
                .texOffs(36, 16).addBox(-4F, -4.75F, 0F, 2F, 4F, 4F)
                .texOffs(48, 16).addBox(-6F, -4.75F, 1F, 2F, 3F, 3F)
                .texOffs(58, 16).addBox(-8F, -4.75F, 1F, 2F, 2F, 2F)
                .texOffs(66, 16).addBox(-9F, -4.75F, 1.5F, 1F, 1F, 1F)
                .texOffs(70, 16).addBox(-1F, -0.25F, -2F, 4F, 1F, 2F), -1F, 0.25F, -4.5F);
    }

    static LayerDefinition hermitTulip() {
        return withShell(CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1.5F, -4.75F, -1F, 4F, 5F, 5F)
                .texOffs(18, 16).addBox(2.5F, -3.75F, 0F, 2F, 4F, 4F)
                .texOffs(30, 16).addBox(4.5F, -1.75F, 1F, 2F, 2F, 2F)
                .texOffs(38, 16).addBox(6.5F, -1.25F, 1.5F, 2F, 1F, 1F)
                .texOffs(44, 16).addBox(-3.5F, -4.25F, 0F, 2F, 4F, 4F)
                .texOffs(56, 16).addBox(-5.5F, -4.25F, 1F, 2F, 3F, 3F)
                .texOffs(66, 16).addBox(-7.5F, -4.25F, 1.5F, 2F, 2F, 2F)
                .texOffs(74, 16).addBox(-8.5F, -4.25F, 2F, 1F, 1F, 1F), -1F, 0.25F, -4.5F);
    }
}
