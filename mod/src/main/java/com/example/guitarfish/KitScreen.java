package com.example.guitarfish;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

// The keeper's wheel. It is only drawn on the screen, not opened as a menu, so you carry on
// walking and looking round while it is up.
class KitScreen {
    private static final int RADIUS = 22;
    static boolean open;
    static boolean swallow;               // the number just pressed must not also change the hotbar
    private static int pointed = -1;      // moved with the scroll wheel

    static void toggle() {
        if (open && pointed >= 0) {
            pick(pointed);                // ` takes whatever is pointed at
            return;
        }
        open = !open;
        pointed = -1;
    }

    static void close() {
        open = false;
        pointed = -1;
    }

    static void scroll(double amount) {
        if (amount == 0) return;
        pointed = Math.floorMod((pointed < 0 ? 0 : pointed) - (int) Math.signum(amount), 10);
    }

    static void pick(int number) {
        PacketDistributor.sendToServer(new KitPick(number));
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.getInventory().selected = 0;
        swallow = true;
        close();
    }

    static void draw(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        List<Item> tools = KitPick.tools();
        int cx = g.guiWidth() / 2 - 91 - 34, cy = g.guiHeight() - 48;
        if (mc.player != null && !mc.player.getOffhandItem().isEmpty()) cx -= 29;
        cx = Math.max(RADIUS + 10, cx);
        for (int number = 0; number < tools.size(); number++) {
            double turn = (number - 1) * 2 * Math.PI / 9;
            int x = number == 0 ? cx : cx + (int) Math.round(Math.sin(turn) * RADIUS);
            int y = number == 0 ? cy : cy - (int) Math.round(Math.cos(turn) * RADIUS);
            float size = number == pointed ? 0.85F : 0.6F;
            g.pose().pushPose();
            g.pose().translate(x, y, 0.0F);
            g.pose().scale(size, size, 1.0F);
            g.renderItem(new ItemStack(tools.get(number)), -8, -8);
            g.pose().popPose();
            g.pose().pushPose();
            g.pose().translate(0.0F, 0.0F, 300.0F);          // numbers on top, in the game's own lettering
            // one size down from normal, and still sharp: each letter pixel is a whole number of screen pixels
            double scale = Math.max(2.0D, mc.getWindow().getGuiScale());
            float small = (float) ((scale - 1.0D) / scale);
            g.pose().translate(x + 2.0F, y + 1.0F, 0.0F);
            g.pose().scale(small, small, 1.0F);
            g.drawString(mc.font, String.valueOf(number), 0, 0, number == pointed ? 0xFFFFE066 : 0xFFFFFFFF);
            g.pose().popPose();
        }
        if (pointed >= 0) {
            var name = new ItemStack(tools.get(pointed)).getHoverName();
            g.drawString(mc.font, name, Math.max(2, cx - mc.font.width(name) / 2), cy - RADIUS - 18, 0xFFFFFFFF);
        }
    }
}
