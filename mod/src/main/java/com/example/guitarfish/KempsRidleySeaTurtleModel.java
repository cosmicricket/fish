package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class KempsRidleySeaTurtleModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, frontLeft, hindLeft, frontRight, hindRight;

    public KempsRidleySeaTurtleModel(ModelPart root) {
        this.root = root;
        this.frontLeft = root.getChild("body").getChild("frontLeft");
        this.hindLeft = root.getChild("body").getChild("hindLeft");
        this.frontRight = root.getChild("body").getChild("frontRight");
        this.hindRight = root.getChild("body").getChild("hindRight");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, 0.000F));
        PartDefinition frontLeft = body.addOrReplaceChild("frontLeft", CubeListBuilder.create(), PartPose.offset(7.000F, -1.500F, -6.000F));
        PartDefinition hindLeft = body.addOrReplaceChild("hindLeft", CubeListBuilder.create(), PartPose.offset(4.500F, -1.000F, 9.000F));
        PartDefinition frontRight = body.addOrReplaceChild("frontRight", CubeListBuilder.create(), PartPose.offset(-7.000F, -1.500F, -6.000F));
        PartDefinition hindRight = body.addOrReplaceChild("hindRight", CubeListBuilder.create(), PartPose.offset(-4.500F, -1.000F, 9.000F));
        body.addOrReplaceChild("q0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-9.500F, -3.000F, -10.000F, 19.000F, 6.000F, 20.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -5.000F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q1",
            CubeListBuilder.create().texOffs(79, 0).addBox(-5.500F, -1.000F, -9.000F, 11.000F, 2.000F, 18.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -1.000F, 0.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q2",
            CubeListBuilder.create().texOffs(138, 0).addBox(-3.000F, -2.500F, -3.000F, 6.000F, 5.000F, 6.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.500F, -13.000F, 0.0000F, -0.0000F, 0.0000F));
        frontLeft.addOrReplaceChild("q3",
            CubeListBuilder.create().texOffs(163, 0).addBox(-6.500F, -0.500F, -2.500F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.009F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(6.358F, 0.000F, -1.351F, 0.0000F, 0.2094F, 0.0000F));
        hindLeft.addOrReplaceChild("q4",
            CubeListBuilder.create().texOffs(200, 0).addBox(-2.000F, -0.500F, -5.000F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(1.040F, -0.100F, 4.891F, 0.0000F, 0.2094F, 0.0000F));
        body.addOrReplaceChild("q5",
            CubeListBuilder.create().texOffs(229, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.410F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(3.095F, -2.500F, -14.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q6",
            CubeListBuilder.create().texOffs(234, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(3.095F, -2.500F, -13.100F, 0.0000F, -0.0000F, 0.0000F));
        frontRight.addOrReplaceChild("q7",
            CubeListBuilder.create().texOffs(0, 27).addBox(-6.500F, -0.500F, -2.500F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-6.358F, 0.000F, -1.351F, -0.0000F, -0.2094F, 0.0000F));
        hindRight.addOrReplaceChild("q8",
            CubeListBuilder.create().texOffs(37, 27).addBox(-2.000F, -0.500F, -5.000F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(-1.040F, -0.100F, 4.891F, -0.0000F, -0.2094F, 0.0000F));
        body.addOrReplaceChild("q9",
            CubeListBuilder.create().texOffs(66, 27).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.419F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-3.095F, -2.500F, -14.100F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("q10",
            CubeListBuilder.create().texOffs(71, 27).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.416F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-3.095F, -2.500F, -13.100F, 0.0000F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float beat = Mth.sin(age * 0.11F);
        frontRight.yRot = beat * 0.28F;
        frontLeft.yRot = -beat * 0.28F;
        frontRight.zRot = Mth.cos(age * 0.11F) * 0.22F;
        frontLeft.zRot = -Mth.cos(age * 0.11F) * 0.22F;
        hindRight.yRot = Mth.sin(age * 0.11F - 1.2F) * 0.12F;
        hindLeft.yRot = -Mth.sin(age * 0.11F - 1.2F) * 0.12F;
    }
}
