package com.example.guitarfish;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT)
public class CameraClient {
    private static double zoom = 1.0D;
    private static int shot;            // 1: asked for, 2: this frame is drawn clean and saved
    private static long last;

    private static boolean holding() {
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && mc.player.getMainHandItem().getItem() instanceof CameraItem;
    }

    @SubscribeEvent
    public static void click(InputEvent.InteractionKeyMappingTriggered event) {
        if (!holding() || !(event.isAttack() || event.isUseItem())) return;
        event.setSwingHand(false);
        event.setCanceled(true);
        Minecraft mc = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        if (now - last < 350L) return;
        last = now;
        if (event.isAttack()) {
            shot = 1;
            mc.player.playSound(SoundEvents.SPYGLASS_USE, 1.0F, 1.4F);
        } else {
            zoom = 1.0D;
            say();
        }
    }

    private static void say() {
        Minecraft.getInstance().player.displayClientMessage(
                net.minecraft.network.chat.Component.literal(String.format("Zoom %.1fx", zoom)), true);
    }

    // a pinch on a touchpad reaches the game as scrolling, so this covers both
    @SubscribeEvent
    public static void scroll(InputEvent.MouseScrollingEvent event) {
        if (!holding() || KitScreen.open || Minecraft.getInstance().screen != null) return;
        double by = Math.max(-3.0D, Math.min(3.0D, event.getScrollDeltaY()));
        zoom = Math.max(1.0D, Math.min(10.0D, zoom * Math.pow(1.12D, by)));
        say();
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void fov(ViewportEvent.ComputeFov event) {
        if (zoom > 1 && holding()) event.setFOV(event.getFOV() / zoom);
    }

    @SubscribeEvent
    public static void hud(RenderGuiEvent.Pre event) {
        if (shot == 2) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void hand(RenderHandEvent event) {
        if (shot == 2) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void before(RenderFrameEvent.Pre event) {
        if (shot == 1) shot = 2;
    }

    @SubscribeEvent
    public static void after(RenderFrameEvent.Post event) {
        if (shot != 2) return;
        shot = 0;
        Minecraft mc = Minecraft.getInstance();
        Screenshot.grab(mc.gameDirectory, mc.getMainRenderTarget(),
                message -> mc.execute(() -> mc.gui.getChat().addMessage(message)));
    }
}
