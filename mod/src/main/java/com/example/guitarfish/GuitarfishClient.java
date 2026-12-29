package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = GuitarfishMod.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GuitarfishClient {
    static final ModelLayerLocation GUITARFISH = layer("guitarfish");
    static final ModelLayerLocation BOWMOUTH = layer("bowmouth");
    static final ModelLayerLocation ALLIGATOR_GAR = layer("alligator_gar");
    static final ModelLayerLocation SAWFISH = layer("sawfish");
    static final ModelLayerLocation GOLIATH_GROUPER = layer("goliath_grouper");
    static final ModelLayerLocation BAT_RAY = layer("bat_ray");
    static final ModelLayerLocation ARCHERFISH = layer("archerfish");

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
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(GuitarfishMod.GUITARFISH.get(),
            c -> new FishRenderer<>(c, new GuitarfishModel(c.bakeLayer(GUITARFISH)), 0.5F, "guitarfish"));
        e.registerEntityRenderer(GuitarfishMod.BOWMOUTH.get(),
            c -> new FishRenderer<>(c, new BowmouthModel(c.bakeLayer(BOWMOUTH)), 0.5F, "bowmouth"));
        e.registerEntityRenderer(GuitarfishMod.ALLIGATOR_GAR.get(),
            c -> new FishRenderer<>(c, new AlligatorGarModel(c.bakeLayer(ALLIGATOR_GAR)), 0.5F, "alligator_gar"));
        e.registerEntityRenderer(GuitarfishMod.SAWFISH.get(),
            c -> new FishRenderer<>(c, new SawfishModel(c.bakeLayer(SAWFISH)), 0.7F, "sawfish"));
        e.registerEntityRenderer(GuitarfishMod.GOLIATH_GROUPER.get(),
            c -> new FishRenderer<>(c, new GoliathGrouperModel(c.bakeLayer(GOLIATH_GROUPER)), 0.8F, "goliath_grouper"));
        e.registerEntityRenderer(GuitarfishMod.BAT_RAY.get(),
            c -> new FishRenderer<>(c, new BatRayModel(c.bakeLayer(BAT_RAY)), 0.3F, "bat_ray"));
        e.registerEntityRenderer(GuitarfishMod.ARCHERFISH.get(),
            c -> new FishRenderer<>(c, new ArcherfishModel(c.bakeLayer(ARCHERFISH)), 0.08F, "archerfish"));
    }

    static class FishRenderer<T extends Mob, M extends EntityModel<T>> extends MobRenderer<T, M> {
        private final ResourceLocation texture;

        FishRenderer(EntityRendererProvider.Context ctx, M model, float shadow, String name) {
            super(ctx, model, shadow);
            this.texture = ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/" + name + ".png");
        }

        @Override
        public ResourceLocation getTextureLocation(T e) { return texture; }

        @Override
        protected void scale(T e, PoseStack pose, float partial) {
            if (e instanceof BatRay) pose.scale(0.6F, 0.6F, 0.6F);
            if (e instanceof Archerfish) pose.scale(0.22F, 0.22F, 0.22F);
        }

        @Override
        protected void setupRotations(T e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater()) pose.mulPose(Axis.ZP.rotationDegrees(8F * (float) Math.sin(bob * 0.6F)));
        }
    }
}
