package com.example.guitarfish;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

// One slow wave running from head to tail: three seconds a beat swimming, six when it has stopped.
public class MorayModel extends HierarchicalModel<Guitarfish> {
    private final ModelPart root, head;
    private final ModelPart[] chain;
    private final float[] swing;
    private final float lag;

    protected MorayModel(ModelPart root, String[] paths, float[] swing, float lag) {
        this.root = root;
        this.swing = swing;
        this.lag = lag;
        this.chain = new ModelPart[paths.length - 1];
        for (int i = 0; i < chain.length; i++) chain[i] = find(root, paths[i]);
        this.head = find(root, paths[paths.length - 1]);
    }

    private static ModelPart find(ModelPart part, String path) {
        for (String step : path.split("/")) part = part.getChild(step);
        return part;
    }

    @Override
    public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guitarfish fish, float limbSwing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        Eel eel = (Eel) fish;
        float passed = Mth.clamp(age - eel.waveAge, 0.0F, 5.0F);
        eel.waveAge = age;
        double moved = Math.hypot(eel.getX() - eel.xo, eel.getZ() - eel.zo);
        eel.waveSpeed = Mth.approach(eel.waveSpeed, moved > 0.004D ? 1.0F : 0.0F, passed * 0.04F);
        boolean dry = !eel.isInWater();
        float rate = dry ? 0.3F : Mth.lerp(eel.waveSpeed, Mth.TWO_PI / 120.0F, Mth.TWO_PI / 60.0F);
        float strength = dry ? 0.35F : Mth.lerp(eel.waveSpeed, 0.85F, 1.0F);
        eel.wave = (eel.wave + rate * passed) % Mth.TWO_PI;
        float before = 0.0F;
        for (int i = 0; i < chain.length; i++) {
            float here = swing[i] * strength * Mth.sin(eel.wave - i * lag);
            chain[i].yRot += (here - before) * Mth.DEG_TO_RAD;
            before = here;
        }
        head.yRot -= 0.6F * swing[0] * strength * Mth.sin(eel.wave) * Mth.DEG_TO_RAD;
    }
}
