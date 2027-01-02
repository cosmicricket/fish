package com.example.guitarfish;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;

// tips a climbing animal nose up while it is going up a face
@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT)
public class ClimbTilt {
    private static final Map<LivingEntity, Float> TILT = new WeakHashMap<>();
    private static final java.util.Set<LivingEntity> PUSHED = java.util.Collections.newSetFromMap(new WeakHashMap<>());

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void before(RenderLivingEvent.Pre<?, ?> event) {
        LivingEntity e = event.getEntity();
        if (!Climb.climber(e)) return;
        boolean rising = e.getY() - e.yo > 0.02D;
        float tilt = Mth.lerp(0.08F, TILT.getOrDefault(e, 0.0F), rising ? 60.0F : 0.0F);
        TILT.put(e, tilt);
        if (tilt < 1.0F) return;
        float yaw = e.yBodyRot * Mth.DEG_TO_RAD;
        event.getPoseStack().pushPose();
        event.getPoseStack().mulPose(new org.joml.Quaternionf().rotationAxis(tilt * Mth.DEG_TO_RAD,
                -Mth.cos(yaw), 0.0F, -Mth.sin(yaw)));
        PUSHED.add(e);
    }

    @SubscribeEvent
    public static void after(RenderLivingEvent.Post<?, ?> event) {
        if (PUSHED.remove(event.getEntity())) event.getPoseStack().popPose();
    }
}
