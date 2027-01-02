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

    // camera mode: full screen with nothing on it, until the minus key is pressed again
    static final net.minecraft.client.KeyMapping MODE = new net.minecraft.client.KeyMapping(
            "key.guitarfish.camera_mode", org.lwjgl.glfw.GLFW.GLFW_KEY_MINUS, "key.categories.guitarfish");
    private static boolean mode, wasHidden, wasFull;

    @SubscribeEvent
    public static void keys(net.neoforged.neoforge.client.event.ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        while (MODE.consumeClick()) {
            if (mc.player == null) continue;
            if (!mode) {
                wasHidden = mc.options.hideGui;
                wasFull = mc.getWindow().isFullscreen();
                if (!wasFull) mc.getWindow().toggleFullScreen();
                mode = true;
            } else {
                leave(mc);
            }
        }
        if (mode && mc.player == null) leave(mc);
        // hiding the interface also takes away the crosshair, the hand and the block outline
        if (mode) mc.options.hideGui = true;
    }

    private static void leave(Minecraft mc) {
        mode = false;
        zoom = 1.0D;
        mc.options.hideGui = wasHidden;
        if (!wasFull && mc.getWindow().isFullscreen()) mc.getWindow().toggleFullScreen();
    }

    private static boolean holding() {
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && mc.player.getMainHandItem().getItem() instanceof CameraItem;
    }

    @SubscribeEvent
    public static void click(InputEvent.InteractionKeyMappingTriggered event) {
        if (!(holding() || mode) || !(event.isAttack() || event.isUseItem())) return;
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
        if (mode) return;
        Minecraft.getInstance().player.displayClientMessage(
                net.minecraft.network.chat.Component.literal(String.format("Zoom %.1fx", zoom)), true);
    }

    // a pinch on a touchpad reaches the game as scrolling, so this covers both
    @SubscribeEvent
    public static void scroll(InputEvent.MouseScrollingEvent event) {
        if (!(holding() || mode) || KitScreen.open || Minecraft.getInstance().screen != null) return;
        double by = Math.max(-3.0D, Math.min(3.0D, event.getScrollDeltaY()));
        zoom = Math.max(1.0D, Math.min(10.0D, zoom * Math.pow(1.12D, by)));
        say();
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void fov(ViewportEvent.ComputeFov event) {
        if (zoom > 1 && (holding() || mode)) event.setFOV(event.getFOV() / zoom);
    }

    @SubscribeEvent
    public static void hud(RenderGuiEvent.Pre event) {
        if (shot == 2 || mode) event.setCanceled(true);
    }

    @SubscribeEvent
    public static void hand(RenderHandEvent event) {
        if (shot == 2 || mode) event.setCanceled(true);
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
