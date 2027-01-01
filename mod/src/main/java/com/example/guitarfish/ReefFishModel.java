package com.example.guitarfish;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

// reef fish on Hybrid Aquatic's own body shapes, moved the way Hybrid Aquatic moves them
public class ReefFishModel extends HierarchicalModel<Guitarfish> implements ReefAnimations.Poser {
    private final ModelPart root;
    private final String body;
    private final Map<String, ModelPart> bones = new HashMap<>();
    private float partial;

    public ReefFishModel(ModelPart root, String id) {
        this.root = root;
        this.body = ReefFish.body(id);
        for (String path : paths(id)) {
            ModelPart part = root;
            for (String step : path.split("/")) part = part.getChild(step);
            bones.put(path.substring(path.lastIndexOf('/') + 1), part);
        }
    }

    private static String[] paths(String id) {
        return switch (id) {
            case "emperor_angelfish" -> new String[] { "body", "body/torso", "body/torso/dorsal_fin", "body/torso/pelvic_fin", "body/torso/tail", "body/torso/tail/tail_fin", "body/torso/left_fin", "body/torso/right_fin" };
            case "copperband_butterflyfish" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "foxface_rabbitfish" -> new String[] { "body", "body/torso", "body/torso/pelvic_fin", "body/torso/dorsal_fin", "body/torso/tail", "body/torso/tail/tail_fin", "body/torso/right_fin", "body/torso/left_fin" };
            case "sailfin_tang" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "moorish_idol" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "napoleon_wrasse" -> new String[] { "body", "body/torso", "body/torso/dorsal_fin", "body/torso/pelvic_fin", "body/torso/left_fin", "body/torso/right_fin", "body/torso/right_pectoral_fin", "body/torso/left_pectoral_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "garibaldi" -> new String[] { "body", "body/torso", "body/torso/dorsal_fin", "body/torso/left_fin", "body/torso/left_pectoral_fin", "body/torso/right_pectoral_fin", "body/torso/pelvic_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "blue_green_chromis" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "blue_chromis" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "pink_anthias" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "flying_gurnard" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/dorsal_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "cabezon" -> new String[] { "body", "body/torso", "body/torso/left_pectoral_fin", "body/torso/right_pectoral_fin", "body/torso/dorsal_fin", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/dorsal_fin_2", "body/torso/tail/pelvic_fin", "body/torso/tail/tail_fin" };
            case "tidepool_sculpin" -> new String[] { "body", "body/torso", "body/torso/left_pectoral_fin", "body/torso/right_pectoral_fin", "body/torso/dorsal_fin", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/dorsal_fin_2", "body/torso/tail/pelvic_fin", "body/torso/tail/tail_fin" };
            case "banggai_cardinalfish" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "firefish" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "royal_gramma" -> new String[] { "body", "body/torso", "body/torso/anal_fin", "body/torso/dorsal_fin", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "pajama_cardinalfish" -> new String[] { "body", "body/torso", "body/torso/left_fin", "body/torso/right_fin", "body/torso/tail", "body/torso/tail/tail_fin" };
            case "lamprey" -> new String[] { "body", "body/torso", "body/torso/tail" };
            default -> throw new IllegalStateException(id);
        };
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void add(String bone, float w, double rx, double ry, double rz, double px, double py, double pz) {
        ModelPart part = bones.get(bone);
        if (part == null || w <= 0.0F) return;
        part.xRot += (float) Math.toRadians(rx) * w;
        part.yRot += (float) Math.toRadians(ry) * w;
        part.zRot += (float) Math.toRadians(rz) * w;
        part.x += (float) px * w;
        part.y -= (float) py * w;
        part.z += (float) pz * w;
    }

    @Override
    public void prepareMobModel(Guitarfish e, float swing, float amount, float partialTick) { partial = partialTick; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        ReefFish fish = (ReefFish) e;
        double t = age / 20.0D;
        if (!fish.isInWater()) {
            play(3, 1.0F, t);
            return;
        }
        // Hybrid Aquatic blends from idle to swimming over four ticks
        var v = fish.getDeltaMovement();
        boolean moving = amount != 0.0F && (Math.abs(v.x) + Math.abs(v.z)) / 2.0D >= 0.0025D;
        float step = Mth.clamp((age - fish.blendedAt) / 4.0F, 0.0F, 1.0F);
        fish.blendedAt = age;
        fish.swimming = Mth.approach(fish.swimming, moving ? 1.0F : 0.0F, step);
        if (fish.isGrazing()) {
            play(2, 1.0F, t);
        } else {
            play(0, 1.0F - fish.swimming, t);
            play(1, fish.swimming, t);
        }
        // pitches with the climb and banks into turns
        ModelPart whole = bones.get("body"), torso = bones.get("torso");
        float tilt = Mth.clamp(Mth.lerp(partial, fish.xRotO, fish.getXRot()), -35.0F, 35.0F);
        float turned = Mth.wrapDegrees(fish.getYRot() - fish.yRotO);
        float smoothing = Mth.clamp(0.05F + Math.abs(turned) * 0.02F, 0.05F, 0.25F);
        if (!fish.isNoAi()) fish.roll = Mth.lerp(smoothing, fish.roll, Mth.clamp(turned * 3.0F, -30.0F, 30.0F));
        if (whole != null) whole.xRot = tilt * Mth.DEG_TO_RAD;
        if (torso != null) torso.zRot = -Mth.lerp(partial, fish.rollBefore, fish.roll) * Mth.DEG_TO_RAD;
    }

    private void play(int clip, float w, double t) {
        switch (body) {
            case "surgeonfish" -> {
                if (clip == 0) ReefAnimations.surgeonfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.surgeonfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.surgeonfishGraze(this, w, t);
                else ReefAnimations.surgeonfishFlop(this, w, t);
            }
            case "goldfish" -> {
                if (clip == 0) ReefAnimations.goldfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.goldfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.goldfishGraze(this, w, t);
                else ReefAnimations.goldfishFlop(this, w, t);
            }
            case "parrotfish" -> {
                if (clip == 0) ReefAnimations.parrotfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.parrotfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.parrotfishGraze(this, w, t);
                else ReefAnimations.parrotfishFlop(this, w, t);
            }
            case "squirrelfish" -> {
                if (clip == 0) ReefAnimations.squirrelfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.squirrelfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.squirrelfishGraze(this, w, t);
                else ReefAnimations.squirrelfishFlop(this, w, t);
            }
            case "tetra" -> {
                if (clip == 0) ReefAnimations.tetraIdle(this, w, t);
                else if (clip == 1) ReefAnimations.tetraSwim(this, w, t);
                else if (clip == 2) ReefAnimations.tetraGraze(this, w, t);
                else ReefAnimations.tetraFlop(this, w, t);
            }
            case "stonefish" -> {
                if (clip == 0) ReefAnimations.stonefishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.stonefishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.stonefishGraze(this, w, t);
                else ReefAnimations.stonefishFlop(this, w, t);
            }
            case "pupfish" -> {
                if (clip == 0) ReefAnimations.pupfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.pupfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.pupfishGraze(this, w, t);
                else ReefAnimations.pupfishFlop(this, w, t);
            }
            case "hagfish" -> {
                if (clip == 0) ReefAnimations.hagfishIdle(this, w, t);
                else if (clip == 1) ReefAnimations.hagfishSwim(this, w, t);
                else if (clip == 2) ReefAnimations.hagfishGraze(this, w, t);
                else ReefAnimations.hagfishFlop(this, w, t);
            }
            default -> { }
        }
    }

    public static LayerDefinition emperorAngelfish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 19.5F, -1F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, -2.5F, -4F, 2F, 5F, 8F)
            .texOffs(0, 32).addBox(-0.5F, -0.25F, -5F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(0, 7).addBox(0F, -2F, -4.5F, 0F, 3F, 9F),
            PartPose.offsetAndRotation(0F, -2.5F, 1.5F, 0F, 0F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(0, 4).addBox(0F, -1F, -4.5F, 0F, 3F, 9F),
            PartPose.offsetAndRotation(0F, 2.5F, 1.5F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-0.5F, -1.5F, 0F, 1F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 4F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -2.5F, 0F, 0F, 5F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 2F, 0F, 0F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 1F, -1.6F, 0F, 0F, 0F));
        b6.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 5).addBox(-0.9F, -1.5F, 0F, 2F, 3F, 0F),
            PartPose.offsetAndRotation(-0.76604F, 0F, 0.74279F, 0F, 0.7854F, 0F));
        PartDefinition b7 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 1F, -1.6F, 0F, 0F, 0F));
        b7.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(16, 5).addBox(-1.1F, -1.5F, 0F, 2F, 3F, 0F),
            PartPose.offsetAndRotation(0.76604F, 0F, 0.74279F, 0F, -0.7854F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition copperbandButterflyfish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 19.75F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, -2.5F, -3F, 2F, 5F, 6F)
            .texOffs(0, 4).addBox(1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 4).addBox(-1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 5).addBox(0F, -4.5F, -2.25F, 0F, 4F, 6F)
            .texOffs(0, 8).addBox(0F, 1.25F, -1.25F, 0F, 3F, 5F)
            .texOffs(0, 0).addBox(-0.5F, 0.25F, -4F, 1F, 1F, 1F)
            .texOffs(0, 16).addBox(-0.5F, 0.25F, -5F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(10, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 1F, -1.25F, 0F, 0F, 0F));
        b2.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 2).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, 0.3927F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 1F, -1.25F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(4, 0).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, -0.3927F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-0.5F, -1F, 0F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 3F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -1.5F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition foxfaceRabbitfish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 20F, -2F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, -2.5F, -4F, 2F, 5F, 8F)
            .texOffs(0, 32).addBox(-0.5F, 0.5F, -6F, 1F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 3).addBox(0F, 0F, 0F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(-0.5F, 2.5F, -3F, 0.3927F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(0, 3).addBox(0F, 0F, 0F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0.5F, 2.5F, -3F, 0.3927F, 0F, -0.3927F));
        b1.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(2, 0).addBox(-0.63053F, 0F, -0.00856F, 1F, 0F, 2F),
            PartPose.offsetAndRotation(0.65F, 0F, 2.25F, 0F, 0.2618F, 0F));
        b1.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(2, 0).addBox(-0.36947F, 0F, -0.00856F, 1F, 0F, 2F),
            PartPose.offsetAndRotation(-0.65F, 0F, 2.25F, 0F, -0.2618F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(0, 8).addBox(0F, -0.5F, -3F, 0F, 2F, 8F),
            PartPose.offsetAndRotation(0F, 2.5F, 0F, 0F, 0F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(0, 5).addBox(0F, -2F, -2F, 0F, 3F, 8F),
            PartPose.offsetAndRotation(0F, -2.5F, -0.5F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.5F, -0.25F, 1F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 4.25F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 13).addBox(0F, -2.5F, -0.5F, 0F, 5F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 1.75F, 0F, 0F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 1.25F, -1.1F, 1.5708F, 0.7854F, 1.1781F));
        b6.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(12, 2).addBox(-3F, -0.5F, 2.5F, 3F, 2F, 0F),
            PartPose.offsetAndRotation(0.11952F, -0.44616F, 0.09567F, -0.2618F, 0F, 0F));
        PartDefinition b7 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 1.25F, -1.1F, 1.5708F, -0.7854F, -1.1781F));
        b7.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(12, 0).addBox(0F, -0.5F, 2.5F, 3F, 2F, 0F),
            PartPose.offsetAndRotation(-0.11952F, -0.44616F, 0.09567F, -0.2618F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition sailfinTang() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 18.75F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, -2.5F, -3F, 2F, 5F, 6F)
            .texOffs(0, 4).addBox(1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 4).addBox(-1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 5).addBox(0F, -4.5F, -2.25F, 0F, 4F, 6F)
            .texOffs(0, 8).addBox(0F, 1.25F, -1.25F, 0F, 3F, 5F)
            .texOffs(0, 0).addBox(-0.5F, 0.25F, -4F, 1F, 1F, 1F)
            .texOffs(0, 16).addBox(0F, -5.5F, -1.25F, 0F, 1F, 5F)
            .texOffs(10, 16).addBox(0F, 4.25F, -0.25F, 0F, 1F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(10, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 1F, -1.25F, 0F, 0F, 0F));
        b2.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 2).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, 0.3927F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 1F, -1.25F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(4, 0).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, -0.3927F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-0.5F, -1F, 0F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 3F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -1.5F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition moorishIdol() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 19.75F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1F, -2.5F, -3F, 2F, 5F, 6F)
            .texOffs(0, 4).addBox(1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 4).addBox(-1.01F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(0, 5).addBox(0F, -4.5F, -2.25F, 0F, 4F, 6F)
            .texOffs(0, 8).addBox(0F, 1.25F, -1.25F, 0F, 3F, 5F)
            .texOffs(0, 0).addBox(-0.5F, 0.25F, -4F, 1F, 1F, 1F)
            .texOffs(0, 16).addBox(0F, -6.5F, -0.25F, 0F, 2F, 1F)
            .texOffs(2, 16).addBox(0F, -7F, 0.75F, 0F, 1F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(10, 2).addBox(0F, 0F, -0.5F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 2F, -1.75F, 0.3927F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 1F, -1.25F, 0F, 0F, 0F));
        b2.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 2).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, 0.3927F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 1F, -1.25F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(4, 0).addBox(0F, -2F, 0F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, -0.3927F, 0F, -0.3927F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-0.5F, -1F, 0F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 3F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -1.5F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition napoleonWrasse() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 18.4415F, -3.2F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -2.9F, -3.8F, 4F, 6F, 9F)
            .texOffs(11, 15).addBox(-2F, -3.4F, -4.8F, 4F, 3F, 3F)
            .texOffs(8, 21).addBox(-2F, 0.1F, -4.8F, 4F, 3F, 1F)
            .texOffs(0, 2).addBox(2.02F, -0.9F, -3.3F, 0F, 1F, 1F)
            .texOffs(0, 2).addBox(-2.02F, -0.9F, -3.3F, 0F, 1F, 1F)
            .texOffs(0, 32).addBox(-1.5F, -3.9F, -4.8F, 3F, 1F, 3F)
            .texOffs(12, 32).addBox(-1.5F, 0.6F, -6.3F, 3F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(0, 8).addBox(0F, -1F, -3.5F, 0F, 2F, 7F),
            PartPose.offsetAndRotation(0F, -2.9F, 2.7F, 0F, 0F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(0, 0).addBox(0F, -1F, -2F, 0F, 2F, 4F),
            PartPose.offsetAndRotation(0F, 3.1F, 4.2F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(2F, 1.6F, -1.3F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(4, 0).addBox(0F, -2.5F, 0F, 2F, 3F, 0F),
            PartPose.offsetAndRotation(-0.1F, 0F, -0.25F, -0.74585F, -1.02277F, 0.82494F));
        PartDefinition b5 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-2F, 1.6F, -1.3F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -2.5F, 0F, 2F, 3F, 0F),
            PartPose.offsetAndRotation(0.1F, 0F, -0.25F, -0.74585F, 1.02277F, -0.82494F));
        PartDefinition b6 = b1.addOrReplaceChild("right_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-0.5F, 3.1F, -2.8F, 0F, 0F, 0F));
        b6.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(0, 4).addBox(0F, 0F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.44828F, -0.17764F, 0.3521F));
        PartDefinition b7 = b1.addOrReplaceChild("left_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.5F, 3.1F, -2.8F, 0F, 0F, 0F));
        b7.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(4, 4).addBox(0F, 0F, 0F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.44828F, 0.17764F, -0.3521F));
        PartDefinition b8 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(17, 0).addBox(-1F, -1.5F, -0.5F, 2F, 3F, 3F),
            PartPose.offsetAndRotation(0F, 0.1F, 5.2F, 0F, 0F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 13).addBox(0F, -3F, -0.5F, 0F, 6F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 2.5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition garibaldi() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 20.7984F, -2.39645F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(12, 0).addBox(-1F, -0.5F, -1.375F, 2F, 2F, 1F)
            .texOffs(12, 10).addBox(1.01F, 0F, -0.875F, 0F, 1F, 1F)
            .texOffs(12, 10).addBox(-1.01F, 0F, -0.875F, 0F, 1F, 1F)
            .texOffs(0, 0).addBox(-1F, -1.5F, -0.375F, 2F, 3F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(0, 32).addBox(0F, -1.5F, -0.25F, 0F, 2F, 2F)
            .texOffs(4, 32).addBox(0F, -1F, -3.25F, 0F, 1F, 3F),
            PartPose.offsetAndRotation(0F, -1.5F, 2.89645F, 0F, 0F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 0.5F, 0.375F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 7).addBox(0F, -0.5F, 0F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0.3927F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("left_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.15F, 1.5F, -0.025F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(6, 12).addBox(-0.03506F, -0.15406F, -0.05101F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.16149F, 0.0665F, -0.38732F));
        PartDefinition b5 = b1.addOrReplaceChild("right_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-0.15F, 1.5F, -0.025F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(6, 12).addBox(0.03506F, -0.15406F, -0.05101F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.16149F, -0.0665F, 0.38732F));
        PartDefinition b6 = b1.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(20, 32).addBox(0F, -0.25F, -0.97855F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 1.5F, 3.625F, 0F, 0F, 0F));
        PartDefinition b7 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 0.5F, 0.375F, 0F, 0F, 0F));
        b7.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(12, 7).addBox(0F, -0.5F, 0F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, -0.3927F, 0F));
        PartDefinition b8 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(10, 12).addBox(-0.5F, -1F, -0.02145F, 1F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 3.64645F, 0F, 0F, 0F));
        PartDefinition b9 = b8.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(10, 32).addBox(0F, -1F, 0.02145F, 0F, 2F, 1F)
            .texOffs(12, 32).addBox(0F, -1.5F, 1.02145F, 0F, 2F, 2F)
            .texOffs(16, 32).addBox(0F, 0.5F, 1.02145F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0.97855F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition blueGreenChromis() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22.3856F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(4, 6).addBox(0F, 0F, 0F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, -1.03888F, -0.77295F, 0.3927F, 0F, 0F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(6, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.005F, 0.73F, -0.52F, 1.00356F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 6).addBox(0.01F, -1.51F, -0.01F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition blueChromis() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22.3856F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(4, 6).addBox(0F, 0F, 0F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, -1.03888F, -0.77295F, 0.3927F, 0F, 0F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(6, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.005F, 0.73F, -0.52F, 1.00356F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 6).addBox(0.01F, -1.51F, -0.01F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition pinkAnthias() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22.3856F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(4, 6).addBox(0F, 0F, 0F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, -1.03888F, -0.77295F, 0.3927F, 0F, 0F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(-0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, 0.3927F));
        b1.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(4, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.25F, 0.96112F, 0.72705F, 0.7854F, 0F, -0.3927F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(6, 9).addBox(0F, 0F, 0F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0.005F, 0.73F, -0.52F, 1.00356F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 6).addBox(0.01F, -1.51F, -0.01F, 0F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition flyingGurnard() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offset(0F, 20.5F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -2.5F, -2.5F, 4F, 4F, 5F)
            .texOffs(19, 0).addBox(-2F, -1F, -4.5F, 4F, 2F, 2F)
            .texOffs(32, 0).addBox(-1F, -2F, -3.5F, 2F, 1F, 1F)
            .texOffs(39, 0).addBox(-2.5F, -1.5F, -3F, 5F, 3F, 2F)
            .texOffs(54, 0).addBox(-1.5F, -1.5F, 2F, 3F, 3F, 2F)
            .texOffs(77, 0).addBox(-1.5F, 0F, -5.5F, 3F, 1F, 1F),
            PartPose.offset(0F, 0F, 0F));
        b1.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(65, 0).addBox(-0.5F, 0F, 0F, 1F, 2F, 0F),
            PartPose.offsetAndRotation(1.6F, 1.5F, -4F, 0F, 0F, 0.43633F));
        b1.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(68, 0).addBox(-0.5F, 0F, 0F, 1F, 2F, 0F),
            PartPose.offsetAndRotation(1.6F, 1.5F, -2.8F, 0F, 0F, 0.43633F));
        b1.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(71, 0).addBox(-0.5F, 0F, 0F, 1F, 2F, 0F),
            PartPose.offsetAndRotation(-1.6F, 1.5F, -4F, 0F, 0F, -0.43633F));
        b1.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-0.5F, 0F, 0F, 1F, 2F, 0F),
            PartPose.offsetAndRotation(-1.6F, 1.5F, -2.8F, 0F, 0F, -0.43633F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offset(2F, 0.7F, -2.5F));
        b2.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(86, 0).addBox(0F, 0F, -2.5F, 9F, 0F, 9F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.31416F, -0.38397F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offset(-2F, 0.7F, -2.5F));
        b3.addOrReplaceChild("turned6", CubeListBuilder.create()
            .texOffs(0, 10).addBox(-9F, 0F, -2.5F, 9F, 0F, 9F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.31416F, 0.38397F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(37, 10).addBox(0F, -1F, -2.5F, 0F, 1F, 1F)
            .texOffs(40, 10).addBox(0F, -1F, -1.5F, 0F, 1F, 1F)
            .texOffs(43, 10).addBox(0F, -1F, -0.5F, 0F, 1F, 1F)
            .texOffs(46, 10).addBox(0F, -1F, 1.5F, 0F, 1F, 1F)
            .texOffs(49, 10).addBox(0F, -1F, 2.5F, 0F, 1F, 1F)
            .texOffs(52, 10).addBox(0F, 0F, 3.5F, 0F, 1F, 1F),
            PartPose.offset(0F, -2.5F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("tail", CubeListBuilder.create(),
            PartPose.offset(0F, 0F, 3.5F));
        PartDefinition b6 = b5.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(55, 10).addBox(0F, -1F, 0F, 0F, 2F, 1F)
            .texOffs(58, 10).addBox(0F, -1.5F, 1F, 0F, 3F, 1F)
            .texOffs(61, 10).addBox(0F, -2F, 2F, 0F, 4F, 1F)
            .texOffs(64, 10).addBox(0F, -1.5F, 3F, 0F, 3F, 1F),
            PartPose.offset(0F, 0F, 0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    public static LayerDefinition cabezon() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 20.4191F, -2.16667F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -1.83333F, -0.33333F, 4F, 4F, 5F)
            .texOffs(19, 0).addBox(-2F, -0.33333F, -2.33333F, 4F, 2F, 2F)
            .texOffs(32, 0).addBox(-1F, -1.33333F, -1.33333F, 2F, 1F, 1F)
            .texOffs(39, 0).addBox(1F, -2.33333F, -1.33333F, 0F, 1F, 1F)
            .texOffs(42, 0).addBox(-1F, -2.33333F, -1.33333F, 0F, 1F, 1F)
            .texOffs(45, 0).addBox(-2.5F, -0.83333F, -0.83333F, 5F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("left_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.5F, 2.16667F, 1.16667F, 0F, 0F, 0F));
        b2.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(0, 10).addBox(0F, -1F, -1.5F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0.70711F, 0.70711F, 0F, 0F, 0F, -0.7854F));
        PartDefinition b3 = b1.addOrReplaceChild("right_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-0.5F, 2.16667F, 1.16667F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(7, 10).addBox(0F, -1F, -1.5F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(-0.70711F, 0.70711F, 0F, 0F, 0F, 0.7854F));
        PartDefinition b4 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(14, 10).addBox(0F, -2F, -2.5F, 0F, 2F, 5F),
            PartPose.offsetAndRotation(0F, -1.83333F, 2.16667F, 0F, 0F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(2F, 1.37547F, -0.13989F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(25, 10).addBox(0F, 0F, -2.5F, 5F, 0F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.3927F, -0.5585F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-2F, 1.37547F, -0.13989F, 0F, 0F, 0F));
        b6.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(0, 18).addBox(-5F, 0F, -2.5F, 5F, 0F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.3927F, 0.5585F, 0F));
        PartDefinition b7 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(21, 18).addBox(-1.5F, -1.25F, 0F, 3F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0.41667F, 4.16667F, 0F, 0F, 0F));
        PartDefinition b8 = b7.addOrReplaceChild("dorsal_fin_2", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, -1.25F, 0.5F, 0F, 0F, 0F));
        b8.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(32, 18).addBox(0F, -1F, -1F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0F, -0.57769F, 0.86627F, -0.3927F, 0F, 0F));
        PartDefinition b9 = b7.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(39, 18).addBox(0F, 0F, -1.5F, 0F, 1F, 3F),
            PartPose.offsetAndRotation(0F, 1.75F, 0.5F, 0F, 0F, 0F));
        PartDefinition b10 = b7.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(46, 18).addBox(0F, -2F, -0.5F, 0F, 4F, 3F),
            PartPose.offsetAndRotation(0F, 0.25F, 2F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition tidepoolSculpin() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 20.4191F, -2.16667F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2F, -1.83333F, -0.33333F, 4F, 4F, 5F)
            .texOffs(10, 13).addBox(-2F, -0.33333F, -2.33333F, 4F, 2F, 2F)
            .texOffs(20, 17).addBox(-1F, -1.33333F, -1.33333F, 2F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("left_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0.5F, 2.16667F, 1.16667F, 0F, 0F, 0F));
        b2.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(18, 7).addBox(0F, -1F, -1.5F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0.70711F, 0.70711F, 0F, 0F, 0F, -0.7854F));
        PartDefinition b3 = b1.addOrReplaceChild("right_pectoral_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-0.5F, 2.16667F, 1.16667F, 0F, 0F, 0F));
        b3.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(18, 7).addBox(0F, -1F, -1.5F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(-0.70711F, 0.70711F, 0F, 0F, 0F, 0.7854F));
        PartDefinition b4 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(0, 13).addBox(0F, -2F, -2.5F, 0F, 2F, 5F)
            .texOffs(0, 32).addBox(1F, -0.5F, -3.5F, 0F, 1F, 1F)
            .texOffs(2, 32).addBox(-1F, -0.5F, -3.5F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, -1.83333F, 2.16667F, 0F, 0F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(2F, 1.37547F, -0.13989F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned3", CubeListBuilder.create()
            .texOffs(0, 9).addBox(0F, 0F, -2F, 4F, 0F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.3927F, -0.5585F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-2F, 1.37547F, -0.13989F, 0F, 0F, 0F));
        b6.addOrReplaceChild("turned4", CubeListBuilder.create()
            .texOffs(0, 9).addBox(-4F, 0F, -2F, 4F, 0F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0.3927F, 0.5585F, 0F));
        PartDefinition b7 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(10, 17).addBox(-1.5F, -1.25F, 0F, 3F, 3F, 2F),
            PartPose.offsetAndRotation(0F, 0.41667F, 4.16667F, 0F, 0F, 0F));
        PartDefinition b8 = b7.addOrReplaceChild("dorsal_fin_2", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, -1.25F, 0.5F, 0F, 0F, 0F));
        b8.addOrReplaceChild("turned5", CubeListBuilder.create()
            .texOffs(6, 20).addBox(0F, -1F, -1F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, -0.57769F, 0.86627F, -0.3927F, 0F, 0F));
        PartDefinition b9 = b7.addOrReplaceChild("pelvic_fin", CubeListBuilder.create()
            .texOffs(0, 20).addBox(0F, 0F, -1.5F, 0F, 1F, 3F),
            PartPose.offsetAndRotation(0F, 1.75F, 0.5F, 0F, 0F, 0F));
        PartDefinition b10 = b7.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(18, 0).addBox(0F, -2F, -0.5F, 0F, 4F, 3F),
            PartPose.offsetAndRotation(0F, 0.25F, 2F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    public static LayerDefinition banggaiCardinalfish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21.0389F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(0, 16).addBox(0F, -3.03888F, -1.27295F, 0F, 2F, 1F)
            .texOffs(2, 16).addBox(0F, -3.03888F, 0.72705F, 0F, 2F, 1F)
            .texOffs(4, 16).addBox(0F, -4.03888F, 1.72705F, 0F, 1F, 1F)
            .texOffs(18, 16).addBox(0F, 0.96112F, -1.27295F, 0F, 2F, 1F)
            .texOffs(20, 16).addBox(0F, 0.96112F, 0.72705F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(6, 16).addBox(0.005F, -0.5F, 0F, 0F, 1F, 1F)
            .texOffs(8, 16).addBox(0.005F, -1.5F, 1F, 0F, 1F, 1F)
            .texOffs(10, 16).addBox(0.005F, -2.5F, 2F, 0F, 1F, 1F)
            .texOffs(12, 16).addBox(0.005F, 0.5F, 0F, 0F, 1F, 1F)
            .texOffs(14, 16).addBox(0.005F, 1.5F, 1F, 0F, 1F, 1F)
            .texOffs(16, 16).addBox(0.005F, 2.5F, 2F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition firefish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22.0389F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(0, 16).addBox(0F, -2.03888F, -1.27295F, 0F, 1F, 2F)
            .texOffs(4, 16).addBox(0F, -3.03888F, -0.27295F, 0F, 1F, 1F)
            .texOffs(6, 16).addBox(0F, -4.03888F, 0.72705F, 0F, 1F, 1F)
            .texOffs(8, 16).addBox(0F, -2.03888F, 0.72705F, 0F, 1F, 2F)
            .texOffs(12, 16).addBox(0F, 0.96112F, 0.72705F, 0F, 1F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(16, 16).addBox(0.005F, -0.5F, 0F, 0F, 2F, 2F)
            .texOffs(20, 16).addBox(0.005F, -0.5F, 2F, 0F, 2F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition royalGramma() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21.5F, 0F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 13).addBox(-1.01F, -0.25F, -3.27145F, 0F, 1F, 1F)
            .texOffs(0, 13).addBox(1.01F, -0.25F, -3.27145F, 0F, 1F, 1F)
            .texOffs(0, 0).addBox(-1F, -1F, -3.77145F, 2F, 2F, 5F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("anal_fin", CubeListBuilder.create()
            .texOffs(12, 11).addBox(0F, -0.5F, 0F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 1F, 0F, 0F, 0F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("dorsal_fin", CubeListBuilder.create()
            .texOffs(6, 7).addBox(0F, -1.5F, -1.02145F, 0F, 2F, 3F),
            PartPose.offsetAndRotation(0F, -1F, -0.25F, 0F, 0F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(1F, 0.5F, -2.02145F, 0F, 0F, 0F));
        b4.addOrReplaceChild("turned1", CubeListBuilder.create()
            .texOffs(12, 7).addBox(0F, -0.5F, 0F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0.3927F, 0F));
        PartDefinition b5 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create(),
            PartPose.offsetAndRotation(-1F, 0.5F, -2.02145F, 0F, 0F, 0F));
        b5.addOrReplaceChild("turned2", CubeListBuilder.create()
            .texOffs(12, 7).addBox(0F, -0.5F, 0F, 0F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, -0.3927F, 0F));
        PartDefinition b6 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(6, 12).addBox(-0.5F, -1F, -0.02145F, 1F, 2F, 2F),
            PartPose.offsetAndRotation(0F, 0F, 1.25F, 0F, 0F, 0F));
        PartDefinition b7 = b6.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(0, 7).addBox(0F, -1.48744F, 0.48744F, 0F, 3F, 3F),
            PartPose.offsetAndRotation(0F, 0F, 0.97855F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition pajamaCardinalfish() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 21.0389F, -0.72705F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-0.5F, -1.03888F, -2.27295F, 1F, 2F, 4F)
            .texOffs(8, 8).addBox(-0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(8, 8).addBox(0.51F, -0.53888F, -1.77295F, 0F, 1F, 1F)
            .texOffs(0, 16).addBox(0F, -2.03888F, -1.27295F, 0F, 1F, 1F)
            .texOffs(2, 16).addBox(0F, -2.03888F, 0.72705F, 0F, 1F, 1F)
            .texOffs(4, 16).addBox(0F, -3.03888F, 1.72705F, 0F, 1F, 1F)
            .texOffs(12, 16).addBox(0F, 0.96112F, -1.27295F, 0F, 1F, 1F)
            .texOffs(14, 16).addBox(0F, 0.96112F, 0.72705F, 0F, 1F, 1F)
            .texOffs(16, 16).addBox(0F, 1.96112F, 1.72705F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("left_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(0F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(0.5F, 0.46112F, -0.52295F, 0F, -1.1781F, 0F));
        PartDefinition b3 = b1.addOrReplaceChild("right_fin", CubeListBuilder.create()
            .texOffs(10, 0).addBox(-1F, -0.5F, 0F, 1F, 1F, 0F),
            PartPose.offsetAndRotation(-0.5F, 0.46112F, -0.52295F, 0F, 1.1781F, 0F));
        PartDefinition b4 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(8, 6).addBox(-0.49F, -0.51F, -0.01F, 1F, 1F, 1F),
            PartPose.offsetAndRotation(-0.005F, -0.53888F, 1.72705F, 0F, 0F, 0F));
        PartDefinition b5 = b4.addOrReplaceChild("tail_fin", CubeListBuilder.create()
            .texOffs(6, 16).addBox(0.005F, -0.5F, 0F, 0F, 2F, 1F)
            .texOffs(8, 16).addBox(0.005F, -1.5F, 1F, 0F, 1F, 1F)
            .texOffs(10, 16).addBox(0.005F, 1.5F, 1F, 0F, 1F, 1F),
            PartPose.offsetAndRotation(0F, 0F, 1F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 48);
    }

    public static LayerDefinition lamprey() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition b0 = root.addOrReplaceChild("body", CubeListBuilder.create(),
            PartPose.offsetAndRotation(0F, 22F, -4F, 0F, 0F, 0F));
        PartDefinition b1 = b0.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-1.5F, -1.5F, -4F, 3F, 3F, 9F)
            .texOffs(0, 64).addBox(-2F, -2F, -5F, 4F, 4F, 1F)
            .texOffs(10, 64).addBox(0F, -2.5F, 3F, 0F, 1F, 4F),
            PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
        PartDefinition b2 = b1.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(18, 12).addBox(-1F, -1F, 0F, 2F, 2F, 7F)
            .texOffs(0, 12).addBox(0F, -2F, 0F, 0F, 4F, 9F)
            .texOffs(18, 64).addBox(0F, -3F, 3F, 0F, 2F, 4F),
            PartPose.offsetAndRotation(0F, -0.5F, 5F, 0F, 0F, 0F));
        return LayerDefinition.create(mesh, 64, 96);
    }
}
