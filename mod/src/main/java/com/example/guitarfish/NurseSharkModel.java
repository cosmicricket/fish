package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class NurseSharkModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2;

    public NurseSharkModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -8.852F, 11.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 9.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-5.000F, -2.000F, -1.000F, 10.000F, 4.000F, 2.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -6.852F, -26.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(25, 0).addBox(-6.500F, -2.500F, -2.500F, 13.000F, 5.000F, 5.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.352F, -22.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(62, 0).addBox(-7.000F, -4.000F, -4.000F, 14.000F, 8.000F, 8.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -7.852F, -16.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(107, 0).addBox(-6.000F, -5.000F, -6.500F, 12.000F, 10.000F, 13.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.852F, -5.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(158, 0).addBox(-4.500F, -4.000F, -5.000F, 9.000F, 8.000F, 10.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -8.852F, 6.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(0, 24).addBox(-6.000F, -1.000F, -4.000F, 12.000F, 2.000F, 8.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -9.452F, -21.600F, 0.3142F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(41, 24).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.347F, 0.001F, 0.000F)),
            PartPose.offsetAndRotation(6.600F, -8.352F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(46, 24).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.344F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(6.600F, -8.352F, -20.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(51, 24).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.431F, -0.196F, 0.000F)),
            PartPose.offsetAndRotation(6.560F, -5.952F, -22.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(64, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.088F, -0.194F, -0.100F)),
            PartPose.offsetAndRotation(3.200F, -3.952F, -26.400F, -0.3491F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(69, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.410F, -0.242F, -0.250F)),
            PartPose.offsetAndRotation(7.025F, -7.802F, -17.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(74, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.407F, 0.109F, -0.250F)),
            PartPose.offsetAndRotation(7.025F, -7.652F, -16.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(79, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.425F, -0.050F, -0.250F)),
            PartPose.offsetAndRotation(7.025F, -7.502F, -14.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(84, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.422F, -0.198F, -0.250F)),
            PartPose.offsetAndRotation(7.025F, -7.352F, -13.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(89, 24).addBox(-0.750F, -0.550F, -3.050F, 13.000F, 1.000F, 6.000F, new CubeDeformation(-0.244F, 0.153F, -0.250F)),
            PartPose.offsetAndRotation(5.500F, -5.052F, -7.500F, -0.2299F, -0.5136F, 0.4446F));
        body.addOrReplaceChild("p17",
            CubeListBuilder.create().texOffs(128, 24).addBox(-0.500F, -0.400F, -1.600F, 7.000F, 1.000F, 3.000F, new CubeDeformation(0.009F, 0.004F, 0.100F)),
            PartPose.offsetAndRotation(4.000F, -5.652F, 6.000F, -0.3077F, -0.5973F, 0.5143F));
        body.addOrReplaceChild("p18",
            CubeListBuilder.create().texOffs(149, 24).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.338F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-6.600F, -8.352F, -21.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p19",
            CubeListBuilder.create().texOffs(154, 24).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.335F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-6.600F, -8.352F, -20.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p20",
            CubeListBuilder.create().texOffs(159, 24).addBox(-0.500F, -0.500F, -2.500F, 1.000F, 1.000F, 5.000F, new CubeDeformation(-0.422F, -0.191F, 0.000F)),
            PartPose.offsetAndRotation(-6.560F, -5.952F, -22.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p21",
            CubeListBuilder.create().texOffs(172, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.100F, -0.200F, -0.100F)),
            PartPose.offsetAndRotation(-3.200F, -3.952F, -26.400F, -0.3491F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p22",
            CubeListBuilder.create().texOffs(177, 24).addBox(-0.500F, -2.000F, -0.500F, 1.000F, 4.000F, 1.000F, new CubeDeformation(-0.422F, -0.248F, -0.250F)),
            PartPose.offsetAndRotation(-7.025F, -7.802F, -17.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p23",
            CubeListBuilder.create().texOffs(182, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.419F, 0.103F, -0.250F)),
            PartPose.offsetAndRotation(-7.025F, -7.652F, -16.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p24",
            CubeListBuilder.create().texOffs(187, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.416F, -0.046F, -0.250F)),
            PartPose.offsetAndRotation(-7.025F, -7.502F, -14.750F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p25",
            CubeListBuilder.create().texOffs(192, 24).addBox(-0.500F, -1.500F, -0.500F, 1.000F, 3.000F, 1.000F, new CubeDeformation(-0.413F, -0.194F, -0.250F)),
            PartPose.offsetAndRotation(-7.025F, -7.352F, -13.250F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p26",
            CubeListBuilder.create().texOffs(197, 24).addBox(-12.250F, -0.550F, -3.050F, 13.000F, 1.000F, 6.000F, new CubeDeformation(-0.235F, 0.157F, -0.250F)),
            PartPose.offsetAndRotation(-5.500F, -5.052F, -7.500F, -0.2299F, 0.5136F, -0.4446F));
        body.addOrReplaceChild("p27",
            CubeListBuilder.create().texOffs(0, 35).addBox(-6.500F, -0.400F, -1.600F, 7.000F, 1.000F, 3.000F, new CubeDeformation(0.018F, 0.009F, 0.100F)),
            PartPose.offsetAndRotation(-4.000F, -5.652F, 6.000F, -0.3077F, 0.5973F, -0.5143F));
        body.addOrReplaceChild("p28",
            CubeListBuilder.create().texOffs(21, 35).addBox(-3.000F, -0.500F, -0.500F, 6.000F, 1.000F, 1.000F, new CubeDeformation(-0.200F, -0.150F, -0.350F)),
            PartPose.offsetAndRotation(-0.000F, -6.402F, -27.050F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p29",
            CubeListBuilder.create().texOffs(36, 35).addBox(-1.000F, -7.750F, -3.050F, 2.000F, 11.000F, 6.000F, new CubeDeformation(-0.197F, -0.248F, -0.250F)),
            PartPose.offsetAndRotation(-0.000F, -13.852F, 4.500F, -0.6283F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(197, 0).addBox(-3.000F, -3.000F, -4.500F, 6.000F, 6.000F, 9.000F, new CubeDeformation(0.015F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 0.000F, 4.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p30",
            CubeListBuilder.create().texOffs(53, 35).addBox(-0.500F, -6.000F, -2.100F, 1.000F, 8.000F, 4.000F, new CubeDeformation(0.206F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -3.000F, 4.500F, -0.6632F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p31",
            CubeListBuilder.create().texOffs(64, 35).addBox(-0.500F, -1.500F, -1.500F, 1.000F, 5.000F, 3.000F, new CubeDeformation(0.009F, 0.005F, 0.100F)),
            PartPose.offsetAndRotation(-0.000F, 1.500F, 8.000F, 0.7854F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(228, 0).addBox(-2.000F, -2.500F, -4.000F, 4.000F, 5.000F, 8.000F, new CubeDeformation(0.018F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -0.500F, 4.000F, 0.0000F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p32",
            CubeListBuilder.create().texOffs(73, 35).addBox(-1.000F, -3.000F, -1.000F, 2.000F, 5.000F, 16.000F, new CubeDeformation(-0.188F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, -1.000F, 7.000F, 0.3142F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p33",
            CubeListBuilder.create().texOffs(110, 35).addBox(-0.500F, -2.000F, -2.000F, 1.000F, 6.000F, 4.000F, new CubeDeformation(0.115F, 0.007F, 0.000F)),
            PartPose.offsetAndRotation(-0.000F, 1.000F, 10.000F, 0.6981F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.12F * power;
        tail2.yRot = Mth.sin(age * speed - 1.0F) * 0.192F * power;
    }
}
