package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PorcupinefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public PorcupinefishModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.866F, 7.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -3.000F, -1.000F, 8.000F, 6.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.859F, -8.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(21, 0).addBox(-5.500F, -5.000F, -2.500F, 11.000F, 10.000F, 5.000F, new CubeDeformation(0.003F, -0.248F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.109F, -4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(54, 0).addBox(-6.000F, -5.500F, -3.500F, 12.000F, 11.000F, 7.000F, new CubeDeformation(0.006F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -7.109F, -0.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(93, 0).addBox(-4.500F, -4.500F, -2.000F, 9.000F, 9.000F, 4.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.859F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(120, 0).addBox(-3.000F, -3.500F, -1.500F, 6.000F, 7.000F, 3.000F, new CubeDeformation(0.012F, -0.244F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.743F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(139, 0).addBox(-1.500F, -2.000F, -1.500F, 3.000F, 4.000F, 3.000F, new CubeDeformation(0.015F, -0.242F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.743F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(152, 0).addBox(-2.500F, -0.500F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(0.018F, 0.109F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.559F, -9.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(165, 0).addBox(-2.500F, -0.500F, -0.500F, 5.000F, 1.000F, 1.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.359F, -9.300F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(178, 0).addBox(-2.000F, -0.500F, -0.500F, 4.000F, 1.000F, 1.000F, new CubeDeformation(0.003F, -0.199F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -5.459F, -9.150F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(189, 0).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(0.106F, 0.003F, 0.200F)),
            PartPose.offsetAndRotation(5.500F, -8.659F, -5.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(200, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.341F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(6.250F, -8.659F, -5.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(207, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.338F, -0.194F, 0.000F)),
            PartPose.offsetAndRotation(6.250F, -8.659F, -4.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(212, 0).addBox(-0.300F, -0.400F, -1.250F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, -0.092F, 0.250F)),
            PartPose.offsetAndRotation(6.000F, -4.359F, 1.500F, -0.2601F, -0.8801F, 0.3324F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(231, 0).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 4.000F, 4.000F, new CubeDeformation(0.118F, 0.009F, 0.200F)),
            PartPose.offsetAndRotation(-5.500F, -8.659F, -5.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(242, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(-0.350F, -0.200F, 0.000F)),
            PartPose.offsetAndRotation(-6.250F, -8.659F, -5.600F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(249, 0).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.347F, -0.198F, 0.000F)),
            PartPose.offsetAndRotation(-6.250F, -8.659F, -4.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(0, 19).addBox(-4.700F, -0.400F, -1.250F, 5.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, -0.097F, 0.250F)),
            PartPose.offsetAndRotation(-6.000F, -4.359F, 1.500F, -0.2601F, 0.8801F, -0.3324F));
        seg1.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(19, 19).addBox(-0.500F, -4.500F, -2.200F, 1.000F, 5.000F, 5.000F, new CubeDeformation(-0.091F, -0.196F, -0.200F)),
            PartPose.offsetAndRotation(0.000F, -2.793F, 7.500F, -0.7854F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(32, 19).addBox(-0.500F, -3.000F, -1.800F, 1.000F, 4.000F, 3.000F, new CubeDeformation(-0.088F, 0.006F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -11.359F, 5.000F, -0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(41, 19).addBox(-0.500F, -0.900F, -2.000F, 1.000F, 3.000F, 3.000F, new CubeDeformation(-0.085F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.859F, 6.000F, 0.5934F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(50, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.182F, -0.191F, -0.100F)),
            PartPose.offsetAndRotation(3.400F, -12.359F, -4.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(59, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(0.300F, -12.359F, -4.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(68, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.197F, -0.199F, -0.100F)),
            PartPose.offsetAndRotation(-2.800F, -12.359F, -4.000F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(77, 19).addBox(-0.300F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, -0.197F, -0.100F)),
            PartPose.offsetAndRotation(6.000F, -5.359F, -4.000F, 0.0000F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(86, 19).addBox(-0.700F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.191F, -0.196F, -0.100F)),
            PartPose.offsetAndRotation(-6.000F, -5.359F, -4.000F, 0.0000F, -0.2443F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(95, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.188F, -0.194F, -0.100F)),
            PartPose.offsetAndRotation(3.400F, -12.359F, -0.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(104, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, -0.193F, -0.100F)),
            PartPose.offsetAndRotation(0.300F, -12.359F, -0.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(113, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.182F, -0.191F, -0.100F)),
            PartPose.offsetAndRotation(-2.800F, -12.359F, -0.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(122, 19).addBox(-0.300F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(6.000F, -5.359F, -0.500F, 0.0000F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(131, 19).addBox(-0.300F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.197F, -0.199F, -0.100F)),
            PartPose.offsetAndRotation(6.000F, -8.859F, -0.500F, 0.0000F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(140, 19).addBox(-0.700F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, -0.197F, -0.100F)),
            PartPose.offsetAndRotation(-6.000F, -5.359F, -0.500F, 0.0000F, -0.2443F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(149, 19).addBox(-0.700F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.191F, -0.196F, -0.100F)),
            PartPose.offsetAndRotation(-6.000F, -8.859F, -0.500F, 0.0000F, -0.2443F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(158, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.188F, -0.194F, -0.100F)),
            PartPose.offsetAndRotation(3.400F, -11.359F, 3.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(167, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, -0.193F, -0.100F)),
            PartPose.offsetAndRotation(0.300F, -11.359F, 3.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(176, 19).addBox(-0.800F, -0.700F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.182F, -0.191F, -0.100F)),
            PartPose.offsetAndRotation(-2.800F, -11.359F, 3.500F, 0.2967F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(185, 19).addBox(-0.300F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.200F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(4.500F, -5.359F, 3.500F, 0.0000F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(194, 19).addBox(-0.300F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.197F, -0.199F, -0.100F)),
            PartPose.offsetAndRotation(4.500F, -8.859F, 3.500F, 0.0000F, 0.2443F, 0.0000F));
        body.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(203, 19).addBox(-0.700F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, -0.197F, -0.100F)),
            PartPose.offsetAndRotation(-4.500F, -5.359F, 3.500F, 0.0000F, -0.2443F, 0.0000F));
        body.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(212, 19).addBox(-0.700F, -0.800F, -0.100F, 1.000F, 1.000F, 3.000F, new CubeDeformation(-0.191F, -0.196F, -0.100F)),
            PartPose.offsetAndRotation(-4.500F, -8.859F, 3.500F, 0.0000F, -0.2443F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // swims with a slow wave toward the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.14F - i * 0.8F) * (0.12F + i * 0.0F);
        }
    }
}
