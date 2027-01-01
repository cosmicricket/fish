package com.example.guitarfish;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

// a tiny kit just left of the hotbar; the ` key opens it
public class KitButton {
    static final int KEY = 96;                       // the ` key

    private static void draw(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null || mc.player.isSpectator()) return;
        if (KitScreen.open) KitScreen.draw(g);
        int x = g.guiWidth() / 2 - 91 - 16, y = g.guiHeight() - 12;
        if (!mc.player.getOffhandItem().isEmpty()) x -= 29;      // make room for the off hand slot
        int edge = 0xFF0E1830, navy = 0xFF1F3566, lid = 0xFF2C4A86, cream = 0xFFF4EFDC, brass = 0xFFD9B45A;
        g.fill(x + 4, y, x + 9, y + 1, edge);                    // handle
        g.fill(x + 1, y + 1, x + 12, y + 2, edge);               // rounded case
        g.fill(x, y + 2, x + 13, y + 10, edge);
        g.fill(x + 1, y + 10, x + 12, y + 11, edge);
        g.fill(x + 1, y + 2, x + 12, y + 4, lid);
        g.fill(x + 1, y + 5, x + 12, y + 10, navy);
        g.fill(x + 5, y + 3, x + 8, y + 6, brass);               // latch
        g.fill(x + 5, y + 6, x + 6, y + 7, cream);               // a little `
        g.fill(x + 6, y + 7, x + 7, y + 8, cream);
        g.fill(x + 7, y + 8, x + 8, y + 9, cream);
    }

    @EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
    public static class Layers {
        @SubscribeEvent
        public static void layers(RegisterGuiLayersEvent event) {
            event.registerAboveAll(ResourceLocation.fromNamespaceAndPath("guitarfish", "keeper_kit"), KitButton::draw);
        }
    }

    @EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT)
    public static class Keys {
        @SubscribeEvent
        public static void key(InputEvent.Key event) {
            Minecraft mc = Minecraft.getInstance();
            if (event.getAction() != 1 || mc.screen != null || mc.player == null) return;
            int key = event.getKey();
            if (key == KEY) KitScreen.toggle();
            else if (KitScreen.open && key >= 48 && key <= 57) KitScreen.pick(key - 48);
            else if (KitScreen.open && key == 45) KitScreen.pick(10);          // -
            else if (KitScreen.open && key == 61) KitScreen.pick(11);          // =
        }

        @SubscribeEvent
        public static void scroll(InputEvent.MouseScrollingEvent event) {
            if (!KitScreen.open || Minecraft.getInstance().screen != null) return;
            KitScreen.scroll(event.getScrollDeltaY());
            event.setCanceled(true);
        }

        // runs before the game reads its hotbar keys
        @SubscribeEvent
        public static void tick(ClientTickEvent.Pre event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null) KitScreen.close();
            if (!KitScreen.open && !KitScreen.swallow) return;
            for (var hotbar : mc.options.keyHotbarSlots) {
                while (hotbar.consumeClick()) { }
            }
            KitScreen.swallow = false;
        }
    }
}
