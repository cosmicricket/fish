package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;

class ChitonShellModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root;

    ChitonShellModel(ModelPart root) { this.root = root; }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish e, float swing, float amount, float age, float yaw, float pitch) {}
}
