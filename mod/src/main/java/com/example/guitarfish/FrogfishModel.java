package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class FrogfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public FrogfishModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -2.400F, 99.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 900.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -4.500F, -5.500F, 10.000F, 9.000F, 11.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.900F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(43, 0).addBox(-4.000F, -1.000F, -4.000F, 8.000F, 2.000F, 8.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -12.400F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(76, 0).addBox(-4.000F, -0.500F, -4.500F, 8.000F, 1.000F, 9.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.900F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(111, 0).addBox(-6.000F, -3.000F, -4.000F, 12.000F, 6.000F, 8.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.400F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(152, 0).addBox(-4.000F, -3.500F, -1.000F, 8.000F, 7.000F, 2.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.900F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(173, 0).addBox(-2.500F, -2.500F, -1.000F, 5.000F, 5.000F, 2.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.900F, 8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(188, 0).addBox(-4.000F, -1.500F, -1.000F, 8.000F, 3.000F, 2.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -10.900F, -6.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(209, 0).addBox(-4.000F, -1.000F, -1.000F, 8.000F, 2.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.400F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(230, 0).addBox(-3.500F, -0.500F, -0.500F, 7.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.048F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.050F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(0, 21).addBox(-4.000F, -1.500F, -1.500F, 8.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -4.400F, -6.500F, 0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(23, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(6.000F, -6.720F, 2.549F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(28, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -5.830F, -2.034F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(33, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -8.196F, -0.474F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(38, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(6.000F, -6.232F, 1.257F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(43, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -9.578F, 3.288F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(48, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -6.186F, 3.992F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(53, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -9.703F, -1.146F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(58, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -6.638F, 3.571F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(63, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -5.420F, 1.741F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(68, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -7.936F, -1.255F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(73, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -6.580F, 4.112F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(78, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -4.943F, -0.456F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(83, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -9.988F, 1.059F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(88, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-6.000F, -7.442F, -0.483F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(93, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.009F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(2.500F, -13.900F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(98, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-2.500F, -13.900F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(103, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.500F, -11.900F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(108, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-1.500F, -13.900F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(113, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.325F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.025F, -9.900F, -4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(118, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.322F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(5.025F, -9.900F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(123, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.319F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-5.075F, -9.900F, -4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(128, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.316F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-5.075F, -9.900F, -3.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(133, 21).addBox(-0.500F, -5.000F, -0.500F, 1.000F, 5.000F, 1.000F, new CubeDeformation(-0.188F, 0.006F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -12.400F, -6.200F, 0.4887F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(138, 21).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.215F, -0.193F, -0.200F)),
            PartPose.offsetAndRotation(-0.000F, -17.400F, -9.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(147, 21).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.082F, 0.009F, -0.100F)),
            PartPose.offsetAndRotation(-0.000F, -18.500F, -9.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(152, 21).addBox(-0.500F, -2.250F, -0.500F, 1.000F, 2.000F, 1.000F, new CubeDeformation(-0.100F, 0.250F, 0.100F)),
            PartPose.offsetAndRotation(-0.000F, -12.400F, -2.400F, -0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(157, 21).addBox(-0.500F, -3.000F, 0.000F, 1.000F, 4.000F, 6.000F, new CubeDeformation(-0.097F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -11.400F, 0.000F, -0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(172, 21).addBox(-0.500F, -3.000F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(-0.094F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.400F, 10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(183, 21).addBox(-0.500F, -2.000F, -1.000F, 1.000F, 4.000F, 2.000F, new CubeDeformation(-0.091F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, -7.400F, 12.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(190, 21).addBox(-0.500F, -1.000F, 0.000F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.088F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -3.400F, 4.000F, 0.4887F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(199, 21).addBox(-1.000F, -1.250F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.015F, -0.242F, 0.000F)),
            PartPose.offsetAndRotation(5.000F, -4.400F, 1.500F, 0.0000F, -0.0000F, 0.4363F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(210, 21).addBox(-1.000F, -1.500F, -1.000F, 2.000F, 3.000F, 2.000F, new CubeDeformation(0.218F, -0.241F, 0.100F)),
            PartPose.offsetAndRotation(6.600F, -1.850F, 1.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(219, 21).addBox(-2.000F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(7.200F, -0.400F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(236, 21).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(3.000F, -1.000F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(245, 21).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.006F, -0.147F, 0.250F)),
            PartPose.offsetAndRotation(3.400F, -0.350F, -5.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(0, 32).addBox(-1.000F, -1.250F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.009F, -0.246F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, -4.400F, 1.500F, 0.0000F, -0.0000F, -0.4363F));
        body.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(11, 32).addBox(-1.000F, -1.500F, -1.000F, 2.000F, 3.000F, 2.000F, new CubeDeformation(0.212F, -0.244F, 0.100F)),
            PartPose.offsetAndRotation(-6.600F, -1.850F, 1.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p47",
            CubeListBuilder.create().texOffs(20, 32).addBox(-2.000F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, -0.092F, 0.000F)),
            PartPose.offsetAndRotation(-7.200F, -0.400F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p48",
            CubeListBuilder.create().texOffs(37, 32).addBox(-1.000F, -1.000F, -1.000F, 2.000F, 2.000F, 2.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-3.000F, -1.000F, -4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p49",
            CubeListBuilder.create().texOffs(46, 32).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.000F, -0.150F, 0.250F)),
            PartPose.offsetAndRotation(-3.400F, -0.350F, -5.250F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // small enough to glide without a tail wiggle
    }
}
