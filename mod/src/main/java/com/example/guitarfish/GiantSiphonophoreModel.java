package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class GiantSiphonophoreModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[46];
    private final float[] curve = new float[46];

    public GiantSiphonophoreModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.root = root;
        ModelPart part = root;
        for (int i = 0; i < 46; i++) {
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
        part = seg14(part);
        part = seg15(part);
        part = seg16(part);
        part = seg17(part);
        part = seg18(part);
        part = seg19(part);
        part = seg20(part);
        part = seg21(part);
        part = seg22(part);
        part = seg23(part);
        part = seg24(part);
        part = seg25(part);
        part = seg26(part);
        part = seg27(part);
        part = seg28(part);
        part = seg29(part);
        part = seg30(part);
        part = seg31(part);
        part = seg32(part);
        part = seg33(part);
        part = seg34(part);
        part = seg35(part);
        part = seg36(part);
        part = seg37(part);
        part = seg38(part);
        part = seg39(part);
        part = seg40(part);
        part = seg41(part);
        part = seg42(part);
        part = seg43(part);
        part = seg44(part);
        part = seg45(part);
        return LayerDefinition.create(mesh, 128, 128);
    }

    private static PartDefinition seg0(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg0", CubeListBuilder.create(), PartPose.offsetAndRotation(-51.752F, -2.000F, -31.175F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.163F, 1.500F, 0.232F, 0.090F, 0.000F, 0.181F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.777F, 1.500F, 1.099F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(10, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.844F, 1.500F, 2.123F, 0.147F, 0.000F, 0.294F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.004F, 1.500F, 2.772F, 0.175F, 0.000F, 0.349F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.341F, 1.500F, 3.660F, 0.082F, 0.000F, 0.164F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.028F, 1.500F, 5.019F, 0.077F, 0.000F, 0.154F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.829F, 1.500F, 5.825F, 0.171F, 0.000F, 0.342F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.298F, 1.500F, 6.362F, 0.168F, 0.000F, 0.336F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.199F, 1.500F, 7.678F, 0.101F, 0.000F, 0.202F));
        s.addOrReplaceChild("float", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -4.000F, -5.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("bell_a", CubeListBuilder.create().texOffs(40, 0).addBox(-4.000F, 0.000F, -3.000F, 8.000F, 7.000F, 8.000F, new CubeDeformation(0.300F, 0.000F, 0.300F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg1(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(3, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.362F, 1.500F, 0.124F, 0.167F, 0.000F, 0.333F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(8, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.959F, 1.500F, 1.125F, 0.085F, 0.000F, 0.171F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(13, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.158F, 1.500F, 2.236F, 0.176F, 0.000F, 0.352F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.183F, 1.500F, 3.142F, 0.168F, 0.000F, 0.337F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.307F, 1.500F, 3.561F, 0.085F, 0.000F, 0.169F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.838F, 1.500F, 4.756F, 0.125F, 0.000F, 0.249F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.852F, 1.500F, 5.595F, 0.091F, 0.000F, 0.182F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.166F, 1.500F, 6.658F, 0.089F, 0.000F, 0.178F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.479F, 1.500F, 7.707F, 0.100F, 0.000F, 0.199F));
        return s;
    }

    private static PartDefinition seg2(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(6, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.806F, 1.500F, 0.530F, 0.151F, 0.000F, 0.302F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(11, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.331F, 1.500F, 0.910F, 0.175F, 0.000F, 0.349F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(16, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.158F, 1.500F, 2.158F, 0.151F, 0.000F, 0.302F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.521F, 1.500F, 2.992F, 0.155F, 0.000F, 0.310F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.818F, 1.500F, 3.772F, 0.110F, 0.000F, 0.220F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.276F, 1.500F, 4.568F, 0.152F, 0.000F, 0.304F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.533F, 1.500F, 5.711F, 0.118F, 0.000F, 0.235F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.261F, 1.500F, 6.498F, 0.160F, 0.000F, 0.319F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.849F, 1.500F, 7.288F, 0.156F, 0.000F, 0.313F));
        return s;
    }

    private static PartDefinition seg3(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(9, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.088F, 1.500F, 0.486F, 0.125F, 0.000F, 0.249F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(14, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.922F, 1.500F, 1.043F, 0.117F, 0.000F, 0.234F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(19, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.184F, 1.500F, 2.378F, 0.126F, 0.000F, 0.252F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.006F, 1.500F, 3.015F, 0.143F, 0.000F, 0.287F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.447F, 1.500F, 4.080F, 0.073F, 0.000F, 0.146F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.934F, 1.500F, 4.948F, 0.174F, 0.000F, 0.348F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.139F, 1.500F, 5.711F, 0.075F, 0.000F, 0.151F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.218F, 1.500F, 6.712F, 0.137F, 0.000F, 0.275F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.052F, 1.500F, 7.332F, 0.123F, 0.000F, 0.246F));
        return s;
    }

    private static PartDefinition seg4(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(12, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.978F, 1.500F, 0.598F, 0.103F, 0.000F, 0.205F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(17, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.681F, 1.500F, 1.150F, 0.147F, 0.000F, 0.295F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(22, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.162F, 1.500F, 2.016F, 0.143F, 0.000F, 0.286F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.994F, 1.500F, 3.038F, 0.124F, 0.000F, 0.249F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.763F, 1.500F, 3.586F, 0.084F, 0.000F, 0.168F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.313F, 1.500F, 4.955F, 0.156F, 0.000F, 0.312F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.221F, 1.500F, 5.341F, 0.122F, 0.000F, 0.244F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.403F, 1.500F, 6.562F, 0.089F, 0.000F, 0.178F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.079F, 1.500F, 7.700F, 0.077F, 0.000F, 0.155F));
        return s;
    }

    private static PartDefinition seg5(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.665F, 1.500F, 0.362F, 0.168F, 0.000F, 0.336F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.195F, 1.500F, 1.215F, 0.141F, 0.000F, 0.281F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.303F, 1.500F, 2.324F, 0.130F, 0.000F, 0.259F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.879F, 1.500F, 3.118F, 0.081F, 0.000F, 0.163F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.878F, 1.500F, 3.838F, 0.168F, 0.000F, 0.336F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.001F, 1.500F, 4.867F, 0.111F, 0.000F, 0.222F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.666F, 1.500F, 5.477F, 0.139F, 0.000F, 0.277F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.654F, 1.500F, 6.245F, 0.079F, 0.000F, 0.159F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.994F, 1.500F, 7.366F, 0.078F, 0.000F, 0.155F));
        return s;
    }

    private static PartDefinition seg6(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.368F, 1.500F, 0.378F, 0.079F, 0.000F, 0.159F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.069F, 1.500F, 1.278F, 0.129F, 0.000F, 0.258F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.086F, 1.500F, 2.260F, 0.079F, 0.000F, 0.159F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.786F, 1.500F, 2.955F, 0.135F, 0.000F, 0.270F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.096F, 1.500F, 4.169F, 0.082F, 0.000F, 0.163F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.665F, 1.500F, 4.588F, 0.091F, 0.000F, 0.182F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(48, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.227F, 1.500F, 5.402F, 0.078F, 0.000F, 0.156F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(53, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.639F, 1.500F, 6.274F, 0.152F, 0.000F, 0.303F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(58, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.143F, 1.500F, 7.436F, 0.166F, 0.000F, 0.332F));
        return s;
    }

    private static PartDefinition seg7(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.843F, 1.500F, 0.003F, 0.145F, 0.000F, 0.290F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.132F, 1.500F, 1.046F, 0.072F, 0.000F, 0.145F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.746F, 1.500F, 2.276F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.107F, 1.500F, 2.863F, 0.140F, 0.000F, 0.281F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.797F, 1.500F, 3.638F, 0.158F, 0.000F, 0.316F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.092F, 1.500F, 4.934F, 0.172F, 0.000F, 0.345F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.657F, 1.500F, 5.906F, 0.073F, 0.000F, 0.146F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(56, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.267F, 1.500F, 6.481F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(61, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.673F, 1.500F, 7.632F, 0.117F, 0.000F, 0.235F));
        return s;
    }

    private static PartDefinition seg8(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.854F, 1.500F, 0.187F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.301F, 1.500F, 1.163F, 0.106F, 0.000F, 0.212F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.941F, 1.500F, 1.835F, 0.130F, 0.000F, 0.260F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.370F, 1.500F, 3.109F, 0.174F, 0.000F, 0.348F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.822F, 1.500F, 4.162F, 0.136F, 0.000F, 0.272F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.938F, 1.500F, 4.861F, 0.093F, 0.000F, 0.186F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.185F, 1.500F, 5.542F, 0.144F, 0.000F, 0.287F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.344F, 1.500F, 6.364F, 0.154F, 0.000F, 0.308F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.316F, 1.500F, 7.424F, 0.149F, 0.000F, 0.298F));
        return s;
    }

    private static PartDefinition seg9(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.948F, 1.500F, 0.332F, 0.095F, 0.000F, 0.189F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.126F, 1.500F, 1.085F, 0.086F, 0.000F, 0.173F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.481F, 1.500F, 1.838F, 0.141F, 0.000F, 0.283F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.460F, 1.500F, 3.219F, 0.166F, 0.000F, 0.331F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.038F, 1.500F, 3.778F, 0.092F, 0.000F, 0.184F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.826F, 1.500F, 4.797F, 0.155F, 0.000F, 0.311F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(57, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.416F, 1.500F, 5.440F, 0.145F, 0.000F, 0.291F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(62, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.111F, 1.500F, 6.520F, 0.170F, 0.000F, 0.340F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(67, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.120F, 1.500F, 7.281F, 0.127F, 0.000F, 0.254F));
        s.addOrReplaceChild("bell", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -3.500F, 1.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.400F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg10(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.093F, 1.500F, 0.618F, 0.106F, 0.000F, 0.213F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.092F, 1.500F, 1.105F, 0.076F, 0.000F, 0.151F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.974F, 1.500F, 1.992F, 0.091F, 0.000F, 0.181F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.226F, 1.500F, 3.083F, 0.120F, 0.000F, 0.240F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.701F, 1.500F, 4.021F, 0.169F, 0.000F, 0.339F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.247F, 1.500F, 4.571F, 0.117F, 0.000F, 0.233F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(60, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.525F, 1.500F, 5.955F, 0.125F, 0.000F, 0.249F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(65, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.932F, 1.500F, 6.725F, 0.168F, 0.000F, 0.335F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(70, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.276F, 1.500F, 7.563F, 0.131F, 0.000F, 0.262F));
        return s;
    }

    private static PartDefinition seg11(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.839F, 1.500F, 0.600F, 0.168F, 0.000F, 0.336F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.055F, 1.500F, 1.043F, 0.177F, 0.000F, 0.353F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.380F, 1.500F, 2.108F, 0.107F, 0.000F, 0.214F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(48, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.219F, 1.500F, 3.288F, 0.076F, 0.000F, 0.152F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(53, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.557F, 1.500F, 3.917F, 0.142F, 0.000F, 0.285F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(58, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.709F, 1.500F, 4.884F, 0.103F, 0.000F, 0.205F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(63, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.041F, 1.500F, 5.586F, 0.120F, 0.000F, 0.240F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(68, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.044F, 1.500F, 6.248F, 0.162F, 0.000F, 0.325F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(73, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.685F, 1.500F, 7.553F, 0.172F, 0.000F, 0.343F));
        return s;
    }

    private static PartDefinition seg12(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.522F, 1.500F, 0.471F, 0.087F, 0.000F, 0.173F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.531F, 1.500F, 1.486F, 0.085F, 0.000F, 0.171F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.369F, 1.500F, 2.243F, 0.080F, 0.000F, 0.161F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.043F, 1.500F, 2.990F, 0.111F, 0.000F, 0.222F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(56, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.197F, 1.500F, 4.084F, 0.072F, 0.000F, 0.143F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(61, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.330F, 1.500F, 4.481F, 0.121F, 0.000F, 0.242F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(66, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.899F, 1.500F, 5.398F, 0.092F, 0.000F, 0.184F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(71, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.971F, 1.500F, 6.381F, 0.095F, 0.000F, 0.190F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(76, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.416F, 1.500F, 7.507F, 0.111F, 0.000F, 0.221F));
        return s;
    }

    private static PartDefinition seg13(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.610F, 1.500F, 0.201F, 0.131F, 0.000F, 0.262F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.071F, 1.500F, 1.350F, 0.080F, 0.000F, 0.160F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.273F, 1.500F, 1.939F, 0.109F, 0.000F, 0.219F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.254F, 1.500F, 3.106F, 0.080F, 0.000F, 0.161F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.404F, 1.500F, 3.821F, 0.077F, 0.000F, 0.153F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.319F, 1.500F, 4.761F, 0.110F, 0.000F, 0.220F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(69, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.715F, 1.500F, 5.891F, 0.150F, 0.000F, 0.299F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(74, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.069F, 1.500F, 6.477F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(79, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.823F, 1.500F, 7.396F, 0.118F, 0.000F, 0.236F));
        return s;
    }

    private static PartDefinition seg14(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.105F, 1.500F, 0.264F, 0.076F, 0.000F, 0.153F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.621F, 1.500F, 1.342F, 0.115F, 0.000F, 0.231F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.594F, 1.500F, 2.011F, 0.126F, 0.000F, 0.252F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(57, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.012F, 1.500F, 2.706F, 0.158F, 0.000F, 0.316F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(62, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.636F, 1.500F, 3.819F, 0.104F, 0.000F, 0.208F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(67, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.853F, 1.500F, 4.605F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(72, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.010F, 1.500F, 5.943F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(77, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.135F, 1.500F, 6.664F, 0.083F, 0.000F, 0.166F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(82, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.340F, 1.500F, 7.236F, 0.081F, 0.000F, 0.162F));
        return s;
    }

    private static PartDefinition seg15(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg15", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.027F, 1.500F, 0.430F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.875F, 1.500F, 1.215F, 0.086F, 0.000F, 0.172F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.078F, 1.500F, 2.331F, 0.104F, 0.000F, 0.207F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(60, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.949F, 1.500F, 3.121F, 0.141F, 0.000F, 0.282F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(65, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.818F, 1.500F, 3.979F, 0.076F, 0.000F, 0.153F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(70, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.139F, 1.500F, 4.886F, 0.079F, 0.000F, 0.158F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(75, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.117F, 1.500F, 5.857F, 0.078F, 0.000F, 0.156F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(80, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.097F, 1.500F, 6.588F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(85, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.166F, 1.500F, 7.415F, 0.129F, 0.000F, 0.258F));
        return s;
    }

    private static PartDefinition seg16(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg16", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(48, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.934F, 1.500F, 0.359F, 0.147F, 0.000F, 0.295F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(53, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.273F, 1.500F, 1.252F, 0.147F, 0.000F, 0.294F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(58, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.166F, 1.500F, 1.884F, 0.163F, 0.000F, 0.326F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(63, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.749F, 1.500F, 3.125F, 0.175F, 0.000F, 0.350F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(68, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.195F, 1.500F, 3.757F, 0.088F, 0.000F, 0.176F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(73, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.113F, 1.500F, 4.877F, 0.106F, 0.000F, 0.213F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(78, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.839F, 1.500F, 5.821F, 0.170F, 0.000F, 0.340F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(83, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.027F, 1.500F, 6.381F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(88, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.358F, 1.500F, 7.154F, 0.096F, 0.000F, 0.191F));
        return s;
    }

    private static PartDefinition seg17(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg17", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.905F, 1.500F, 0.234F, 0.075F, 0.000F, 0.149F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(56, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.280F, 1.500F, 1.406F, 0.133F, 0.000F, 0.266F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(61, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.849F, 1.500F, 2.259F, 0.071F, 0.000F, 0.142F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(66, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.713F, 1.500F, 3.150F, 0.151F, 0.000F, 0.301F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(71, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.501F, 1.500F, 3.610F, 0.083F, 0.000F, 0.167F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(76, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.569F, 1.500F, 4.543F, 0.099F, 0.000F, 0.197F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(81, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.319F, 1.500F, 5.766F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(86, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.165F, 1.500F, 6.476F, 0.121F, 0.000F, 0.243F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(91, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.425F, 1.500F, 7.166F, 0.179F, 0.000F, 0.357F));
        return s;
    }

    private static PartDefinition seg18(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg18", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.349F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(54, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.000F, 1.500F, 0.114F, 0.137F, 0.000F, 0.273F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(59, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.521F, 1.500F, 1.172F, 0.136F, 0.000F, 0.272F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.357F, 1.500F, 2.019F, 0.169F, 0.000F, 0.339F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(69, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.738F, 1.500F, 2.804F, 0.109F, 0.000F, 0.219F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(74, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.894F, 1.500F, 3.608F, 0.070F, 0.000F, 0.140F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(79, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.282F, 1.500F, 5.033F, 0.145F, 0.000F, 0.289F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(84, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.194F, 1.500F, 5.740F, 0.139F, 0.000F, 0.278F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(89, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.071F, 1.500F, 6.585F, 0.110F, 0.000F, 0.221F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(94, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.910F, 1.500F, 7.240F, 0.088F, 0.000F, 0.175F));
        return s;
    }

    private static PartDefinition seg19(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg19", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(57, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.407F, 1.500F, 0.076F, 0.132F, 0.000F, 0.264F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(62, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.342F, 1.500F, 0.900F, 0.137F, 0.000F, 0.274F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(67, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.558F, 1.500F, 2.028F, 0.149F, 0.000F, 0.297F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(72, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.836F, 1.500F, 3.033F, 0.078F, 0.000F, 0.156F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(77, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.545F, 1.500F, 3.622F, 0.087F, 0.000F, 0.173F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(82, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.102F, 1.500F, 4.606F, 0.173F, 0.000F, 0.346F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(87, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.770F, 1.500F, 5.693F, 0.141F, 0.000F, 0.282F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(92, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.194F, 1.500F, 6.709F, 0.152F, 0.000F, 0.304F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(97, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.098F, 1.500F, 7.637F, 0.092F, 0.000F, 0.184F));
        return s;
    }

    private static PartDefinition seg20(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg20", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(60, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.775F, 1.500F, 0.414F, 0.163F, 0.000F, 0.327F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(65, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.358F, 1.500F, 1.363F, 0.150F, 0.000F, 0.300F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(70, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.109F, 1.500F, 2.313F, 0.152F, 0.000F, 0.303F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(75, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.492F, 1.500F, 2.853F, 0.130F, 0.000F, 0.260F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(80, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.282F, 1.500F, 4.166F, 0.144F, 0.000F, 0.288F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(85, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.056F, 1.500F, 4.502F, 0.094F, 0.000F, 0.187F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(90, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.036F, 1.500F, 5.850F, 0.149F, 0.000F, 0.298F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(95, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.717F, 1.500F, 6.591F, 0.156F, 0.000F, 0.313F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(100, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.217F, 1.500F, 7.277F, 0.086F, 0.000F, 0.172F));
        return s;
    }

    private static PartDefinition seg21(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg21", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(63, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.020F, 1.500F, 0.432F, 0.154F, 0.000F, 0.308F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(68, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.868F, 1.500F, 1.468F, 0.096F, 0.000F, 0.192F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(73, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.087F, 1.500F, 1.811F, 0.148F, 0.000F, 0.296F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(78, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.665F, 1.500F, 2.712F, 0.179F, 0.000F, 0.359F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(83, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.686F, 1.500F, 3.907F, 0.129F, 0.000F, 0.257F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(88, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.802F, 1.500F, 4.898F, 0.135F, 0.000F, 0.270F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(93, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.213F, 1.500F, 5.626F, 0.119F, 0.000F, 0.237F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(98, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.127F, 1.500F, 6.352F, 0.088F, 0.000F, 0.175F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(103, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.702F, 1.500F, 7.344F, 0.107F, 0.000F, 0.214F));
        return s;
    }

    private static PartDefinition seg22(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg22", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(66, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.541F, 1.500F, 0.417F, 0.077F, 0.000F, 0.154F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(71, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.584F, 1.500F, 1.490F, 0.161F, 0.000F, 0.323F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(76, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.676F, 1.500F, 1.949F, 0.093F, 0.000F, 0.187F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(81, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.255F, 1.500F, 2.914F, 0.140F, 0.000F, 0.281F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(86, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.450F, 1.500F, 3.875F, 0.109F, 0.000F, 0.218F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(91, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.325F, 1.500F, 4.991F, 0.107F, 0.000F, 0.213F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(96, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.727F, 1.500F, 5.908F, 0.178F, 0.000F, 0.357F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(101, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.375F, 1.500F, 6.448F, 0.143F, 0.000F, 0.286F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(106, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.078F, 1.500F, 7.225F, 0.098F, 0.000F, 0.196F));
        return s;
    }

    private static PartDefinition seg23(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg23", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(69, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.033F, 1.500F, 0.483F, 0.096F, 0.000F, 0.192F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(74, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.019F, 1.500F, 1.456F, 0.076F, 0.000F, 0.151F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(79, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.313F, 1.500F, 1.980F, 0.082F, 0.000F, 0.164F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(84, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.457F, 1.500F, 3.241F, 0.108F, 0.000F, 0.216F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(89, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.116F, 1.500F, 3.850F, 0.115F, 0.000F, 0.231F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(94, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.982F, 1.500F, 4.671F, 0.109F, 0.000F, 0.219F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(99, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.240F, 1.500F, 5.790F, 0.108F, 0.000F, 0.215F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(104, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.995F, 1.500F, 6.232F, 0.096F, 0.000F, 0.192F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(109, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.033F, 1.500F, 7.731F, 0.136F, 0.000F, 0.271F));
        s.addOrReplaceChild("bell", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -3.500F, 1.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.400F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg24(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg24", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(72, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.923F, 1.500F, 0.262F, 0.175F, 0.000F, 0.351F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(77, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.579F, 1.500F, 1.128F, 0.162F, 0.000F, 0.325F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(82, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.661F, 1.500F, 1.849F, 0.077F, 0.000F, 0.155F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(87, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.412F, 1.500F, 2.859F, 0.174F, 0.000F, 0.348F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(92, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.494F, 1.500F, 3.870F, 0.117F, 0.000F, 0.235F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(97, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.571F, 1.500F, 4.657F, 0.078F, 0.000F, 0.157F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(102, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.945F, 1.500F, 5.611F, 0.169F, 0.000F, 0.339F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(107, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.249F, 1.500F, 6.360F, 0.173F, 0.000F, 0.346F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(112, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.783F, 1.500F, 7.468F, 0.168F, 0.000F, 0.337F));
        return s;
    }

    private static PartDefinition seg25(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg25", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(75, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.685F, 1.500F, 0.036F, 0.083F, 0.000F, 0.167F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(80, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.636F, 1.500F, 0.897F, 0.125F, 0.000F, 0.250F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(85, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.145F, 1.500F, 2.190F, 0.094F, 0.000F, 0.189F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(90, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.930F, 1.500F, 3.204F, 0.076F, 0.000F, 0.152F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(95, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.267F, 1.500F, 4.041F, 0.158F, 0.000F, 0.316F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(100, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.204F, 1.500F, 4.670F, 0.153F, 0.000F, 0.306F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(105, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.993F, 1.500F, 5.534F, 0.142F, 0.000F, 0.284F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(110, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.603F, 1.500F, 6.224F, 0.081F, 0.000F, 0.162F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(115, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.831F, 1.500F, 7.521F, 0.155F, 0.000F, 0.310F));
        return s;
    }

    private static PartDefinition seg26(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg26", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(78, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.181F, 1.500F, 0.463F, 0.120F, 0.000F, 0.240F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(83, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.094F, 1.500F, 1.419F, 0.097F, 0.000F, 0.194F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(88, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.063F, 1.500F, 2.128F, 0.130F, 0.000F, 0.259F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(93, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.967F, 1.500F, 2.698F, 0.160F, 0.000F, 0.321F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(98, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.177F, 1.500F, 3.586F, 0.079F, 0.000F, 0.158F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(103, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.995F, 1.500F, 4.477F, 0.173F, 0.000F, 0.345F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(108, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.213F, 1.500F, 5.578F, 0.135F, 0.000F, 0.269F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(113, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.033F, 1.500F, 6.838F, 0.178F, 0.000F, 0.357F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(118, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.970F, 1.500F, 7.260F, 0.096F, 0.000F, 0.192F));
        return s;
    }

    private static PartDefinition seg27(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg27", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(81, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.211F, 1.500F, 0.475F, 0.170F, 0.000F, 0.340F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(86, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.723F, 1.500F, 1.198F, 0.079F, 0.000F, 0.158F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(91, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.953F, 1.500F, 1.794F, 0.080F, 0.000F, 0.160F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(96, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.094F, 1.500F, 3.014F, 0.097F, 0.000F, 0.194F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(101, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.054F, 1.500F, 4.105F, 0.139F, 0.000F, 0.277F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(106, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.684F, 1.500F, 4.679F, 0.083F, 0.000F, 0.167F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(111, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.013F, 1.500F, 5.803F, 0.077F, 0.000F, 0.154F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(116, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.129F, 1.500F, 6.724F, 0.164F, 0.000F, 0.329F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(1, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.872F, 1.500F, 7.405F, 0.170F, 0.000F, 0.340F));
        return s;
    }

    private static PartDefinition seg28(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg28", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.017F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(84, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.256F, 1.500F, 0.217F, 0.107F, 0.000F, 0.213F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(89, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.022F, 1.500F, 1.472F, 0.175F, 0.000F, 0.350F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(94, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.801F, 1.500F, 2.400F, 0.145F, 0.000F, 0.291F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(99, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.520F, 1.500F, 2.854F, 0.084F, 0.000F, 0.169F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(104, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.519F, 1.500F, 3.838F, 0.134F, 0.000F, 0.268F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(109, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.533F, 1.500F, 4.892F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(114, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.507F, 1.500F, 5.668F, 0.154F, 0.000F, 0.309F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(119, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.315F, 1.500F, 6.601F, 0.160F, 0.000F, 0.320F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(4, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.066F, 1.500F, 7.174F, 0.154F, 0.000F, 0.309F));
        return s;
    }

    private static PartDefinition seg29(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg29", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(87, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.185F, 1.500F, 0.022F, 0.176F, 0.000F, 0.351F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(92, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.802F, 1.500F, 1.278F, 0.080F, 0.000F, 0.160F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(97, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.073F, 1.500F, 1.806F, 0.147F, 0.000F, 0.294F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(102, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.774F, 1.500F, 2.938F, 0.111F, 0.000F, 0.222F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(107, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.795F, 1.500F, 3.997F, 0.177F, 0.000F, 0.353F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(112, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.608F, 1.500F, 4.927F, 0.148F, 0.000F, 0.295F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(117, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.616F, 1.500F, 5.661F, 0.167F, 0.000F, 0.334F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(2, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.558F, 1.500F, 6.549F, 0.074F, 0.000F, 0.148F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(7, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.887F, 1.500F, 7.673F, 0.141F, 0.000F, 0.282F));
        return s;
    }

    private static PartDefinition seg30(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg30", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(90, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.529F, 1.500F, 0.551F, 0.158F, 0.000F, 0.316F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(95, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.550F, 1.500F, 1.058F, 0.128F, 0.000F, 0.257F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(100, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.055F, 1.500F, 2.043F, 0.163F, 0.000F, 0.325F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(105, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.325F, 1.500F, 2.923F, 0.092F, 0.000F, 0.185F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(110, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.981F, 1.500F, 3.993F, 0.091F, 0.000F, 0.182F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(115, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.286F, 1.500F, 4.466F, 0.177F, 0.000F, 0.353F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.827F, 1.500F, 5.854F, 0.078F, 0.000F, 0.156F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.431F, 1.500F, 6.415F, 0.110F, 0.000F, 0.219F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(10, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.228F, 1.500F, 7.549F, 0.091F, 0.000F, 0.181F));
        return s;
    }

    private static PartDefinition seg31(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg31", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(93, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.764F, 1.500F, 0.118F, 0.141F, 0.000F, 0.282F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(98, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.653F, 1.500F, 1.400F, 0.118F, 0.000F, 0.235F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(103, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.704F, 1.500F, 2.157F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(108, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.972F, 1.500F, 2.919F, 0.146F, 0.000F, 0.291F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(113, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.218F, 1.500F, 4.157F, 0.100F, 0.000F, 0.200F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(118, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.894F, 1.500F, 4.706F, 0.152F, 0.000F, 0.305F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(3, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.431F, 1.500F, 5.617F, 0.074F, 0.000F, 0.148F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(8, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.354F, 1.500F, 6.580F, 0.167F, 0.000F, 0.333F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(13, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.128F, 1.500F, 7.467F, 0.120F, 0.000F, 0.241F));
        return s;
    }

    private static PartDefinition seg32(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg32", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(96, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.099F, 1.500F, 0.272F, 0.118F, 0.000F, 0.236F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(101, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.116F, 1.500F, 1.358F, 0.120F, 0.000F, 0.241F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(106, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.096F, 1.500F, 1.860F, 0.165F, 0.000F, 0.331F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(111, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.072F, 1.500F, 3.165F, 0.134F, 0.000F, 0.268F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(116, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.211F, 1.500F, 4.167F, 0.078F, 0.000F, 0.156F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(1, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.558F, 1.500F, 4.815F, 0.115F, 0.000F, 0.229F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(6, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.580F, 1.500F, 5.705F, 0.126F, 0.000F, 0.251F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(11, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.417F, 1.500F, 6.501F, 0.080F, 0.000F, 0.159F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(16, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.568F, 1.500F, 7.541F, 0.090F, 0.000F, 0.180F));
        return s;
    }

    private static PartDefinition seg33(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg33", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(99, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.907F, 1.500F, 0.408F, 0.118F, 0.000F, 0.236F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(104, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.766F, 1.500F, 1.330F, 0.154F, 0.000F, 0.309F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(109, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.202F, 1.500F, 1.794F, 0.091F, 0.000F, 0.181F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(114, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.472F, 1.500F, 2.813F, 0.081F, 0.000F, 0.163F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(119, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.800F, 1.500F, 3.971F, 0.119F, 0.000F, 0.239F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(4, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.718F, 1.500F, 4.780F, 0.114F, 0.000F, 0.228F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(9, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.301F, 1.500F, 5.689F, 0.108F, 0.000F, 0.217F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(14, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.983F, 1.500F, 6.229F, 0.119F, 0.000F, 0.239F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(19, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.702F, 1.500F, 7.598F, 0.111F, 0.000F, 0.222F));
        return s;
    }

    private static PartDefinition seg34(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg34", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(102, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.285F, 1.500F, 0.261F, 0.128F, 0.000F, 0.256F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(107, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.058F, 1.500F, 1.011F, 0.175F, 0.000F, 0.349F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(112, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.859F, 1.500F, 2.281F, 0.076F, 0.000F, 0.151F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(117, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.055F, 1.500F, 3.093F, 0.142F, 0.000F, 0.284F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(2, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.789F, 1.500F, 3.820F, 0.074F, 0.000F, 0.148F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(7, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.584F, 1.500F, 4.825F, 0.105F, 0.000F, 0.211F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(12, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.302F, 1.500F, 5.353F, 0.115F, 0.000F, 0.229F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(17, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.762F, 1.500F, 6.262F, 0.168F, 0.000F, 0.335F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(22, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.039F, 1.500F, 7.273F, 0.163F, 0.000F, 0.326F));
        return s;
    }

    private static PartDefinition seg35(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg35", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(105, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.287F, 1.500F, 0.415F, 0.143F, 0.000F, 0.285F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(110, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.141F, 1.500F, 1.354F, 0.167F, 0.000F, 0.333F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(115, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.868F, 1.500F, 2.235F, 0.143F, 0.000F, 0.285F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.766F, 1.500F, 3.231F, 0.125F, 0.000F, 0.251F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.468F, 1.500F, 3.919F, 0.165F, 0.000F, 0.331F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(10, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.143F, 1.500F, 4.632F, 0.149F, 0.000F, 0.297F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.123F, 1.500F, 5.698F, 0.136F, 0.000F, 0.273F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.519F, 1.500F, 6.317F, 0.126F, 0.000F, 0.253F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.008F, 1.500F, 7.132F, 0.172F, 0.000F, 0.343F));
        return s;
    }

    private static PartDefinition seg36(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg36", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, -0.393F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(108, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.120F, 1.500F, 0.391F, 0.159F, 0.000F, 0.319F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(113, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.781F, 1.500F, 1.503F, 0.096F, 0.000F, 0.193F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(118, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.294F, 1.500F, 1.859F, 0.160F, 0.000F, 0.321F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(3, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.164F, 1.500F, 2.857F, 0.111F, 0.000F, 0.223F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(8, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.333F, 1.500F, 4.116F, 0.144F, 0.000F, 0.288F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(13, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.964F, 1.500F, 4.609F, 0.160F, 0.000F, 0.319F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.737F, 1.500F, 5.736F, 0.174F, 0.000F, 0.349F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.251F, 1.500F, 6.684F, 0.097F, 0.000F, 0.195F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.976F, 1.500F, 7.392F, 0.172F, 0.000F, 0.344F));
        return s;
    }

    private static PartDefinition seg37(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg37", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(111, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.995F, 1.500F, 0.466F, 0.139F, 0.000F, 0.279F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(116, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.027F, 1.500F, 1.352F, 0.114F, 0.000F, 0.228F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(1, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.650F, 1.500F, 1.859F, 0.109F, 0.000F, 0.218F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(6, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.982F, 1.500F, 2.867F, 0.080F, 0.000F, 0.159F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(11, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.195F, 1.500F, 3.779F, 0.081F, 0.000F, 0.162F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(16, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.766F, 1.500F, 4.702F, 0.153F, 0.000F, 0.306F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.500F, 1.500F, 5.492F, 0.168F, 0.000F, 0.337F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.669F, 1.500F, 6.706F, 0.076F, 0.000F, 0.152F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.812F, 1.500F, 7.595F, 0.177F, 0.000F, 0.354F));
        s.addOrReplaceChild("bell", CubeListBuilder.create().texOffs(40, 0).addBox(-3.000F, -3.500F, 1.000F, 6.000F, 6.000F, 6.000F, new CubeDeformation(0.400F, -0.400F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        return s;
    }

    private static PartDefinition seg38(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg38", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(114, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.236F, 1.500F, 0.342F, 0.161F, 0.000F, 0.323F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(119, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.030F, 1.500F, 1.140F, 0.134F, 0.000F, 0.268F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(4, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.502F, 1.500F, 1.886F, 0.161F, 0.000F, 0.322F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(9, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.124F, 1.500F, 3.098F, 0.081F, 0.000F, 0.162F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(14, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.556F, 1.500F, 3.956F, 0.133F, 0.000F, 0.266F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(19, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.872F, 1.500F, 4.963F, 0.134F, 0.000F, 0.267F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.578F, 1.500F, 5.545F, 0.087F, 0.000F, 0.175F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.166F, 1.500F, 6.739F, 0.079F, 0.000F, 0.157F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(2.163F, 1.500F, 7.373F, 0.112F, 0.000F, 0.224F));
        return s;
    }

    private static PartDefinition seg39(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg39", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(117, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.928F, 1.500F, 0.473F, 0.145F, 0.000F, 0.291F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(2, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.452F, 1.500F, 1.363F, 0.122F, 0.000F, 0.243F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(7, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.841F, 1.500F, 2.118F, 0.089F, 0.000F, 0.177F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(12, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.501F, 1.500F, 2.834F, 0.084F, 0.000F, 0.167F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(17, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.172F, 1.500F, 3.611F, 0.092F, 0.000F, 0.183F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(22, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.743F, 1.500F, 4.567F, 0.081F, 0.000F, 0.162F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.057F, 1.500F, 5.406F, 0.145F, 0.000F, 0.289F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.971F, 1.500F, 6.795F, 0.173F, 0.000F, 0.345F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.647F, 1.500F, 7.221F, 0.178F, 0.000F, 0.357F));
        return s;
    }

    private static PartDefinition seg40(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg40", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(0, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.161F, 1.500F, 0.168F, 0.134F, 0.000F, 0.268F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(5, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.969F, 1.500F, 1.361F, 0.164F, 0.000F, 0.329F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(10, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.324F, 1.500F, 2.116F, 0.143F, 0.000F, 0.286F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.557F, 1.500F, 2.678F, 0.108F, 0.000F, 0.216F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.498F, 1.500F, 3.908F, 0.088F, 0.000F, 0.176F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.649F, 1.500F, 4.533F, 0.163F, 0.000F, 0.326F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.044F, 1.500F, 5.676F, 0.105F, 0.000F, 0.210F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.524F, 1.500F, 6.808F, 0.154F, 0.000F, 0.307F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.039F, 1.500F, 7.601F, 0.131F, 0.000F, 0.262F));
        return s;
    }

    private static PartDefinition seg41(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg41", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(3, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.861F, 1.500F, 0.145F, 0.081F, 0.000F, 0.162F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(8, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.077F, 1.500F, 1.134F, 0.082F, 0.000F, 0.163F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(13, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.951F, 1.500F, 2.101F, 0.122F, 0.000F, 0.244F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(18, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.594F, 1.500F, 2.722F, 0.143F, 0.000F, 0.287F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(23, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.085F, 1.500F, 4.092F, 0.111F, 0.000F, 0.222F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(28, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.186F, 1.500F, 4.501F, 0.082F, 0.000F, 0.164F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(33, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.968F, 1.500F, 5.885F, 0.168F, 0.000F, 0.336F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(38, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.968F, 1.500F, 6.812F, 0.150F, 0.000F, 0.300F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(43, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.109F, 1.500F, 7.582F, 0.110F, 0.000F, 0.220F));
        return s;
    }

    private static PartDefinition seg42(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg42", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(6, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.898F, 1.500F, 0.463F, 0.173F, 0.000F, 0.346F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(11, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.940F, 1.500F, 1.023F, 0.079F, 0.000F, 0.159F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(16, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.842F, 1.500F, 2.302F, 0.110F, 0.000F, 0.220F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(21, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 16.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.422F, 1.500F, 3.016F, 0.157F, 0.000F, 0.315F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(26, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 22.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.908F, 1.500F, 3.808F, 0.168F, 0.000F, 0.335F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(31, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 19.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.180F, 1.500F, 4.946F, 0.149F, 0.000F, 0.298F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(36, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.659F, 1.500F, 5.356F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 13.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.288F, 1.500F, 6.266F, 0.104F, 0.000F, 0.208F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 9.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.169F, 1.500F, 7.428F, 0.091F, 0.000F, 0.181F));
        return s;
    }

    private static PartDefinition seg43(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg43", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(9, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.672F, 1.500F, 0.344F, 0.104F, 0.000F, 0.208F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(14, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.261F, 1.500F, 1.483F, 0.109F, 0.000F, 0.218F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(19, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.090F, 1.500F, 2.358F, 0.129F, 0.000F, 0.258F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(24, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.108F, 1.500F, 2.982F, 0.176F, 0.000F, 0.351F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(29, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.502F, 1.500F, 3.913F, 0.100F, 0.000F, 0.199F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(34, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.706F, 1.500F, 4.872F, 0.151F, 0.000F, 0.302F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(39, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-2.086F, 1.500F, 5.855F, 0.144F, 0.000F, 0.288F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(44, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.017F, 1.500F, 6.379F, 0.150F, 0.000F, 0.300F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(49, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.941F, 1.500F, 7.121F, 0.110F, 0.000F, 0.220F));
        return s;
    }

    private static PartDefinition seg44(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg44", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(12, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.182F, 1.500F, 0.165F, 0.169F, 0.000F, 0.338F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(17, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.952F, 1.500F, 1.188F, 0.107F, 0.000F, 0.215F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(22, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.967F, 1.500F, 2.005F, 0.144F, 0.000F, 0.287F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(27, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.448F, 1.500F, 2.906F, 0.107F, 0.000F, 0.214F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(32, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 10.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.564F, 1.500F, 3.782F, 0.124F, 0.000F, 0.248F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(37, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.914F, 1.500F, 4.631F, 0.162F, 0.000F, 0.324F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(42, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.407F, 1.500F, 5.883F, 0.095F, 0.000F, 0.189F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(47, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.592F, 1.500F, 6.597F, 0.116F, 0.000F, 0.232F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(52, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.851F, 1.500F, 7.154F, 0.170F, 0.000F, 0.341F));
        return s;
    }

    private static PartDefinition seg45(PartDefinition p) {
        PartDefinition s = p.addOrReplaceChild("seg45", CubeListBuilder.create(), PartPose.offsetAndRotation(0.000F, 0.000F, 8.000F, 0F, 0.052F, 0F));
        s.addOrReplaceChild("stem", CubeListBuilder.create().texOffs(0, 0).addBox(-2.500F, -2.000F, 0.000F, 5.000F, 4.000F, 9.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.000F, 0.000F, 0.000F, 0.000F, 0.000F));
        s.addOrReplaceChild("t0", CubeListBuilder.create().texOffs(15, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-1.225F, 1.500F, 0.108F, 0.083F, 0.000F, 0.165F));
        s.addOrReplaceChild("t1", CubeListBuilder.create().texOffs(20, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.565F, 1.500F, 1.256F, 0.131F, 0.000F, 0.262F));
        s.addOrReplaceChild("t2", CubeListBuilder.create().texOffs(25, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.416F, 1.500F, 2.388F, 0.113F, 0.000F, 0.227F));
        s.addOrReplaceChild("t3", CubeListBuilder.create().texOffs(30, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(1.770F, 1.500F, 3.173F, 0.158F, 0.000F, 0.316F));
        s.addOrReplaceChild("t4", CubeListBuilder.create().texOffs(35, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.455F, 1.500F, 3.845F, 0.112F, 0.000F, 0.224F));
        s.addOrReplaceChild("t5", CubeListBuilder.create().texOffs(40, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.879F, 1.500F, 4.748F, 0.105F, 0.000F, 0.210F));
        s.addOrReplaceChild("t6", CubeListBuilder.create().texOffs(45, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 14.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.481F, 1.500F, 5.937F, 0.148F, 0.000F, 0.295F));
        s.addOrReplaceChild("t7", CubeListBuilder.create().texOffs(50, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 12.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(0.804F, 1.500F, 6.816F, 0.123F, 0.000F, 0.245F));
        s.addOrReplaceChild("t8", CubeListBuilder.create().texOffs(55, 24).addBox(-0.500F, 0.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.180F, 0.000F, -0.180F)),
            PartPose.offsetAndRotation(-0.086F, 1.500F, 7.476F, 0.085F, 0.000F, 0.169F));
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
            float along = i * 0.3F;
            float swell = 0.75F + 0.25F * Mth.sin(t * 0.031F - along * 0.6F);
            chain[i].yRot = curve[i] * coil + swell * 0.27F * Mth.sin(t * 0.085F - along)
                    + 0.3F * 0.27F * Mth.sin(t * 0.033F + along * 1.7F);
            chain[i].xRot = swell * 0.19F * Mth.cos(t * 0.085F - along) + 0.3F * 0.19F * Mth.sin(t * 0.051F - along * 1.4F);
            chain[i].zRot = 0.055F * Mth.sin(t * 0.045F - along * 0.7F);
            for (int k = 0; k < 9; k++) {
                ModelPart arm = chain[i].getChild("t" + k);
                arm.xRot = 0.2F + Mth.sin(age * 0.11F - i * 0.5F - k * 0.4F) * 0.45F;
                arm.zRot = arm.getInitialPose().zRot + Mth.cos(age * 0.083F - i * 0.4F - k * 0.9F) * 0.3F;
            }
        }
        recentre();
        TankFit.apply(root, e, age, 1.1F);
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
