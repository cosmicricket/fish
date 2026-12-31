package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GoliathGrouperModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public GoliathGrouperModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.604F, 19.500F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-9.000F, -5.500F, -8.500F, 18.000F, 11.000F, 17.000F, new CubeDeformation(0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -15.089F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(71, 0).addBox(-5.000F, -3.000F, -8.500F, 10.000F, 6.000F, 17.000F, new CubeDeformation(0.203F, -0.198F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -23.289F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(126, 0).addBox(-5.000F, -2.000F, -8.500F, 10.000F, 4.000F, 17.000F, new CubeDeformation(0.206F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.889F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(181, 0).addBox(-4.000F, -2.500F, -3.500F, 8.000F, 5.000F, 7.000F, new CubeDeformation(0.169F, -0.195F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -14.189F, -25.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(212, 0).addBox(-5.500F, -6.000F, -4.000F, 11.000F, 12.000F, 8.000F, new CubeDeformation(-0.028F, -0.194F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -15.089F, -18.400F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(0, 29).addBox(-5.000F, -5.500F, -4.500F, 10.000F, 11.000F, 9.000F, new CubeDeformation(0.215F, -0.242F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -15.839F, 6.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(39, 29).addBox(-3.000F, -3.500F, -4.500F, 6.000F, 7.000F, 9.000F, new CubeDeformation(-0.122F, 0.009F, -0.050F)),
            PartPose.offsetAndRotation(0.000F, -15.989F, 15.050F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(70, 29).addBox(-3.000F, -3.500F, -1.000F, 6.000F, 7.000F, 2.000F, new CubeDeformation(-0.140F, 0.000F, -0.050F)),
            PartPose.offsetAndRotation(0.000F, -9.385F, 0.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(87, 29).addBox(-1.500F, -2.000F, -3.500F, 3.000F, 4.000F, 7.000F, new CubeDeformation(-0.197F, 0.202F, 0.047F)),
            PartPose.offsetAndRotation(-4.490F, -14.289F, -24.824F, 0.0000F, -0.3753F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(108, 29).addBox(-1.500F, -5.000F, -4.000F, 3.000F, 10.000F, 8.000F, new CubeDeformation(0.206F, 0.003F, -0.058F)),
            PartPose.offsetAndRotation(-6.411F, -15.089F, -17.947F, 0.0000F, -0.2696F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(131, 29).addBox(-2.000F, -5.000F, -9.500F, 4.000F, 10.000F, 19.000F, new CubeDeformation(0.009F, 0.005F, -0.074F)),
            PartPose.offsetAndRotation(-4.178F, -15.689F, 9.922F, 0.0000F, 0.3192F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(178, 29).addBox(-1.500F, -2.000F, -3.500F, 3.000F, 4.000F, 7.000F, new CubeDeformation(-0.188F, 0.206F, 0.047F)),
            PartPose.offsetAndRotation(4.490F, -14.289F, -24.824F, 0.0000F, 0.3753F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(199, 29).addBox(-1.500F, -5.000F, -4.000F, 3.000F, 10.000F, 8.000F, new CubeDeformation(0.215F, 0.008F, -0.058F)),
            PartPose.offsetAndRotation(6.411F, -15.089F, -17.947F, 0.0000F, 0.2696F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(0, 59).addBox(-2.000F, -5.000F, -9.500F, 4.000F, 10.000F, 19.000F, new CubeDeformation(0.018F, 0.009F, -0.074F)),
            PartPose.offsetAndRotation(4.178F, -15.689F, 9.922F, 0.0000F, -0.3192F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(47, 59).addBox(-4.500F, -3.000F, -4.500F, 9.000F, 6.000F, 9.000F, new CubeDeformation(-0.210F, -0.250F, -0.214F)),
            PartPose.offsetAndRotation(0.000F, -17.704F, -23.508F, 0.5734F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(84, 59).addBox(-5.000F, -3.500F, -4.000F, 10.000F, 7.000F, 8.000F, new CubeDeformation(0.073F, -0.248F, 0.161F)),
            PartPose.offsetAndRotation(0.000F, -21.705F, -16.343F, 0.5713F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(121, 59).addBox(-5.000F, -1.000F, -8.500F, 10.000F, 2.000F, 17.000F, new CubeDeformation(0.206F, 0.203F, -0.235F)),
            PartPose.offsetAndRotation(0.000F, -25.991F, -6.677F, 0.0605F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(176, 59).addBox(-4.500F, -3.000F, -10.000F, 9.000F, 6.000F, 20.000F, new CubeDeformation(0.059F, -0.245F, -0.074F)),
            PartPose.offsetAndRotation(0.000F, -21.526F, 9.253F, -0.3712F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(0, 89).addBox(-4.500F, -2.000F, -3.000F, 9.000F, 4.000F, 6.000F, new CubeDeformation(-0.198F, 0.006F, 0.175F)),
            PartPose.offsetAndRotation(0.000F, -10.884F, -21.268F, -0.4566F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(31, 89).addBox(-6.000F, -2.500F, -3.000F, 12.000F, 5.000F, 6.000F, new CubeDeformation(0.125F, 0.007F, 0.021F)),
            PartPose.offsetAndRotation(0.000F, -8.815F, -15.715F, -0.4266F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(68, 89).addBox(-5.000F, -1.000F, -8.000F, 10.000F, 2.000F, 16.000F, new CubeDeformation(0.218F, 0.209F, 0.201F)),
            PartPose.offsetAndRotation(0.000F, -6.389F, -6.185F, -0.0122F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(121, 89).addBox(-4.500F, -2.500F, -9.500F, 9.000F, 5.000F, 19.000F, new CubeDeformation(0.050F, 0.000F, 0.074F)),
            PartPose.offsetAndRotation(0.000F, -10.826F, 9.662F, 0.3630F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(178, 89).addBox(-4.500F, -1.000F, -2.000F, 9.000F, 2.000F, 4.000F, new CubeDeformation(-0.012F, 0.202F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -15.889F, -27.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(205, 89).addBox(-4.500F, -1.500F, -4.000F, 9.000F, 3.000F, 8.000F, new CubeDeformation(-0.074F, 0.103F, 0.117F)),
            PartPose.offsetAndRotation(0.000F, -11.332F, -26.911F, -0.4256F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(240, 89).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.341F, 0.104F, 0.122F)),
            PartPose.offsetAndRotation(-7.367F, -17.689F, -20.960F, 0.0000F, -0.2696F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(245, 89).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.106F, 0.122F)),
            PartPose.offsetAndRotation(-7.699F, -17.689F, -19.760F, 0.0000F, -0.2696F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(0, 114).addBox(-0.770F, -3.000F, 0.000F, 1.000F, 6.000F, 11.000F, new CubeDeformation(-0.085F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(-9.360F, -12.089F, -12.400F, -0.4189F, -0.3142F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(25, 114).addBox(-0.430F, -1.200F, -0.750F, 1.000F, 6.000F, 8.000F, new CubeDeformation(-0.032F, 0.009F, 0.250F)),
            PartPose.offsetAndRotation(-4.680F, -6.689F, -8.500F, -0.2885F, 0.1260F, 0.4005F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(44, 114).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.350F, 0.100F, 0.122F)),
            PartPose.offsetAndRotation(7.367F, -17.689F, -20.960F, 0.0000F, 0.2696F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(49, 114).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.347F, 0.101F, 0.122F)),
            PartPose.offsetAndRotation(7.699F, -17.689F, -19.760F, 0.0000F, 0.2696F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(54, 114).addBox(-0.230F, -3.000F, 0.000F, 1.000F, 6.000F, 11.000F, new CubeDeformation(-0.094F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(9.360F, -12.089F, -12.400F, -0.4189F, 0.3142F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(79, 114).addBox(-0.570F, -1.200F, -0.750F, 1.000F, 6.000F, 8.000F, new CubeDeformation(-0.041F, 0.005F, 0.250F)),
            PartPose.offsetAndRotation(4.680F, -6.689F, -8.500F, -0.2885F, -0.1260F, -0.4005F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(98, 114).addBox(-0.500F, -1.500F, -4.000F, 1.000F, 3.000F, 8.000F, new CubeDeformation(-0.038F, 0.206F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -25.389F, 7.600F, -0.4712F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(117, 114).addBox(-0.500F, -1.600F, 0.250F, 1.000F, 6.000F, 8.000F, new CubeDeformation(0.015F, 0.007F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -9.089F, 6.000F, -0.3491F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(136, 114).addBox(-0.500F, -6.600F, -0.250F, 1.000F, 7.000F, 12.000F, new CubeDeformation(0.068F, 0.009F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -9.885F, 0.500F, 0.4363F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(163, 114).addBox(-0.500F, 0.000F, -0.250F, 1.000F, 7.000F, 12.000F, new CubeDeformation(0.020F, 0.000F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -9.885F, 0.500F, -0.4363F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(190, 114).addBox(-0.500F, -5.000F, -4.000F, 1.000F, 10.000F, 8.000F, new CubeDeformation(-0.017F, 0.202F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.685F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(209, 114).addBox(-0.200F, -6.900F, -13.000F, 3.000F, 7.000F, 17.000F, new CubeDeformation(-0.194F, -0.097F, -0.100F)),
            PartPose.offsetAndRotation(-9.100F, -20.389F, -2.000F, 0.0000F, -0.0000F, 0.5760F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(0, 139).addBox(-0.200F, 0.150F, -12.950F, 3.000F, 5.000F, 17.000F, new CubeDeformation(-0.191F, 0.155F, -0.150F)),
            PartPose.offsetAndRotation(-9.100F, -9.689F, -2.000F, 0.0000F, -0.0000F, -0.7679F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(41, 139).addBox(-2.800F, -6.900F, -13.000F, 3.000F, 7.000F, 17.000F, new CubeDeformation(-0.188F, -0.094F, -0.100F)),
            PartPose.offsetAndRotation(9.100F, -20.389F, -2.000F, 0.0000F, -0.0000F, -0.5760F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(82, 139).addBox(-2.800F, 0.150F, -12.950F, 3.000F, 5.000F, 17.000F, new CubeDeformation(-0.185F, 0.157F, -0.150F)),
            PartPose.offsetAndRotation(9.100F, -9.689F, -2.000F, 0.0000F, -0.0000F, 0.7679F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // an easy sweep from the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.08F - i * 0.8F) * (0.08F + i * 0F);
        }
    }
}
