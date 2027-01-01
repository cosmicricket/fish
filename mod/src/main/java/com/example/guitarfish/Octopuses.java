package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

class Octopuses {
    static final DeferredHolder<EntityType<?>, EntityType<GiantOctopus>> GIANT_PACIFIC = GuitarfishMod.ENTITIES.register(
            "giant_pacific_octopus", () -> EntityType.Builder.<GiantOctopus>of(GiantOctopus::new, MobCategory.WATER_AMBIENT)
                    .sized(0.9F, 0.7F).clientTrackingRange(6).build("giant_pacific_octopus"));

    // calling this also registers the animal above
    static void register(IEventBus bus) {
        GuitarfishMod.ITEMS.register("giant_pacific_octopus_spawn_egg",
                () -> new DeferredSpawnEggItem(GIANT_PACIFIC, 0x7A1C2A, 0xBC96BE, new Item.Properties()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GIANT_PACIFIC.get(), GiantOctopus.attributes().build()));
    }
}
