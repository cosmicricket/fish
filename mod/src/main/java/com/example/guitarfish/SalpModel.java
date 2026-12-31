package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

public class SalpModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;
    private final ModelPart[] chain = new ModelPart[3];

    public SalpModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.root = root;
        for (int i = 0; i < 3; i++) chain[i] = root.getChild("g" + i);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition g0 = root.addOrReplaceChild("g0", CubeListBuilder.create(), PartPose.ZERO);
        fill0_0(g0);
        PartDefinition g1 = root.addOrReplaceChild("g1", CubeListBuilder.create(), PartPose.ZERO);
        fill1_0(g1);
        PartDefinition g2 = root.addOrReplaceChild("g2", CubeListBuilder.create(), PartPose.ZERO);
        fill2_0(g2);
        return LayerDefinition.create(mesh, 256, 256);
    }

    private static void add(PartDefinition p, String name, int u, int v, float x, float y, float z, int w, int h, int d,
            float gx, float gy, float gz, float px, float py, float pz, float rx, float ry, float rz) {
        p.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, w, h, d, new CubeDeformation(gx, gy, gz)),
                PartPose.offsetAndRotation(px, py, pz, rx, ry, rz));
    }

    private static void fill0_0(PartDefinition p) {
        add(p, "q1", 60, 0, -3.0F, -3.0F, -1.0F, 6, 6, 2, 0.000F, -0.250F, 0.000F, 0.00F, 20.50F, -7.00F, 0.000F, -0.000F, 0.000F);
        add(p, "q3", 128, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 24.00F, -3.60F, 0.000F, -0.000F, 0.000F);
        add(p, "q4", 146, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 17.00F, -3.60F, 0.000F, -0.000F, 0.000F);
        add(p, "q5", 92, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, 4.00F, 20.50F, -3.60F, 0.000F, -0.000F, 0.000F);
        add(p, "q6", 96, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, -4.00F, 20.50F, -3.60F, 0.000F, -0.000F, 0.000F);
        add(p, "q17", 236, 0, -0.5F, -0.5F, -0.5F, 1, 1, 1, 0.000F, 0.000F, -0.200F, 1.90F, 18.50F, -6.90F, 0.000F, -0.000F, 0.000F);
        add(p, "q18", 236, 0, -0.5F, -0.5F, -0.5F, 1, 1, 1, 0.000F, 0.000F, -0.200F, -1.90F, 18.50F, -6.90F, 0.000F, -0.000F, 0.000F);
    }

    private static void fill1_0(PartDefinition p) {
        add(p, "q0", 0, 0, -4.0F, -3.5F, -6.0F, 8, 7, 12, 0.000F, 0.000F, 0.000F, 0.00F, 20.50F, 0.00F, 0.000F, -0.000F, 0.000F);
        add(p, "q7", 164, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 24.00F, 0.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q8", 182, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 17.00F, 0.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q9", 100, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, 4.00F, 20.50F, 0.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q10", 104, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, -4.00F, 20.50F, 0.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q16", 40, 0, -0.5F, -0.5F, -4.5F, 1, 1, 9, 0.000F, 0.000F, 0.000F, 0.00F, 18.70F, -0.50F, 0.000F, -0.000F, 0.000F);
    }

    private static void fill2_0(PartDefinition p) {
        add(p, "q2", 76, 0, -3.0F, -3.0F, -1.0F, 6, 6, 2, 0.000F, -0.250F, 0.000F, 0.00F, 20.50F, 7.00F, 0.000F, -0.000F, 0.000F);
        add(p, "q11", 200, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 24.00F, 4.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q12", 218, 0, -4.0F, -0.5F, -0.5F, 8, 1, 1, 0.150F, -0.350F, -0.100F, 0.00F, 17.00F, 4.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q13", 108, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, 4.00F, 20.50F, 4.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q14", 112, 0, -0.5F, -3.5F, -0.5F, 1, 7, 1, -0.350F, 0.000F, -0.100F, -4.00F, 20.50F, 4.40F, 0.000F, -0.000F, 0.000F);
        add(p, "q15", 116, 0, -1.5F, -1.5F, -1.5F, 3, 3, 3, 0.000F, 0.000F, 0.000F, 0.00F, 21.70F, 3.50F, 0.000F, -0.000F, 0.000F);
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {
        // a slow ripple running along the colony
        for (int i = 0; i < chain.length; i++) {
            chain[i].y = Mth.sin(age * 0.05F - i * 0.55F) * 0.9F;
            chain[i].x = Mth.sin(age * 0.031F - i * 0.4F) * 0.5F;
        }
    }
}
