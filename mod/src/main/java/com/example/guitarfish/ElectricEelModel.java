package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ElectricEelModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[5];

    public ElectricEelModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 5; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.106F, 5.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.400F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.400F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.400F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.400F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.500F, -1.500F, -7.000F, 9.000F, 3.000F, 14.000F, new CubeDeformation(0.000F, 0.100F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.200F, -23.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(47, 0).addBox(-4.500F, -1.000F, -6.000F, 9.000F, 2.000F, 12.000F, new CubeDeformation(-0.097F, -0.199F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.400F, -22.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(90, 0).addBox(-4.500F, -1.000F, -3.500F, 9.000F, 2.000F, 7.000F, new CubeDeformation(-0.044F, -0.097F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -6.900F, -19.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(123, 0).addBox(-4.500F, -1.500F, -7.300F, 9.000F, 3.000F, 15.000F, new CubeDeformation(0.059F, 0.004F, 0.133F)),
            PartPose.offsetAndRotation(0.000F, -6.687F, -22.495F, 0.3430F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(172, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(4.700F, -5.700F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(177, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(4.700F, -5.700F, -23.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(182, 0).addBox(-0.500F, -0.500F, -5.500F, 1.000F, 1.000F, 11.000F, new CubeDeformation(-0.422F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(4.580F, -4.600F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(207, 0).addBox(0.000F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.000F, -0.100F, 0.000F)),
            PartPose.offsetAndRotation(4.500F, -2.600F, -10.000F, -0.2307F, -0.4744F, 0.4749F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(224, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.347F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-4.700F, -5.700F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(229, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-4.700F, -5.700F, -23.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(0, 19).addBox(-0.500F, -0.500F, -5.500F, 1.000F, 1.000F, 11.000F, new CubeDeformation(-0.431F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(-4.580F, -4.600F, -24.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(25, 19).addBox(-4.000F, -0.500F, -2.000F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.012F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(-4.500F, -2.600F, -10.000F, -0.2307F, 0.4744F, -0.4749F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(42, 19).addBox(-4.500F, -4.500F, -15.090F, 9.000F, 9.000F, 21.000F, new CubeDeformation(0.015F, 0.008F, 0.210F)),
            PartPose.offsetAndRotation(0.000F, -6.100F, -0.910F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(103, 19).addBox(-4.000F, -4.000F, -6.390F, 8.000F, 8.000F, 9.000F, new CubeDeformation(0.218F, 0.159F, -0.090F)),
            PartPose.offsetAndRotation(0.000F, -3.244F, 6.090F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(138, 19).addBox(-3.500F, -3.500F, -6.390F, 7.000F, 7.000F, 9.000F, new CubeDeformation(0.200F, 0.100F, -0.090F)),
            PartPose.offsetAndRotation(0.000F, -3.494F, 6.090F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(171, 19).addBox(-3.000F, -3.000F, -6.390F, 6.000F, 6.000F, 9.000F, new CubeDeformation(0.003F, -0.099F, -0.090F)),
            PartPose.offsetAndRotation(0.000F, -3.694F, 6.090F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(202, 19).addBox(-2.000F, -2.000F, -6.390F, 4.000F, 4.000F, 9.000F, new CubeDeformation(0.206F, 0.153F, -0.090F)),
            PartPose.offsetAndRotation(0.000F, -3.844F, 6.090F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(229, 19).addBox(-1.500F, -1.500F, -5.740F, 3.000F, 3.000F, 8.000F, new CubeDeformation(-0.091F, -0.096F, 0.060F)),
            PartPose.offsetAndRotation(0.000F, -3.894F, 5.590F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(0, 50).addBox(-0.500F, -1.000F, -10.000F, 1.000F, 2.000F, 14.000F, new CubeDeformation(0.012F, -0.144F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.850F, 1.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(31, 50).addBox(-0.500F, -1.000F, -5.800F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.015F, -0.143F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 1.656F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(50, 50).addBox(-0.500F, -1.000F, -5.800F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, -0.141F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, 0.856F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(69, 50).addBox(-0.500F, -1.000F, -5.800F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.000F, -0.150F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -0.044F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(88, 50).addBox(-0.500F, -1.000F, -5.800F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.003F, -0.149F, 0.200F)),
            PartPose.offsetAndRotation(0.000F, -0.944F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(107, 50).addBox(-0.500F, -1.000F, -5.650F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.006F, -0.147F, -0.150F)),
            PartPose.offsetAndRotation(0.000F, -1.744F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(126, 50).addBox(-0.500F, -2.500F, -2.900F, 1.000F, 5.000F, 4.000F, new CubeDeformation(0.059F, 0.005F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -3.594F, 10.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(137, 50).addBox(-0.500F, -1.500F, -1.450F, 1.000F, 3.000F, 2.000F, new CubeDeformation(0.012F, 0.206F, 0.050F)),
            PartPose.offsetAndRotation(0.000F, -3.594F, 12.000F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one smooth slow wave from head to tail; same strength all the time so it never twitches
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.08F - i * 0.8F) * (0.035F + i * 0.028F);
        }
    }
}
