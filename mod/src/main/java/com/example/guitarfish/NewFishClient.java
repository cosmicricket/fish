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
            case "atlantic_cod" -> new CodFishModel(context.bakeLayer(layer("CodFish")));
            case "haddock" -> new CodFishModel(context.bakeLayer(layer("CodFish")));
            case "pollock" -> new CodFishModel(context.bakeLayer(layer("CodFish")));
            case "black_diamond_ray" -> new BlackDiamondRayModel(context.bakeLayer(layer("BlackDiamondRay")));
            case "goliath_tigerfish" -> new GoliathTigerfishModel(context.bakeLayer(layer("GoliathTigerfish")));
            case "longnose_gar" -> new LongnoseGarModel(context.bakeLayer(layer("LongnoseGar")));
            case "spotted_gar" -> new SpottedGarModel(context.bakeLayer(layer("SpottedGar")));
            case "dogface_puffer" -> new DogfacePufferModel(context.bakeLayer(layer("DogfacePuffer")));
            case "fugu" -> new FuguModel(context.bakeLayer(layer("Fugu")));
            case "green_sea_turtle" -> new GreenSeaTurtleModel(context.bakeLayer(layer("GreenSeaTurtle")));
            case "loggerhead_sea_turtle" -> new LoggerheadSeaTurtleModel(context.bakeLayer(layer("LoggerheadSeaTurtle")));
            case "kemps_ridley_sea_turtle" -> new KempsRidleySeaTurtleModel(context.bakeLayer(layer("KempsRidleySeaTurtle")));
            case "hawksbill_sea_turtle" -> new HawksbillSeaTurtleModel(context.bakeLayer(layer("HawksbillSeaTurtle")));
            case "olive_ridley_sea_turtle" -> new OliveRidleySeaTurtleModel(context.bakeLayer(layer("OliveRidleySeaTurtle")));
            case "leatherback_sea_turtle" -> new LeatherbackSeaTurtleModel(context.bakeLayer(layer("LeatherbackSeaTurtle")));
            case "baby_sea_turtle" -> new BabySeaTurtleModel(context.bakeLayer(layer("BabySeaTurtle")));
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

        @Override
        public ResourceLocation getTextureLocation(Swimmer e) { return texture; }

        @Override
        protected void scale(Swimmer e, PoseStack pose, float partial) {
            pose.scale(kind.scale(), kind.scale(), kind.scale());
        }

        @Override
        protected void setupRotations(Swimmer e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater() && !kind.turtle()) pose.mulPose(Axis.ZP.rotationDegrees(4F * (float) Math.sin(bob * 0.2F)));
        }
    }
}
