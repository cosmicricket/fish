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

// Hermits in their shells: they live and behave as the shore crabs do
class HermitCrabs {
    record Kind(String id, DeferredHolder<EntityType<?>, EntityType<ShoreCrab>> type) {}

    static final List<Kind> ALL = new ArrayList<>();

    static final Kind RED_TURBAN = kind("hermit_red_turban", 0xDECEB0, 0x7A4C44);
    static final Kind WAVY_TURBAN = kind("hermit_wavy_turban", 0xB68E66, 0x685442);
    static final Kind ANEMONE = kind("hermit_anemone", 0x7C7650, 0x98B084);
    static final Kind ANEMONE_RED = kind("hermit_anemone_red", 0xB4605A, 0xE6D6C2);
    static final Kind NORRIS_TOP = kind("hermit_norris_top", 0xA8482C, 0x7A4A2A);
    static final Kind TRITON = kind("hermit_triton", 0xB66E40, 0xF2E6D0);
    static final Kind TULIP = kind("hermit_tulip", 0x9C8C74, 0x6C3C30);

    private static Kind kind(String id, int main, int spots) {
        var type = GuitarfishMod.ENTITIES.register(id, () -> EntityType.Builder.<ShoreCrab>of(ShoreCrab::new, MobCategory.WATER_AMBIENT)
                .sized(0.5F, 0.45F).clientTrackingRange(4).build(id));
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
