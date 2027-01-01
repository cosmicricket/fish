package com.example.guitarfish;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// the tool picked on the keeper's wheel, sent to the server to be put in hand
public record KitPick(int index) implements CustomPacketPayload {
    static final CustomPacketPayload.Type<KitPick> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("guitarfish", "kit_pick"));
    static final StreamCodec<ByteBuf, KitPick> CODEC = ByteBufCodecs.VAR_INT.map(KitPick::new, KitPick::index);

    @Override
    public CustomPacketPayload.Type<KitPick> type() { return TYPE; }

    // in the order of their numbers on the wheel
    private static final String[] ORDER = { "species_scanner", "stun_stick", "reinforced_net", "keeper_bell", "pen_leash",
            "fish_food", "head_counter", "big_water_bucket", "big_empty_bucket", "euthanizer",
            "camera", "glass_builder" };

    static List<Item> tools() {
        List<Item> all = new ArrayList<>();
        for (String id : ORDER) all.add(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("guitarfish", id)));
        return all;
    }

    // the picked tool always goes into hotbar slot 1 and into the hand
    static void give(ServerPlayer player, int index) {
        List<Item> all = tools();
        if (index < 0 || index >= all.size() || player.isSpectator()) return;
        Item tool = all.get(index);
        Inventory inventory = player.getInventory();
        ItemStack old = inventory.getItem(0);
        if (!old.is(tool)) {
            // one already carried is brought over, so a loaded net keeps its animals
            int from = -1;
            for (int i = 1; i < 36; i++) {
                if (inventory.getItem(i).is(tool)) {
                    from = i;
                    break;
                }
            }
            ItemStack next = from >= 0 ? inventory.getItem(from) : new ItemStack(tool);
            // another tool is simply replaced; your own things and a loaded net are moved aside
            boolean spare = old.isEmpty() || (old.getItem() instanceof ToolItem
                    && !(old.getItem() instanceof NetItem && old.hasFoil()));
            if (from >= 0) {
                inventory.setItem(from, spare ? ItemStack.EMPTY : old);
            } else if (!spare) {
                int free = inventory.getFreeSlot();
                if (free < 0) {
                    player.displayClientMessage(net.minecraft.network.chat.Component.literal("Your inventory is full"), true);
                    return;
                }
                inventory.setItem(free, old);
            }
            inventory.setItem(0, next);
        }
        inventory.selected = 0;
        player.connection.send(new ClientboundSetCarriedItemPacket(0));
        player.inventoryMenu.broadcastChanges();
    }
}
