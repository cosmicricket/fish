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
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(GuitarfishMod.ID)
public class GuitarfishMod {
    public static final String ID = "guitarfish";
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);

    public static final DeferredHolder<EntityType<?>, EntityType<Guitarfish>> GUITARFISH = ENTITIES.register("guitarfish",
        () -> EntityType.Builder.of(Guitarfish::new, MobCategory.WATER_AMBIENT).sized(1.4F, 0.5F).build("guitarfish"));
    static final DeferredItem<DeferredSpawnEggItem> GUITARFISH_EGG = ITEMS.register("guitarfish_spawn_egg",
        () -> new DeferredSpawnEggItem(GUITARFISH, 0xA68A5E, 0x645034, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Bowmouth>> BOWMOUTH = ENTITIES.register("bowmouth",
        () -> EntityType.Builder.of(Bowmouth::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.7F).build("bowmouth"));
    static final DeferredItem<DeferredSpawnEggItem> BOWMOUTH_EGG = ITEMS.register("bowmouth_spawn_egg",
        () -> new DeferredSpawnEggItem(BOWMOUTH, 0x4E3B31, 0xCCC4BA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<AlligatorGar>> ALLIGATOR_GAR = ENTITIES.register("alligator_gar",
        () -> EntityType.Builder.of(AlligatorGar::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.55F).build("alligator_gar"));
    static final DeferredItem<DeferredSpawnEggItem> ALLIGATOR_GAR_EGG = ITEMS.register("alligator_gar_spawn_egg",
        () -> new DeferredSpawnEggItem(ALLIGATOR_GAR, 0x5E603E, 0x86503A, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Sawfish>> SAWFISH = ENTITIES.register("sawfish",
        () -> EntityType.Builder.of(Sawfish::new, MobCategory.WATER_AMBIENT).sized(1.6F, 0.5F).build("sawfish"));
    static final DeferredItem<DeferredSpawnEggItem> SAWFISH_EGG = ITEMS.register("sawfish_spawn_egg",
        () -> new DeferredSpawnEggItem(SAWFISH, 0x80765E, 0xE2D6B0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<GoliathGrouper>> GOLIATH_GROUPER = ENTITIES.register("goliath_grouper",
        () -> EntityType.Builder.of(GoliathGrouper::new, MobCategory.WATER_AMBIENT).sized(1.8F, 1.4F).build("goliath_grouper"));
    static final DeferredItem<DeferredSpawnEggItem> GOLIATH_GROUPER_EGG = ITEMS.register("goliath_grouper_spawn_egg",
        () -> new DeferredSpawnEggItem(GOLIATH_GROUPER, 0x7C6438, 0x403020, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<BatRay>> BAT_RAY = ENTITIES.register("bat_ray",
        () -> EntityType.Builder.of(BatRay::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.25F).build("bat_ray"));
    static final DeferredItem<DeferredSpawnEggItem> BAT_RAY_EGG = ITEMS.register("bat_ray_spawn_egg",
        () -> new DeferredSpawnEggItem(BAT_RAY, 0x342E2A, 0xD8D2C6, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Archerfish>> ARCHERFISH = ENTITIES.register("archerfish",
        () -> EntityType.Builder.of(Archerfish::new, MobCategory.WATER_AMBIENT).sized(0.25F, 0.18F).build("archerfish"));
    static final DeferredItem<DeferredSpawnEggItem> ARCHERFISH_EGG = ITEMS.register("archerfish_spawn_egg",
        () -> new DeferredSpawnEggItem(ARCHERFISH, 0xC4CABC, 0x181814, new Item.Properties()));

    public GuitarfishMod(IEventBus bus) {
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GUITARFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GUITARFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BOWMOUTH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(BOWMOUTH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ALLIGATOR_GAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(ALLIGATOR_GAR.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SAWFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(SAWFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GOLIATH_GROUPER.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GOLIATH_GROUPER.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BAT_RAY.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(BAT_RAY.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ARCHERFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(ARCHERFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                e.accept(GUITARFISH_EGG.get());
                e.accept(BOWMOUTH_EGG.get());
                e.accept(ALLIGATOR_GAR_EGG.get());
                e.accept(SAWFISH_EGG.get());
                e.accept(GOLIATH_GROUPER_EGG.get());
                e.accept(BAT_RAY_EGG.get());
                e.accept(ARCHERFISH_EGG.get());
            }
        });
    }
}
