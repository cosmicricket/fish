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
public class HermitCrabClient {
    private static ModelLayerLocation layer(String id) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("guitarfish", id), "main");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(layer("hermit_red_turban"), HermitCrabModel::hermitRedTurban);
        event.registerLayerDefinition(layer("hermit_wavy_turban"), HermitCrabModel::hermitWavyTurban);
        event.registerLayerDefinition(layer("hermit_anemone"), HermitCrabModel::hermitAnemone);
        event.registerLayerDefinition(layer("hermit_anemone_red"), HermitCrabModel::hermitAnemoneRed);
        event.registerLayerDefinition(layer("hermit_norris_top"), HermitCrabModel::hermitNorrisTop);
        event.registerLayerDefinition(layer("hermit_triton"), HermitCrabModel::hermitTriton);
        event.registerLayerDefinition(layer("hermit_tulip"), HermitCrabModel::hermitTulip);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (var kind : HermitCrabs.ALL) {
            // the two big shells are full size, the others sit smaller so the crab shows
            float shell = kind == HermitCrabs.TRITON || kind == HermitCrabs.TULIP ? 1.0F : 0.74F;
            event.registerEntityRenderer(kind.type().get(), context -> new Renderer(context, kind.id(), shell));
        }
    }

    private static class Renderer extends MobRenderer<ShoreCrab, ShoreCrabModel> {
        private final ResourceLocation skin;

        Renderer(EntityRendererProvider.Context context, String id, float shell) {
            super(context, new HermitCrabModel(context.bakeLayer(layer(id)), shell), 0.25F);
            skin = ResourceLocation.fromNamespaceAndPath("guitarfish", "textures/entity/" + id + ".png");
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(ShoreCrab e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(ShoreCrab animal) { return skin; }

        // a mix of sizes, as theirs have, from three quarters to one and a quarter
        @Override
        protected void scale(ShoreCrab animal, PoseStack pose, float partial) {
            float size = 1.0F + (Math.floorMod(animal.getUUID().getLeastSignificantBits(), 11L) - 5L) * 0.05F;
            pose.scale(size, size, size);
        }

        @Override
        protected float getFlipDegrees(ShoreCrab animal) { return 0.0F; }
    }
}
