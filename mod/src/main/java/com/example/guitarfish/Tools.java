package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.DeferredItem;

class Tools {
    static final List<DeferredItem<? extends Item>> ALL = new ArrayList<>();

    private static void add(String id, Supplier<? extends ToolItem> make) { ALL.add(GuitarfishMod.ITEMS.register(id, make)); }

    static void register(IEventBus bus) {
        add("big_water_bucket", Buckets.Full::new);
        add("big_empty_bucket", Buckets.Empty::new);
        add("reinforced_net", NetItem::new);
        add("head_counter", HeadCounter::new);
        add("pen_leash", PenLeash::new);
        add("fish_food", FishFood::new);
        add("keeper_bell", KeeperBell::new);
        add("euthanizer", Euthanizer::new);
        add("species_scanner", SpeciesScanner::new);       // last: the middle of the wheel, key 0
        add("euthanizer", Euthanizer::new);
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) ALL.forEach(item -> e.accept(item.get()));
        });
        bus.addListener((RegisterPayloadHandlersEvent e) -> e.registrar("1").optional()
                .playToClient(Flash.TYPE, Flash.CODEC, (flash, context) -> Flashes.start(flash.id()))
                .playToServer(KitPick.TYPE, KitPick.CODEC, (pick, context) -> {
                    if (context.player() instanceof net.minecraft.server.level.ServerPlayer player) KitPick.give(player, pick.index());
                }));
        NeoForge.EVENT_BUS.addListener(ToolItem::onBlock);
        NeoForge.EVENT_BUS.addListener(ToolItem::onEntity);
        NeoForge.EVENT_BUS.addListener(ToolItem::onEntityAt);
        NeoForge.EVENT_BUS.addListener(PenLeash::hold);
        NeoForge.EVENT_BUS.addListener(ToolItem::onBreak);
        NeoForge.EVENT_BUS.addListener(Peace::target);
        NeoForge.EVENT_BUS.addListener(Peace::damage);
        NeoForge.EVENT_BUS.addListener(Peace::tick);
        NeoForge.EVENT_BUS.addListener(Pour::bucket);
        NeoForge.EVENT_BUS.addListener(KeeperBell::despawn);
        NeoForge.EVENT_BUS.addListener(ToolItem::noBreaking);
        NeoForge.EVENT_BUS.addListener(NetItem::protect);
    }
}
