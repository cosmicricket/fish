package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ElectricEelModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[10];

    public ElectricEelModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 10; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0.000F, -3.709F, -14.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 10.000F));
        PartDefinition seg8 = seg7.addOrReplaceChild("seg8", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition seg9 = seg8.addOrReplaceChild("seg9", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        PartDefinition seg10 = seg9.addOrReplaceChild("seg10", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 8.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -1.500F, -4.500F, 8.000F, 3.000F, 9.000F, new CubeDeformation(0.185F, 0.200F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -3.920F, -26.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(35, 0).addBox(-4.500F, -2.000F, -4.500F, 9.000F, 4.000F, 9.000F, new CubeDeformation(0.103F, 0.002F, 0.050F)),
            PartPose.offsetAndRotation(0.000F, -4.200F, -17.450F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(72, 0).addBox(-4.000F, -1.000F, -4.000F, 8.000F, 2.000F, 8.000F, new CubeDeformation(0.191F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.015F, -6.620F, -25.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(105, 0).addBox(-4.500F, -2.000F, -4.500F, 9.000F, 4.000F, 9.000F, new CubeDeformation(0.009F, 0.005F, 0.038F)),
            PartPose.offsetAndRotation(0.000F, -8.200F, -17.462F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(142, 0).addBox(-4.500F, -1.000F, -2.000F, 9.000F, 2.000F, 4.000F, new CubeDeformation(-0.188F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -8.400F, -24.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(169, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.325F, 0.157F, 0.150F)),
            PartPose.offsetAndRotation(4.490F, -6.870F, -26.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(174, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.322F, 0.159F, 0.150F)),
            PartPose.offsetAndRotation(4.490F, -6.870F, -25.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(179, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.340F, 0.150F, 0.150F)),
            PartPose.offsetAndRotation(-4.460F, -6.870F, -26.350F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(184, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.337F, 0.151F, 0.150F)),
            PartPose.offsetAndRotation(-4.460F, -6.870F, -25.050F, 0.0000F, -0.0000F, 0.0000F));
        seg1.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(189, 0).addBox(0.000F, -0.500F, -1.750F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.006F, -0.097F, 0.250F)),
            PartPose.offsetAndRotation(4.600F, 0.509F, 1.000F, -0.2299F, -0.5136F, 0.4446F));
        seg1.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(206, 0).addBox(-4.000F, -0.500F, -1.750F, 4.000F, 1.000F, 4.000F, new CubeDeformation(0.009F, -0.095F, 0.250F)),
            PartPose.offsetAndRotation(-4.600F, 0.509F, 1.000F, -0.2299F, 0.5136F, -0.4446F));
        seg1.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(0, 14).addBox(-4.500F, -4.500F, -6.000F, 9.000F, 9.000F, 12.000F, new CubeDeformation(0.112F, 0.006F, 0.100F)),
            PartPose.offsetAndRotation(0.000F, -2.991F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(43, 14).addBox(-4.500F, -4.500F, -6.000F, 9.000F, 9.000F, 12.000F, new CubeDeformation(0.015F, 0.008F, 0.076F)),
            PartPose.offsetAndRotation(0.000F, -2.991F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg2.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(86, 14).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 2.000F, 10.000F, new CubeDeformation(0.018F, 0.159F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, 2.559F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(109, 14).addBox(-4.000F, -4.000F, -6.000F, 8.000F, 8.000F, 12.000F, new CubeDeformation(0.200F, 0.200F, 0.004F)),
            PartPose.offsetAndRotation(0.000F, -3.091F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg3.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(150, 14).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 2.000F, 10.000F, new CubeDeformation(0.003F, 0.151F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, 2.159F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(173, 14).addBox(-4.000F, -4.000F, -6.000F, 8.000F, 8.000F, 12.000F, new CubeDeformation(-0.194F, -0.247F, -0.091F)),
            PartPose.offsetAndRotation(0.000F, -3.241F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg4.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(214, 14).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 2.000F, 10.000F, new CubeDeformation(0.009F, 0.154F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, 1.559F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(0, 36).addBox(-3.500F, -3.500F, -6.000F, 7.000F, 7.000F, 12.000F, new CubeDeformation(-0.188F, -0.244F, -0.211F)),
            PartPose.offsetAndRotation(0.000F, -3.441F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg5.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(39, 36).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 2.000F, 10.000F, new CubeDeformation(0.015F, 0.157F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, 0.859F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg6.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(62, 36).addBox(-2.500F, -2.500F, -5.500F, 5.000F, 5.000F, 11.000F, new CubeDeformation(0.218F, 0.209F, 0.146F)),
            PartPose.offsetAndRotation(0.000F, -3.591F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg6.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(95, 36).addBox(-0.500F, -1.000F, -5.000F, 1.000F, 2.000F, 10.000F, new CubeDeformation(0.000F, 0.150F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, 0.159F, 5.000F, 0.0000F, -0.0000F, 0.0000F));
        seg7.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(118, 36).addBox(-2.000F, -2.000F, -5.000F, 4.000F, 4.000F, 10.000F, new CubeDeformation(0.003F, 0.051F, -0.022F)),
            PartPose.offsetAndRotation(0.000F, -3.641F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg7.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(147, 36).addBox(-0.500F, -1.000F, -4.500F, 1.000F, 2.000F, 9.000F, new CubeDeformation(0.006F, 0.153F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, -0.541F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg8.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(168, 36).addBox(-1.500F, -1.500F, -5.000F, 3.000F, 3.000F, 10.000F, new CubeDeformation(-0.206F, -0.096F, -0.189F)),
            PartPose.offsetAndRotation(0.015F, -3.711F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg8.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(195, 36).addBox(-0.500F, -1.000F, -4.500F, 1.000F, 2.000F, 9.000F, new CubeDeformation(-0.003F, 0.156F, 0.120F)),
            PartPose.offsetAndRotation(0.015F, -1.261F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        seg9.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(216, 36).addBox(-1.000F, -1.000F, -4.000F, 2.000F, 2.000F, 8.000F, new CubeDeformation(-0.185F, 0.008F, 0.191F)),
            PartPose.offsetAndRotation(0.000F, -3.691F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg9.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(237, 36).addBox(-0.500F, -1.000F, -4.000F, 1.000F, 2.000F, 8.000F, new CubeDeformation(0.018F, 0.159F, 0.120F)),
            PartPose.offsetAndRotation(0.000F, -1.641F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        seg9.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(0, 56).addBox(-0.500F, -2.500F, -1.000F, 1.000F, 5.000F, 2.000F, new CubeDeformation(0.050F, 0.000F, 0.066F)),
            PartPose.offsetAndRotation(0.000F, -3.591F, 7.066F, 0.0000F, -0.0000F, 0.0000F));
        seg10.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(7, 56).addBox(-0.500F, -2.500F, -2.000F, 1.000F, 5.000F, 4.000F, new CubeDeformation(0.053F, 0.002F, 0.066F)),
            PartPose.offsetAndRotation(0.000F, -3.591F, 1.934F, 0.0000F, -0.0000F, 0.0000F));
        seg10.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(18, 56).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 3.000F, 3.000F, new CubeDeformation(0.006F, 0.203F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.591F, 5.500F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow wave that rolls down the whole body
        for (int i = 0; i < chain.length; i++) {
            chain[i].yRot = Mth.sin(age * 0.09F - i * 0.72F) * (0.17F + i * 0.012F);
        }
    }
}
