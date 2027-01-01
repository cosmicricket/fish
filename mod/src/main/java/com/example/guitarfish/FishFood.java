package com.example.guitarfish;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

// left click grows, right click shrinks
class FishFood extends ToolItem {
    @Override
    void left(ServerPlayer player, ItemStack stack) { change(player, 1.1D); }

    @Override
    void right(ServerPlayer player, ItemStack stack) { change(player, 1.0D / 1.1D); }

    private static void change(ServerPlayer player, double by) {
        if (!(aimed(player, e -> e instanceof LivingEntity && !(e instanceof Player)) instanceof LivingEntity animal)) return;
        AttributeInstance scale = animal.getAttribute(Attributes.SCALE);
        if (scale == null) return;
        double size = Math.max(0.0625D, Math.min(16.0D, scale.getBaseValue() * by));
        if (Math.abs(size - 1.0D) < 0.03D) size = 1.0D;
        scale.setBaseValue(size);
        animal.playSound(SoundEvents.ITEM_PICKUP, 0.6F, by > 1 ? 0.9F : 1.5F);
        // to chat, so the number can be looked up again and copied onto the next animal
        long clicks = Math.round(Math.log(size) / Math.log(1.1D));
        String from = clicks == 0 ? "normal size"
                : Math.abs(clicks) + (Math.abs(clicks) == 1 ? " click " : " clicks ") + (clicks > 0 ? "bigger" : "smaller");
        player.sendSystemMessage(net.minecraft.network.chat.Component.literal(
                animal.getName().getString() + ": " + String.format("%.2f", size) + "x (" + from + ")"));
    }

    @Override
    String help() { return "Left click: bigger. Right click: smaller."; }
}
