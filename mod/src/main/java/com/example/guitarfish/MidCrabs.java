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

class MidCrabs {
    record Kind(String id, DeferredHolder<EntityType<?>, EntityType<MidCrab>> type) {}

    static final List<Kind> ALL = new ArrayList<>();

    static final Kind GREEN = kind("crab_european_green", 0x586438, 0xBEAA68);
    static final Kind PACIFIC_ROCK = kind("crab_pacific_rock", 0x84423E, 0x28181C);
    static final Kind BLUE = kind("crab_atlantic_blue", 0x5C6C50, 0x4E76A0);
    static final Kind STONE = kind("crab_stone", 0x8A7A6A, 0x241E20);

    private static Kind kind(String id, int main, int spots) {
        var type = GuitarfishMod.ENTITIES.register(id, () -> EntityType.Builder.<MidCrab>of(MidCrab::new, MobCategory.WATER_AMBIENT)
                .sized(0.5F, 0.25F).clientTrackingRange(4).build(id));
        GuitarfishMod.ITEMS.register(id + "_spawn_egg", () -> new DeferredSpawnEggItem(type, main, spots, new Item.Properties()));
        Kind kind = new Kind(id, type);
        ALL.add(kind);
        return kind;
    }

    // calling this also registers the animals above
    static void register(IEventBus bus) {
        bus.addListener((EntityAttributeCreationEvent e) ->
                ALL.forEach(k -> e.put(k.type().get(), MidCrab.attributes().build())));
    }
}
