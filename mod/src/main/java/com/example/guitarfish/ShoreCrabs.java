package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

class ShoreCrabs {
    record Kind(String id, DeferredHolder<EntityType<?>, EntityType<ShoreCrab>> type) {}

    static final List<Kind> ALL = new ArrayList<>();

    static final Kind STRIPED = kind("crab_striped_shore", 0x404834, 0x86383C);
    static final Kind GREEN = kind("crab_green_shore", 0x6C7042, 0xC0BA8C);
    static final Kind PURPLE = kind("crab_purple_shore", 0x62465C, 0xCEBCBE);
    static final Kind RED_ROCK = kind("crab_red_rock", 0x8E4230, 0x302222);
    static final Kind PYGMY = kind("crab_pygmy_rock", 0xA8947E, 0x805A56);
    static final Kind HAIRY = kind("crab_hairy_shore", 0x88785C, 0xD6C8A8);

    private static Kind kind(String id, int main, int spots) {
        var type = GuitarfishMod.ENTITIES.register(id, () -> EntityType.Builder.<ShoreCrab>of(ShoreCrab::new, MobCategory.WATER_AMBIENT)
                .sized(0.5F, 0.3F).clientTrackingRange(4).build(id));
        GuitarfishMod.ITEMS.register(id + "_spawn_egg", () -> new DeferredSpawnEggItem(type, main, spots, new Item.Properties()));
        Kind kind = new Kind(id, type);
        ALL.add(kind);
        return kind;
    }

    // calling this also registers the animals above
    static void register(IEventBus bus) {
        bus.addListener((EntityAttributeCreationEvent e) ->
                ALL.forEach(k -> e.put(k.type().get(), ShoreCrab.attributes().build())));
    }
}
