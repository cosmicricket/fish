package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class LeatherbackSeaTurtleModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, frontRight, frontLeft, hindRight, hindLeft;

    public LeatherbackSeaTurtleModel(ModelPart root) {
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
            CubeListBuilder.create().texOffs(3, 0).addBox(-3.000F, -1.000F, -3.000F, 6.000F, 5.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 19.000F, -10.000F, 0.0000F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("shell",
            CubeListBuilder.create().texOffs(7, 37).addBox(-9.500F, 3.000F, -10.000F, 19.000F, 20.000F, 6.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 11.000F, -10.000F, 1.5708F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("belly",
            CubeListBuilder.create().texOffs(31, 1).addBox(-5.500F, 3.000F, -13.000F, 11.000F, 18.000F, 3.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 11.000F, -10.000F, 1.5708F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("hindRight",
            CubeListBuilder.create().texOffs(1, 23).addBox(-2.000F, 0.000F, 0.000F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-3.500F, 22.000F, 11.000F, 0.0000F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("hindLeft",
            CubeListBuilder.create().texOffs(1, 12).addBox(-2.000F, 0.000F, 0.000F, 4.000F, 1.000F, 10.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(3.500F, 22.000F, 11.000F, 0.0000F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("frontRight",
            CubeListBuilder.create().texOffs(27, 30).addBox(-13.000F, 0.000F, -2.000F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(-5.000F, 21.000F, -4.000F, 0.0000F, 0.0000F, 0.0000F));
        body.addOrReplaceChild("frontLeft",
            CubeListBuilder.create().texOffs(27, 24).addBox(0.000F, 0.000F, -2.000F, 13.000F, 1.000F, 5.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(5.000F, 21.000F, -4.000F, 0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        float beat = Mth.sin(age * 0.11F);
        frontRight.yRot = 0.0000F + beat * 0.28F;
        frontLeft.yRot = 0.0000F - beat * 0.28F;
        frontRight.zRot = Mth.cos(age * 0.11F) * 0.22F;
        frontLeft.zRot = -Mth.cos(age * 0.11F) * 0.22F;
        hindRight.yRot = 0.0000F + Mth.sin(age * 0.11F - 1.2F) * 0.12F;
        hindLeft.yRot = 0.0000F - Mth.sin(age * 0.11F - 1.2F) * 0.12F;
    }
}
