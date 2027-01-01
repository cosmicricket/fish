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
    private static final int CELL = 17, ACROSS = 4;
    private static final String[] LABELS = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "-", "=" };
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
        pointed = Math.floorMod((pointed < 0 ? 0 : pointed) - (int) Math.signum(amount), KitPick.tools().size());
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
        int rows = (tools.size() + ACROSS - 1) / ACROSS;
        int left = g.guiWidth() / 2 - 91 - 6 - ACROSS * CELL;
        if (mc.player != null && !mc.player.getOffhandItem().isEmpty()) left -= 29;
        left = Math.max(2, left);
        int top = g.guiHeight() - 16 - rows * CELL;
        for (int number = 0; number < tools.size(); number++) {
            int x = left + CELL / 2 + (number % ACROSS) * CELL, y = top + CELL / 2 + (number / ACROSS) * CELL;
            float size = number == pointed ? 0.9F : 0.65F;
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
            g.drawString(mc.font, LABELS[number], 0, 0, number == pointed ? 0xFFFFE066 : 0xFFFFFFFF);
            g.pose().popPose();
        }
        if (pointed >= 0) {
            var name = new ItemStack(tools.get(pointed)).getHoverName();
            g.drawString(mc.font, name, left, top - 11, 0xFFFFFFFF);
        }
    }
}
