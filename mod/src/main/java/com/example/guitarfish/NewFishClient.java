package com.example.guitarfish;

import java.util.Locale;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = GuitarfishMod.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class NewFishClient {
    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID,
                "new_" + name.toLowerCase(Locale.ROOT)), "main");
    }

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(layer("BabySeaTurtle"), BabySeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("BlackDiamondRay"), BlackDiamondRayModel::createLayer);
        e.registerLayerDefinition(layer("CodFish"), CodFishModel::createLayer);
        e.registerLayerDefinition(layer("DogfacePuffer"), DogfacePufferModel::createLayer);
        e.registerLayerDefinition(layer("Fugu"), FuguModel::createLayer);
        e.registerLayerDefinition(layer("GoliathTigerfish"), GoliathTigerfishModel::createLayer);
        e.registerLayerDefinition(layer("Grayling"), GraylingModel::createLayer);
        e.registerLayerDefinition(layer("GreenSeaTurtle"), GreenSeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("HawksbillSeaTurtle"), HawksbillSeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("KempsRidleySeaTurtle"), KempsRidleySeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("LeatherbackSeaTurtle"), LeatherbackSeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("LoggerheadSeaTurtle"), LoggerheadSeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("LongnoseGar"), LongnoseGarModel::createLayer);
        e.registerLayerDefinition(layer("MaleSockeye"), MaleSockeyeModel::createLayer);
        e.registerLayerDefinition(layer("OliveRidleySeaTurtle"), OliveRidleySeaTurtleModel::createLayer);
        e.registerLayerDefinition(layer("EmperorAngelfish"), ReefFishModel::emperorAngelfish);
        e.registerLayerDefinition(layer("CopperbandButterflyfish"), ReefFishModel::copperbandButterflyfish);
        e.registerLayerDefinition(layer("FoxfaceRabbitfish"), ReefFishModel::foxfaceRabbitfish);
        e.registerLayerDefinition(layer("SailfinTang"), ReefFishModel::sailfinTang);
        e.registerLayerDefinition(layer("MoorishIdol"), ReefFishModel::moorishIdol);
        e.registerLayerDefinition(layer("BlueGreenChromis"), ReefFishModel::blueGreenChromis);
        e.registerLayerDefinition(layer("BlueChromis"), ReefFishModel::blueChromis);
        e.registerLayerDefinition(layer("PinkAnthias"), ReefFishModel::pinkAnthias);
        e.registerLayerDefinition(layer("ThornbackRay"), ThornbackRayModel::createLayer);
        e.registerLayerDefinition(layer("Cabezon"), ReefFishModel::cabezon);
        e.registerLayerDefinition(layer("FlyingGurnard"), ReefFishModel::flyingGurnard);
        e.registerLayerDefinition(layer("TidepoolSculpin"), ReefFishModel::tidepoolSculpin);
        e.registerLayerDefinition(layer("BanggaiCardinalfish"), ReefFishModel::banggaiCardinalfish);
        e.registerLayerDefinition(layer("Firefish"), ReefFishModel::firefish);
        e.registerLayerDefinition(layer("RoyalGramma"), ReefFishModel::royalGramma);
        e.registerLayerDefinition(layer("PajamaCardinalfish"), ReefFishModel::pajamaCardinalfish);
        e.registerLayerDefinition(layer("Corydora"), ReefFishModel::corydora);
        e.registerLayerDefinition(layer("Goatfish"), ReefFishModel::goatfish);
        e.registerLayerDefinition(layer("Flounder"), FlounderModel::createLayer);
        e.registerLayerDefinition(layer("BigCod"), BigCodModel::createLayer);
        e.registerLayerDefinition(layer("Lingcod"), LingcodModel::createLayer);
        e.registerLayerDefinition(layer("Lookdown"), ReefFishModel::lookdown);
        e.registerLayerDefinition(layer("Hogfish"), ReefFishModel::hogfish);
        e.registerLayerDefinition(layer("clingfish"), ReefFishModel::clingfish);
        e.registerLayerDefinition(layer("tinyBetta"), ReefFishModel::tinyBetta);
        e.registerLayerDefinition(layer("tetraMinnow"), ReefFishModel::tetraMinnow);
        e.registerLayerDefinition(layer("pacificSandLance"), ReefFishModel::pacificSandLance);
        e.registerLayerDefinition(layer("whiteSucker"), ReefFishModel::whiteSucker);
        e.registerLayerDefinition(layer("pompano"), ReefFishModel::pompano);
        e.registerLayerDefinition(layer("coralGrouper"), ReefFishModel::coralGrouper);
        e.registerLayerDefinition(layer("redGrouper"), ReefFishModel::redGrouper);
        e.registerLayerDefinition(layer("nassauGrouper"), ReefFishModel::nassauGrouper);
        e.registerLayerDefinition(layer("giantKelpfish"), ReefFishModel::giantKelpfish);
        e.registerLayerDefinition(layer("rockWrasse"), ReefFishModel::rockWrasse);
        e.registerLayerDefinition(layer("sixlineWrasse"), ReefFishModel::sixlineWrasse);
        e.registerLayerDefinition(layer("moonWrasse"), ReefFishModel::moonWrasse);
        e.registerLayerDefinition(layer("blueheadWrasse"), ReefFishModel::blueheadWrasse);
        e.registerLayerDefinition(layer("whiteSeabass"), ReefFishModel::whiteSeabass);
        e.registerLayerDefinition(layer("flameAngelfish"), ReefFishModel::flameAngelfish);
        e.registerLayerDefinition(layer("blacksmith"), ReefFishModel::blacksmith);
        e.registerLayerDefinition(layer("bluestripedGrunt"), ReefFishModel::bluestripedGrunt);
        e.registerLayerDefinition(layer("redSnapper"), ReefFishModel::redSnapper);
        e.registerLayerDefinition(layer("blackfinTuna"), ReefFishModel::blackfinTuna);
        e.registerLayerDefinition(layer("pacificBonito"), ReefFishModel::pacificBonito);
        e.registerLayerDefinition(layer("cleanerWrasse"), ReefFishModel::cleanerWrasse);
        e.registerLayerDefinition(layer("senorita"), ReefFishModel::senorita);
        e.registerLayerDefinition(layer("opaleye"), ReefFishModel::opaleye);
        e.registerLayerDefinition(layer("blackPerch"), ReefFishModel::blackPerch);
        e.registerLayerDefinition(layer("stripedSeaperch"), ReefFishModel::stripedSeaperch);
        e.registerLayerDefinition(layer("shinerPerch"), ReefFishModel::shinerPerch);
        e.registerLayerDefinition(layer("barredSurfperch"), ReefFishModel::barredSurfperch);
        e.registerLayerDefinition(layer("catalinaGoby"), ReefFishModel::catalinaGoby);
        e.registerLayerDefinition(layer("yellowWatchmanGoby"), ReefFishModel::yellowWatchmanGoby);
        e.registerLayerDefinition(layer("rockweedGunnel"), ReefFishModel::rockweedGunnel);
        e.registerLayerDefinition(layer("bayBlenny"), ReefFishModel::bayBlenny);
        e.registerLayerDefinition(layer("rockpoolBlenny"), ReefFishModel::rockpoolBlenny);
        e.registerLayerDefinition(layer("copperRockfish"), ReefFishModel::copperRockfish);
        e.registerLayerDefinition(layer("vermilionRockfish"), ReefFishModel::vermilionRockfish);
        e.registerLayerDefinition(layer("gopherRockfish"), ReefFishModel::gopherRockfish);
        e.registerLayerDefinition(layer("barredSandBass"), ReefFishModel::barredSandBass);
        e.registerLayerDefinition(layer("kelpBass"), ReefFishModel::kelpBass);
        e.registerLayerDefinition(layer("stripedBass"), ReefFishModel::stripedBass);
        e.registerLayerDefinition(layer("Pollock"), PollockModel::createLayer);
        e.registerLayerDefinition(layer("Haddock"), HaddockModel::createLayer);
        e.registerLayerDefinition(layer("BigFlounder"), BigFlounderModel::createLayer);
        e.registerLayerDefinition(layer("Angelfish"), AngelfishModel::createLayer);
        e.registerLayerDefinition(layer("Boxfish"), BoxfishModel::createLayer);
        e.registerLayerDefinition(layer("Lamprey"), ReefFishModel::lamprey);
        e.registerLayerDefinition(layer("Garibaldi"), ReefFishModel::garibaldi);
        e.registerLayerDefinition(layer("NapoleonWrasse"), ReefFishModel::napoleonWrasse);
        e.registerLayerDefinition(layer("BlueRibbonEel"), BlueRibbonEelModel::createLayer);
        e.registerLayerDefinition(layer("WolfEel"), WolfEelModel::createLayer);
        e.registerLayerDefinition(layer("StripedEelCatfish"), ReefFishModel::stripedEelCatfish);
        e.registerLayerDefinition(layer("ZebraMoray"), ZebraMorayModel::createLayer);
        e.registerLayerDefinition(layer("Salmonid"), SalmonidModel::createLayer);
        e.registerLayerDefinition(layer("SpottedGar"), SpottedGarModel::createLayer);
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        NewFish.TYPES.forEach((kind, type) -> e.registerEntityRenderer(type.get(), context -> new Renderer(context, kind)));
    }

    private static HierarchicalModel<Guitarfish> model(EntityRendererProvider.Context context, String id) {
        return switch (id) {
            case "sockeye_salmon" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "male_sockeye_salmon" -> new MaleSockeyeModel(context.bakeLayer(layer("MaleSockeye")));
            case "coho_salmon" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "chinook_salmon" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "atlantic_salmon" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "rainbow_trout" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "steelhead" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "cutthroat_trout" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "lake_trout" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "arctic_char" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "grayling" -> new GraylingModel(context.bakeLayer(layer("Grayling")));
            case "sea_trout" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")));
            case "golden_dorado" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")), true);
            case "brycon_hilarii" -> new SalmonidModel(context.bakeLayer(layer("Salmonid")), true);
            case "atlantic_cod" -> new BigCodModel(context.bakeLayer(layer("BigCod")));
            case "lingcod" -> new LingcodModel(context.bakeLayer(layer("Lingcod")));
            case "blue_lingcod" -> new LingcodModel(context.bakeLayer(layer("Lingcod")));
            case "haddock" -> new HaddockModel(context.bakeLayer(layer("Haddock")));
            case "pollock" -> new PollockModel(context.bakeLayer(layer("Pollock")));
            case "thornback_ray" -> new ThornbackRayModel(context.bakeLayer(layer("ThornbackRay")));
            case "black_diamond_ray" -> new BlackDiamondRayModel(context.bakeLayer(layer("BlackDiamondRay")));
            case "goliath_tigerfish" -> new GoliathTigerfishModel(context.bakeLayer(layer("GoliathTigerfish")));
            case "longnose_gar" -> new LongnoseGarModel(context.bakeLayer(layer("LongnoseGar")));
            case "spotted_gar" -> new SpottedGarModel(context.bakeLayer(layer("SpottedGar")));
            case "dogface_puffer" -> new DogfacePufferModel(context.bakeLayer(layer("DogfacePuffer")));
            case "spotted_porcupinefish", "mbu_puffer" -> new FuguModel(context.bakeLayer(layer("Fugu")));
            case "fugu" -> new FuguModel(context.bakeLayer(layer("Fugu")));
            case "green_sea_turtle" -> new GreenSeaTurtleModel(context.bakeLayer(layer("GreenSeaTurtle")));
            case "loggerhead_sea_turtle" -> new LoggerheadSeaTurtleModel(context.bakeLayer(layer("LoggerheadSeaTurtle")));
            case "kemps_ridley_sea_turtle" -> new KempsRidleySeaTurtleModel(context.bakeLayer(layer("KempsRidleySeaTurtle")));
            case "hawksbill_sea_turtle" -> new HawksbillSeaTurtleModel(context.bakeLayer(layer("HawksbillSeaTurtle")));
            case "olive_ridley_sea_turtle" -> new OliveRidleySeaTurtleModel(context.bakeLayer(layer("OliveRidleySeaTurtle")));
            case "leatherback_sea_turtle" -> new LeatherbackSeaTurtleModel(context.bakeLayer(layer("LeatherbackSeaTurtle")));
            case "baby_sea_turtle" -> new BabySeaTurtleModel(context.bakeLayer(layer("BabySeaTurtle")));
            case "emperor_angelfish" -> new ReefFishModel(context.bakeLayer(layer("EmperorAngelfish")), id);
            case "copperband_butterflyfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "foxface_rabbitfish" -> new ReefFishModel(context.bakeLayer(layer("FoxfaceRabbitfish")), id);
            case "sailfin_tang" -> new ReefFishModel(context.bakeLayer(layer("SailfinTang")), id);
            case "moorish_idol" -> new ReefFishModel(context.bakeLayer(layer("MoorishIdol")), id);
            case "blue_green_chromis" -> new ReefFishModel(context.bakeLayer(layer("BlueGreenChromis")), id);
            case "blue_chromis" -> new ReefFishModel(context.bakeLayer(layer("BlueChromis")), id);
            case "pink_anthias" -> new ReefFishModel(context.bakeLayer(layer("PinkAnthias")), id);
            case "cabezon" -> new ReefFishModel(context.bakeLayer(layer("Cabezon")), id);
            case "flying_gurnard" -> new ReefFishModel(context.bakeLayer(layer("FlyingGurnard")), id);
            case "tidepool_sculpin" -> new ReefFishModel(context.bakeLayer(layer("TidepoolSculpin")), id);
            case "banggai_cardinalfish" -> new ReefFishModel(context.bakeLayer(layer("BanggaiCardinalfish")), id);
            case "firefish" -> new ReefFishModel(context.bakeLayer(layer("Firefish")), id);
            case "royal_gramma" -> new ReefFishModel(context.bakeLayer(layer("RoyalGramma")), id);
            case "pajama_cardinalfish" -> new ReefFishModel(context.bakeLayer(layer("PajamaCardinalfish")), id);
            case "cory_panda", "cory_black_venezuela", "cory_gold_stripe", "cory_albino_pearl", "cory_blue_steel", "cory_champagne" -> new ReefFishModel(context.bakeLayer(layer("Corydora")), id);
            case "cory_blue", "cory_orange_laser", "cory_sterbai" -> new ReefFishModel(context.bakeLayer(layer("Corydora")), id);
            case "yellowfin_goatfish", "red_mullet", "red_sea_goatfish" -> new ReefFishModel(context.bakeLayer(layer("Goatfish")), id);
            case "starry_flounder", "sand_flounder", "peacock_flounder" -> new FlounderModel(context.bakeLayer(layer("Flounder")));
            case "summer_flounder", "pacific_halibut" -> new BigFlounderModel(context.bakeLayer(layer("BigFlounder")));
            case "classic_angelfish", "leopoldi_angelfish" -> new AngelfishModel(context.bakeLayer(layer("Angelfish")));
            case "ornate_boxfish" -> new BoxfishModel(context.bakeLayer(layer("Boxfish")));
            case "lookdown" -> new ReefFishModel(context.bakeLayer(layer("Lookdown")), id);
            case "striped_bass" -> new ReefFishModel(context.bakeLayer(layer("stripedBass")), id);
            case "kelp_bass" -> new ReefFishModel(context.bakeLayer(layer("kelpBass")), id);
            case "barred_sand_bass" -> new ReefFishModel(context.bakeLayer(layer("barredSandBass")), id);
            case "gopher_rockfish" -> new ReefFishModel(context.bakeLayer(layer("gopherRockfish")), id);
            case "vermilion_rockfish" -> new ReefFishModel(context.bakeLayer(layer("vermilionRockfish")), id);
            case "copper_rockfish" -> new ReefFishModel(context.bakeLayer(layer("copperRockfish")), id);
            case "rockpool_blenny" -> new ReefFishModel(context.bakeLayer(layer("rockpoolBlenny")), id);
            case "bay_blenny" -> new ReefFishModel(context.bakeLayer(layer("bayBlenny")), id);
            case "rockweed_gunnel" -> new ReefFishModel(context.bakeLayer(layer("rockweedGunnel")), id);
            case "yellow_watchman_goby" -> new ReefFishModel(context.bakeLayer(layer("yellowWatchmanGoby")), id);
            case "catalina_goby" -> new ReefFishModel(context.bakeLayer(layer("catalinaGoby")), id);
            case "barred_surfperch" -> new ReefFishModel(context.bakeLayer(layer("barredSurfperch")), id);
            case "shiner_perch" -> new ReefFishModel(context.bakeLayer(layer("shinerPerch")), id);
            case "striped_seaperch" -> new ReefFishModel(context.bakeLayer(layer("stripedSeaperch")), id);
            case "black_perch" -> new ReefFishModel(context.bakeLayer(layer("blackPerch")), id);
            case "opaleye" -> new ReefFishModel(context.bakeLayer(layer("opaleye")), id);
            case "senorita" -> new ReefFishModel(context.bakeLayer(layer("senorita")), id);
            case "cleaner_wrasse" -> new ReefFishModel(context.bakeLayer(layer("cleanerWrasse")), id);
            case "pacific_bonito" -> new ReefFishModel(context.bakeLayer(layer("pacificBonito")), id);
            case "blackfin_tuna" -> new ReefFishModel(context.bakeLayer(layer("blackfinTuna")), id);
            case "red_snapper" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "bluestriped_grunt" -> new ReefFishModel(context.bakeLayer(layer("bluestripedGrunt")), id);
            case "blacksmith" -> new ReefFishModel(context.bakeLayer(layer("blacksmith")), id);
            case "flame_angelfish" -> new ReefFishModel(context.bakeLayer(layer("flameAngelfish")), id);
            case "white_seabass" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "bluehead_wrasse" -> new ReefFishModel(context.bakeLayer(layer("blueheadWrasse")), id);
            case "moon_wrasse" -> new ReefFishModel(context.bakeLayer(layer("moonWrasse")), id);
            case "sixline_wrasse" -> new ReefFishModel(context.bakeLayer(layer("sixlineWrasse")), id);
            case "rock_wrasse" -> new ReefFishModel(context.bakeLayer(layer("rockWrasse")), id);
            case "giant_kelpfish" -> new ReefFishModel(context.bakeLayer(layer("giantKelpfish")), id);
            case "nassau_grouper" -> new ReefFishModel(context.bakeLayer(layer("nassauGrouper")), id);
            case "red_grouper" -> new ReefFishModel(context.bakeLayer(layer("redGrouper")), id);
            case "coral_grouper" -> new ReefFishModel(context.bakeLayer(layer("coralGrouper")), id);
            case "raccoon_butterflyfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "threadfin_butterflyfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "foureye_butterflyfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "spotfin_butterflyfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "pennant_bannerfish" -> new ReefFishModel(context.bakeLayer(layer("CopperbandButterflyfish")), id);
            case "california_corbina" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "northern_whiting" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "spotfin_croaker" -> new ReefFishModel(context.bakeLayer(layer("barredSurfperch")), id);
            case "golden_tilefish" -> new ReefFishModel(context.bakeLayer(layer("kelpBass")), id);
            case "sablefish" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "patagonian_toothfish" -> new LingcodModel(context.bakeLayer(layer("Lingcod")));
            case "wreckfish" -> new ReefFishModel(context.bakeLayer(layer("nassauGrouper")), id);
            case "pompano" -> new ReefFishModel(context.bakeLayer(layer("pompano")), id);
            case "striped_mullet" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "sheepshead" -> new ReefFishModel(context.bakeLayer(layer("blacksmith")), id);
            case "sargo" -> new ReefFishModel(context.bakeLayer(layer("barredSurfperch")), id);
            case "queenfish" -> new ReefFishModel(context.bakeLayer(layer("shinerPerch")), id);
            case "jacksmelt" -> new ReefFishModel(context.bakeLayer(layer("senorita")), id);
            case "red_drum" -> new PollockModel(context.bakeLayer(layer("Pollock")));
            case "white_sucker" -> new ReefFishModel(context.bakeLayer(layer("whiteSucker")), id);
            case "bonytail_chub" -> new ReefFishModel(context.bakeLayer(layer("whiteSeabass")), id);
            case "pacific_sand_lance" -> new ReefFishModel(context.bakeLayer(layer("pacificSandLance")), id);
            case "sergeant_major" -> new ReefFishModel(context.bakeLayer(layer("barredSurfperch")), id);
            case "pinfish" -> new ReefFishModel(context.bakeLayer(layer("shinerPerch")), id);
            case "salema" -> new ReefFishModel(context.bakeLayer(layer("senorita")), id);
            case "blue_and_gold_fusilier" -> new ReefFishModel(context.bakeLayer(layer("senorita")), id);
            case "halfmoon" -> new ReefFishModel(context.bakeLayer(layer("opaleye")), id);
            case "rainbow_runner" -> new ReefFishModel(context.bakeLayer(layer("pacificBonito")), id);
            case "bigeye_scad" -> new ReefFishModel(context.bakeLayer(layer("pacificBonito")), id);
            case "golden_sweeper" -> new ReefFishModel(context.bakeLayer(layer("flameAngelfish")), id);
            case "boesemani_rainbowfish" -> new ReefFishModel(context.bakeLayer(layer("shinerPerch")), id);
            case "yellowtail_snapper" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "french_grunt" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "porkfish" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "oriental_sweetlips" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "harlequin_sweetlips" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "ribboned_sweetlips" -> new ReefFishModel(context.bakeLayer(layer("redSnapper")), id);
            case "hogfish" -> new ReefFishModel(context.bakeLayer(layer("Hogfish")), id);
            case "gag_grouper" -> new ReefFishModel(context.bakeLayer(layer("nassauGrouper")), id);
            case "potato_grouper" -> new ReefFishModel(context.bakeLayer(layer("nassauGrouper")), id);
            case "panther_grouper" -> new ReefFishModel(context.bakeLayer(layer("nassauGrouper")), id);
            case "white_cloud_minnow" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "harlequin_rasbora" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "cherry_barb" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "zebra_danio" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "fathead_minnow" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "rosy_red_minnow" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "common_minnow" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "blacknose_dace" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "redbelly_dace" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "red_shiner" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "golden_shiner" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "mosquitofish" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "mummichog" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "threespine_stickleback" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "topsmelt" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "woolly_sculpin" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "reef_finspot" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "blackeye_goby" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "bluebanded_goby" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "frillfin_goby" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "longjaw_mudsucker" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "spotted_kelpfish" -> new ReefFishModel(context.bakeLayer(layer("tinyBetta")), id);
            case "arrow_goby" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "tidewater_goby" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "california_killifish" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "sheepshead_minnow" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "rainwater_killifish" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "sailfin_molly" -> new ReefFishModel(context.bakeLayer(layer("tetraMinnow")), id);
            case "northern_clingfish" -> new ReefFishModel(context.bakeLayer(layer("clingfish")), id);
            case "lamprey" -> new ReefFishModel(context.bakeLayer(layer("Lamprey")), id);
            case "garibaldi" -> new ReefFishModel(context.bakeLayer(layer("opaleye")), id);
            case "napoleon_wrasse" -> new ReefFishModel(context.bakeLayer(layer("NapoleonWrasse")), id);
            case "blue_ribbon_eel" -> new BlueRibbonEelModel(context.bakeLayer(layer("BlueRibbonEel")));
            case "striped_eel_catfish" -> new ReefFishModel(context.bakeLayer(layer("StripedEelCatfish")), id);
            case "wolf_eel" -> new WolfEelModel(context.bakeLayer(layer("WolfEel")));
            case "zebra_moray" -> new ZebraMorayModel(context.bakeLayer(layer("ZebraMoray")));
            default -> throw new IllegalStateException(id);
        };
    }

    static class Renderer extends MobRenderer<Swimmer, HierarchicalModel<Swimmer>> {
        private final NewFish.Kind kind;
        private final ResourceLocation texture;

        @SuppressWarnings("unchecked")
        Renderer(EntityRendererProvider.Context context, NewFish.Kind kind) {
            super(context, (HierarchicalModel<Swimmer>) (HierarchicalModel<?>) model(context, kind.id()), kind.width() * 0.6F);
            this.kind = kind;
            this.texture = ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/" + kind.id() + ".png");
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(Swimmer e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(Swimmer e) { return texture; }

        @Override
        protected void scale(Swimmer e, PoseStack pose, float partial) {
            pose.scale(kind.scale(), kind.scale(), kind.scale());
        }

        @Override
        protected void setupRotations(Swimmer e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater() && !kind.turtle() && ReefFish.body(kind.id()) == null) pose.mulPose(Axis.ZP.rotationDegrees(4F * (float) Math.sin(bob * 0.2F)));
        }
    }
}
