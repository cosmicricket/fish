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
        () -> EntityType.Builder.of(Bowmouth::new, MobCategory.WATER_AMBIENT).sized(0.61F, 0.38F).build("bowmouth"));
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

    public static final DeferredHolder<EntityType<?>, EntityType<Sawfish>> BLUE_SAWFISH = ENTITIES.register("blue_sawfish",
        () -> EntityType.Builder.<Sawfish>of(Sawfish::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.5F).build("blue_sawfish"));
    static final DeferredItem<DeferredSpawnEggItem> BLUE_SAWFISH_EGG = ITEMS.register("blue_sawfish_spawn_egg",
        () -> new DeferredSpawnEggItem(BLUE_SAWFISH, 0x3E4A5A, 0xE2E0D6, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<GoliathGrouper>> GOLIATH_GROUPER = ENTITIES.register("goliath_grouper",
        () -> EntityType.Builder.of(GoliathGrouper::new, MobCategory.WATER_AMBIENT).sized(1.23F, 0.99F).build("goliath_grouper"));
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
        () -> EntityType.Builder.of(NurseShark::new, MobCategory.WATER_AMBIENT).sized(0.97F, 0.48F).build("nurse_shark"));
    static final DeferredItem<DeferredSpawnEggItem> NURSE_SHARK_EGG = ITEMS.register("nurse_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(NURSE_SHARK, 0x94785A, 0x6C5440, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<PortJackson>> PORT_JACKSON = ENTITIES.register("port_jackson_shark",
        () -> EntityType.Builder.of(PortJackson::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.35F).build("port_jackson_shark"));
    static final DeferredItem<DeferredSpawnEggItem> PORT_JACKSON_EGG = ITEMS.register("port_jackson_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(PORT_JACKSON, 0x9E886E, 0x3E3128, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<HornShark>> HORN_SHARK = ENTITIES.register("horn_shark",
        () -> EntityType.Builder.of(HornShark::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.35F).build("horn_shark"));
    static final DeferredItem<DeferredSpawnEggItem> HORN_SHARK_EGG = ITEMS.register("horn_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(HORN_SHARK, 0x96805C, 0x221C16, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<Beluga>> BELUGA = ENTITIES.register("beluga",
        () -> EntityType.Builder.of(Beluga::new, MobCategory.WATER_AMBIENT).sized(1.30F, 0.80F).build("beluga"));
    static final DeferredItem<DeferredSpawnEggItem> BELUGA_EGG = ITEMS.register("beluga_spawn_egg",
        () -> new DeferredSpawnEggItem(BELUGA, 0xEEEDE5, 0xC4C2B8, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<Narwhal>> NARWHAL = ENTITIES.register("narwhal",
        () -> EntityType.Builder.of(Narwhal::new, MobCategory.WATER_AMBIENT).sized(1.30F, 0.80F).build("narwhal"));
    static final DeferredItem<DeferredSpawnEggItem> NARWHAL_EGG = ITEMS.register("narwhal_spawn_egg",
        () -> new DeferredSpawnEggItem(NARWHAL, 0x1A1C22, 0xA69E96, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<Swellshark>> SWELLSHARK = ENTITIES.register("swellshark",
        () -> EntityType.Builder.of(Swellshark::new, MobCategory.WATER_AMBIENT).sized(0.60F, 0.36F).build("swellshark"));
    static final DeferredItem<DeferredSpawnEggItem> SWELLSHARK_EGG = ITEMS.register("swellshark_spawn_egg",
        () -> new DeferredSpawnEggItem(SWELLSHARK, 0xB6966C, 0x563E2C, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<BambooShark>> BAMBOO_SHARK = ENTITIES.register("brownbanded_bamboo_shark",
        () -> EntityType.Builder.of(BambooShark::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.33F).build("brownbanded_bamboo_shark"));
    static final DeferredItem<DeferredSpawnEggItem> BAMBOO_SHARK_EGG = ITEMS.register("brownbanded_bamboo_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(BAMBOO_SHARK, 0xC4A880, 0x584030, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<EpauletteShark>> EPAULETTE_SHARK = ENTITIES.register("epaulette_shark",
        () -> EntityType.Builder.of(EpauletteShark::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.33F).build("epaulette_shark"));
    static final DeferredItem<DeferredSpawnEggItem> EPAULETTE_SHARK_EGG = ITEMS.register("epaulette_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(EPAULETTE_SHARK, 0xC4A67A, 0x1A1412, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Lumpsucker>> LUMPSUCKER = ENTITIES.register("lumpsucker",
        () -> EntityType.Builder.of(Lumpsucker::new, MobCategory.WATER_AMBIENT).sized(0.43F, 0.35F).build("lumpsucker"));
    static final DeferredItem<DeferredSpawnEggItem> LUMPSUCKER_EGG = ITEMS.register("lumpsucker_spawn_egg",
        () -> new DeferredSpawnEggItem(LUMPSUCKER, 0x607A80, 0x805E3E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Trumpetfish>> TRUMPETFISH = ENTITIES.register("trumpetfish",
        () -> EntityType.Builder.of(Trumpetfish::new, MobCategory.WATER_AMBIENT).sized(0.51F, 0.22F).build("trumpetfish"));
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
        () -> EntityType.Builder.of(ElectricEel::new, MobCategory.WATER_AMBIENT).sized(0.58F, 0.30F).build("electric_eel"));
    static final DeferredItem<DeferredSpawnEggItem> ELECTRIC_EEL_EGG = ITEMS.register("electric_eel_spawn_egg",
        () -> new DeferredSpawnEggItem(ELECTRIC_EEL, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Paddlefish>> PADDLEFISH = ENTITIES.register("paddlefish",
        () -> EntityType.Builder.of(Paddlefish::new, MobCategory.WATER_AMBIENT).sized(0.84F, 0.51F).build("paddlefish"));
    static final DeferredItem<DeferredSpawnEggItem> PADDLEFISH_EGG = ITEMS.register("paddlefish_spawn_egg",
        () -> new DeferredSpawnEggItem(PADDLEFISH, 0x68727C, 0xCED0CA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<WelsCatfish>> WELS_CATFISH = ENTITIES.register("wels_catfish",
        () -> EntityType.Builder.of(WelsCatfish::new, MobCategory.WATER_AMBIENT).sized(1.05F, 0.75F).build("wels_catfish"));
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
    public static final DeferredHolder<EntityType<?>, EntityType<Pyrosome>> PYROSOME = ENTITIES.register("pyrosome",
        () -> EntityType.Builder.of(Pyrosome::new, MobCategory.WATER_AMBIENT).sized(1.0F, 1.0F).build("pyrosome"));
    static final DeferredItem<DeferredSpawnEggItem> PYROSOME_EGG = ITEMS.register("pyrosome_spawn_egg",
        () -> new DeferredSpawnEggItem(PYROSOME, 0x8EB4FA, 0xFFE092, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<Salp>> SALP = ENTITIES.register("salp",
        () -> EntityType.Builder.of(Salp::new, MobCategory.WATER_AMBIENT).sized(0.5F, 0.45F).build("salp"));
    static final DeferredItem<DeferredSpawnEggItem> SALP_EGG = ITEMS.register("salp_spawn_egg",
        () -> new DeferredSpawnEggItem(SALP, 0xC4E4EE, 0xE27C34, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<ColossalSiphonophore>> COLOSSAL_SIPHONOPHORE = ENTITIES.register("colossal_siphonophore",
        () -> EntityType.Builder.of(ColossalSiphonophore::new, MobCategory.WATER_AMBIENT).sized(1.0F, 1.0F).build("colossal_siphonophore"));
    static final DeferredItem<DeferredSpawnEggItem> COLOSSAL_SIPHONOPHORE_EGG = ITEMS.register("colossal_siphonophore_spawn_egg",
        () -> new DeferredSpawnEggItem(COLOSSAL_SIPHONOPHORE, 0xBCD0EE, 0xF6D6E2, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Tarpon>> TARPON = ENTITIES.register("tarpon",
        () -> EntityType.Builder.of(Tarpon::new, MobCategory.WATER_AMBIENT).sized(0.77F, 0.46F).build("tarpon"));
    static final DeferredItem<DeferredSpawnEggItem> TARPON_EGG = ITEMS.register("tarpon_spawn_egg",
        () -> new DeferredSpawnEggItem(TARPON, 0xB4BCB8, 0x3A3E3A, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Amberjack>> AMBERJACK = ENTITIES.register("amberjack",
        () -> EntityType.Builder.of(Amberjack::new, MobCategory.WATER_AMBIENT).sized(0.77F, 0.46F).build("amberjack"));
    static final DeferredItem<DeferredSpawnEggItem> AMBERJACK_EGG = ITEMS.register("amberjack_spawn_egg",
        () -> new DeferredSpawnEggItem(AMBERJACK, 0x6A7040, 0xD8D6C4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Cobia>> COBIA = ENTITIES.register("cobia",
        () -> EntityType.Builder.of(Cobia::new, MobCategory.WATER_AMBIENT).sized(0.73F, 0.40F).build("cobia"));
    static final DeferredItem<DeferredSpawnEggItem> COBIA_EGG = ITEMS.register("cobia_spawn_egg",
        () -> new DeferredSpawnEggItem(COBIA, 0x3A2C30, 0xD6D0CA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Sturgeon>> STURGEON = ENTITIES.register("sturgeon",
        () -> EntityType.Builder.of(Sturgeon::new, MobCategory.WATER_AMBIENT).sized(0.96F, 0.72F).build("sturgeon"));
    static final DeferredItem<DeferredSpawnEggItem> STURGEON_EGG = ITEMS.register("sturgeon_spawn_egg",
        () -> new DeferredSpawnEggItem(STURGEON, 0x48545E, 0xC2C0B4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Whalefish>> WHALEFISH = ENTITIES.register("whalefish",
        () -> EntityType.Builder.of(Whalefish::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.4F).build("whalefish"));
    static final DeferredItem<DeferredSpawnEggItem> WHALEFISH_EGG = ITEMS.register("whalefish_spawn_egg",
        () -> new DeferredSpawnEggItem(WHALEFISH, 0xE04820, 0xFA8022, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Bichir>> BICHIR = ENTITIES.register("bichir",
        () -> EntityType.Builder.of(Bichir::new, MobCategory.WATER_AMBIENT).sized(0.5F, 0.25F).build("bichir"));
    static final DeferredItem<DeferredSpawnEggItem> BICHIR_EGG = ITEMS.register("bichir_spawn_egg",
        () -> new DeferredSpawnEggItem(BICHIR, 0x7A8052, 0xE2DAAA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> CHITON = ENTITIES.register("chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.55F, 0.2F).build("chiton"));
    static final DeferredItem<DeferredSpawnEggItem> CHITON_EGG = ITEMS.register("chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(CHITON, 0x66745A, 0xB0A078, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<BlueGlaucus>> BLUE_GLAUCUS = ENTITIES.register("blue_glaucus",
        () -> EntityType.Builder.of(BlueGlaucus::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.15F).build("blue_glaucus"));
    static final DeferredItem<DeferredSpawnEggItem> BLUE_GLAUCUS_EGG = ITEMS.register("blue_glaucus_spawn_egg",
        () -> new DeferredSpawnEggItem(BLUE_GLAUCUS, 0x3468C4, 0xBED4E4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<SunflowerStar>> SUNFLOWER_STAR = ENTITIES.register("sunflower_star",
        () -> EntityType.Builder.of(SunflowerStar::new, MobCategory.WATER_AMBIENT).sized(0.95F, 0.2F).build("sunflower_star"));
    static final DeferredItem<DeferredSpawnEggItem> SUNFLOWER_STAR_EGG = ITEMS.register("sunflower_star_spawn_egg",
        () -> new DeferredSpawnEggItem(SUNFLOWER_STAR, 0xB6622E, 0x84523E, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> TAN_SAND_DOLLAR = ENTITIES.register("tan_sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.15F).build("tan_sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> TAN_SAND_DOLLAR_EGG = ITEMS.register("tan_sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(TAN_SAND_DOLLAR, 0xC2AC8C, 0x95805F, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> BROWN_SAND_DOLLAR = ENTITIES.register("brown_sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.15F).build("brown_sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> BROWN_SAND_DOLLAR_EGG = ITEMS.register("brown_sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(BROWN_SAND_DOLLAR, 0x9C8070, 0x624C40, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> GREEN_SAND_DOLLAR = ENTITIES.register("green_sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.15F).build("green_sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> GREEN_SAND_DOLLAR_EGG = ITEMS.register("green_sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(GREEN_SAND_DOLLAR, 0x969A80, 0x5C604A, new Item.Properties()));
    public static final DeferredHolder<EntityType<?>, EntityType<SandDollar>> SAND_DOLLAR = ENTITIES.register("sand_dollar",
        () -> EntityType.Builder.of(SandDollar::new, MobCategory.WATER_AMBIENT).sized(0.6F, 0.15F).build("sand_dollar"));
    static final DeferredItem<DeferredSpawnEggItem> SAND_DOLLAR_EGG = ITEMS.register("sand_dollar_spawn_egg",
        () -> new DeferredSpawnEggItem(SAND_DOLLAR, 0x60466F, 0xBCA0C4, new Item.Properties()));


    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> RED_FROGFISH = ENTITIES.register("red_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.60F, 0.52F).build("red_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> RED_FROGFISH_EGG = ITEMS.register("red_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(RED_FROGFISH, 0xC43E2E, 0x841E1E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> YELLOW_FROGFISH = ENTITIES.register("yellow_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.60F, 0.52F).build("yellow_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> YELLOW_FROGFISH_EGG = ITEMS.register("yellow_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(YELLOW_FROGFISH, 0xE4AA34, 0xC46C24, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Frogfish>> WHITE_FROGFISH = ENTITIES.register("white_frogfish",
        () -> EntityType.Builder.of(Frogfish::new, MobCategory.WATER_AMBIENT).sized(0.60F, 0.52F).build("white_frogfish"));
    static final DeferredItem<DeferredSpawnEggItem> WHITE_FROGFISH_EGG = ITEMS.register("white_frogfish_spawn_egg",
        () -> new DeferredSpawnEggItem(WHITE_FROGFISH, 0xE2DED0, 0xBA9682, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Wobbegong>> WOBBEGONG = ENTITIES.register("wobbegong",
        () -> EntityType.Builder.of(Wobbegong::new, MobCategory.WATER_AMBIENT).sized(0.81F, 0.33F).build("wobbegong"));
    static final DeferredItem<DeferredSpawnEggItem> WOBBEGONG_EGG = ITEMS.register("wobbegong_spawn_egg",
        () -> new DeferredSpawnEggItem(WOBBEGONG, 0x946A42, 0x624228, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZebraShark>> ZEBRA_SHARK = ENTITIES.register("zebra_shark",
        () -> EntityType.Builder.of(ZebraShark::new, MobCategory.WATER_AMBIENT).sized(0.94F, 0.43F).build("zebra_shark"));
    static final DeferredItem<DeferredSpawnEggItem> ZEBRA_SHARK_EGG = ITEMS.register("zebra_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(ZEBRA_SHARK, 0xC8AA74, 0x48321E, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<WhitetipReefShark>> WHITETIP_REEF_SHARK = ENTITIES.register("whitetip_reef_shark",
        () -> EntityType.Builder.of(WhitetipReefShark::new, MobCategory.WATER_AMBIENT).sized(0.94F, 0.45F).build("whitetip_reef_shark"));
    static final DeferredItem<DeferredSpawnEggItem> WHITETIP_REEF_SHARK_EGG = ITEMS.register("whitetip_reef_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(WHITETIP_REEF_SHARK, 0x697787, 0xE6E8E4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<SevengillShark>> SEVENGILL_SHARK = ENTITIES.register("sevengill_shark",
        () -> EntityType.Builder.of(SevengillShark::new, MobCategory.WATER_AMBIENT).sized(1.02F, 0.49F).build("sevengill_shark"));
    static final DeferredItem<DeferredSpawnEggItem> SEVENGILL_SHARK_EGG = ITEMS.register("sevengill_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(SEVENGILL_SHARK, 0x848A90, 0xCCCCCA, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<SandTigerShark>> SAND_TIGER_SHARK = ENTITIES.register("sand_tiger_shark",
        () -> EntityType.Builder.of(SandTigerShark::new, MobCategory.WATER_AMBIENT).sized(1.19F, 0.57F).build("sand_tiger_shark"));
    static final DeferredItem<DeferredSpawnEggItem> SAND_TIGER_SHARK_EGG = ITEMS.register("sand_tiger_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(SAND_TIGER_SHARK, 0x6A5646, 0xCEC6B8, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<LemonShark>> LEMON_SHARK = ENTITIES.register("lemon_shark",
        () -> EntityType.Builder.of(LemonShark::new, MobCategory.WATER_AMBIENT).sized(1.25F, 0.60F).build("lemon_shark"));
    static final DeferredItem<DeferredSpawnEggItem> LEMON_SHARK_EGG = ITEMS.register("lemon_shark_spawn_egg",
        () -> new DeferredSpawnEggItem(LEMON_SHARK, 0xB89E60, 0xE2D6AC, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<CongerEel>> CONGER_EEL = ENTITIES.register("conger_eel",
        () -> EntityType.Builder.of(CongerEel::new, MobCategory.WATER_AMBIENT).sized(0.74F, 0.37F).build("conger_eel"));
    static final DeferredItem<DeferredSpawnEggItem> CONGER_EEL_EGG = ITEMS.register("conger_eel_spawn_egg",
        () -> new DeferredSpawnEggItem(CONGER_EEL, 0xFFFFFF, 0xFFFFFF, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Porcupinefish>> PORCUPINEFISH = ENTITIES.register("porcupinefish",
        () -> EntityType.Builder.of(Porcupinefish::new, MobCategory.WATER_AMBIENT).sized(0.82F, 0.68F).build("porcupinefish"));
    static final DeferredItem<DeferredSpawnEggItem> PORCUPINEFISH_EGG = ITEMS.register("porcupinefish_spawn_egg",
        () -> new DeferredSpawnEggItem(PORCUPINEFISH, 0xB69C70, 0x3E2E22, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> ORANGUTAN_MALE = ENTITIES.register("orangutan_male",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(1.0F, 1.4F).build("orangutan_male"));
    static final DeferredItem<DeferredSpawnEggItem> ORANGUTAN_MALE_EGG = ITEMS.register("orangutan_male_spawn_egg",
        () -> new DeferredSpawnEggItem(ORANGUTAN_MALE, 0x964638, 0x706E70, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> ORANGUTAN_FEMALE = ENTITIES.register("orangutan_female",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.85F, 1.15F).build("orangutan_female"));
    static final DeferredItem<DeferredSpawnEggItem> ORANGUTAN_FEMALE_EGG = ITEMS.register("orangutan_female_spawn_egg",
        () -> new DeferredSpawnEggItem(ORANGUTAN_FEMALE, 0x964638, 0xB29486, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> ORANGUTAN_BABY = ENTITIES.register("orangutan_baby",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.45F, 0.6F).build("orangutan_baby"));
    static final DeferredItem<DeferredSpawnEggItem> ORANGUTAN_BABY_EGG = ITEMS.register("orangutan_baby_spawn_egg",
        () -> new DeferredSpawnEggItem(ORANGUTAN_BABY, 0xA65642, 0xB2A096, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> CHIMPANZEE = ENTITIES.register("chimpanzee",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.85F, 1.2F).build("chimpanzee"));
    static final DeferredItem<DeferredSpawnEggItem> CHIMPANZEE_EGG = ITEMS.register("chimpanzee_spawn_egg",
        () -> new DeferredSpawnEggItem(CHIMPANZEE, 0x2E2A2A, 0x967662, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> CHIMPANZEE_BABY = ENTITIES.register("chimpanzee_baby",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.4F, 0.55F).build("chimpanzee_baby"));
    static final DeferredItem<DeferredSpawnEggItem> CHIMPANZEE_BABY_EGG = ITEMS.register("chimpanzee_baby_spawn_egg",
        () -> new DeferredSpawnEggItem(CHIMPANZEE_BABY, 0x2E2A2A, 0xD8B8A2, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> LEMUR = ENTITIES.register("lemur",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.6F, 0.7F).build("lemur"));
    static final DeferredItem<DeferredSpawnEggItem> LEMUR_EGG = ITEMS.register("lemur_spawn_egg",
        () -> new DeferredSpawnEggItem(LEMUR, 0x969292, 0x221E20, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> GIBBON = ENTITIES.register("gibbon",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.55F, 0.9F).build("gibbon"));
    static final DeferredItem<DeferredSpawnEggItem> GIBBON_EGG = ITEMS.register("gibbon_spawn_egg",
        () -> new DeferredSpawnEggItem(GIBBON, 0xD4C2A4, 0x4C4446, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> GILA_MONSTER = ENTITIES.register("gila_monster",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.6F, 0.25F).build("gila_monster"));
    static final DeferredItem<DeferredSpawnEggItem> GILA_MONSTER_EGG = ITEMS.register("gila_monster_spawn_egg",
        () -> new DeferredSpawnEggItem(GILA_MONSTER, 0x26201F, 0xE08064, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> GREEN_ABALONE = ENTITIES.register("green_abalone",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.7F, 0.22F).build("green_abalone"));
    static final DeferredItem<DeferredSpawnEggItem> GREEN_ABALONE_EGG = ITEMS.register("green_abalone_spawn_egg",
        () -> new DeferredSpawnEggItem(GREEN_ABALONE, 0x6B7762, 0xAAB4B0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> CHECKERED_PERIWINKLE = ENTITIES.register("checkered_periwinkle",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.4F, 0.3F).build("checkered_periwinkle"));
    static final DeferredItem<DeferredSpawnEggItem> CHECKERED_PERIWINKLE_EGG = ITEMS.register("checkered_periwinkle_spawn_egg",
        () -> new DeferredSpawnEggItem(CHECKERED_PERIWINKLE, 0x4C443C, 0xD8D0C0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> PURPLE_OLIVE_SNAIL = ENTITIES.register("purple_olive_snail",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.4F, 0.25F).build("purple_olive_snail"));
    static final DeferredItem<DeferredSpawnEggItem> PURPLE_OLIVE_SNAIL_EGG = ITEMS.register("purple_olive_snail_spawn_egg",
        () -> new DeferredSpawnEggItem(PURPLE_OLIVE_SNAIL, 0x6C5878, 0xC8B4A4, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> MOSSY_CHITON = ENTITIES.register("mossy_chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.45F, 0.2F).build("mossy_chiton"));
    static final DeferredItem<DeferredSpawnEggItem> MOSSY_CHITON_EGG = ITEMS.register("mossy_chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(MOSSY_CHITON, 0x786848, 0x485034, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> BLACK_CHITON = ENTITIES.register("black_chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.45F, 0.2F).build("black_chiton"));
    static final DeferredItem<DeferredSpawnEggItem> BLACK_CHITON_EGG = ITEMS.register("black_chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(BLACK_CHITON, 0x3A3636, 0x80807C, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> PURPLE_CHITON = ENTITIES.register("purple_chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.45F, 0.2F).build("purple_chiton"));
    static final DeferredItem<DeferredSpawnEggItem> PURPLE_CHITON_EGG = ITEMS.register("purple_chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(PURPLE_CHITON, 0x80766E, 0x5C4456, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> BLUE_CHITON = ENTITIES.register("blue_chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.45F, 0.2F).build("blue_chiton"));
    static final DeferredItem<DeferredSpawnEggItem> BLUE_CHITON_EGG = ITEMS.register("blue_chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(BLUE_CHITON, 0x706E6C, 0x3A4C62, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Chiton>> GREEN_CHITON = ENTITIES.register("green_chiton",
        () -> EntityType.Builder.of(Chiton::new, MobCategory.WATER_AMBIENT).sized(0.45F, 0.2F).build("green_chiton"));
    static final DeferredItem<DeferredSpawnEggItem> GREEN_CHITON_EGG = ITEMS.register("green_chiton_spawn_egg",
        () -> new DeferredSpawnEggItem(GREEN_CHITON, 0x7A6040, 0x405638, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> BLACK_GIBBON = ENTITIES.register("black_gibbon",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.55F, 0.9F).build("black_gibbon"));
    static final DeferredItem<DeferredSpawnEggItem> BLACK_GIBBON_EGG = ITEMS.register("black_gibbon_spawn_egg",
        () -> new DeferredSpawnEggItem(BLACK_GIBBON, 0x262224, 0xDEDAD2, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> BROWN_GIBBON = ENTITIES.register("brown_gibbon",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.55F, 0.9F).build("brown_gibbon"));
    static final DeferredItem<DeferredSpawnEggItem> BROWN_GIBBON_EGG = ITEMS.register("brown_gibbon_spawn_egg",
        () -> new DeferredSpawnEggItem(BROWN_GIBBON, 0x886244, 0xE6DCCC, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<ZooAnimal>> GOLDEN_GIBBON = ENTITIES.register("golden_gibbon",
        () -> EntityType.Builder.<ZooAnimal>of(ZooAnimal::new, MobCategory.CREATURE).sized(0.55F, 0.9F).build("golden_gibbon"));
    static final DeferredItem<DeferredSpawnEggItem> GOLDEN_GIBBON_EGG = ITEMS.register("golden_gibbon_spawn_egg",
        () -> new DeferredSpawnEggItem(GOLDEN_GIBBON, 0xD6AA6C, 0xECD6AC, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<Penguin>> LITTLE_BLUE_PENGUIN = ENTITIES.register("little_blue_penguin",
        () -> EntityType.Builder.<Penguin>of(Penguin::new, MobCategory.CREATURE).sized(0.35F, 0.6F).build("little_blue_penguin"));
    static final DeferredItem<DeferredSpawnEggItem> LITTLE_BLUE_PENGUIN_EGG = ITEMS.register("little_blue_penguin_spawn_egg",
        () -> new DeferredSpawnEggItem(LITTLE_BLUE_PENGUIN, 0x30445E, 0xE8E7E0, new Item.Properties()));

    public static final DeferredHolder<EntityType<?>, EntityType<GiantSeaBass>> GIANT_SEA_BASS = ENTITIES.register("giant_sea_bass",
        () -> EntityType.Builder.of(GiantSeaBass::new, MobCategory.WATER_AMBIENT).sized(1.16F, 1.09F).build("giant_sea_bass"));
    static final DeferredItem<DeferredSpawnEggItem> GIANT_SEA_BASS_EGG = ITEMS.register("giant_sea_bass_spawn_egg",
        () -> new DeferredSpawnEggItem(GIANT_SEA_BASS, 0x80808A, 0x342E36, new Item.Properties()));

    public GuitarfishMod(IEventBus bus) {
        WildSpawns.init();
        FloatFish.init();
        StayIn.init();
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(GlassRefresh::load);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(GlassRefresh::tick);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(SurgePush::tick);
        NewFish.register(bus);
        StunStick.register(bus);
        Tools.register(bus);
        Nudibranchs.register(bus);
        ShoreCrabs.register(bus);
        HermitCrabs.register(bus);
        MidCrabs.register(bus);
        MoleCrabs.register(bus);
        Octopuses.register(bus);
        ENTITIES.register(bus);
        Placards.register(bus);
        TankBlocks.register(bus);
        ExhibitSigns.register(bus);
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
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLUE_SAWFISH.get(), Guitarfish.createAttributes().build()));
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
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(HORN_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BELUGA.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(NARWHAL.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SWELLSHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BAMBOO_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(EPAULETTE_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(PORT_JACKSON.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(HORN_SHARK.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(BELUGA.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(NARWHAL.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(SWELLSHARK.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(BAMBOO_SHARK.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(EPAULETTE_SHARK.get(), SpawnPlacementTypes.IN_WATER,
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
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PYROSOME.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SALP.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(COLOSSAL_SIPHONOPHORE.get(), Guitarfish.createAttributes().build()));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(GIANT_SIPHONOPHORE.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(PYROSOME.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(SALP.get(), SpawnPlacementTypes.IN_WATER,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WaterAnimal::checkSurfaceWaterAnimalSpawnRules,
            RegisterSpawnPlacementsEvent.Operation.REPLACE));
        bus.addListener((RegisterSpawnPlacementsEvent e) -> e.register(COLOSSAL_SIPHONOPHORE.get(), SpawnPlacementTypes.IN_WATER,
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
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SUNFLOWER_STAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(TAN_SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BROWN_SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GREEN_SAND_DOLLAR.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(RED_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(YELLOW_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WHITE_FROGFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WOBBEGONG.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ZEBRA_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(WHITETIP_REEF_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SEVENGILL_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(SAND_TIGER_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(LEMON_SHARK.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CONGER_EEL.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PORCUPINEFISH.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ORANGUTAN_MALE.get(), ZooAnimal.createAttributes(0.14D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ORANGUTAN_FEMALE.get(), ZooAnimal.createAttributes(0.15D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(ORANGUTAN_BABY.get(), ZooAnimal.createAttributes(0.14D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CHIMPANZEE.get(), ZooAnimal.createAttributes(0.2D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CHIMPANZEE_BABY.get(), ZooAnimal.createAttributes(0.18D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(LEMUR.get(), ZooAnimal.createAttributes(0.22D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GIBBON.get(), ZooAnimal.createAttributes(0.2D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GILA_MONSTER.get(), ZooAnimal.createAttributes(0.1D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GREEN_ABALONE.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(CHECKERED_PERIWINKLE.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PURPLE_OLIVE_SNAIL.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(MOSSY_CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLACK_CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(PURPLE_CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLUE_CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GREEN_CHITON.get(), Guitarfish.createAttributes().build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BLACK_GIBBON.get(), ZooAnimal.createAttributes(0.2D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(BROWN_GIBBON.get(), ZooAnimal.createAttributes(0.2D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GOLDEN_GIBBON.get(), ZooAnimal.createAttributes(0.2D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(LITTLE_BLUE_PENGUIN.get(), ZooAnimal.createAttributes(0.14D).build()));
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(GIANT_SEA_BASS.get(), Guitarfish.createAttributes().build()));
        ModTab.register(bus);
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(HybridVariants::recolour);
        bus.addListener(StarfishPack::add);
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                e.accept(Placards.PLACARD_ITEM.get());
                e.accept(Placards.WIDE_PLACARD_ITEM.get());
            }
        });
    }
}
