package com.example.guitarfish;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(GuitarfishMod.ID)
public class GuitarfishMod {
    public static final String ID = "guitarfish";
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);

    public static final DeferredHolder<EntityType<?>, EntityType<Guitarfish>> GUITARFISH = ENTITIES.register("guitarfish",
        () -> EntityType.Builder.of(Guitarfish::new, MobCategory.WATER_AMBIENT).sized(1.4F, 0.5F).build("guitarfish"));
    static final net.neoforged.neoforge.registries.DeferredItem<DeferredSpawnEggItem> EGG = ITEMS.register("guitarfish_spawn_egg",
        () -> new DeferredSpawnEggItem(GUITARFISH, 0xA68A5E, 0x645034, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Bowmouth>> BOWMOUTH = ENTITIES.register("bowmouth",
        () -> EntityType.Builder.of(Bowmouth::new, MobCategory.WATER_AMBIENT).sized(1.5F, 0.8F).build("bowmouth"));
    static final net.neoforged.neoforge.registries.DeferredItem<DeferredSpawnEggItem> BOWMOUTH_EGG = ITEMS.register("bowmouth_spawn_egg",
        () -> new DeferredSpawnEggItem(BOWMOUTH, 0x4E3B31, 0xCCC4BA, new Item.Properties()));

    public GuitarfishMod(IEventBus bus) {
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BOWMOUTH.get(), Bowmouth.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(BOWMOUTH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GUITARFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GUITARFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                e.accept(EGG.get());
                e.accept(BOWMOUTH_EGG.get());
            }
        });
    }
}
