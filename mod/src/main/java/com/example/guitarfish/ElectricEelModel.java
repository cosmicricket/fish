package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ElectricEelModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[12];

    public ElectricEelModel(ModelPart root) {
        this.root = root;
        ModelPart part = root.getChild("body");
        for (int i = 0; i < 12; i++) {
            part = part.getChild("seg" + (i + 1));
            chain[i] = part;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0F, 21F, 0F));
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0F, 0F, -18.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg8 = seg7.addOrReplaceChild("seg8", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg9 = seg8.addOrReplaceChild("seg9", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg10 = seg9.addOrReplaceChild("seg10", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg11 = seg10.addOrReplaceChild("seg11", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        PartDefinition seg12 = seg11.addOrReplaceChild("seg12", CubeListBuilder.create(), PartPose.offset(0F, 0F, 8.000F));
        body.addOrReplaceChild("b0", CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -8.000F, -31.000F, 8F, 5F, 4F, new CubeDeformation(0F)), PartPose.ZERO);
        body.addOrReplaceChild("b1", CubeListBuilder.create().texOffs(24, 0).addBox(-3.000F, -3.000F, -30.000F, 6F, 3F, 3F, new CubeDeformation(-0.1F)), PartPose.ZERO);
        body.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(42, 0).addBox(-4.500F, -9.000F, -27.000F, 9F, 6F, 9F, new CubeDeformation(0.15F)), PartPose.ZERO);
        body.addOrReplaceChild("b3", CubeListBuilder.create().texOffs(78, 0).addBox(-3.500F, -3.000F, -27.000F, 7F, 3F, 9F, new CubeDeformation(0.1F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b4", CubeListBuilder.create().texOffs(110, 0).addBox(-5.000F, -9.500F, -1.500F, 10F, 10F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b5", CubeListBuilder.create().texOffs(152, 0).addBox(-0.500F, 0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b6", CubeListBuilder.create().texOffs(170, 0).addBox(-8.000F, -2.500F, 2.000F, 3F, 1F, 5F, new CubeDeformation(0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b7", CubeListBuilder.create().texOffs(186, 0).addBox(5.000F, -2.500F, 2.000F, 3F, 1F, 5F, new CubeDeformation(0F)), PartPose.ZERO);
        seg2.addOrReplaceChild("b8", CubeListBuilder.create().texOffs(202, 0).addBox(-5.000F, -9.500F, -1.500F, 10F, 10F, 11F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg2.addOrReplaceChild("b9", CubeListBuilder.create().texOffs(0, 21).addBox(-0.500F, 0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg3.addOrReplaceChild("b10", CubeListBuilder.create().texOffs(18, 21).addBox(-4.500F, -9.500F, -1.500F, 9F, 10F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg3.addOrReplaceChild("b11", CubeListBuilder.create().texOffs(58, 21).addBox(-0.500F, 0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg4.addOrReplaceChild("b12", CubeListBuilder.create().texOffs(76, 21).addBox(-4.500F, -9.500F, -1.500F, 9F, 10F, 11F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg4.addOrReplaceChild("b13", CubeListBuilder.create().texOffs(116, 21).addBox(-0.500F, 0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("b14", CubeListBuilder.create().texOffs(134, 21).addBox(-4.000F, -9.000F, -1.500F, 8F, 9F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("b15", CubeListBuilder.create().texOffs(172, 21).addBox(-0.500F, -0.000F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg6.addOrReplaceChild("b16", CubeListBuilder.create().texOffs(190, 21).addBox(-4.000F, -9.000F, -1.500F, 8F, 9F, 11F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg6.addOrReplaceChild("b17", CubeListBuilder.create().texOffs(228, 21).addBox(-0.500F, -0.000F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg7.addOrReplaceChild("b18", CubeListBuilder.create().texOffs(0, 42).addBox(-3.000F, -8.500F, -1.500F, 6F, 8F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg7.addOrReplaceChild("b19", CubeListBuilder.create().texOffs(34, 42).addBox(-0.500F, -0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg8.addOrReplaceChild("b20", CubeListBuilder.create().texOffs(52, 42).addBox(-3.000F, -8.500F, -1.500F, 6F, 8F, 11F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg8.addOrReplaceChild("b21", CubeListBuilder.create().texOffs(86, 42).addBox(-0.500F, -0.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg9.addOrReplaceChild("b22", CubeListBuilder.create().texOffs(104, 42).addBox(-2.000F, -7.500F, -1.500F, 4F, 6F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg9.addOrReplaceChild("b23", CubeListBuilder.create().texOffs(134, 42).addBox(-0.500F, -1.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg10.addOrReplaceChild("b24", CubeListBuilder.create().texOffs(152, 42).addBox(-2.000F, -7.500F, -1.500F, 4F, 6F, 11F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg10.addOrReplaceChild("b25", CubeListBuilder.create().texOffs(182, 42).addBox(-0.500F, -1.500F, 0.000F, 1F, 3F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg11.addOrReplaceChild("b26", CubeListBuilder.create().texOffs(200, 42).addBox(-1.000F, -6.500F, -1.500F, 2F, 4F, 11F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg11.addOrReplaceChild("b27", CubeListBuilder.create().texOffs(226, 42).addBox(-0.500F, -2.500F, 0.000F, 1F, 2F, 8F, new CubeDeformation(0F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b28", CubeListBuilder.create().texOffs(0, 61).addBox(-1.000F, -6.500F, -1.500F, 2F, 4F, 12F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b29", CubeListBuilder.create().texOffs(28, 61).addBox(-0.500F, -2.500F, 0.000F, 1F, 2F, 9F, new CubeDeformation(0F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b30", CubeListBuilder.create().texOffs(48, 61).addBox(-0.500F, -7.000F, 9.000F, 1F, 5F, 4F, new CubeDeformation(0F)), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one smooth wave from snout to tail: the head sways a little, the swing grows toward the tail
        float prev = 0F;
        for (int i = 0; i <= chain.length; i++) {
            float heading = Mth.sin(age * 0.09F - i * 0.52F) * (0.16F + i * 0.039F);
            if (i == 0) {
                ModelPart body = root.getChild("body");
                body.yRot = heading;                       // turns about the neck, not the middle
                body.x = 18.0F * Mth.sin(heading);
                body.z = -18.0F * (1F - Mth.cos(heading));
            } else {
                chain[i - 1].yRot = heading - prev;
            }
            prev = heading;
        }
    }
}
