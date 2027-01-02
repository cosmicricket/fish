package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = GuitarfishMod.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GuitarfishClient {
    private static void waterFog(net.neoforged.neoforge.client.event.ViewportEvent.ComputeFogColor e) {
        net.minecraft.world.level.Level level = net.minecraft.client.Minecraft.getInstance().level;
        if (level == null) return;
        int colour = WaterColors.at(level, e.getCamera().getBlockPosition());
        if (colour < 0) return;
        int tint = WaterTints.fog(colour);
        float r = (tint >> 16 & 255) / 255.0F, g = (tint >> 8 & 255) / 255.0F, b = (tint & 255) / 255.0F;
        e.setRed(r);
        e.setGreen(g);
        e.setBlue(b);
    }

    // the sheet of water just inside thin glass takes the colour of the water it holds
    @SubscribeEvent
    public static void glassWater(net.neoforged.neoforge.client.event.RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, index) -> {
            if (level == null || pos == null) return -1;
            int colour = WaterColors.at(level, pos);
            return colour >= 0 ? WaterTints.sheet(colour) : net.minecraft.client.renderer.BiomeColors.getAverageWaterColor(level, pos);
        }, TankBlocks.THIN_GLASS.get(), TankBlocks.FRAMED_GLASS.get(), TankBlocks.HALF_FRAMED_GLASS.get());
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ExhibitSigns.TYPES.forEach(net.minecraft.client.renderer.Sheets::addWoodType);
            // looking around inside a tinted tank, the murk takes the tank's colour too
            net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(GuitarfishClient::waterFog);
            // if the hook took, the colour is in the real water and shaders treat it as water
            TintedWaterBlock.realTint = java.util.Arrays.stream(net.minecraft.client.renderer.BiomeColors.class.getDeclaredMethods())
                    .anyMatch(method -> method.getName().contains("guitarfishTint"));
            TankBlocks.WATERS.forEach(water -> ItemBlockRenderTypes.setRenderLayer(water.get(), RenderType.translucent()));
            TankBlocks.WAVES.forEach(wave -> ItemBlockRenderTypes.setRenderLayer(wave.get(), RenderType.translucent()));
            ShaderPatch.run(net.minecraft.client.Minecraft.getInstance().gameDirectory.toPath().resolve("shaderpacks"));
            for (String id : WaterColors.IDS) {
                ItemBlockRenderTypes.setRenderLayer(net.minecraft.core.registries.BuiltInRegistries.BLOCK.get(
                        ResourceLocation.fromNamespaceAndPath("guitarfish", id + "_light")), RenderType.cutout());
            }
            // cut out, not see-through blending: the clear middle is not drawn at all, so panes never stack up a tint
            for (var glass : java.util.List.of(TankBlocks.THIN_GLASS, TankBlocks.HALF_THIN_GLASS, TankBlocks.FRAMED_GLASS,
                    TankBlocks.HALF_FRAMED_GLASS, TankBlocks.GLASS_FLOOR, TankBlocks.VERTICAL_GLASS)) {
                ItemBlockRenderTypes.setRenderLayer(glass.get(), RenderType.cutout());
            }
        });
    }

    static final ModelLayerLocation GUITARFISH = layer("guitarfish");
    static final ModelLayerLocation BOWMOUTH = layer("bowmouth");
    static final ModelLayerLocation ALLIGATOR_GAR = layer("alligator_gar");
    static final ModelLayerLocation SAWFISH = layer("sawfish");
    static final ModelLayerLocation GOLIATH_GROUPER = layer("goliath_grouper");
    static final ModelLayerLocation BAT_RAY = layer("bat_ray");
    static final ModelLayerLocation ARCHERFISH = layer("archerfish");

    static final ModelLayerLocation NURSE_SHARK = layer("nurse_shark");
    static final ModelLayerLocation PORT_JACKSON = layer("port_jackson_shark");
    static final ModelLayerLocation BELUGA = layer("beluga");
    static final ModelLayerLocation NARWHAL = layer("narwhal");
    static final ModelLayerLocation SWELLSHARK = layer("swellshark");
    static final ModelLayerLocation BAMBOO_SHARK = layer("brownbanded_bamboo_shark");
    static final ModelLayerLocation EPAULETTE_SHARK = layer("epaulette_shark");
    static final ModelLayerLocation LUMPSUCKER = layer("lumpsucker");
    static final ModelLayerLocation TRUMPETFISH = layer("trumpetfish");
    static final ModelLayerLocation PIPEFISH = layer("pipefish");

    static final ModelLayerLocation ELECTRIC_EEL = layer("electric_eel");
    static final ModelLayerLocation PADDLEFISH = layer("paddlefish");

    static final ModelLayerLocation WELS_CATFISH = layer("wels_catfish");
    static final ModelLayerLocation SIPHONOPHORE = layer("siphonophore");
    static final ModelLayerLocation GIANT_SIPHONOPHORE = layer("giant_siphonophore");
    static final ModelLayerLocation COLOSSAL_SIPHONOPHORE = layer("colossal_siphonophore");
    static final ModelLayerLocation PYROSOME = layer("pyrosome");
    static final ModelLayerLocation SALP = layer("salp");

    static final ModelLayerLocation TARPON = layer("tarpon");
    static final ModelLayerLocation AMBERJACK = layer("amberjack");
    static final ModelLayerLocation COBIA = layer("cobia");

    static final ModelLayerLocation STURGEON = layer("sturgeon");
    static final ModelLayerLocation WHALEFISH = layer("whalefish");

    static final ModelLayerLocation BICHIR = layer("bichir");

    static final ModelLayerLocation CHITON = layer("chiton");

    static final ModelLayerLocation BLUE_GLAUCUS = layer("blue_glaucus");

    static final ModelLayerLocation SUNFLOWER_STAR = layer("sunflower_star");
    static final ModelLayerLocation SAND_DOLLAR = layer("sand_dollar");

    static final ModelLayerLocation RED_FROGFISH = layer("red_frogfish");

    static final ModelLayerLocation WOBBEGONG = layer("wobbegong");

    static final ModelLayerLocation ZEBRA_SHARK = layer("zebra_shark");
    static final ModelLayerLocation WHITETIP_REEF_SHARK = layer("whitetip_reef_shark");
    static final ModelLayerLocation SEVENGILL_SHARK = layer("sevengill_shark");
    static final ModelLayerLocation SAND_TIGER_SHARK = layer("sand_tiger_shark");
    static final ModelLayerLocation LEMON_SHARK = layer("lemon_shark");

    static final ModelLayerLocation CONGER_EEL = layer("conger_eel");

    static final ModelLayerLocation PORCUPINEFISH = layer("porcupinefish");

    static final ModelLayerLocation GIANT_SEA_BASS = layer("giant_sea_bass");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, name), "main");
    }

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(GUITARFISH, GuitarfishModel::createLayer);
        e.registerLayerDefinition(BOWMOUTH, BowmouthModel::createLayer);
        e.registerLayerDefinition(ALLIGATOR_GAR, AlligatorGarModel::createLayer);
        e.registerLayerDefinition(SAWFISH, SawfishModel::createLayer);
        e.registerLayerDefinition(GOLIATH_GROUPER, GoliathGrouperModel::createLayer);
        e.registerLayerDefinition(BAT_RAY, BatRayModel::createLayer);
        e.registerLayerDefinition(ARCHERFISH, ArcherfishModel::createLayer);
        e.registerLayerDefinition(GIANT_SEA_BASS, GiantSeaBassModel::createLayer);
        e.registerLayerDefinition(PORCUPINEFISH, PorcupinefishModel::createLayer);
        e.registerLayerDefinition(CONGER_EEL, CongerEelModel::createLayer);
        e.registerLayerDefinition(ZEBRA_SHARK, ZebraSharkModel::createLayer);
        e.registerLayerDefinition(WHITETIP_REEF_SHARK, WhitetipReefSharkModel::createLayer);
        e.registerLayerDefinition(SEVENGILL_SHARK, SevengillSharkModel::createLayer);
        e.registerLayerDefinition(SAND_TIGER_SHARK, SandTigerSharkModel::createLayer);
        e.registerLayerDefinition(LEMON_SHARK, LemonSharkModel::createLayer);
        e.registerLayerDefinition(WOBBEGONG, WobbegongModel::createLayer);
        e.registerLayerDefinition(RED_FROGFISH, FrogfishModel::createLayer);
        e.registerLayerDefinition(SUNFLOWER_STAR, SunflowerStarModel::createLayer);
        e.registerLayerDefinition(SAND_DOLLAR, SandDollarModel::createLayer);
        e.registerLayerDefinition(BLUE_GLAUCUS, BlueGlaucusModel::createLayer);
        e.registerLayerDefinition(CHITON, ChitonModel::createLayer);
        e.registerLayerDefinition(layer("little_blue_penguin"), PenguinLayer::create);
        e.registerLayerDefinition(layer("black_gibbon"), BlackGibbonLayer::create);
        e.registerLayerDefinition(layer("brown_gibbon"), BrownGibbonLayer::create);
        e.registerLayerDefinition(layer("golden_gibbon"), GoldenGibbonLayer::create);
        e.registerLayerDefinition(layer("orangutan_male"), OrangutanMaleLayer::create);
        e.registerLayerDefinition(layer("orangutan_female"), OrangutanFemaleLayer::create);
        e.registerLayerDefinition(layer("orangutan_baby"), OrangutanBabyLayer::create);
        e.registerLayerDefinition(layer("chimpanzee"), ChimpanzeeLayer::create);
        e.registerLayerDefinition(layer("chimpanzee_baby"), ChimpanzeeBabyLayer::create);
        e.registerLayerDefinition(layer("lemur"), LemurLayer::create);
        e.registerLayerDefinition(layer("gibbon"), GibbonLayer::create);
        e.registerLayerDefinition(layer("gila_monster"), GilaMonsterLayer::create);
        e.registerLayerDefinition(layer("tide_snail"), TideSnailModel::createLayer);
        e.registerLayerDefinition(layer("green_abalone"), GreenAbaloneModel::createLayer);
        e.registerLayerDefinition(layer("periwinkle"), PeriwinkleModel::createLayer);
        e.registerLayerDefinition(layer("mossy_chiton"), MossyChitonLayer::create);
        e.registerLayerDefinition(layer("black_chiton"), BlackChitonLayer::create);
        e.registerLayerDefinition(layer("purple_chiton"), PurpleChitonLayer::create);
        e.registerLayerDefinition(layer("blue_chiton"), BlueChitonLayer::create);
        e.registerLayerDefinition(layer("green_chiton"), GreenChitonLayer::create);
        e.registerLayerDefinition(BICHIR, BichirModel::createLayer);
        e.registerLayerDefinition(STURGEON, SturgeonModel::createLayer);
        e.registerLayerDefinition(WHALEFISH, WhalefishModel::createLayer);
        e.registerLayerDefinition(TARPON, TarponModel::createLayer);
        e.registerLayerDefinition(AMBERJACK, AmberjackModel::createLayer);
        e.registerLayerDefinition(COBIA, CobiaModel::createLayer);
        e.registerLayerDefinition(WELS_CATFISH, WelsCatfishModel::createLayer);
        e.registerLayerDefinition(SIPHONOPHORE, SiphonophoreModel::createLayer);
        e.registerLayerDefinition(GIANT_SIPHONOPHORE, GiantSiphonophoreModel::createLayer);
        e.registerLayerDefinition(COLOSSAL_SIPHONOPHORE, ColossalSiphonophoreModel::createLayer);
        e.registerLayerDefinition(PYROSOME, PyrosomeModel::createLayer);
        e.registerLayerDefinition(SALP, SalpModel::createLayer);
        e.registerLayerDefinition(ELECTRIC_EEL, ElectricEelModel::createLayer);
        e.registerLayerDefinition(PADDLEFISH, PaddlefishModel::createLayer);
        e.registerLayerDefinition(NURSE_SHARK, NurseSharkModel::createLayer);
        e.registerLayerDefinition(PORT_JACKSON, PortJacksonModel::createLayer);
        e.registerLayerDefinition(BELUGA, BelugaModel::createLayer);
        e.registerLayerDefinition(NARWHAL, NarwhalModel::createLayer);
        e.registerLayerDefinition(SWELLSHARK, SwellsharkModel::createLayer);
        e.registerLayerDefinition(BAMBOO_SHARK, BambooSharkModel::createLayer);
        e.registerLayerDefinition(EPAULETTE_SHARK, EpauletteSharkModel::createLayer);
        // the horn shark wears its own coat on the same body
        e.registerLayerDefinition(LUMPSUCKER, LumpsuckerModel::createLayer);
        e.registerLayerDefinition(TRUMPETFISH, TrumpetfishModel::createLayer);
        e.registerLayerDefinition(PIPEFISH, PipefishModel::createLayer);
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerBlockEntityRenderer(ExhibitSigns.ENTITY.get(), net.minecraft.client.renderer.blockentity.SignRenderer::new);
        e.registerBlockEntityRenderer(TankBlocks.MUSSEL_ENTITY.get(), context -> new MusselRenderer());
        e.registerBlockEntityRenderer(TankBlocks.SUNBEAM_ENTITY.get(), context -> new SunbeamRenderer());
        e.registerEntityRenderer(StunStick.BOLT.get(), net.minecraft.client.renderer.entity.ThrownItemRenderer::new);
        e.registerBlockEntityRenderer(TankBlocks.BACKDROP_ENTITY.get(), context -> new SeaBackdropRenderer());
        e.registerBlockEntityRenderer(TankBlocks.FACADE_ENTITY.get(), context -> new FacadeRenderer());
        e.registerEntityRenderer(GuitarfishMod.GUITARFISH.get(),
            c -> new FishRenderer<>(c, new GuitarfishModel(c.bakeLayer(GUITARFISH)), 0.5F, "guitarfish"));
        e.registerEntityRenderer(GuitarfishMod.BOWMOUTH.get(),
            c -> new FishRenderer<>(c, new BowmouthModel(c.bakeLayer(BOWMOUTH)), 0.5F, "bowmouth"));
        e.registerEntityRenderer(GuitarfishMod.ALLIGATOR_GAR.get(),
            c -> new FishRenderer<>(c, new AlligatorGarModel(c.bakeLayer(ALLIGATOR_GAR)), 0.5F, "alligator_gar"));
        e.registerEntityRenderer(GuitarfishMod.SAWFISH.get(),
            c -> new FishRenderer<>(c, new SawfishModel(c.bakeLayer(SAWFISH)), 0.7F, "sawfish"));
        e.registerEntityRenderer(GuitarfishMod.BLUE_SAWFISH.get(),
            c -> new FishRenderer<>(c, new SawfishModel(c.bakeLayer(SAWFISH)), 0.7F, "blue_sawfish"));
        e.registerEntityRenderer(GuitarfishMod.GOLIATH_GROUPER.get(),
            c -> new FishRenderer<>(c, new GoliathGrouperModel(c.bakeLayer(GOLIATH_GROUPER)), 0.8F, "goliath_grouper"));
        e.registerEntityRenderer(GuitarfishMod.BAT_RAY.get(),
            c -> new FishRenderer<>(c, new BatRayModel(c.bakeLayer(BAT_RAY)), 0.3F, "bat_ray"));
        e.registerEntityRenderer(GuitarfishMod.ARCHERFISH.get(),
            c -> new FishRenderer<>(c, new ArcherfishModel(c.bakeLayer(ARCHERFISH)), 0.16F, "archerfish"));
        e.registerEntityRenderer(GuitarfishMod.GIANT_SEA_BASS.get(),
            c -> new FishRenderer<>(c, new GiantSeaBassModel(c.bakeLayer(GIANT_SEA_BASS)), 0.8F, "giant_sea_bass"));
        e.registerEntityRenderer(GuitarfishMod.PORCUPINEFISH.get(),
            c -> new FishRenderer<>(c, new PorcupinefishModel(c.bakeLayer(PORCUPINEFISH)), 0.25F, "porcupinefish"));
        e.registerEntityRenderer(GuitarfishMod.CONGER_EEL.get(),
            c -> new FishRenderer<>(c, new CongerEelModel(c.bakeLayer(CONGER_EEL)), 0.4F, "conger_eel"));
        e.registerEntityRenderer(GuitarfishMod.ZEBRA_SHARK.get(),
            c -> new FishRenderer<>(c, new ZebraSharkModel(c.bakeLayer(ZEBRA_SHARK)), 0.7F, "zebra_shark"));
        e.registerEntityRenderer(GuitarfishMod.WHITETIP_REEF_SHARK.get(),
            c -> new FishRenderer<>(c, new WhitetipReefSharkModel(c.bakeLayer(WHITETIP_REEF_SHARK)), 0.7F, "whitetip_reef_shark"));
        e.registerEntityRenderer(GuitarfishMod.SEVENGILL_SHARK.get(),
            c -> new FishRenderer<>(c, new SevengillSharkModel(c.bakeLayer(SEVENGILL_SHARK)), 0.76F, "sevengill_shark"));
        e.registerEntityRenderer(GuitarfishMod.SAND_TIGER_SHARK.get(),
            c -> new FishRenderer<>(c, new SandTigerSharkModel(c.bakeLayer(SAND_TIGER_SHARK)), 0.88F, "sand_tiger_shark"));
        e.registerEntityRenderer(GuitarfishMod.LEMON_SHARK.get(),
            c -> new FishRenderer<>(c, new LemonSharkModel(c.bakeLayer(LEMON_SHARK)), 0.93F, "lemon_shark"));
        e.registerEntityRenderer(GuitarfishMod.WOBBEGONG.get(),
            c -> new FishRenderer<>(c, new WobbegongModel(c.bakeLayer(WOBBEGONG)), 0.6F, "wobbegong"));
        e.registerEntityRenderer(GuitarfishMod.WHITE_FROGFISH.get(),
            c -> new FishRenderer<>(c, new FrogfishModel(c.bakeLayer(RED_FROGFISH)), 0.2F, "white_frogfish"));
        e.registerEntityRenderer(GuitarfishMod.YELLOW_FROGFISH.get(),
            c -> new FishRenderer<>(c, new FrogfishModel(c.bakeLayer(RED_FROGFISH)), 0.2F, "yellow_frogfish"));
        e.registerEntityRenderer(GuitarfishMod.RED_FROGFISH.get(),
            c -> new FishRenderer<>(c, new FrogfishModel(c.bakeLayer(RED_FROGFISH)), 0.2F, "red_frogfish"));
        e.registerEntityRenderer(GuitarfishMod.SUNFLOWER_STAR.get(),
            c -> new FishRenderer<>(c, new SunflowerStarModel(c.bakeLayer(SUNFLOWER_STAR)), 0.5F, "sunflower_star"));
        e.registerEntityRenderer(GuitarfishMod.TAN_SAND_DOLLAR.get(),
            c -> new FishRenderer<>(c, new SandDollarModel(c.bakeLayer(SAND_DOLLAR)), 0.12F, "tan_sand_dollar"));
        e.registerEntityRenderer(GuitarfishMod.BROWN_SAND_DOLLAR.get(),
            c -> new FishRenderer<>(c, new SandDollarModel(c.bakeLayer(SAND_DOLLAR)), 0.12F, "brown_sand_dollar"));
        e.registerEntityRenderer(GuitarfishMod.GREEN_SAND_DOLLAR.get(),
            c -> new FishRenderer<>(c, new SandDollarModel(c.bakeLayer(SAND_DOLLAR)), 0.12F, "green_sand_dollar"));
        e.registerEntityRenderer(GuitarfishMod.SAND_DOLLAR.get(),
            c -> new FishRenderer<>(c, new SandDollarModel(c.bakeLayer(SAND_DOLLAR)), 0.12F, "sand_dollar"));
        e.registerEntityRenderer(GuitarfishMod.BLUE_GLAUCUS.get(),
            c -> new FishRenderer<>(c, new BlueGlaucusModel(c.bakeLayer(BLUE_GLAUCUS)), 0.08F, "blue_glaucus"));
        e.registerEntityRenderer(GuitarfishMod.CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonModel(c.bakeLayer(CHITON)), 0.12F, "chiton"));
        e.registerEntityRenderer(GuitarfishMod.ORANGUTAN_MALE.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("orangutan_male")), false), 0.6F, "orangutan_male"));
        e.registerEntityRenderer(GuitarfishMod.ORANGUTAN_FEMALE.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("orangutan_female")), false), 0.5F, "orangutan_female"));
        e.registerEntityRenderer(GuitarfishMod.ORANGUTAN_BABY.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("orangutan_baby")), false), 0.25F, "orangutan_baby"));
        e.registerEntityRenderer(GuitarfishMod.CHIMPANZEE.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("chimpanzee")), false), 0.5F, "chimpanzee"));
        e.registerEntityRenderer(GuitarfishMod.CHIMPANZEE_BABY.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("chimpanzee_baby")), false), 0.25F, "chimpanzee_baby"));
        e.registerEntityRenderer(GuitarfishMod.LEMUR.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("lemur")), false), 0.3F, "lemur"));
        e.registerEntityRenderer(GuitarfishMod.GIBBON.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("gibbon")), false), 0.3F, "gibbon"));
        e.registerEntityRenderer(GuitarfishMod.GILA_MONSTER.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("gila_monster")), true), 0.3F, "gila_monster"));
        e.registerEntityRenderer(GuitarfishMod.GREEN_ABALONE.get(),
            c -> new FishRenderer<>(c, new GreenAbaloneModel(c.bakeLayer(layer("green_abalone"))), 0.18F, "green_abalone"));
        e.registerEntityRenderer(GuitarfishMod.CHECKERED_PERIWINKLE.get(),
            c -> new FishRenderer<>(c, new PeriwinkleModel(c.bakeLayer(layer("periwinkle"))), 0.08F, "checkered_periwinkle"));
        e.registerEntityRenderer(GuitarfishMod.PURPLE_OLIVE_SNAIL.get(),
            c -> new FishRenderer<>(c, new TideSnailModel(c.bakeLayer(layer("tide_snail"))), 0.08F, "purple_olive_snail"));
        e.registerEntityRenderer(GuitarfishMod.MOSSY_CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonShellModel(c.bakeLayer(layer("mossy_chiton"))), 0.12F, "mossy_chiton"));
        e.registerEntityRenderer(GuitarfishMod.BLACK_CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonShellModel(c.bakeLayer(layer("black_chiton"))), 0.12F, "black_chiton"));
        e.registerEntityRenderer(GuitarfishMod.PURPLE_CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonShellModel(c.bakeLayer(layer("purple_chiton"))), 0.12F, "purple_chiton"));
        e.registerEntityRenderer(GuitarfishMod.BLUE_CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonShellModel(c.bakeLayer(layer("blue_chiton"))), 0.12F, "blue_chiton"));
        e.registerEntityRenderer(GuitarfishMod.GREEN_CHITON.get(),
            c -> new FishRenderer<>(c, new ChitonShellModel(c.bakeLayer(layer("green_chiton"))), 0.12F, "green_chiton"));
        e.registerEntityRenderer(GuitarfishMod.BLACK_GIBBON.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("black_gibbon")), false), 0.3F, "black_gibbon"));
        e.registerEntityRenderer(GuitarfishMod.BROWN_GIBBON.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("brown_gibbon")), false), 0.3F, "brown_gibbon"));
        e.registerEntityRenderer(GuitarfishMod.GOLDEN_GIBBON.get(),
            c -> new FishRenderer<>(c, new ZooModel(c.bakeLayer(layer("golden_gibbon")), false), 0.3F, "golden_gibbon"));
        e.registerEntityRenderer(GuitarfishMod.LITTLE_BLUE_PENGUIN.get(),
            c -> new FishRenderer<>(c, new PenguinModel(c.bakeLayer(layer("little_blue_penguin"))), 0.18F, "little_blue_penguin"));
        e.registerEntityRenderer(GuitarfishMod.BICHIR.get(),
            c -> new FishRenderer<>(c, new BichirModel(c.bakeLayer(BICHIR)), 0.15F, "bichir"));
        e.registerEntityRenderer(GuitarfishMod.STURGEON.get(),
            c -> new FishRenderer<>(c, new SturgeonModel(c.bakeLayer(STURGEON)), 0.7F, "sturgeon"));
        e.registerEntityRenderer(GuitarfishMod.WHALEFISH.get(),
            c -> new FishRenderer<>(c, new WhalefishModel(c.bakeLayer(WHALEFISH)), 0.25F, "whalefish"));
        e.registerEntityRenderer(GuitarfishMod.TARPON.get(),
            c -> new FishRenderer<>(c, new TarponModel(c.bakeLayer(TARPON)), 0.6F, "tarpon"));
        e.registerEntityRenderer(GuitarfishMod.AMBERJACK.get(),
            c -> new FishRenderer<>(c, new AmberjackModel(c.bakeLayer(AMBERJACK)), 0.6F, "amberjack"));
        e.registerEntityRenderer(GuitarfishMod.COBIA.get(),
            c -> new FishRenderer<>(c, new CobiaModel(c.bakeLayer(COBIA)), 0.6F, "cobia"));
        e.registerEntityRenderer(GuitarfishMod.WELS_CATFISH.get(),
            c -> new FishRenderer<>(c, new WelsCatfishModel(c.bakeLayer(WELS_CATFISH)), 0.66F, "wels_catfish"));
        e.registerEntityRenderer(GuitarfishMod.SIPHONOPHORE.get(),
            c -> new FishRenderer<>(c, new SiphonophoreModel(c.bakeLayer(SIPHONOPHORE)), 0F, "siphonophore"));
        e.registerEntityRenderer(GuitarfishMod.COLOSSAL_SIPHONOPHORE.get(),
            c -> new FishRenderer<>(c, new ColossalSiphonophoreModel(c.bakeLayer(COLOSSAL_SIPHONOPHORE)), 0F, "colossal_siphonophore"));
        e.registerEntityRenderer(GuitarfishMod.SALP.get(),
            c -> new FishRenderer<>(c, new SalpModel(c.bakeLayer(SALP)), 0F, "salp"));
        e.registerEntityRenderer(GuitarfishMod.PYROSOME.get(),
            c -> new FishRenderer<>(c, new PyrosomeModel(c.bakeLayer(PYROSOME)), 0F, "pyrosome"));
        e.registerEntityRenderer(GuitarfishMod.GIANT_SIPHONOPHORE.get(),
            c -> new FishRenderer<>(c, new GiantSiphonophoreModel(c.bakeLayer(GIANT_SIPHONOPHORE)), 0F, "giant_siphonophore"));
        e.registerEntityRenderer(GuitarfishMod.ELECTRIC_EEL.get(),
            c -> new FishRenderer<>(c, new ElectricEelModel(c.bakeLayer(ELECTRIC_EEL)), 0.4F, "electric_eel"));
        e.registerEntityRenderer(GuitarfishMod.PADDLEFISH.get(),
            c -> new FishRenderer<>(c, new PaddlefishModel(c.bakeLayer(PADDLEFISH)), 0.5F, "paddlefish"));
        e.registerEntityRenderer(GuitarfishMod.NURSE_SHARK.get(),
            c -> new FishRenderer<>(c, new NurseSharkModel(c.bakeLayer(NURSE_SHARK)), 0.8F, "nurse_shark"));
        e.registerEntityRenderer(GuitarfishMod.EPAULETTE_SHARK.get(),
            c -> new FishRenderer<>(c, new EpauletteSharkModel(c.bakeLayer(EPAULETTE_SHARK)), 0.4F, "epaulette_shark"));
        e.registerEntityRenderer(GuitarfishMod.BAMBOO_SHARK.get(),
            c -> new FishRenderer<>(c, new BambooSharkModel(c.bakeLayer(BAMBOO_SHARK)), 0.4F, "brownbanded_bamboo_shark"));
        e.registerEntityRenderer(GuitarfishMod.SWELLSHARK.get(),
            c -> new FishRenderer<>(c, new SwellsharkModel(c.bakeLayer(SWELLSHARK)), 0.4F, "swellshark"));
        e.registerEntityRenderer(GuitarfishMod.NARWHAL.get(),
            c -> new FishRenderer<>(c, new NarwhalModel(c.bakeLayer(NARWHAL)), 0.9F, "narwhal"));
        e.registerEntityRenderer(GuitarfishMod.BELUGA.get(),
            c -> new FishRenderer<>(c, new BelugaModel(c.bakeLayer(BELUGA)), 0.9F, "beluga"));
        e.registerEntityRenderer(GuitarfishMod.HORN_SHARK.get(),
            c -> new FishRenderer<>(c, new PortJacksonModel(c.bakeLayer(PORT_JACKSON)), 0.5F, "horn_shark"));
        e.registerEntityRenderer(GuitarfishMod.PORT_JACKSON.get(),
            c -> new FishRenderer<>(c, new PortJacksonModel(c.bakeLayer(PORT_JACKSON)), 0.5F, "port_jackson_shark"));
        e.registerEntityRenderer(GuitarfishMod.LUMPSUCKER.get(),
            c -> new FishRenderer<>(c, new LumpsuckerModel(c.bakeLayer(LUMPSUCKER)), 0.1F, "lumpsucker"));
        e.registerEntityRenderer(GuitarfishMod.TRUMPETFISH.get(),
            c -> new FishRenderer<>(c, new TrumpetfishModel(c.bakeLayer(TRUMPETFISH)), 0.3F, "trumpetfish"));
        e.registerEntityRenderer(GuitarfishMod.PIPEFISH.get(),
            c -> new FishRenderer<>(c, new PipefishModel(c.bakeLayer(PIPEFISH)), 0.1F, "pipefish"));
        e.registerEntityRenderer(GuitarfishMod.COWNOSE_RAY.get(),
            c -> new FishRenderer<>(c, new BatRayModel(c.bakeLayer(BAT_RAY)), 0.3F, "cownose_ray"));
    }

    static class FishRenderer<T extends Mob, M extends EntityModel<T>> extends MobRenderer<T, M> {
        private final ResourceLocation texture;

        FishRenderer(EntityRendererProvider.Context ctx, M model, float shadow, String name) {
            super(ctx, model, shadow);
            this.texture = ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/" + name + ".png");
            // siphonophore tentacles glow (full bright, picked up by shaders)
            if (name.endsWith("siphonophore") || name.equals("pyrosome")) {
                ResourceLocation glow = ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/" + name + "_glow.png");
                addLayer(new EyesLayer<T, M>(this) {
        @Override
                    public RenderType renderType() { return RenderType.eyes(glow); }
                });
            }
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(T e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent && !(e instanceof Drifter)) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(T e) { return texture; }

        @Override
        protected void scale(T e, PoseStack pose, float partial) {
            if (e instanceof LemonShark) pose.scale(1.333F, 1.333F, 1.333F);
            if (e instanceof SandTigerShark) pose.scale(1.263F, 1.263F, 1.263F);
            if (e instanceof SevengillShark) pose.scale(1.081F, 1.081F, 1.081F);
            if (e instanceof Bichir) pose.scale(0.42F, 0.42F, 0.42F);
            if (e instanceof Penguin) pose.scale(1.215F, 1.215F, 1.215F);
            if (e.getType() == GuitarfishMod.GREEN_ABALONE.get()) pose.scale(0.65F, 0.65F, 0.65F);
            else if (e.getType() == GuitarfishMod.MOSSY_CHITON.get() || e.getType() == GuitarfishMod.BLACK_CHITON.get() || e.getType() == GuitarfishMod.PURPLE_CHITON.get() || e.getType() == GuitarfishMod.BLUE_CHITON.get() || e.getType() == GuitarfishMod.GREEN_CHITON.get()) pose.scale(0.5F, 0.5F, 0.5F);
            else if (e.getType() == GuitarfishMod.CHECKERED_PERIWINKLE.get() || e.getType() == GuitarfishMod.PURPLE_OLIVE_SNAIL.get()) pose.scale(0.4F, 0.4F, 0.4F);
            else if (e instanceof Chiton && !(e instanceof SunflowerStar) && !(e instanceof SandDollar)) pose.scale(0.3F, 0.3F, 0.3F);
            if (e.getType() == GuitarfishMod.ORANGUTAN_MALE.get()) pose.scale(0.65F, 0.65F, 0.65F);
            if (e.getType() == GuitarfishMod.ORANGUTAN_FEMALE.get()) pose.scale(0.55F, 0.55F, 0.55F);
            if (e.getType() == GuitarfishMod.ORANGUTAN_BABY.get()) pose.scale(0.42F, 0.42F, 0.42F);
            if (e.getType() == GuitarfishMod.CHIMPANZEE.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.CHIMPANZEE_BABY.get()) pose.scale(0.4F, 0.4F, 0.4F);
            if (e.getType() == GuitarfishMod.LEMUR.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.BLACK_GIBBON.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.BROWN_GIBBON.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.GOLDEN_GIBBON.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.GIBBON.get()) pose.scale(0.6F, 0.6F, 0.6F);
            if (e.getType() == GuitarfishMod.GILA_MONSTER.get()) pose.scale(0.5F, 0.5F, 0.5F);
            if (e instanceof BlueGlaucus) pose.scale(0.2F, 0.2F, 0.2F);
            if (e instanceof SandDollar) pose.scale(0.68F, 0.68F, 0.68F);
            if (e instanceof Frogfish) pose.scale(0.97F, 0.97F, 0.97F);
            if (e instanceof GiantSeaBass) pose.scale(1.295F, 1.295F, 1.295F);
            if (e instanceof Wobbegong) pose.scale(0.719F, 0.719F, 0.719F);
            if (e instanceof ZebraShark) pose.scale(1.05F, 1.05F, 1.05F);
            if (e instanceof Porcupinefish) pose.scale(1.6F, 1.6F, 1.6F);
            if (e instanceof GoliathGrouper) pose.scale(1.511F, 1.511F, 1.511F);
            if (e instanceof AlligatorGar) pose.scale(1.55F, 1.55F, 1.55F);
            if (e instanceof BatRay) pose.scale(0.6F, 0.6F, 0.6F);
            if (e instanceof Archerfish) pose.scale(0.44F, 0.44F, 0.44F);
            if (e instanceof Bowmouth && !(e instanceof Sawfish)) pose.scale(0.55F, 0.55F, 0.55F);
            if (e instanceof Sawfish) pose.scale(0.65F, 0.65F, 0.65F);
            if (e instanceof Sturgeon) pose.scale(0.827F, 0.827F, 0.827F);
            if (e instanceof Whalefish) pose.scale(0.36F, 0.36F, 0.36F);
            if (e instanceof Tarpon) pose.scale(1.046F, 1.046F, 1.046F);
            if (e instanceof Amberjack) pose.scale(1.300F, 1.300F, 1.300F);
            if (e instanceof Cobia) pose.scale(1.217F, 1.217F, 1.217F);
            if (e instanceof WelsCatfish) pose.scale(0.823F, 0.785F, 0.598F);
            if (e instanceof Paddlefish) pose.scale(0.827F, 0.827F, 0.827F);
            if (e instanceof NurseShark) pose.scale(1.05F, 1.05F, 1.05F);
            if (e instanceof EpauletteShark) pose.scale(0.653F, 0.653F, 0.653F);
            if (e instanceof BambooShark) pose.scale(0.653F, 0.653F, 0.653F);
            if (e instanceof Swellshark) pose.scale(0.769F, 0.769F, 0.769F);
            if (e instanceof Narwhal) pose.scale(1.340F, 1.340F, 1.340F);
            if (e instanceof Beluga) pose.scale(1.250F, 1.250F, 1.250F);
            if (e instanceof PortJackson || e instanceof HornShark) pose.scale(0.9F, 0.9F, 0.9F);
            if (e instanceof GiantSiphonophore) pose.scale(0.8F, 0.8F, 0.8F);
            if (e instanceof Lumpsucker) pose.scale(0.75F, 0.75F, 0.75F);
            if (e instanceof Trumpetfish) pose.scale(0.625F, 0.625F, 0.471F);
            if (e instanceof Pipefish) pose.scale(0.42F, 0.42F, 0.42F);
        }

        // belly against whatever face it holds, nose the way it is heading
        private static void lieOn(Chiton e, PoseStack pose, float bob, float scale) {
            net.minecraft.core.Direction face = e.face(), head = e.heading();
            if (head.getAxis() == face.getAxis()) head = face.getAxis().isVertical() ? net.minecraft.core.Direction.SOUTH : net.minecraft.core.Direction.UP;
            org.joml.Vector3f up = face.getOpposite().step(), ahead = head.step();
            org.joml.Vector3f side = new org.joml.Vector3f(ahead).cross(up);
            org.joml.Quaternionf turn = new org.joml.Matrix3f(side, up, new org.joml.Vector3f(ahead).negate())
                    .getNormalizedRotation(new org.joml.Quaternionf());
            float half = face.getAxis().isVertical() ? e.getBbHeight() / 2.0F : e.getBbWidth() / 2.0F;
            org.joml.Vector3f shift = face.step().mul(half).add(0.0F, e.getBbHeight() / 2.0F, 0.0F).div(scale);
            float t = e.shownAt < 0.0F ? 1.0F : net.minecraft.util.Mth.clamp((bob - e.shownAt) * 0.15F, 0.0F, 1.0F);
            e.shownAt = bob;
            e.shownTurn.slerp(turn, t);
            e.shownShift.lerp(shift, t);
            pose.translate(e.shownShift.x, e.shownShift.y, e.shownShift.z);
            pose.mulPose(e.shownTurn);
        }

        @Override
        protected void setupRotations(T e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            if (e instanceof Chiton chiton && e.deathTime == 0) {
                lieOn(chiton, pose, bob, scale);
                return;
            }
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater() && e.getClass() != Chiton.class && !(e instanceof ZooAnimal) && !(e instanceof EpauletteShark)) pose.mulPose(Axis.ZP.rotationDegrees(4F * (float) Math.sin(bob * 0.2F)));
        }
    }
}
