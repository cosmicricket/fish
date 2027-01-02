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
public class MoleCrabClient {
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("guitarfish", "mole_crab"), "main");

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, MoleCrabModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MoleCrabs.TYPE.get(), Renderer::new);
    }

    private static class Renderer extends MobRenderer<MoleCrab, MoleCrabModel> {
        private final ResourceLocation skin = ResourceLocation.fromNamespaceAndPath("guitarfish", "textures/entity/mole_crab.png");

        Renderer(EntityRendererProvider.Context context) {
            super(context, new MoleCrabModel(context.bakeLayer(LAYER)), 0.2F);
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(MoleCrab e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(MoleCrab animal) { return skin; }

        @Override
        protected void scale(MoleCrab animal, PoseStack pose, float partial) {
            pose.scale(1.35F, 1.35F, 1.35F);
        }
    }
}
