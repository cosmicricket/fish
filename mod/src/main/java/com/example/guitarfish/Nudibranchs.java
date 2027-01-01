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

class Nudibranchs {
    record Kind(String id, DeferredHolder<EntityType<?>, EntityType<Nudibranch>> type) {}

    static final List<Kind> ALL = new ArrayList<>();

    static final Kind LEAF_SHEEP = kind("nudi_leaf_sheep", 0x7AAA60, 0xE2E6C2);
    static final Kind ANNAS = kind("nudi_annas", 0x7C9EE2, 0xE09240);
    static final Kind VARICOSE = kind("nudi_varicose", 0x9EBAC6, 0x36363F);
    static final Kind SPANISH_DANCER = kind("nudi_spanish_dancer", 0xB43C48, 0xFAE2DE);

    static final Kind SEA_BUNNY = kind("nudi_sea_bunny", 0xF4F1EE, 0x46283E);

    private static Kind kind(String id, int main, int spots) {
        var type = GuitarfishMod.ENTITIES.register(id, () -> EntityType.Builder.<Nudibranch>of(Nudibranch::new, MobCategory.WATER_AMBIENT)
                .sized(0.5F, 0.3F).clientTrackingRange(4).build(id));
        GuitarfishMod.ITEMS.register(id + "_spawn_egg", () -> new DeferredSpawnEggItem(type, main, spots, new Item.Properties()));
        Kind kind = new Kind(id, type);
        ALL.add(kind);
        return kind;
    }

    // calling this also registers the animals above
    static void register(IEventBus bus) {
        bus.addListener((EntityAttributeCreationEvent e) ->
                ALL.forEach(k -> e.put(k.type().get(), Nudibranch.attributes().build())));
    }
}
