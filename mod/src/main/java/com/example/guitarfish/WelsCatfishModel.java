package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class WelsCatfishModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[5];

    public WelsCatfishModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -7.047F, -2.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 16.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 11.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-7.500F, -5.000F, -4.000F, 15.000F, 10.000F, 8.000F, new CubeDeformation(0.100F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -9.546F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(47, 0).addBox(-9.000F, -6.500F, -10.000F, 18.000F, 13.000F, 20.000F, new CubeDeformation(0.003F, 0.101F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -10.146F, -12.000F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(124, 0).addBox(-7.500F, -6.000F, -6.500F, 15.000F, 12.000F, 13.000F, new CubeDeformation(-0.094F, 0.103F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.399F, 6.500F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(181, 0).addBox(-5.500F, -5.000F, -1.500F, 11.000F, 10.000F, 3.000F, new CubeDeformation(0.109F, 0.104F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.599F, 14.500F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(210, 0).addBox(-5.500F, -5.000F, -4.000F, 11.000F, 10.000F, 8.000F, new CubeDeformation(0.112F, 0.106F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.599F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(0, 34).addBox(-4.000F, -4.000F, -1.500F, 8.000F, 8.000F, 3.000F, new CubeDeformation(-0.185F, -0.093F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.999F, 9.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(23, 34).addBox(-4.000F, -4.000F, -3.500F, 8.000F, 8.000F, 7.000F, new CubeDeformation(-0.182F, -0.091F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.999F, 3.500F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(54, 34).addBox(-2.500F, -3.000F, -1.500F, 5.000F, 6.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 8.500F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(71, 34).addBox(-2.500F, -3.000F, -3.000F, 5.000F, 6.000F, 6.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 3.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(94, 34).addBox(-1.500F, -2.000F, -1.000F, 3.000F, 4.000F, 2.000F, new CubeDeformation(0.106F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 7.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(105, 34).addBox(-1.500F, -2.000F, -2.500F, 3.000F, 4.000F, 5.000F, new CubeDeformation(0.109F, 0.205F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -4.099F, 2.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(178, 34).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(7.695F, -8.046F, -26.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(0, 50).addBox(0.000F, -0.750F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.003F, -0.248F, 0.100F)),
            PartPose.offsetAndRotation(9.000F, -6.346F, -15.000F, -0.2299F, -0.5136F, 0.4446F));
        seg1.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(23, 50).addBox(0.000F, -0.750F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.006F, -0.247F, -0.100F)),
            PartPose.offsetAndRotation(6.800F, 1.501F, 8.000F, -0.3368F, -0.5198F, 0.6139F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(38, 50).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.416F, 0.004F, 0.000F)),
            PartPose.offsetAndRotation(-7.695F, -8.046F, -26.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(99, 50).addBox(-7.000F, -0.750F, -2.000F, 7.000F, 1.000F, 4.000F, new CubeDeformation(0.015F, -0.242F, 0.100F)),
            PartPose.offsetAndRotation(-9.000F, -6.346F, -15.000F, -0.2299F, 0.5136F, -0.4446F));
        seg1.addOrReplaceChild("p34",
            CubeListBuilder.create().texOffs(122, 50).addBox(-4.000F, -0.750F, -1.500F, 4.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, -0.241F, -0.100F)),
            PartPose.offsetAndRotation(-6.800F, 1.501F, 8.000F, -0.3368F, 0.5198F, -0.6139F));
        seg1.addOrReplaceChild("d0", CubeListBuilder.create().texOffs(0, 200).addBox(-0.400F, -11.500F, 1.000F, 1F, 2F, 4F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("f10", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, 2.100F, 0.000F, 1F, 2F, 13F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("f11", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, 0.900F, 13.000F, 1F, 2F, 3F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg2.addOrReplaceChild("f12", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, 0.900F, 0.000F, 1F, 2F, 8F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg2.addOrReplaceChild("f13", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -0.700F, 8.000F, 1F, 2F, 3F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg3.addOrReplaceChild("f14", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -0.700F, 0.000F, 1F, 2F, 7F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg3.addOrReplaceChild("f15", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -1.700F, 7.000F, 1F, 2F, 3F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg4.addOrReplaceChild("f16", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -1.700F, 0.000F, 1F, 2F, 6F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg4.addOrReplaceChild("f17", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -2.500F, 6.000F, 1F, 2F, 2F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("f18", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -2.500F, 0.000F, 1F, 2F, 5F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("f9", CubeListBuilder.create().texOffs(48, 200).addBox(-0.5F, -6.600F, 4.000F, 1F, 5F, 3F, new CubeDeformation(-0.1F, 0F, 0F)), PartPose.ZERO);
        body.addOrReplaceChild("w0", CubeListBuilder.create().texOffs(16, 200).addBox(-2.081F, -0.5F, -0.5F, 4.162F, 1F, 1F, new CubeDeformation(-0.120F, -0.12F, -0.12F)), PartPose.offsetAndRotation(8.800F, -6.750F, -23.900F, 0F, -0.6657F, 0.0357F));
        body.addOrReplaceChild("w1", CubeListBuilder.create().texOffs(16, 200).addBox(-1.932F, -0.5F, -0.5F, 3.863F, 1F, 1F, new CubeDeformation(-0.121F, -0.12F, -0.12F)), PartPose.offsetAndRotation(10.300F, -5.150F, -22.300F, 0F, -0.3114F, 1.5064F));
        body.addOrReplaceChild("w2", CubeListBuilder.create().texOffs(16, 200).addBox(-2.295F, -0.5F, -0.5F, 4.590F, 1F, 1F, new CubeDeformation(-0.122F, -0.12F, -0.12F)), PartPose.offsetAndRotation(11.700F, -3.400F, -20.300F, 0F, -0.8509F, 0.1526F));
        body.addOrReplaceChild("w3", CubeListBuilder.create().texOffs(16, 200).addBox(-1.078F, -0.5F, -0.5F, 2.156F, 1F, 1F, new CubeDeformation(-0.123F, -0.12F, -0.12F)), PartPose.offsetAndRotation(13.050F, -3.950F, -18.600F, 0F, -0.2601F, -1.5042F));
        body.addOrReplaceChild("w4", CubeListBuilder.create().texOffs(16, 200).addBox(-2.360F, -0.5F, -0.5F, 4.719F, 1F, 1F, new CubeDeformation(-0.124F, -0.12F, -0.12F)), PartPose.offsetAndRotation(8.500F, -4.050F, -24.100F, 0F, -0.5634F, 0.8871F));
        body.addOrReplaceChild("w5", CubeListBuilder.create().texOffs(16, 200).addBox(-1.271F, -0.5F, -0.5F, 2.542F, 1F, 1F, new CubeDeformation(-0.125F, -0.12F, -0.12F)), PartPose.offsetAndRotation(9.200F, -2.050F, -22.400F, 0F, -0.6662F, 2.1225F));
        body.addOrReplaceChild("w6", CubeListBuilder.create().texOffs(16, 200).addBox(-1.787F, -0.5F, -0.5F, 3.573F, 1F, 1F, new CubeDeformation(-0.126F, -0.12F, -0.12F)), PartPose.offsetAndRotation(9.600F, -0.800F, -20.700F, 0F, -0.8330F, 0.6435F));
        body.addOrReplaceChild("w7", CubeListBuilder.create().texOffs(16, 200).addBox(-2.081F, -0.5F, -0.5F, 4.162F, 1F, 1F, new CubeDeformation(-0.127F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-8.800F, -6.750F, -23.900F, 0F, -0.6657F, 3.1059F));
        body.addOrReplaceChild("w8", CubeListBuilder.create().texOffs(16, 200).addBox(-1.932F, -0.5F, -0.5F, 3.863F, 1F, 1F, new CubeDeformation(-0.128F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-10.300F, -5.150F, -22.300F, 0F, -0.3114F, 1.6352F));
        body.addOrReplaceChild("w9", CubeListBuilder.create().texOffs(16, 200).addBox(-2.295F, -0.5F, -0.5F, 4.590F, 1F, 1F, new CubeDeformation(-0.129F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-11.700F, -3.400F, -20.300F, 0F, -0.8509F, 2.9889F));
        body.addOrReplaceChild("w10", CubeListBuilder.create().texOffs(16, 200).addBox(-1.078F, -0.5F, -0.5F, 2.156F, 1F, 1F, new CubeDeformation(-0.130F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-13.050F, -3.950F, -18.600F, 0F, -0.2601F, -1.6374F));
        body.addOrReplaceChild("w11", CubeListBuilder.create().texOffs(16, 200).addBox(-2.360F, -0.5F, -0.5F, 4.719F, 1F, 1F, new CubeDeformation(-0.131F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-8.500F, -4.050F, -24.100F, 0F, -0.5634F, 2.2545F));
        body.addOrReplaceChild("w12", CubeListBuilder.create().texOffs(16, 200).addBox(-1.271F, -0.5F, -0.5F, 2.542F, 1F, 1F, new CubeDeformation(-0.132F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-9.200F, -2.050F, -22.400F, 0F, -0.6662F, 1.0191F));
        body.addOrReplaceChild("w13", CubeListBuilder.create().texOffs(16, 200).addBox(-1.787F, -0.5F, -0.5F, 3.573F, 1F, 1F, new CubeDeformation(-0.133F, -0.12F, -0.12F)), PartPose.offsetAndRotation(-9.600F, -0.800F, -20.700F, 0F, -0.8330F, 2.4981F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave running back to the tail
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.09F - i * 0.85F) * (0.04F + i * 0.03F);
        }
    }
}
