package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SiphonophoreModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[14];
    private final float[] curve = new float[14];

    public SiphonophoreModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.root = root;
        ModelPart part = root;
        for (int i = 0; i < 14; i++) {
            part = part.getChild("seg" + i);
            chain[i] = part;
            curve[i] = part.yRot;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition part = mesh.getRoot();
        part = seg0(part);
        part = seg1(part);
        part = seg2(part);
        part = seg3(part);
        part = seg4(part);
        part = seg5(part);
        part = seg6(part);
        part = seg7(part);
        part = seg8(part);
        part = seg9(part);
        part = seg10(part);
        part = seg11(part);
        part = seg12(part);
        part = seg13(part);
        return LayerDefinition.create(mesh, 128, 128);
    }

    private static PartDefinition seg0(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.526F, 4.000F, -26.724F, 0F, 0.070F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.541F, 1.500F, 0.462F, 0.073F, 0.000F, 0.146F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.151F, 1.500F, 1.476F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(10, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.702F, 1.500F, 2.070F, 0.112F, 0.000F, 0.224F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.751F, 1.500F, 2.822F, 0.115F, 0.000F, 0.230F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.399F, 1.500F, 4.095F, 0.088F, 0.000F, 0.175F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.307F, 1.500F, 4.531F, 0.119F, 0.000F, 0.238F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.618F, 1.500F, 5.938F, 0.093F, 0.000F, 0.186F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.252F, 1.500F, 6.834F, 0.102F, 0.000F, 0.204F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.031F, 1.500F, 7.447F, 0.090F, 0.000F, 0.180F));
        s.addOrReplaceChild("float", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -4.000F, -5.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("bell_a", CubeListBuilder.create().texOffs(40, 0).addBox(-4.000F, 0.000F, -3.000F, 8.000F, 7.000F, 8.000F, new CubeDeformation(0.300F, 0.000F, 0.300F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg1(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.070F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(3, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.062F, 1.500F, 0.123F, 0.103F, 0.000F, 0.206F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(8, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.611F, 1.500F, 0.992F, 0.099F, 0.000F, 0.198F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(13, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.740F, 1.500F, 2.286F, 0.070F, 0.000F, 0.141F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.783F, 1.500F, 2.877F, 0.109F, 0.000F, 0.218F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.853F, 1.500F, 3.989F, 0.123F, 0.000F, 0.246F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.901F, 1.500F, 4.480F, 0.174F, 0.000F, 0.349F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.626F, 1.500F, 5.585F, 0.157F, 0.000F, 0.313F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.589F, 1.500F, 6.582F, 0.120F, 0.000F, 0.240F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.914F, 1.500F, 7.499F, 0.083F, 0.000F, 0.166F));
        return s;
    }

    private static PartDefinition seg2(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.070F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(6, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.117F, 1.500F, 0.510F, 0.108F, 0.000F, 0.216F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(11, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.639F, 1.500F, 1.215F, 0.082F, 0.000F, 0.164F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(16, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.093F, 1.500F, 2.274F, 0.074F, 0.000F, 0.148F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.962F, 1.500F, 2.723F, 0.126F, 0.000F, 0.253F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.604F, 1.500F, 3.648F, 0.172F, 0.000F, 0.343F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.199F, 1.500F, 4.639F, 0.104F, 0.000F, 0.207F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.315F, 1.500F, 5.723F, 0.180F, 0.000F, 0.359F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.489F, 1.500F, 6.252F, 0.129F, 0.000F, 0.257F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.414F, 1.500F, 7.259F, 0.108F, 0.000F, 0.216F));
        return s;
    }

    private static PartDefinition seg3(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.070F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(9, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.099F, 1.500F, 0.405F, 0.076F, 0.000F, 0.152F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(14, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.831F, 1.500F, 0.909F, 0.107F, 0.000F, 0.214F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(19, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.289F, 1.500F, 2.388F, 0.174F, 0.000F, 0.349F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.574F, 1.500F, 3.157F, 0.089F, 0.000F, 0.177F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.559F, 1.500F, 3.592F, 0.102F, 0.000F, 0.205F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.206F, 1.500F, 5.066F, 0.177F, 0.000F, 0.355F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.204F, 1.500F, 5.637F, 0.123F, 0.000F, 0.245F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.920F, 1.500F, 6.473F, 0.082F, 0.000F, 0.165F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.417F, 1.500F, 7.442F, 0.139F, 0.000F, 0.278F));
        return s;
    }

    private static PartDefinition seg4(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.070F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(12, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.003F, 1.500F, 0.211F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(17, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.067F, 1.500F, 1.230F, 0.110F, 0.000F, 0.219F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(22, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.258F, 1.500F, 2.260F, 0.143F, 0.000F, 0.286F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.142F, 1.500F, 2.893F, 0.162F, 0.000F, 0.324F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.035F, 1.500F, 4.166F, 0.175F, 0.000F, 0.351F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.704F, 1.500F, 4.556F, 0.122F, 0.000F, 0.244F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.204F, 1.500F, 5.536F, 0.121F, 0.000F, 0.242F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.393F, 1.500F, 6.625F, 0.108F, 0.000F, 0.217F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.634F, 1.500F, 7.570F, 0.109F, 0.000F, 0.217F));
        return s;
    }

    private static PartDefinition seg5(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.524F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.509F, 1.500F, 0.541F, 0.177F, 0.000F, 0.355F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.009F, 1.500F, 1.211F, 0.178F, 0.000F, 0.356F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.326F, 1.500F, 2.003F, 0.101F, 0.000F, 0.202F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.853F, 1.500F, 3.084F, 0.089F, 0.000F, 0.178F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.234F, 1.500F, 3.917F, 0.103F, 0.000F, 0.207F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.234F, 1.500F, 4.984F, 0.149F, 0.000F, 0.298F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.078F, 1.500F, 5.433F, 0.139F, 0.000F, 0.277F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.405F, 1.500F, 6.694F, 0.139F, 0.000F, 0.279F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.016F, 1.500F, 7.405F, 0.088F, 0.000F, 0.176F));
        return s;
    }

    private static PartDefinition seg6(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.524F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.724F, 1.500F, 0.069F, 0.123F, 0.000F, 0.246F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.213F, 1.500F, 1.147F, 0.112F, 0.000F, 0.224F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.492F, 1.500F, 2.145F, 0.149F, 0.000F, 0.298F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.554F, 1.500F, 2.885F, 0.164F, 0.000F, 0.328F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.612F, 1.500F, 3.984F, 0.111F, 0.000F, 0.222F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.041F, 1.500F, 4.826F, 0.102F, 0.000F, 0.205F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(48, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.056F, 1.500F, 5.925F, 0.175F, 0.000F, 0.351F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(53, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.401F, 1.500F, 6.483F, 0.141F, 0.000F, 0.281F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(58, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.574F, 1.500F, 7.200F, 0.112F, 0.000F, 0.224F));
        return s;
    }

    private static PartDefinition seg7(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.524F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.101F, 1.500F, 0.124F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.655F, 1.500F, 1.445F, 0.112F, 0.000F, 0.224F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.765F, 1.500F, 2.348F, 0.085F, 0.000F, 0.171F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.570F, 1.500F, 3.221F, 0.117F, 0.000F, 0.234F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.097F, 1.500F, 3.863F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.529F, 1.500F, 5.042F, 0.136F, 0.000F, 0.271F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.057F, 1.500F, 5.944F, 0.098F, 0.000F, 0.195F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(56, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.113F, 1.500F, 6.810F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(61, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.940F, 1.500F, 7.408F, 0.143F, 0.000F, 0.285F));
        return s;
    }

    private static PartDefinition seg8(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.524F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.028F, 1.500F, 0.153F, 0.156F, 0.000F, 0.312F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.438F, 1.500F, 0.897F, 0.132F, 0.000F, 0.263F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.129F, 1.500F, 2.073F, 0.097F, 0.000F, 0.194F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.022F, 1.500F, 2.763F, 0.102F, 0.000F, 0.205F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.475F, 1.500F, 3.851F, 0.167F, 0.000F, 0.334F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.738F, 1.500F, 4.455F, 0.103F, 0.000F, 0.206F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.147F, 1.500F, 5.542F, 0.150F, 0.000F, 0.301F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.083F, 1.500F, 6.440F, 0.085F, 0.000F, 0.169F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.188F, 1.500F, 7.455F, 0.168F, 0.000F, 0.335F));
        return s;
    }

    private static PartDefinition seg9(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.105F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.201F, 1.500F, 0.009F, 0.135F, 0.000F, 0.271F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.832F, 1.500F, 1.482F, 0.164F, 0.000F, 0.329F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.501F, 1.500F, 2.074F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.154F, 1.500F, 3.138F, 0.162F, 0.000F, 0.324F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.856F, 1.500F, 3.825F, 0.141F, 0.000F, 0.283F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.121F, 1.500F, 4.638F, 0.123F, 0.000F, 0.245F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(57, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.216F, 1.500F, 5.643F, 0.129F, 0.000F, 0.258F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(62, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.328F, 1.500F, 6.559F, 0.078F, 0.000F, 0.155F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(67, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.188F, 1.500F, 7.621F, 0.143F, 0.000F, 0.286F));
        s.addOrReplaceChild("bell", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -3.500F, 1.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.400F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg10(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.105F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.088F, 1.500F, 0.450F, 0.180F, 0.000F, 0.360F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.885F, 1.500F, 0.919F, 0.094F, 0.000F, 0.188F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.641F, 1.500F, 2.370F, 0.179F, 0.000F, 0.359F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.905F, 1.500F, 2.939F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.379F, 1.500F, 3.656F, 0.093F, 0.000F, 0.187F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.244F, 1.500F, 4.855F, 0.101F, 0.000F, 0.202F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(60, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.313F, 1.500F, 5.407F, 0.167F, 0.000F, 0.333F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(65, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.609F, 1.500F, 6.491F, 0.145F, 0.000F, 0.291F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(70, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.046F, 1.500F, 7.331F, 0.171F, 0.000F, 0.341F));
        return s;
    }

    private static PartDefinition seg11(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.105F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.592F, 1.500F, 0.183F, 0.139F, 0.000F, 0.279F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.026F, 1.500F, 1.455F, 0.130F, 0.000F, 0.261F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.229F, 1.500F, 1.817F, 0.098F, 0.000F, 0.196F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(48, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.103F, 1.500F, 2.988F, 0.159F, 0.000F, 0.318F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(53, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.599F, 1.500F, 3.838F, 0.090F, 0.000F, 0.179F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(58, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.939F, 1.500F, 4.852F, 0.133F, 0.000F, 0.266F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(63, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.042F, 1.500F, 5.871F, 0.135F, 0.000F, 0.271F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(68, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.150F, 1.500F, 6.768F, 0.176F, 0.000F, 0.352F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(73, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.727F, 1.500F, 7.441F, 0.150F, 0.000F, 0.300F));
        return s;
    }

    private static PartDefinition seg12(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.105F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.964F, 1.500F, 0.094F, 0.145F, 0.000F, 0.290F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.218F, 1.500F, 0.961F, 0.160F, 0.000F, 0.321F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.585F, 1.500F, 2.167F, 0.162F, 0.000F, 0.324F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.925F, 1.500F, 3.246F, 0.158F, 0.000F, 0.315F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(56, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.536F, 1.500F, 4.005F, 0.141F, 0.000F, 0.283F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(61, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.340F, 1.500F, 4.714F, 0.127F, 0.000F, 0.254F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(66, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.408F, 1.500F, 5.690F, 0.114F, 0.000F, 0.227F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(71, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.773F, 1.500F, 6.243F, 0.092F, 0.000F, 0.183F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(76, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.044F, 1.500F, 7.694F, 0.070F, 0.000F, 0.140F));
        return s;
    }

    private static PartDefinition seg13(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.105F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.131F, 1.500F, 0.554F, 0.171F, 0.000F, 0.343F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.778F, 1.500F, 1.176F, 0.087F, 0.000F, 0.174F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.500F, 1.500F, 2.011F, 0.166F, 0.000F, 0.331F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.133F, 1.500F, 3.010F, 0.101F, 0.000F, 0.201F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.489F, 1.500F, 3.734F, 0.074F, 0.000F, 0.147F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.744F, 1.500F, 4.659F, 0.105F, 0.000F, 0.210F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(69, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.941F, 1.500F, 5.347F, 0.122F, 0.000F, 0.244F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(74, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 7.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.960F, 1.500F, 6.296F, 0.102F, 0.000F, 0.204F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(79, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.768F, 1.500F, 7.565F, 0.074F, 0.000F, 0.147F));
        return s;
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // deep sea movement: loops travel down the colony in three directions while it winds up and lets go
        float t = age + e.getId() * 37F;
        float coil = 1.05F + 0.95F * Mth.sin(t * 0.021F);
        for (int i = 0; i < chain.length; i++) {
            float along = i * 0.55F;
            float swell = 0.75F + 0.25F * Mth.sin(t * 0.031F - along * 0.6F);
            chain[i].yRot = curve[i] * coil + swell * 0.42F * Mth.sin(t * 0.085F - along)
                    + 0.3F * 0.42F * Mth.sin(t * 0.033F + along * 1.7F);
            chain[i].xRot = swell * 0.3F * Mth.cos(t * 0.085F - along) + 0.3F * 0.3F * Mth.sin(t * 0.051F - along * 1.4F);
            chain[i].zRot = 0.11F * Mth.sin(t * 0.045F - along * 0.7F);
            for (int k = 0; k < 9; k++) {
                ModelPart arm = chain[i].getChild("t" + k);
                arm.xRot = 0.2F + Mth.sin(age * 0.11F - i * 0.5F - k * 0.4F) * 0.45F;
                arm.zRot = arm.getInitialPose().zRot + Mth.cos(age * 0.083F - i * 0.4F - k * 0.9F) * 0.3F;
            }
        }
        recentre();
        TankFit.apply(root, e, age, 0.6F);
    }

    // keeps the middle of the colony over its hitbox however it is wound
    private void recentre() {
        Matrix4f at = new Matrix4f();
        Vector3f point = new Vector3f(), sum = new Vector3f();
        for (int i = 0; i < chain.length; i++) {
            ModelPart part = chain[i];
            if (i > 0) at.translate(part.x, part.y, part.z);
            at.rotateZYX(part.zRot, part.yRot, part.xRot);
            sum.add(at.getTranslation(point));
        }
        sum.div(chain.length);
        chain[0].x = -sum.x;
        chain[0].y = chain[0].getInitialPose().y - sum.y;
        chain[0].z = -sum.z;
    }
}
