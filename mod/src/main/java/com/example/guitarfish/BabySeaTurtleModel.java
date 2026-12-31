package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class BabySeaTurtleModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, frontRight, frontLeft, hindRight, hindLeft;

    public BabySeaTurtleModel(ModelPart root) {
        this.root = root;
        this.frontRight = root.getChild("body").getChild("frontRight");
        this.frontLeft = root.getChild("body").getChild("frontLeft");
        this.hindRight = root.getChild("body").getChild("hindRight");
        this.hindLeft = root.getChild("body").getChild("hindLeft");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 0.000F));
        body.addOrReplaceChild("head",
            CubeListBuilder.create().texOffs(3, 0).addBox(-3.000F, -0.925F, -3.000F, 6.000F, 5.000F, 6.000F, new CubeDeformation(0.900F, 0.125F, 1.050F)),
            PartPose.offsetAndRotation(0.000F, 19.000F, -10.000F, 0.0000F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("shell",
            CubeListBuilder.create().texOffs(7, 37).addBox(-9.500F, 0.140F, -10.000F, 19.000F, 20.000F, 6.000F, new CubeDeformation(-0.950F, -2.200F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 11.000F, -10.000F, 1.5708F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("belly",
            CubeListBuilder.create().texOffs(31, 1).addBox(-5.500F, 0.360F, -13.000F, 11.000F, 18.000F, 3.000F, new CubeDeformation(-0.550F, -1.980F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 11.000F, -10.000F, 1.5708F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("hindRight",
            CubeListBuilder.create().texOffs(1, 23).addBox(-2.000F, 0.000F, -0.500F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.300F, 0.000F, -0.500F)),
            PartPose.offsetAndRotation(-3.150F, 22.000F, 5.960F, 0.0000F, -0.5585F, 0.0000F));
        body.addOrReplaceChild("hindLeft",
            CubeListBuilder.create().texOffs(1, 12).addBox(-2.000F, 0.000F, -0.500F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.300F, 0.000F, -0.500F)),
            PartPose.offsetAndRotation(3.150F, 22.000F, 5.960F, 0.0000F, 0.5585F, 0.0000F));
        body.addOrReplaceChild("frontRight",
            CubeListBuilder.create().texOffs(27, 30).addBox(-13.975F, 0.000F, -1.950F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.975F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(-4.500F, 21.000F, -5.200F, 0.0000F, -0.2793F, 0.0000F));
        body.addOrReplaceChild("frontLeft",
            CubeListBuilder.create().texOffs(27, 24).addBox(0.975F, 0.000F, -1.950F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.975F, 0.000F, 0.250F)),
            PartPose.offsetAndRotation(4.500F, 21.000F, -5.200F, 0.0000F, 0.2793F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float beat = Mth.sin(age * 0.11F);
        frontRight.yRot = -0.2793F + beat * 0.28F;
        frontLeft.yRot = 0.2793F - beat * 0.28F;
        frontRight.zRot = Mth.cos(age * 0.11F) * 0.22F;
        frontLeft.zRot = -Mth.cos(age * 0.11F) * 0.22F;
        hindRight.yRot = -0.5585F + Mth.sin(age * 0.11F - 1.2F) * 0.12F;
        hindLeft.yRot = 0.5585F - Mth.sin(age * 0.11F - 1.2F) * 0.12F;
    }
}
