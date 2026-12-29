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
        () -> EntityType.Builder.of(Guitarfish::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.5F).build("guitarfish"));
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
        () -> EntityType.Builder.of(Sawfish::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.5F).build("sawfish"));
    static final DeferredItem<DeferredSpawnEggItem> SAWFISH_EGG = ITEMS.register("sawfish_spawn_egg",
        () -> new DeferredSpawnEggItem(SAWFISH, 0x80765E, 0xE2D6B0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<GoliathGrouper>> GOLIATH_GROUPER = ENTITIES.register("goliath_grouper",
        () -> EntityType.Builder.of(GoliathGrouper::new, MobCategory.WATER_AMBIENT).sized(1.5F, 1.2F).build("goliath_grouper"));
    static final DeferredItem<DeferredSpawnEggItem> GOLIATH_GROUPER_EGG = ITEMS.register("goliath_grouper_spawn_egg",
        () -> new DeferredSpawnEggItem(GOLIATH_GROUPER, 0x7C6438, 0x403020, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<BatRay>> BAT_RAY = ENTITIES.register("bat_ray",
        () -> EntityType.Builder.of(BatRay::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.25F).build("bat_ray"));
    static final DeferredItem<DeferredSpawnEggItem> BAT_RAY_EGG = ITEMS.register("bat_ray_spawn_egg",
        () -> new DeferredSpawnEggItem(BAT_RAY, 0x342E2A, 0xD8D2C6, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Archerfish>> ARCHERFISH = ENTITIES.register("archerfish",
        () -> EntityType.Builder.of(Archerfish::new, MobCategory.WATER_AMBIENT).sized(0.5F, 0.36F).build("archerfish"));
    static final DeferredItem<DeferredSpawnEggItem> ARCHERFISH_EGG = ITEMS.register("archerfish_spawn_egg",
        () -> new DeferredSpawnEggItem(ARCHERFISH, 0xC4CABC, 0x181814, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<NurseShark>> NURSE_SHARK = ENTITIES.register("nurse_shark",
        () -> EntityType.Builder.of(NurseShark::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.6F).build("nurse_shark"));
    static final DeferredItem<DeferredSpawnEggItem> NURSE_SHARK_EGG = ITEMS.register("nurse_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(NURSE_SHARK, 0x8E735A, 0x5A4636, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<PortJackson>> PORT_JACKSON = ENTITIES.register("port_jackson_shark",
        () -> EntityType.Builder.of(PortJackson::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.6F).build("port_jackson_shark"));
    static final DeferredItem<DeferredSpawnEggItem> PORT_JACKSON_EGG = ITEMS.register("port_jackson_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(PORT_JACKSON, 0x9E886E, 0x3E3128, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Lumpsucker>> LUMPSUCKER = ENTITIES.register("lumpsucker",
        () -> EntityType.Builder.of(Lumpsucker::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.28F).build("lumpsucker"));
    static final DeferredItem<DeferredSpawnEggItem> LUMPSUCKER_EGG = ITEMS.register("lumpsucker_spawn_egg",
        () -> new DeferredSpawnEggItem(LUMPSUCKER, 0x607A80, 0x805E3E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Trumpetfish>> TRUMPETFISH = ENTITIES.register("trumpetfish",
        () -> EntityType.Builder.of(Trumpetfish::new, MobCategory.WATER_AMBIENT).sized(0.7F, 0.3F).build("trumpetfish"));
    static final DeferredItem<DeferredSpawnEggItem> TRUMPETFISH_EGG = ITEMS.register("trumpetfish_spawn_egg",
        () -> new DeferredSpawnEggItem(TRUMPETFISH, 0xAC3E2C, 0xDE8A68, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Pipefish>> PIPEFISH = ENTITIES.register("pipefish",
        () -> EntityType.Builder.of(Pipefish::new, MobCategory.WATER_AMBIENT).sized(0.4F, 0.2F).build("pipefish"));
    static final DeferredItem<DeferredSpawnEggItem> PIPEFISH_EGG = ITEMS.register("pipefish_spawn_egg",
        () -> new DeferredSpawnEggItem(PIPEFISH, 0x92362A, 0xE2BE8E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<CownoseRay>> COWNOSE_RAY = ENTITIES.register("cownose_ray",
        () -> EntityType.Builder.of(CownoseRay::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.25F).build("cownose_ray"));
    static final DeferredItem<DeferredSpawnEggItem> COWNOSE_RAY_EGG = ITEMS.register("cownose_ray_spawn_egg",
        () -> new DeferredSpawnEggItem(COWNOSE_RAY, 0x66696C, 0xD8D6CE, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ElectricEel>> ELECTRIC_EEL = ENTITIES.register("electric_eel",
        () -> EntityType.Builder.of(ElectricEel::new, MobCategory.WATER_AMBIENT).sized(0.8F, 0.4F).build("electric_eel"));
    static final DeferredItem<DeferredSpawnEggItem> ELECTRIC_EEL_EGG = ITEMS.register("electric_eel_spawn_egg",
        () -> new DeferredSpawnEggItem(ELECTRIC_EEL, 0x625640, 0xCE803A, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Paddlefish>> PADDLEFISH = ENTITIES.register("paddlefish",
        () -> EntityType.Builder.of(Paddlefish::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.6F).build("paddlefish"));
    static final DeferredItem<DeferredSpawnEggItem> PADDLEFISH_EGG = ITEMS.register("paddlefish_spawn_egg",
        () -> new DeferredSpawnEggItem(PADDLEFISH, 0x68727C, 0xCED0CA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<WelsCatfish>> WELS_CATFISH = ENTITIES.register("wels_catfish",
        () -> EntityType.Builder.of(WelsCatfish::new, MobCategory.WATER_AMBIENT).sized(1.4F, 0.75F).build("wels_catfish"));
    static final DeferredItem<DeferredSpawnEggItem> WELS_CATFISH_EGG = ITEMS.register("wels_catfish_spawn_egg",
        () -> new DeferredSpawnEggItem(WELS_CATFISH, 0x5C6442, 0xBAB68E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Siphonophore>> SIPHONOPHORE = ENTITIES.register("siphonophore",
        () -> EntityType.Builder.of(Siphonophore::new, MobCategory.WATER_AMBIENT).sized(0.8F, 0.8F).build("siphonophore"));
    static final DeferredItem<DeferredSpawnEggItem> SIPHONOPHORE_EGG = ITEMS.register("siphonophore_spawn_egg",
        () -> new DeferredSpawnEggItem(SIPHONOPHORE, 0x96ACA8, 0x3CD2FF, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<GiantSiphonophore>> GIANT_SIPHONOPHORE = ENTITIES.register("giant_siphonophore",
        () -> EntityType.Builder.of(GiantSiphonophore::new, MobCategory.WATER_AMBIENT).sized(1.0F, 1.0F).build("giant_siphonophore"));
    static final DeferredItem<DeferredSpawnEggItem> GIANT_SIPHONOPHORE_EGG = ITEMS.register("giant_siphonophore_spawn_egg",
        () -> new DeferredSpawnEggItem(GIANT_SIPHONOPHORE, 0x4E6496, 0xFFDC5A, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Tarpon>> TARPON = ENTITIES.register("tarpon",
        () -> EntityType.Builder.of(Tarpon::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.6F).build("tarpon"));
    static final DeferredItem<DeferredSpawnEggItem> TARPON_EGG = ITEMS.register("tarpon_spawn_egg",
        () -> new DeferredSpawnEggItem(TARPON, 0xB4BCB8, 0x3A3E3A, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Amberjack>> AMBERJACK = ENTITIES.register("amberjack",
        () -> EntityType.Builder.of(Amberjack::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.6F).build("amberjack"));
    static final DeferredItem<DeferredSpawnEggItem> AMBERJACK_EGG = ITEMS.register("amberjack_spawn_egg",
        () -> new DeferredSpawnEggItem(AMBERJACK, 0x6A7040, 0xD8D6C4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Cobia>> COBIA = ENTITIES.register("cobia",
        () -> EntityType.Builder.of(Cobia::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.55F).build("cobia"));
    static final DeferredItem<DeferredSpawnEggItem> COBIA_EGG = ITEMS.register("cobia_spawn_egg",
        () -> new DeferredSpawnEggItem(COBIA, 0x3A2C30, 0xD6D0CA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Sturgeon>> STURGEON = ENTITIES.register("sturgeon",
        () -> EntityType.Builder.of(Sturgeon::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.6F).build("sturgeon"));
    static final DeferredItem<DeferredSpawnEggItem> STURGEON_EGG = ITEMS.register("sturgeon_spawn_egg",
        () -> new DeferredSpawnEggItem(STURGEON, 0x745A4C, 0xE2DACC, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Whalefish>> WHALEFISH = ENTITIES.register("whalefish",
        () -> EntityType.Builder.of(Whalefish::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.4F).build("whalefish"));
    static final DeferredItem<DeferredSpawnEggItem> WHALEFISH_EGG = ITEMS.register("whalefish_spawn_egg",
        () -> new DeferredSpawnEggItem(WHALEFISH, 0xE04820, 0xFA8022, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Bichir>> BICHIR = ENTITIES.register("bichir",
        () -> EntityType.Builder.of(Bichir::new, MobCategory.WATER_AMBIENT).sized(0.5F, 0.25F).build("bichir"));
    static final DeferredItem<DeferredSpawnEggItem> BICHIR_EGG = ITEMS.register("bichir_spawn_egg",
        () -> new DeferredSpawnEggItem(BICHIR, 0x7A8052, 0xE2DAAA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> CHITON = ENTITIES.register("chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.2F).build("chiton"));
    static final DeferredItem<DeferredSpawnEggItem> CHITON_EGG = ITEMS.register("chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(CHITON, 0x66745A, 0xB0A078, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<BlueGlaucus>> BLUE_GLAUCUS = ENTITIES.register("blue_glaucus",
        () -> EntityType.Builder.of(BlueGlaucus::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.15F).build("blue_glaucus"));
    static final DeferredItem<DeferredSpawnEggItem> BLUE_GLAUCUS_EGG = ITEMS.register("blue_glaucus_spawn_egg",
        () -> new DeferredSpawnEggItem(BLUE_GLAUCUS, 0x3468C4, 0xBED4E4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> SAND_DOLLAR = ENTITIES.register("sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.4F, 0.12F).build("sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> SAND_DOLLAR_EGG = ITEMS.register("sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(SAND_DOLLAR, 0x60466F, 0xBCA0C4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> BLEACHED_SAND_DOLLAR = ENTITIES.register("bleached_sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.4F, 0.12F).build("bleached_sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> BLEACHED_SAND_DOLLAR_EGG = ITEMS.register("bleached_sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(BLEACHED_SAND_DOLLAR, 0xE2DAC8, 0x96846E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> RED_FROGFISH = ENTITIES.register("red_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.45F).build("red_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> RED_FROGFISH_EGG = ITEMS.register("red_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(RED_FROGFISH, 0xC43E2E, 0x841E1E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> YELLOW_FROGFISH = ENTITIES.register("yellow_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.45F).build("yellow_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> YELLOW_FROGFISH_EGG = ITEMS.register("yellow_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(YELLOW_FROGFISH, 0xE4AA34, 0xC46C24, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> WHITE_FROGFISH = ENTITIES.register("white_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.45F).build("white_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> WHITE_FROGFISH_EGG = ITEMS.register("white_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(WHITE_FROGFISH, 0xE2DED0, 0xBA9682, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Wobbegong>> WOBBEGONG = ENTITIES.register("wobbegong",
        () -> EntityType.Builder.of(Wobbegong::new, MobCategory.WATER_AMBIENT).sized(1.1F, 0.45F).build("wobbegong"));
    static final DeferredItem<DeferredSpawnEggItem> WOBBEGONG_EGG = ITEMS.register("wobbegong_spawn_egg",
        () -> new DeferredSpawnEggItem(WOBBEGONG, 0xA88E64, 0x483626, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZebraShark>> ZEBRA_SHARK = ENTITIES.register("zebra_shark",
        () -> EntityType.Builder.of(ZebraShark::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.55F).build("zebra_shark"));
    static final DeferredItem<DeferredSpawnEggItem> ZEBRA_SHARK_EGG = ITEMS.register("zebra_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(ZEBRA_SHARK, 0xC4AA8E, 0x3A2A22, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<CongerEel>> CONGER_EEL = ENTITIES.register("conger_eel",
        () -> EntityType.Builder.of(CongerEel::new, MobCategory.WATER_AMBIENT).sized(1.0F, 0.5F).build("conger_eel"));
    static final DeferredItem<DeferredSpawnEggItem> CONGER_EEL_EGG = ITEMS.register("conger_eel_spawn_egg",
        () -> new DeferredSpawnEggItem(CONGER_EEL, 0x5C605E, 0xC4C0B0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Porcupinefish>> PORCUPINEFISH = ENTITIES.register("porcupinefish",
        () -> EntityType.Builder.of(Porcupinefish::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.45F).build("porcupinefish"));
    static final DeferredItem<DeferredSpawnEggItem> PORCUPINEFISH_EGG = ITEMS.register("porcupinefish_spawn_egg",
        () -> new DeferredSpawnEggItem(PORCUPINEFISH, 0xB69C70, 0x3E2E22, new Item.Properties()));

    public GuitarfishMod(IEventBus bus) {
        ENTITIES.register(bus);
        Placards.register(bus);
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
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(NURSE_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(NURSE_SHARK.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PORT_JACKSON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(PORT_JACKSON.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(LUMPSUCKER.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(LUMPSUCKER.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(TRUMPETFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(TRUMPETFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PIPEFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(PIPEFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(COWNOSE_RAY.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(COWNOSE_RAY.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ELECTRIC_EEL.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(ELECTRIC_EEL.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PADDLEFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(PADDLEFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WELS_CATFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(WELS_CATFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SIPHONOPHORE.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(SIPHONOPHORE.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GIANT_SIPHONOPHORE.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GIANT_SIPHONOPHORE.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(TARPON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(TARPON.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(AMBERJACK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(AMBERJACK.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(COBIA.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(COBIA.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(STURGEON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(STURGEON.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WHALEFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(WHALEFISH.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BICHIR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLUE_GLAUCUS.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLEACHED_SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(RED_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(YELLOW_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WHITE_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WOBBEGONG.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ZEBRA_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CONGER_EEL.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PORCUPINEFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                e.accept(GUITARFISH_EGG.get());
                e.accept(BOWMOUTH_EGG.get());
                e.accept(ALLIGATOR_GAR_EGG.get());
                e.accept(SAWFISH_EGG.get());
                e.accept(GOLIATH_GROUPER_EGG.get());
                e.accept(BAT_RAY_EGG.get());
                e.accept(ARCHERFISH_EGG.get());
                e.accept(PORCUPINEFISH_EGG.get());
                e.accept(CONGER_EEL_EGG.get());
                e.accept(ZEBRA_SHARK_EGG.get());
                e.accept(WOBBEGONG_EGG.get());
                e.accept(WHITE_FROGFISH_EGG.get());
                e.accept(YELLOW_FROGFISH_EGG.get());
                e.accept(RED_FROGFISH_EGG.get());
                e.accept(BLEACHED_SAND_DOLLAR_EGG.get());
                e.accept(SAND_DOLLAR_EGG.get());
                e.accept(BLUE_GLAUCUS_EGG.get());
                e.accept(CHITON_EGG.get());
                e.accept(BICHIR_EGG.get());
                e.accept(Placards.PLACARD_ITEM.get());
                e.accept(Placards.WIDE_PLACARD_ITEM.get());
                e.accept(STURGEON_EGG.get());
                e.accept(WHALEFISH_EGG.get());
                e.accept(TARPON_EGG.get());
                e.accept(AMBERJACK_EGG.get());
                e.accept(COBIA_EGG.get());
                e.accept(WELS_CATFISH_EGG.get());
                e.accept(SIPHONOPHORE_EGG.get());
                e.accept(GIANT_SIPHONOPHORE_EGG.get());
                e.accept(ELECTRIC_EEL_EGG.get());
                e.accept(PADDLEFISH_EGG.get());
                e.accept(NURSE_SHARK_EGG.get());
                e.accept(PORT_JACKSON_EGG.get());
                e.accept(LUMPSUCKER_EGG.get());
                e.accept(TRUMPETFISH_EGG.get());
                e.accept(PIPEFISH_EGG.get());
                e.accept(COWNOSE_RAY_EGG.get());
            }
        });
    }
}
