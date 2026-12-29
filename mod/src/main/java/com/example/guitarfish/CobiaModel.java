package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CobiaModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public CobiaModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 1; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -4.746F, 12.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -2.000F, -2.000F, 6.000F, 4.000F, 4.000F, new CubeDeformation(0.250F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.490F, -25.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-4.500F, -3.000F, -2.000F, 9.000F, 6.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.240F, -21.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(48, 0).addBox(-5.000F, -4.000F, -2.000F, 10.000F, 8.000F, 4.000F, new CubeDeformation(-0.244F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.490F, -17.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(77, 0).addBox(-5.000F, -4.500F, -2.000F, 10.000F, 9.000F, 4.000F, new CubeDeformation(-0.241F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.490F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(106, 0).addBox(-4.500F, -4.500F, -2.000F, 9.000F, 9.000F, 4.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.490F, -9.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(133, 0).addBox(-4.500F, -4.500F, -2.000F, 9.000F, 9.000F, 4.000F, new CubeDeformation(-0.235F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.740F, -5.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(160, 0).addBox(-4.000F, -4.500F, -2.000F, 8.000F, 9.000F, 4.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.740F, -1.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(185, 0).addBox(-4.000F, -4.000F, -2.000F, 8.000F, 8.000F, 4.000F, new CubeDeformation(-0.250F, 0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.490F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(210, 0).addBox(-3.500F, -4.000F, -2.000F, 7.000F, 8.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.740F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(233, 0).addBox(-3.000F, -3.500F, -1.500F, 6.000F, 7.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.740F, 10.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 14).addBox(-3.000F, -3.500F, -0.500F, 6.000F, 7.000F, 1.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.994F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(15, 14).addBox(-2.500F, -3.500F, -2.000F, 5.000F, 7.000F, 4.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.744F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(34, 14).addBox(-2.000F, -3.000F, -2.000F, 4.000F, 6.000F, 4.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.994F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(51, 14).addBox(-1.500F, -2.500F, -2.000F, 3.000F, 5.000F, 4.000F, new CubeDeformation(0.018F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.744F, 11.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(66, 14).addBox(-1.000F, -2.000F, -1.500F, 2.000F, 4.000F, 3.000F, new CubeDeformation(0.250F, -0.250F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.744F, 14.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(77, 14).addBox(-2.500F, -1.000F, -3.500F, 5.000F, 2.000F, 7.000F, new CubeDeformation(0.103F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.940F, -25.500F, -0.1396F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(102, 14).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 6.000F, new CubeDeformation(-0.344F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(2.750F, -6.940F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(117, 14).addBox(-0.500F, -0.500F, -3.000F, 1.000F, 1.000F, 6.000F, new CubeDeformation(-0.341F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(-2.750F, -6.940F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(132, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(4.670F, -8.340F, -21.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(137, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(4.670F, -8.340F, -20.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(142, 14).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.357F, -0.191F, -0.150F)),
            PartPose.offsetAndRotation(4.895F, -7.540F, -14.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(147, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.375F, 0.000F, -0.150F)),
            PartPose.offsetAndRotation(4.895F, -9.340F, -15.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(152, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.347F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-4.670F, -8.340F, -21.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(157, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-4.670F, -8.340F, -20.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(162, 14).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.366F, -0.196F, -0.150F)),
            PartPose.offsetAndRotation(-4.895F, -7.540F, -14.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(167, 14).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.363F, 0.006F, -0.150F)),
            PartPose.offsetAndRotation(-4.895F, -9.340F, -15.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(172, 14).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.135F, -0.078F, 0.022F)),
            PartPose.offsetAndRotation(0.000F, -12.524F, -10.240F, 0.7328F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(179, 14).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.132F, -0.077F, 0.022F)),
            PartPose.offsetAndRotation(0.000F, -12.524F, -7.240F, 0.7328F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(186, 14).addBox(-0.500F, -0.500F, -1.000F, 1.000F, 1.000F, 2.000F, new CubeDeformation(-0.150F, -0.086F, 0.022F)),
            PartPose.offsetAndRotation(0.000F, -12.524F, -4.240F, 0.7328F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(193, 14).addBox(-0.500F, -1.500F, -3.000F, 1.000F, 3.000F, 6.000F, new CubeDeformation(-0.147F, 0.066F, 0.225F)),
            PartPose.offsetAndRotation(0.000F, -13.664F, 0.660F, 0.6011F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(208, 14).addBox(-0.500F, -1.000F, -4.000F, 1.000F, 2.000F, 8.000F, new CubeDeformation(-0.144F, -0.169F, -0.181F)),
            PartPose.offsetAndRotation(0.000F, -12.260F, 6.800F, -0.0997F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(227, 14).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(-0.141F, 0.056F, -0.163F)),
            PartPose.offsetAndRotation(0.000F, -6.362F, 2.800F, -0.1391F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(0, 26).addBox(-0.500F, -1.500F, -2.500F, 1.000F, 3.000F, 5.000F, new CubeDeformation(-0.138F, -0.206F, 0.159F)),
            PartPose.offsetAndRotation(0.000F, -2.472F, 8.280F, -0.5404F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(13, 26).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(-0.135F, 0.059F, 0.205F)),
            PartPose.offsetAndRotation(0.000F, 0.250F, 2.180F, 0.1087F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(32, 26).addBox(-0.500F, -2.000F, -4.500F, 1.000F, 4.000F, 9.000F, new CubeDeformation(0.018F, -0.243F, 0.227F)),
            PartPose.offsetAndRotation(0.000F, -6.306F, 18.800F, 0.6371F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(53, 26).addBox(-0.500F, -1.500F, -3.500F, 1.000F, 3.000F, 7.000F, new CubeDeformation(0.000F, -0.028F, 0.168F)),
            PartPose.offsetAndRotation(0.000F, -0.242F, 18.040F, -0.5937F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(70, 26).addBox(0.230F, -0.800F, -1.500F, 5.000F, 1.000F, 3.000F, new CubeDeformation(0.233F, -0.199F, -0.180F)),
            PartPose.offsetAndRotation(4.400F, -5.840F, -12.000F, -0.3943F, -0.7602F, 0.5432F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(87, 26).addBox(-5.230F, -0.800F, -1.500F, 5.000F, 1.000F, 3.000F, new CubeDeformation(0.236F, -0.197F, -0.180F)),
            PartPose.offsetAndRotation(-4.400F, -5.840F, -12.000F, -0.3943F, 0.7602F, -0.5432F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(104, 26).addBox(0.060F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.069F, -0.196F, -0.032F)),
            PartPose.offsetAndRotation(3.400F, -3.640F, -6.000F, -0.4767F, -0.5801F, 0.7557F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(115, 26).addBox(-3.060F, -0.800F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.072F, -0.194F, -0.032F)),
            PartPose.offsetAndRotation(-3.400F, -3.640F, -6.000F, -0.4767F, 0.5801F, -0.7557F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one bend near the tail, a steady easy beat
        chain[0].yRot = Mth.sin(age * 0.11F) * 0.18F;
    }
}
