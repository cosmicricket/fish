package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CongerEelModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[12];

    public CongerEelModel(ModelPart root) {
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
        PartDefinition seg1 = body.addOrReplaceChild("seg1", CubeListBuilder.create(), PartPose.offset(0F, 0F, -58.000F));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg8 = seg7.addOrReplaceChild("seg8", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg9 = seg8.addOrReplaceChild("seg9", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg10 = seg9.addOrReplaceChild("seg10", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg11 = seg10.addOrReplaceChild("seg11", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        PartDefinition seg12 = seg11.addOrReplaceChild("seg12", CubeListBuilder.create(), PartPose.offset(0F, 0F, 12.000F));
        body.addOrReplaceChild("b0", CubeListBuilder.create().texOffs(0, 0).addBox(-4.000F, -8.100F, -71.000F, 8F, 5F, 4F, new CubeDeformation(0F)), PartPose.ZERO);
        body.addOrReplaceChild("b1", CubeListBuilder.create().texOffs(24, 0).addBox(-3.000F, -3.100F, -70.000F, 6F, 3F, 3F, new CubeDeformation(-0.1F)), PartPose.ZERO);
        body.addOrReplaceChild("b2", CubeListBuilder.create().texOffs(42, 0).addBox(-4.500F, -9.100F, -67.000F, 9F, 6F, 9F, new CubeDeformation(0.15F)), PartPose.ZERO);
        body.addOrReplaceChild("b3", CubeListBuilder.create().texOffs(78, 0).addBox(-3.500F, -3.100F, -67.000F, 7F, 3F, 9F, new CubeDeformation(0.1F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b4", CubeListBuilder.create().texOffs(110, 0).addBox(-5.000F, -9.600F, -1.500F, 10F, 10F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b5", CubeListBuilder.create().texOffs(160, 0).addBox(-8.000F, -2.600F, 2.000F, 3F, 1F, 5F, new CubeDeformation(0F)), PartPose.ZERO);
        seg1.addOrReplaceChild("b6", CubeListBuilder.create().texOffs(176, 0).addBox(5.000F, -2.600F, 2.000F, 3F, 1F, 5F, new CubeDeformation(0F)), PartPose.ZERO);
        seg2.addOrReplaceChild("b7", CubeListBuilder.create().texOffs(192, 0).addBox(-5.000F, -9.600F, -1.500F, 10F, 10F, 15F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg3.addOrReplaceChild("b8", CubeListBuilder.create().texOffs(0, 25).addBox(-4.500F, -9.600F, -1.500F, 9F, 10F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg4.addOrReplaceChild("b9", CubeListBuilder.create().texOffs(48, 25).addBox(-4.500F, -9.600F, -1.500F, 9F, 10F, 15F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg4.addOrReplaceChild("b10", CubeListBuilder.create().texOffs(96, 25).addBox(-0.500F, 0.400F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg4.addOrReplaceChild("b11", CubeListBuilder.create().texOffs(122, 25).addBox(-0.500F, -11.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("b12", CubeListBuilder.create().texOffs(148, 25).addBox(-4.000F, -9.100F, -1.500F, 8F, 9F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("b13", CubeListBuilder.create().texOffs(194, 25).addBox(-0.500F, -0.100F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg5.addOrReplaceChild("b14", CubeListBuilder.create().texOffs(220, 25).addBox(-0.500F, -11.100F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg6.addOrReplaceChild("b15", CubeListBuilder.create().texOffs(0, 50).addBox(-4.000F, -9.100F, -1.500F, 8F, 9F, 15F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg6.addOrReplaceChild("b16", CubeListBuilder.create().texOffs(46, 50).addBox(-0.500F, -0.100F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg6.addOrReplaceChild("b17", CubeListBuilder.create().texOffs(72, 50).addBox(-0.500F, -11.100F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg7.addOrReplaceChild("b18", CubeListBuilder.create().texOffs(98, 50).addBox(-3.000F, -8.600F, -1.500F, 6F, 8F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg7.addOrReplaceChild("b19", CubeListBuilder.create().texOffs(140, 50).addBox(-0.500F, -0.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg7.addOrReplaceChild("b20", CubeListBuilder.create().texOffs(166, 50).addBox(-0.500F, -10.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg8.addOrReplaceChild("b21", CubeListBuilder.create().texOffs(192, 50).addBox(-3.000F, -8.600F, -1.500F, 6F, 8F, 15F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg8.addOrReplaceChild("b22", CubeListBuilder.create().texOffs(0, 74).addBox(-0.500F, -0.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg8.addOrReplaceChild("b23", CubeListBuilder.create().texOffs(26, 74).addBox(-0.500F, -10.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg9.addOrReplaceChild("b24", CubeListBuilder.create().texOffs(52, 74).addBox(-2.000F, -7.600F, -1.500F, 4F, 6F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg9.addOrReplaceChild("b25", CubeListBuilder.create().texOffs(90, 74).addBox(-0.500F, -1.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg9.addOrReplaceChild("b26", CubeListBuilder.create().texOffs(116, 74).addBox(-0.500F, -9.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg10.addOrReplaceChild("b27", CubeListBuilder.create().texOffs(142, 74).addBox(-2.000F, -7.600F, -1.500F, 4F, 6F, 15F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg10.addOrReplaceChild("b28", CubeListBuilder.create().texOffs(180, 74).addBox(-0.500F, -1.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg10.addOrReplaceChild("b29", CubeListBuilder.create().texOffs(206, 74).addBox(-0.500F, -9.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg11.addOrReplaceChild("b30", CubeListBuilder.create().texOffs(0, 95).addBox(-1.000F, -6.600F, -1.500F, 2F, 4F, 15F, new CubeDeformation(0.0F)), PartPose.ZERO);
        seg11.addOrReplaceChild("b31", CubeListBuilder.create().texOffs(34, 95).addBox(-0.500F, -2.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg11.addOrReplaceChild("b32", CubeListBuilder.create().texOffs(60, 95).addBox(-0.500F, -8.600F, 0.000F, 1F, 2F, 12F, new CubeDeformation(0F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b33", CubeListBuilder.create().texOffs(86, 95).addBox(-1.000F, -6.600F, -1.500F, 2F, 4F, 18F, new CubeDeformation(0.04F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b34", CubeListBuilder.create().texOffs(126, 95).addBox(-0.500F, -2.600F, 0.000F, 1F, 2F, 15F, new CubeDeformation(0F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b35", CubeListBuilder.create().texOffs(158, 95).addBox(-0.500F, -8.600F, 0.000F, 1F, 2F, 15F, new CubeDeformation(0F)), PartPose.ZERO);
        seg12.addOrReplaceChild("b36", CubeListBuilder.create().texOffs(190, 95).addBox(-0.500F, -7.100F, 15.000F, 1F, 5F, 4F, new CubeDeformation(0F)), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // one smooth wave from snout to tail: the head sways a little, the swing grows toward the tail
        float prev = 0F;
        for (int i = 0; i <= chain.length; i++) {
            float heading = Mth.sin(age * 0.08F - i * 0.62F) * (0.16F + i * 0.039F);
            if (i == 0) {
                ModelPart body = root.getChild("body");
                body.yRot = heading;                       // turns about the neck, not the middle
                body.x = 58.0F * Mth.sin(heading);
                body.z = -58.0F * (1F - Mth.cos(heading));
            } else {
                chain[i - 1].yRot = heading - prev;
            }
            prev = heading;
        }
    }
}
