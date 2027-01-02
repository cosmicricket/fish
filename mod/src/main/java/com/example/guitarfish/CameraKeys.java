package com.example.guitarfish;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class CameraKeys {
    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) { event.register(CameraClient.MODE); }
}
