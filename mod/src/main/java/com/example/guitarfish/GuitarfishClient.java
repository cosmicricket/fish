package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = GuitarfishMod.ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GuitarfishClient {
    static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "guitarfish"), "main");

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(LAYER, GuitarfishModel::createLayer);
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(GuitarfishMod.GUITARFISH.get(), Renderer::new);
    }

    static class Renderer extends MobRenderer<Guitarfish, GuitarfishModel> {
        private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "textures/entity/guitarfish.png");

        Renderer(EntityRendererProvider.Context ctx) {
            super(ctx, new GuitarfishModel(ctx.bakeLayer(LAYER)), 0.5F);
        }

        @Override
        protected void scale(Guitarfish e, PoseStack pose, float partial) { pose.scale(0.6F, 0.6F, 0.6F); }

        @Override
        public ResourceLocation getTextureLocation(Guitarfish e) { return TEXTURE; }

        @Override
        protected void setupRotations(Guitarfish e, PoseStack pose, float bob, float yaw, float partial, float scale) {
            super.setupRotations(e, pose, bob, yaw, partial, scale);
            if (!e.isInWater()) pose.mulPose(Axis.ZP.rotationDegrees(8F * (float) Math.sin(bob * 0.6F)));
        }
    }
}
