package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WhalefishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[1];

    public WhalefishModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -10.901F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.000F, -2.500F, -1.000F, 6.000F, 5.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.897F, -18.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(17, 0).addBox(-4.000F, -4.000F, -2.000F, 8.000F, 8.000F, 4.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.397F, -15.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(42, 0).addBox(-4.500F, -5.000F, -3.000F, 9.000F, 10.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.397F, -10.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(73, 0).addBox(-4.000F, -5.000F, -4.500F, 8.000F, 10.000F, 9.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.397F, -2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(108, 0).addBox(-3.500F, -4.000F, -3.000F, 7.000F, 8.000F, 6.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.397F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(135, 0).addBox(-2.500F, -3.000F, -3.000F, 5.000F, 6.000F, 6.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(158, 0).addBox(-1.500F, -2.000F, -3.000F, 3.000F, 4.000F, 6.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 9.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(177, 0).addBox(-1.000F, -1.500F, -1.500F, 2.000F, 3.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 13.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(188, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.427F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(4.590F, -11.897F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(193, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.424F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(4.590F, -11.897F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.480F, -0.450F, -5.000F, 1.000F, 1.000F, 10.000F, new CubeDeformation(-0.421F, -0.146F, 0.000F)),
            PartPose.offsetAndRotation(4.600F, -8.397F, -13.000F, -0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(221, 0).addBox(-0.480F, -0.500F, -4.500F, 1.000F, 1.000F, 9.000F, new CubeDeformation(-0.418F, -0.094F, 0.000F)),
            PartPose.offsetAndRotation(4.600F, -7.297F, -13.100F, -0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(242, 0).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.415F, 0.008F, -0.150F)),
            PartPose.offsetAndRotation(4.620F, -9.897F, -7.050F, 0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(247, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.412F, -0.141F, -0.150F)),
            PartPose.offsetAndRotation(4.120F, -13.347F, -4.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(0, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.430F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(4.120F, -13.347F, -2.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(5, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.427F, -0.149F, -0.150F)),
            PartPose.offsetAndRotation(4.120F, -13.347F, -0.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(10, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.424F, -0.147F, -0.150F)),
            PartPose.offsetAndRotation(4.120F, -13.347F, 1.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(15, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.421F, -0.146F, -0.150F)),
            PartPose.offsetAndRotation(3.620F, -13.347F, 3.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(20, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.418F, -0.144F, -0.150F)),
            PartPose.offsetAndRotation(3.620F, -13.347F, 5.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(25, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.415F, -0.143F, -0.150F)),
            PartPose.offsetAndRotation(3.620F, -13.347F, 7.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(30, 20).addBox(-0.300F, -0.400F, -1.000F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(4.100F, -7.397F, -5.000F, -0.2795F, -0.6485F, 0.4436F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(45, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.430F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-4.590F, -11.897F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(50, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.427F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(-4.590F, -11.897F, -11.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(55, 20).addBox(-0.520F, -0.450F, -5.000F, 1.000F, 1.000F, 10.000F, new CubeDeformation(-0.424F, -0.147F, 0.000F)),
            PartPose.offsetAndRotation(-4.600F, -8.397F, -13.000F, -0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(78, 20).addBox(-0.520F, -0.500F, -4.500F, 1.000F, 1.000F, 9.000F, new CubeDeformation(-0.421F, -0.095F, 0.000F)),
            PartPose.offsetAndRotation(-4.600F, -7.297F, -13.100F, -0.3840F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(99, 20).addBox(-0.500F, -4.000F, -0.500F, 1.000F, 8.000F, 1.000F, new CubeDeformation(-0.418F, 0.006F, -0.150F)),
            PartPose.offsetAndRotation(-4.620F, -9.897F, -7.050F, 0.2094F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(104, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.415F, -0.143F, -0.150F)),
            PartPose.offsetAndRotation(-4.120F, -13.347F, -4.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(109, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.412F, -0.141F, -0.150F)),
            PartPose.offsetAndRotation(-4.120F, -13.347F, -2.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(114, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.430F, -0.150F, -0.150F)),
            PartPose.offsetAndRotation(-4.120F, -13.347F, -0.650F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(119, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.427F, -0.149F, -0.150F)),
            PartPose.offsetAndRotation(-4.120F, -13.347F, 1.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(124, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.424F, -0.147F, -0.150F)),
            PartPose.offsetAndRotation(-3.620F, -13.347F, 3.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(129, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.421F, -0.146F, -0.150F)),
            PartPose.offsetAndRotation(-3.620F, -13.347F, 5.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(134, 20).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.418F, -0.144F, -0.150F)),
            PartPose.offsetAndRotation(-3.620F, -13.347F, 7.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(139, 20).addBox(-3.700F, -0.400F, -1.000F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.015F, -0.092F, 0.000F)),
            PartPose.offsetAndRotation(-4.100F, -7.397F, -5.000F, -0.2795F, 0.6485F, -0.4436F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(154, 20).addBox(-0.500F, -5.250F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(-0.042F, -0.241F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.996F, 3.000F, -0.1396F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p35",
            CubeListBuilder.create().texOffs(165, 20).addBox(-0.500F, -6.500F, -2.000F, 1.000F, 7.000F, 4.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.996F, 5.500F, -0.5236F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p36",
            CubeListBuilder.create().texOffs(176, 20).addBox(-0.500F, -4.500F, -2.000F, 1.000F, 5.000F, 4.000F, new CubeDeformation(-0.097F, 0.002F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, -1.996F, 8.250F, -0.8378F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p37",
            CubeListBuilder.create().texOffs(187, 20).addBox(-0.500F, -2.750F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(-0.054F, -0.247F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 6.004F, 3.000F, 0.1396F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p38",
            CubeListBuilder.create().texOffs(198, 20).addBox(-0.500F, -2.500F, -2.000F, 1.000F, 7.000F, 4.000F, new CubeDeformation(-0.091F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 6.004F, 5.500F, 0.5236F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p39",
            CubeListBuilder.create().texOffs(209, 20).addBox(-0.500F, -2.500F, -2.000F, 1.000F, 5.000F, 4.000F, new CubeDeformation(-0.088F, 0.006F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 6.004F, 8.250F, 0.8378F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p40",
            CubeListBuilder.create().texOffs(220, 20).addBox(-0.500F, -1.500F, -3.500F, 1.000F, 3.000F, 7.000F, new CubeDeformation(0.015F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 17.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p41",
            CubeListBuilder.create().texOffs(237, 20).addBox(-0.500F, -3.000F, 0.000F, 1.000F, 3.000F, 7.000F, new CubeDeformation(-0.032F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 14.500F, 0.4538F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p42",
            CubeListBuilder.create().texOffs(0, 32).addBox(-0.500F, 0.000F, 0.000F, 1.000F, 3.000F, 7.000F, new CubeDeformation(-0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.504F, 14.500F, -0.4538F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a steady easy swim from the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.11F - i * 0.8F) * (0.15F + i * 0.0F);
        }
    }
}
