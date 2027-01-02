package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

/** Sand Tiger Shark built from the blacktip reef shark shape. */
public class SandTigerSharkModel extends HierarchicalModel<Guitarfish> {
    private static final float DEG = Mth.DEG_TO_RAD;
    private final ModelPart root, Shark, Head, Skull, Jaw, Torso, LeftFin, RightFin, Dorsal, Thorax, FinL, FinR, Abdomen, Tail;

    public SandTigerSharkModel(ModelPart root) {
        this.root = root;
        this.Shark = root.getChild("Shark");
        this.Head = root.getChild("Shark").getChild("Head");
        this.Skull = root.getChild("Shark").getChild("Head").getChild("Skull");
        this.Jaw = root.getChild("Shark").getChild("Head").getChild("Jaw");
        this.Torso = root.getChild("Shark").getChild("Torso");
        this.LeftFin = root.getChild("Shark").getChild("Torso").getChild("LeftFin");
        this.RightFin = root.getChild("Shark").getChild("Torso").getChild("RightFin");
        this.Dorsal = root.getChild("Shark").getChild("Torso").getChild("Dorsal");
        this.Thorax = root.getChild("Shark").getChild("Torso").getChild("Thorax");
        this.FinL = root.getChild("Shark").getChild("Torso").getChild("Thorax").getChild("FinL");
        this.FinR = root.getChild("Shark").getChild("Torso").getChild("Thorax").getChild("FinR");
        this.Abdomen = root.getChild("Shark").getChild("Torso").getChild("Thorax").getChild("Abdomen");
        this.Tail = root.getChild("Shark").getChild("Torso").getChild("Thorax").getChild("Abdomen").getChild("Tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition r = mesh.getRoot();
        PartDefinition Shark = r.addOrReplaceChild("Shark", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.0000F, 23.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition Head = Shark.addOrReplaceChild("Head", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.0000F, -0.5000F, -8.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition Skull = Head.addOrReplaceChild("Skull", CubeListBuilder.create().texOffs(0, 64).addBox(-2.5000F, -2.0000F, -5.0000F, 5.0000F, 3.0000F, 6.0000F).texOffs(0, 76).addBox(-1.5000F, -2.0000F, -7.0000F, 3.0000F, 2.0000F, 2.0000F),
            PartPose.offsetAndRotation(0.0000F, -0.5000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(23, 4).addBox(-2.0000F, 0.0000F, -4.0000F, 4.0000F, 1.0000F, 5.0000F),
            PartPose.offsetAndRotation(0.0000F, 0.5000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition Torso = Shark.addOrReplaceChild("Torso", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0000F, -2.7500F, -5.0000F, 6.0000F, 5.0000F, 11.0000F),
            PartPose.offsetAndRotation(0.0000F, -1.0000F, -3.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition LeftFin = Torso.addOrReplaceChild("LeftFin", CubeListBuilder.create().texOffs(19, 0).addBox(-0.5000F, 0.0000F, 0.0000F, 8.0000F, 0.0000F, 4.0000F),
            PartPose.offsetAndRotation(2.5000F, 2.0000F, -3.0000F, -0.0045F, -0.4638F, 0.3614F));
        PartDefinition RightFin = Torso.addOrReplaceChild("RightFin", CubeListBuilder.create().texOffs(12, 16).addBox(-7.5000F, 0.0000F, 0.0000F, 8.0000F, 0.0000F, 4.0000F),
            PartPose.offsetAndRotation(-2.5000F, 2.0000F, -3.0000F, -0.0045F, 0.4638F, -0.3614F));
        PartDefinition Dorsal = Torso.addOrReplaceChild("Dorsal", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.0000F, -3.0000F, 1.0000F, 0.0000F, 0.0000F, 0.0000F));
        Dorsal.addOrReplaceChild("Dorsal_0", CubeListBuilder.create().texOffs(0, 0).addBox(0.0000F, -7.0000F, 1.0000F, 0.0000F, 7.0000F, 4.0000F),
            PartPose.offsetAndRotation(0.0000F, 0.0000F, 1.0000F, -0.5672F, 0.0000F, 0.0000F));
        PartDefinition Thorax = Torso.addOrReplaceChild("Thorax", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0000F, -2.2500F, -1.0000F, 4.0000F, 4.0000F, 8.0000F),
            PartPose.offsetAndRotation(0.0000F, 0.0000F, 6.0000F, 0.0000F, 0.0000F, 0.0000F));
        PartDefinition FinL = Thorax.addOrReplaceChild("FinL", CubeListBuilder.create().texOffs(13, 20).addBox(0.0000F, 0.0000F, 0.0000F, 3.0000F, 0.0000F, 3.0000F),
            PartPose.offsetAndRotation(2.0000F, 1.7500F, 0.0000F, -0.0173F, -0.7063F, 0.5072F));
        PartDefinition FinR = Thorax.addOrReplaceChild("FinR", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0000F, 0.0000F, 0.0000F, 3.0000F, 0.0000F, 3.0000F),
            PartPose.offsetAndRotation(-2.0000F, 1.7500F, 0.0000F, -0.0173F, 0.7063F, -0.5072F));
        PartDefinition Abdomen = Thorax.addOrReplaceChild("Abdomen", CubeListBuilder.create().texOffs(14, 31).addBox(-1.0000F, -0.7500F, 0.0000F, 2.0000F, 3.0000F, 6.0000F),
            PartPose.offsetAndRotation(0.0000F, -1.0000F, 7.0000F, 0.0000F, 0.0000F, 0.0000F));
        Abdomen.addOrReplaceChild("Abdomen_0", CubeListBuilder.create().texOffs(0, 16).addBox(0.0000F, 0.0000F, 0.0000F, 0.0000F, 4.0000F, 3.0000F),
            PartPose.offsetAndRotation(0.0000F, 1.0000F, 0.0000F, 0.5236F, 0.0000F, 0.0000F));
        Abdomen.addOrReplaceChild("Abdomen_2", CubeListBuilder.create().texOffs(28, 64).addBox(0.0000F, -6.0000F, 0.0000F, 0.0000F, 6.0000F, 4.0000F, new CubeDeformation(0.025F)),
            PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, -0.5236F, 0.0000F, 0.0000F));
        PartDefinition Tail = Abdomen.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(0, 21).addBox(0.0000F, -6.5000F, 0.0000F, 0.0000F, 10.0000F, 7.0000F),
            PartPose.offsetAndRotation(0.0000F, 1.0000F, 6.0000F, 0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 64, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float beat = age * 0.22F + swing * 0.5F, drive = 0.6F + Math.min(amount, 1.0F) * 0.6F;
        Torso.yRot += Mth.sin(beat) * 0.07F * drive;
        Thorax.yRot += Mth.sin(beat - 0.9F) * 0.12F * drive;
        Abdomen.yRot += Mth.sin(beat - 1.8F) * 0.16F * drive;
        Tail.yRot += Mth.sin(beat - 2.6F) * 0.24F * drive;
        Head.yRot -= Mth.sin(beat) * 0.05F * drive;
        LeftFin.zRot += Mth.sin(beat * 0.5F) * 0.06F;
        RightFin.zRot -= Mth.sin(beat * 0.5F) * 0.06F;
    }
}
