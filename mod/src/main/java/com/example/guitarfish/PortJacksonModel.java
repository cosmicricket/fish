package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class PortJacksonModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, tail1, tail2, tail3;

    public PortJacksonModel(ModelPart root) {
        this.root = root;
        this.tail1 = root.getChild("body").getChild("tail1");
        this.tail2 = tail1.getChild("tail2");
        this.tail3 = tail2.getChild("tail3");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.000F, 24.000F, -0.752F));
        PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offset(0.000F, -5.257F, 1.000F));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.000F));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offset(0.000F, 0.000F, 3.000F));
        body.addOrReplaceChild("p0",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.000F, -2.000F, -0.500F, 4.000F, 4.000F, 1.000F, new CubeDeformation(0.000F, 0.000F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -2.757F, -9.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p1",
            CubeListBuilder.create().texOffs(11, 0).addBox(-3.000F, -2.500F, -2.500F, 6.000F, 5.000F, 5.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.257F, -6.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p2",
            CubeListBuilder.create().texOffs(34, 0).addBox(-2.500F, -2.500F, -2.500F, 5.000F, 5.000F, 5.000F, new CubeDeformation(0.006F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, -3.257F, -1.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p5",
            CubeListBuilder.create().texOffs(79, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(-0.185F, 0.008F, 0.000F)),
            PartPose.offsetAndRotation(2.400F, -6.257F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p6",
            CubeListBuilder.create().texOffs(90, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.407F, 0.009F, 0.000F)),
            PartPose.offsetAndRotation(3.075F, -4.257F, -7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p7",
            CubeListBuilder.create().texOffs(95, 0).addBox(-2.500F, -0.500F, -1.500F, 5.000F, 1.000F, 3.000F, new CubeDeformation(0.000F, -0.000F, 0.000F)),
            PartPose.offsetAndRotation(4.342F, -1.362F, -0.758F, -0.1728F, -0.5706F, 0.3126F));
        body.addOrReplaceChild("p9",
            CubeListBuilder.create().texOffs(123, 0).addBox(-1.000F, -0.500F, -1.500F, 2.000F, 1.000F, 3.000F, new CubeDeformation(-0.194F, 0.003F, 0.000F)),
            PartPose.offsetAndRotation(-2.400F, -6.257F, -7.000F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p10",
            CubeListBuilder.create().texOffs(134, 0).addBox(-0.500F, -0.500F, -0.500F, 1.000F, 1.000F, 1.000F, new CubeDeformation(-0.416F, 0.005F, 0.000F)),
            PartPose.offsetAndRotation(-3.075F, -4.257F, -7.500F, 0.0000F, -0.0000F, 0.0000F));
        body.addOrReplaceChild("p11",
            CubeListBuilder.create().texOffs(139, 0).addBox(-2.500F, -0.500F, -1.500F, 5.000F, 1.000F, 3.000F, new CubeDeformation(0.012F, 0.006F, -0.000F)),
            PartPose.offsetAndRotation(-4.342F, -1.362F, -0.758F, -0.1728F, 0.5706F, -0.3126F));
        body.addOrReplaceChild("p13",
            CubeListBuilder.create().texOffs(167, 0).addBox(-0.500F, -2.500F, -1.500F, 1.000F, 5.000F, 3.000F, new CubeDeformation(0.018F, -0.241F, -0.100F)),
            PartPose.offsetAndRotation(0.000F, -6.794F, -0.701F, -0.5934F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p3",
            CubeListBuilder.create().texOffs(55, 0).addBox(-1.500F, -2.000F, -1.500F, 3.000F, 4.000F, 3.000F, new CubeDeformation(0.009F, -0.245F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.250F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        tail1.addOrReplaceChild("p8",
            CubeListBuilder.create().texOffs(112, 0).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.003F, 0.002F, -0.000F)),
            PartPose.offsetAndRotation(2.529F, 3.570F, 2.047F, -0.1499F, -0.6125F, 0.2569F));
        tail1.addOrReplaceChild("p12",
            CubeListBuilder.create().texOffs(156, 0).addBox(-1.500F, -0.500F, -1.000F, 3.000F, 1.000F, 2.000F, new CubeDeformation(0.015F, 0.008F, -0.000F)),
            PartPose.offsetAndRotation(-2.529F, 3.570F, 2.047F, -0.1499F, 0.6125F, -0.2569F));
        tail1.addOrReplaceChild("p14",
            CubeListBuilder.create().texOffs(176, 0).addBox(-0.500F, -1.500F, -1.000F, 1.000F, 3.000F, 2.000F, new CubeDeformation(0.000F, -0.000F, -0.000F)),
            PartPose.offsetAndRotation(0.000F, -0.163F, 2.247F, -0.5934F, -0.0000F, 0.0000F));
        tail2.addOrReplaceChild("p4",
            CubeListBuilder.create().texOffs(68, 0).addBox(-1.000F, -1.000F, -1.500F, 2.000F, 2.000F, 3.000F, new CubeDeformation(0.012F, 0.006F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 2.500F, 1.500F, 0.0000F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p15",
            CubeListBuilder.create().texOffs(183, 0).addBox(-0.500F, -1.000F, -3.000F, 1.000F, 2.000F, 6.000F, new CubeDeformation(0.003F, 0.002F, 0.000F)),
            PartPose.offsetAndRotation(0.000F, 0.446F, 1.524F, 0.6632F, -0.0000F, 0.0000F));
        tail3.addOrReplaceChild("p16",
            CubeListBuilder.create().texOffs(198, 0).addBox(-0.500F, -1.000F, -2.000F, 1.000F, 2.000F, 4.000F, new CubeDeformation(0.006F, -0.247F, -0.250F)),
            PartPose.offsetAndRotation(0.000F, 3.657F, 0.889F, -0.5934F, -0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // the same easy tail swing as the wobbegong
        float speed = 0.15F;
        float power = 0.7F;
        tail1.yRot = Mth.sin(age * speed) * 0.1F * power;
        tail2.yRot = Mth.sin(age * speed - 0.8F) * 0.15F * power;
        tail3.yRot = Mth.sin(age * speed - 1.6F) * 0.22F * power;
    }
}
