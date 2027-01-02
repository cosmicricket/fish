package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

class Octopuses {
    record Small(DeferredHolder<EntityType<?>, EntityType<GiantOctopus>> type, String id, float scale, int base, int spots) {}

    private static Small small(String id, float width, float height, float scale, int base, int spots) {
        return new Small(GuitarfishMod.ENTITIES.register(id, () -> EntityType.Builder.<GiantOctopus>of(GiantOctopus::new,
                MobCategory.WATER_AMBIENT).sized(width, height).clientTrackingRange(6).build(id)), id, scale, base, spots);
    }

    static final Small COMMON = small("common_octopus", 0.6F, 0.45F, 0.65F, 0xA47452, 0xD6BC9A);
    static final Small BLUE_RINGED = small("blue_ringed_octopus", 0.38F, 0.28F, 0.4F, 0xD6B060, 0x2C84DC);
    static final Small CARIBBEAN_REEF = small("caribbean_reef_octopus", 0.55F, 0.42F, 0.6F, 0x468A86, 0x96624E);
    static final java.util.List<Small> SMALL = java.util.List.of(COMMON, BLUE_RINGED, CARIBBEAN_REEF);

    static final DeferredHolder<EntityType<?>, EntityType<GiantOctopus>> GIANT_PACIFIC = GuitarfishMod.ENTITIES.register(
            "giant_pacific_octopus", () -> EntityType.Builder.<GiantOctopus>of(GiantOctopus::new, MobCategory.WATER_AMBIENT)
                    .sized(0.9F, 0.7F).clientTrackingRange(6).build("giant_pacific_octopus"));

    // calling this also registers the animal above
    static void register(IEventBus bus) {
        GuitarfishMod.ITEMS.register("giant_pacific_octopus_spawn_egg",
                () -> new DeferredSpawnEggItem(GIANT_PACIFIC, 0x7A1C2A, 0xBC96BE, new Item.Properties()));
        SMALL.forEach(k -> GuitarfishMod.ITEMS.register(k.id() + "_spawn_egg",
                () -> new DeferredSpawnEggItem(k.type(), k.base(), k.spots(), new Item.Properties())));
        bus.addListener((EntityAttributeCreationEvent e) -> {
            e.put(GIANT_PACIFIC.get(), GiantOctopus.attributes().build());
            SMALL.forEach(k -> e.put(k.type().get(), GiantOctopus.attributes().build()));
        });
    }
}
