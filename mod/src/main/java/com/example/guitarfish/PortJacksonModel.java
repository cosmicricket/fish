package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PortJacksonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public PortJacksonModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -7.907F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -6.185F, 3.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.500F, -2.500F, -2.500F, 7.000F, 5.000F, 5.000F, new CubeDeformation(-0.200F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.585F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(25, 0).addBox(-4.500F, -3.000F, -6.500F, 9.000F, 6.000F, 13.000F, new CubeDeformation(0.103F, -0.048F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.995F, -11.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(70, 0).addBox(-3.500F, -1.000F, -3.500F, 7.000F, 2.000F, 7.000F, new CubeDeformation(-0.194F, 0.003F, -0.076F)),
            PartPose.offsetAndRotation(0.000F, -7.859F, -18.518F, 0.5028F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(99, 0).addBox(-4.500F, -2.500F, -5.500F, 9.000F, 5.000F, 11.000F, new CubeDeformation(-0.191F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.135F, -11.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(140, 0).addBox(-2.000F, -3.000F, -4.500F, 4.000F, 6.000F, 9.000F, new CubeDeformation(-0.188F, -0.194F, -0.154F)),
            PartPose.offsetAndRotation(3.343F, -5.005F, -17.296F, 0.0000F, 0.4019F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(167, 0).addBox(-1.500F, -3.500F, -5.000F, 3.000F, 7.000F, 10.000F, new CubeDeformation(0.215F, -0.192F, 0.212F)),
            PartPose.offsetAndRotation(4.654F, -5.485F, -9.314F, -0.0000F, -0.0672F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(194, 0).addBox(-1.500F, -1.000F, -4.000F, 3.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, -0.191F, 0.067F)),
            PartPose.offsetAndRotation(4.449F, -9.505F, -15.265F, 0.0000F, 0.3645F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(217, 0).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(0.200F, 0.150F, 0.046F)),
            PartPose.offsetAndRotation(5.319F, -9.055F, -10.401F, -0.0000F, -0.3404F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(232, 0).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.247F, -0.199F, 0.100F)),
            PartPose.offsetAndRotation(6.500F, -7.385F, -14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(241, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.294F, 0.053F, 0.050F)),
            PartPose.offsetAndRotation(6.750F, -7.535F, -13.850F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(246, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.059F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(1.750F, -5.085F, -22.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.212F, -0.244F, -0.300F)),
            PartPose.offsetAndRotation(2.200F, -3.435F, -21.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(7, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.360F, -0.092F, -0.275F)),
            PartPose.offsetAndRotation(6.675F, -5.285F, -10.375F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(12, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.357F, -0.091F, -0.275F)),
            PartPose.offsetAndRotation(6.615F, -5.285F, -9.025F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(17, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.375F, -0.100F, -0.275F)),
            PartPose.offsetAndRotation(6.555F, -5.285F, -7.675F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(22, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.372F, -0.098F, -0.275F)),
            PartPose.offsetAndRotation(6.495F, -5.285F, -6.325F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(27, 20).addBox(-5.500F, -0.500F, -3.500F, 11.000F, 1.000F, 7.000F, new CubeDeformation(-0.244F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(9.400F, -1.849F, -0.334F, -0.1506F, -0.5762F, 0.2716F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(87, 20).addBox(-2.000F, -3.000F, -4.500F, 4.000F, 6.000F, 9.000F, new CubeDeformation(-0.188F, -0.194F, -0.154F)),
            PartPose.offsetAndRotation(-3.343F, -4.985F, -17.296F, -0.0000F, -0.4019F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(114, 20).addBox(-1.500F, -3.500F, -5.000F, 3.000F, 7.000F, 10.000F, new CubeDeformation(0.215F, -0.192F, 0.212F)),
            PartPose.offsetAndRotation(-4.654F, -5.465F, -9.314F, 0.0000F, 0.0672F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(141, 20).addBox(-1.500F, -1.000F, -4.000F, 3.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, -0.191F, 0.067F)),
            PartPose.offsetAndRotation(-4.449F, -9.485F, -15.265F, -0.0000F, -0.3645F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(164, 20).addBox(-1.000F, -0.500F, -2.500F, 2.000F, 1.000F, 5.000F, new CubeDeformation(0.200F, 0.150F, 0.046F)),
            PartPose.offsetAndRotation(-5.319F, -9.035F, -10.401F, 0.0000F, 0.3404F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(179, 20).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.247F, -0.199F, 0.100F)),
            PartPose.offsetAndRotation(-6.500F, -7.385F, -14.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(188, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.294F, 0.053F, 0.050F)),
            PartPose.offsetAndRotation(-6.750F, -7.535F, -13.850F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(193, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.059F, 0.005F, -0.250F)),
            PartPose.offsetAndRotation(-1.750F, -5.085F, -22.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(198, 20).addBox(-1.000F, -0.500F, -0.500F, 2.000F, 1.000F, 1.000F, new CubeDeformation(0.212F, -0.244F, -0.300F)),
            PartPose.offsetAndRotation(-2.200F, -3.435F, -21.950F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(205, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.360F, -0.092F, -0.275F)),
            PartPose.offsetAndRotation(-6.675F, -5.285F, -10.375F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(210, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.357F, -0.091F, -0.275F)),
            PartPose.offsetAndRotation(-6.615F, -5.285F, -9.025F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(215, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.375F, -0.100F, -0.275F)),
            PartPose.offsetAndRotation(-6.555F, -5.285F, -7.675F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(220, 20).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.372F, -0.098F, -0.275F)),
            PartPose.offsetAndRotation(-6.495F, -5.285F, -6.325F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(0, 38).addBox(-5.500F, -0.500F, -3.500F, 11.000F, 1.000F, 7.000F, new CubeDeformation(-0.244F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-9.400F, -1.849F, -0.334F, -0.1506F, 0.5762F, -0.2716F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(60, 38).addBox(-6.000F, -4.500F, -4.500F, 12.000F, 9.000F, 9.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.235F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(234, 38).addBox(-0.500F, -4.500F, -3.000F, 1.000F, 9.000F, 6.000F, new CubeDeformation(0.109F, -0.196F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -12.955F, 1.940F, -0.6283F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(249, 38).addBox(-0.500F, -3.000F, -0.500F, 1.000F, 6.000F, 1.000F, new CubeDeformation(-0.138F, 0.046F, -0.050F)),
            PartPose.offsetAndRotation(0.000F, -13.846F, -1.430F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(103, 38).addBox(-5.000F, -4.000F, -3.500F, 10.000F, 8.000F, 7.000F, new CubeDeformation(0.115F, -0.143F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.050F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(138, 38).addBox(-4.000F, -3.500F, -3.500F, 8.000F, 7.000F, 7.000F, new CubeDeformation(0.018F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.250F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(64, 20).addBox(-3.000F, -0.500F, -2.500F, 6.000F, 1.000F, 5.000F, new CubeDeformation(0.009F, 0.004F, -0.200F)),
            PartPose.offsetAndRotation(5.695F, 3.651F, 0.248F, -0.1255F, -0.6173F, 0.2146F));
        tail2.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(37, 38).addBox(-3.000F, -0.500F, -2.500F, 6.000F, 1.000F, 5.000F, new CubeDeformation(0.009F, 0.005F, -0.200F)),
            PartPose.offsetAndRotation(-5.695F, 3.651F, 0.248F, -0.1255F, 0.6173F, -0.2146F));
        tail2.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(169, 38).addBox(-3.000F, -2.500F, -3.500F, 6.000F, 5.000F, 7.000F, new CubeDeformation(-0.200F, 0.050F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.550F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(0, 57).addBox(-0.500F, -3.500F, -2.500F, 1.000F, 7.000F, 5.000F, new CubeDeformation(0.115F, -0.193F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -3.661F, 4.652F, -0.6283F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(13, 57).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.132F, 0.249F, -0.050F)),
            PartPose.offsetAndRotation(0.000F, -4.302F, 1.966F, -0.6283F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(196, 38).addBox(-2.000F, -2.000F, -3.000F, 4.000F, 4.000F, 6.000F, new CubeDeformation(-0.097F, -0.098F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.800F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(217, 38).addBox(-1.000F, -1.500F, -3.000F, 2.000F, 3.000F, 6.000F, new CubeDeformation(0.206F, -0.047F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.850F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(18, 57).addBox(-0.500F, -2.000F, -6.000F, 1.000F, 4.000F, 12.000F, new CubeDeformation(0.100F, 0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.662F, 10.649F, 0.5760F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(45, 57).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(0.053F, 0.102F, 0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.171F, 14.033F, 0.5760F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(56, 57).addBox(-0.500F, -1.500F, -3.000F, 1.000F, 3.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 3.323F, 8.219F, -0.5585F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // the same easy tail swing as the wobbegong
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
