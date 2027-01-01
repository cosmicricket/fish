package com.example.guitarfish;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

class MoleCrabs {
    static DeferredHolder<EntityType<?>, EntityType<MoleCrab>> TYPE;

    static void register(IEventBus bus) {
        TYPE = GuitarfishMod.ENTITIES.register("mole_crab", () -> EntityType.Builder.<MoleCrab>of(MoleCrab::new, MobCategory.WATER_AMBIENT)
                .sized(0.4F, 0.3F).clientTrackingRange(4).build("mole_crab"));
        GuitarfishMod.ITEMS.register("mole_crab_spawn_egg", () -> new DeferredSpawnEggItem(TYPE, 0xE4BEB0, 0x9C7C80, new Item.Properties()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(TYPE.get(), MoleCrab.attributes().build()));
    }
}
