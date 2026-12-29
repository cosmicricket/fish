package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ZebraSharkModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[3];

    public ZebraSharkModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 3; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -11.616F, -22.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 14.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 23.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-6.000F, -2.500F, -1.000F, 12.000F, 5.000F, 2.000F, new CubeDeformation(0.000F, -0.200F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -8.009F, -46.800F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(29, 0).addBox(-7.500F, -3.000F, -2.000F, 15.000F, 6.000F, 4.000F, new CubeDeformation(-0.097F, -0.099F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.009F, -44.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(68, 0).addBox(-7.500F, -3.500F, -3.000F, 15.000F, 7.000F, 6.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.809F, -39.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(111, 0).addBox(-7.500F, -1.500F, -2.500F, 15.000F, 3.000F, 5.000F, new CubeDeformation(0.009F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -12.109F, -38.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(152, 0).addBox(-7.000F, -1.500F, -6.500F, 14.000F, 3.000F, 13.000F, new CubeDeformation(0.012F, 0.206F, -0.050F)),
            PartPose.offsetAndRotation(0.000F, -13.233F, -39.757F, 0.5191F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(207, 0).addBox(-5.500F, -1.000F, -1.500F, 11.000F, 2.000F, 3.000F, new CubeDeformation(0.015F, 0.008F, 0.203F)),
            PartPose.offsetAndRotation(0.000F, -9.963F, -45.937F, 0.8685F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(0, 17).addBox(-7.500F, -7.000F, -7.000F, 15.000F, 14.000F, 14.000F, new CubeDeformation(0.218F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.909F, -29.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(59, 17).addBox(-6.500F, -7.000F, -7.000F, 13.000F, 14.000F, 14.000F, new CubeDeformation(0.000F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.093F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(114, 17).addBox(-5.000F, -5.500F, -6.000F, 10.000F, 11.000F, 12.000F, new CubeDeformation(-0.197F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.193F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(159, 17).addBox(-3.500F, -4.000F, -5.500F, 7.000F, 8.000F, 11.000F, new CubeDeformation(0.206F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.393F, 17.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(196, 17).addBox(-3.500F, -4.000F, -0.500F, 7.000F, 8.000F, 1.000F, new CubeDeformation(0.209F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.393F, 0.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 46).addBox(-3.000F, -3.000F, -1.400F, 6.000F, 6.000F, 17.000F, new CubeDeformation(-0.188F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.493F, 0.400F, 0.0524F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(47, 46).addBox(-0.500F, 2.400F, 0.000F, 1.000F, 2.000F, 15.000F, new CubeDeformation(-0.085F, -0.093F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.493F, 0.400F, 0.0524F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(80, 46).addBox(-2.000F, -2.500F, -1.400F, 4.000F, 5.000F, 15.000F, new CubeDeformation(0.118F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.278F, 15.379F, 0.2618F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(119, 46).addBox(-0.500F, 1.900F, 0.000F, 1.000F, 2.000F, 13.000F, new CubeDeformation(-0.100F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.278F, 15.379F, 0.2618F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(148, 46).addBox(-1.500F, -2.000F, -1.400F, 3.000F, 4.000F, 15.000F, new CubeDeformation(-0.097F, -0.099F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.643F, 27.936F, 0.5411F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(185, 46).addBox(-0.500F, 1.400F, 0.000F, 1.000F, 2.000F, 13.000F, new CubeDeformation(-0.094F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.643F, 27.936F, 0.5411F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(214, 46).addBox(-0.500F, -2.500F, -2.000F, 1.000F, 4.000F, 6.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -11.338F, 39.080F, 0.7679F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(229, 46).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -18.809F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(0, 70).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(0.015F, -0.193F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.193F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(19, 70).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.382F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(7.800F, -13.009F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(30, 70).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(-0.400F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(7.800F, -1.393F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(49, 70).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.322F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(7.625F, -12.209F, -38.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(54, 70).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.319F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(7.625F, -12.209F, -37.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(59, 70).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.416F, 0.105F, -0.275F)),
            PartPose.offsetAndRotation(7.775F, -10.409F, -32.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(64, 70).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.413F, -0.094F, -0.275F)),
            PartPose.offsetAndRotation(7.775F, -10.209F, -30.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(69, 70).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.410F, 0.208F, -0.275F)),
            PartPose.offsetAndRotation(7.775F, -10.009F, -28.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(74, 70).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, -0.275F)),
            PartPose.offsetAndRotation(7.775F, -9.809F, -26.775F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(79, 70).addBox(-0.500F, -0.500F, -5.000F, 18.000F, 1.000F, 11.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(6.500F, 6.507F, -3.000F, -0.1483F, -0.5040F, 0.3001F));
        seg2.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(138, 70).addBox(-0.500F, -0.400F, -1.750F, 9.000F, 1.000F, 6.000F, new CubeDeformation(0.003F, 0.001F, 0.250F)),
            PartPose.offsetAndRotation(4.500F, 6.107F, -3.000F, -0.3083F, -0.5566F, 0.5425F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(169, 70).addBox(-0.500F, -0.500F, -2.000F, 1.000F, 1.000F, 4.000F, new CubeDeformation(-0.394F, -0.197F, 0.000F)),
            PartPose.offsetAndRotation(-7.800F, -13.009F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(180, 70).addBox(-0.500F, -0.500F, -4.000F, 1.000F, 1.000F, 8.000F, new CubeDeformation(-0.391F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(-7.800F, -1.393F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(199, 70).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.313F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-7.625F, -12.209F, -38.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(204, 70).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.310F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-7.625F, -12.209F, -37.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(209, 70).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.407F, 0.109F, -0.275F)),
            PartPose.offsetAndRotation(-7.775F, -10.409F, -32.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(214, 70).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.425F, -0.100F, -0.275F)),
            PartPose.offsetAndRotation(-7.775F, -10.209F, -30.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(219, 70).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.422F, 0.202F, -0.275F)),
            PartPose.offsetAndRotation(-7.775F, -10.009F, -28.775F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(224, 70).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.419F, 0.003F, -0.275F)),
            PartPose.offsetAndRotation(-7.775F, -9.809F, -26.775F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(0, 83).addBox(-17.500F, -0.500F, -5.000F, 18.000F, 1.000F, 11.000F, new CubeDeformation(0.009F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(-6.500F, 6.507F, -3.000F, -0.1483F, 0.5040F, -0.3001F));
        seg2.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(59, 83).addBox(-8.500F, -0.400F, -1.750F, 9.000F, 1.000F, 6.000F, new CubeDeformation(0.012F, 0.006F, 0.250F)),
            PartPose.offsetAndRotation(-4.500F, 6.107F, -3.000F, -0.3083F, 0.5566F, -0.5425F));
        body.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(90, 83).addBox(-4.500F, -0.500F, -0.500F, 9.000F, 1.000F, 1.000F, new CubeDeformation(0.015F, -0.143F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.959F, -47.700F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(111, 83).addBox(-4.000F, -0.500F, -0.500F, 8.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, -0.191F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -6.309F, -47.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(130, 83).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.100F, 0.200F, -0.050F)),
            PartPose.offsetAndRotation(5.000F, -7.509F, -47.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p43",
            CubeListBuilder.create().texOffs(135, 83).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(0.103F, 0.201F, -0.050F)),
            PartPose.offsetAndRotation(-5.000F, -7.509F, -47.750F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p44",
            CubeListBuilder.create().texOffs(140, 83).addBox(-0.500F, -8.000F, -5.000F, 1.000F, 9.000F, 10.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.493F, 7.000F, -0.5934F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p45",
            CubeListBuilder.create().texOffs(163, 83).addBox(-0.500F, -5.000F, -2.000F, 1.000F, 6.000F, 6.000F, new CubeDeformation(0.109F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.993F, 6.000F, -0.6632F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p46",
            CubeListBuilder.create().texOffs(178, 83).addBox(-0.500F, -1.000F, -2.000F, 1.000F, 5.000F, 5.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.507F, 11.000F, 0.6981F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // swims with a slow wave toward the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.09F - i * 0.8F) * (0.05F + i * 0.07F);
        }
    }
}
