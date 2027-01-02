package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class NudibranchClient {
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("guitarfish", "nudibranch"), "main");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, NudibranchModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (var kind : Nudibranchs.ALL) {
            event.registerEntityRenderer(kind.type().get(), context -> new Renderer(context, kind.id()));
        }
    }

    private static class Renderer extends MobRenderer<Nudibranch, NudibranchModel> {
        private final ResourceLocation skin;

        Renderer(EntityRendererProvider.Context context, String id) {
            super(context, new NudibranchModel(context.bakeLayer(LAYER)), 0.2F);
            skin = ResourceLocation.fromNamespaceAndPath("guitarfish", "textures/entity/" + id + ".png");
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(Nudibranch e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(Nudibranch animal) { return skin; }

        // theirs come in slightly different sizes, from three quarters to one and a quarter
        @Override
        protected void scale(Nudibranch animal, PoseStack pose, float partial) {
            float size = 1.0F + (Math.floorMod(animal.getUUID().getLeastSignificantBits(), 11L) - 5L) * 0.05F;
            pose.scale(size, size, size);
        }

        @Override
        protected float getFlipDegrees(Nudibranch animal) { return 0.0F; }
    }
}
