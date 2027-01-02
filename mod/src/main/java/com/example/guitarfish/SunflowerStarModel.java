package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class SunflowerStarModel extends HierarchicalModel<Guitarfish> {
    private static final int ARMS = 11;
    private final ModelPart root;

    public SunflowerStarModel(ModelPart root) { this.root = root; }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("arm0", CubeListBuilder.create().texOffs(0, 0).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.025F)).texOffs(10, 0).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(22, 0).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(26, 0).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 24.000F, 0.0F, 0.0F, 0.1400F, 0.0F));
        root.addOrReplaceChild("arm1", CubeListBuilder.create().texOffs(30, 0).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.050F)).texOffs(40, 0).addBox(5.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(50, 0).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(54, 0).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.992F, 0.0F, 0.0F, 0.7112F, 0.0F));
        root.addOrReplaceChild("arm2", CubeListBuilder.create().texOffs(58, 0).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(68, 0).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(80, 0).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(84, 0).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.984F, 0.0F, 0.0F, 1.2824F, 0.0F));
        root.addOrReplaceChild("arm3", CubeListBuilder.create().texOffs(88, 0).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.050F)).texOffs(98, 0).addBox(5.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(108, 0).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(112, 0).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.976F, 0.0F, 0.0F, 1.8536F, 0.0F));
        root.addOrReplaceChild("arm4", CubeListBuilder.create().texOffs(116, 0).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(0, 3).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(12, 3).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(16, 3).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.968F, 0.0F, 0.0F, 2.4248F, 0.0F));
        root.addOrReplaceChild("arm5", CubeListBuilder.create().texOffs(20, 3).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.025F)).texOffs(30, 3).addBox(5.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(40, 3).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(44, 3).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.960F, 0.0F, 0.0F, 2.9960F, 0.0F));
        root.addOrReplaceChild("arm6", CubeListBuilder.create().texOffs(48, 3).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(58, 3).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(70, 3).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(74, 3).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.952F, 0.0F, 0.0F, 3.5672F, 0.0F));
        root.addOrReplaceChild("arm7", CubeListBuilder.create().texOffs(78, 3).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.025F)).texOffs(88, 3).addBox(5.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(98, 3).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(102, 3).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.944F, 0.0F, 0.0F, 4.1384F, 0.0F));
        root.addOrReplaceChild("arm8", CubeListBuilder.create().texOffs(106, 3).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.050F)).texOffs(116, 3).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(0, 6).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(4, 6).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.936F, 0.0F, 0.0F, 4.7096F, 0.0F));
        root.addOrReplaceChild("arm9", CubeListBuilder.create().texOffs(8, 6).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(18, 6).addBox(5.000F, -1.000F, -1.000F, 3, 1, 2).texOffs(28, 6).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(32, 6).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.928F, 0.0F, 0.0F, 5.2808F, 0.0F));
        root.addOrReplaceChild("arm10", CubeListBuilder.create().texOffs(36, 6).addBox(2.000F, -1.000F, -1.000F, 3, 1, 2, new CubeDeformation(0.025F)).texOffs(46, 6).addBox(5.000F, -1.000F, -1.000F, 4, 1, 2).texOffs(58, 6).addBox(3.500F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)).texOffs(62, 6).addBox(6.000F, -1.600F, -0.500F, 1, 1, 1,new CubeDeformation(-0.300F)),
            PartPose.offsetAndRotation(0.0F, 23.920F, 0.0F, 0.0F, 5.8520F, 0.0F));
        root.addOrReplaceChild("disc", CubeListBuilder.create().texOffs(66, 6).addBox(-3.000F, -2.000F, -2.000F, 6, 2, 4).texOffs(86, 6).addBox(-2.000F, -2.000F, -3.000F, 4, 2, 1).texOffs(96, 6).addBox(-2.000F, -2.000F, 2.000F, 4, 2, 1).texOffs(106, 6).addBox(-2.000F, -3.000F, -1.000F, 4, 1, 2), PartPose.offset(0.0F, 24.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // the arms feel about, very slowly
        for (int i = 0; i < ARMS; i++) {
            ModelPart arm = root.getChild("arm" + i);
            arm.resetPose();
            arm.yRot += Mth.sin(age * 0.03F + i * 2.1F) * 0.05F;
        }
    }
}
