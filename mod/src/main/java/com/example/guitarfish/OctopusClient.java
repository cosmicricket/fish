package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class OctopusClient {
    private static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("guitarfish", "giant_octopus"), "main");

    private static ModelLayerLocation small(String id) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("guitarfish", id), "main");
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(LAYER, OctopusModel::createLayer);
        event.registerLayerDefinition(small("common_octopus"), SmallOctopusLayers::commonOctopus);
        event.registerLayerDefinition(small("blue_ringed_octopus"), SmallOctopusLayers::blueRingedOctopus);
        event.registerLayerDefinition(small("caribbean_reef_octopus"), SmallOctopusLayers::caribbeanReefOctopus);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(Octopuses.GIANT_PACIFIC.get(),
                context -> new Renderer(context, LAYER, "giant_pacific_octopus", 1.0F));
        for (Octopuses.Small k : Octopuses.SMALL) {
            event.registerEntityRenderer(k.type().get(), context -> new Renderer(context, small(k.id()), k.id(), k.scale()));
        }
    }

    private static class Renderer extends MobRenderer<GiantOctopus, OctopusModel> {
        private final ResourceLocation skin;
        private final float size;

        Renderer(EntityRendererProvider.Context context, ModelLayerLocation layer, String id, float size) {
            super(context, new OctopusModel(context.bakeLayer(layer)), 0.5F * size);
            this.skin = ResourceLocation.fromNamespaceAndPath("guitarfish", "textures/entity/" + id + ".png");
            this.size = size;
        }

        // single-sided faces, so the two halves of a flat fin never fight each other
        @Override
        protected net.minecraft.client.renderer.RenderType getRenderType(GiantOctopus e, boolean visible, boolean translucent, boolean glowing) {
            if (visible && !translucent) return net.minecraft.client.renderer.RenderType.entityCutout(getTextureLocation(e));
            return super.getRenderType(e, visible, translucent, glowing);
        }

        @Override
        public ResourceLocation getTextureLocation(GiantOctopus animal) { return skin; }

        @Override
        protected void scale(GiantOctopus animal, PoseStack pose, float partial) { pose.scale(size, size, size); }

        // lays the belly against whatever it is holding; on a wall the head points up
        @Override
        protected void setupRotations(GiantOctopus animal, PoseStack pose, float bob, float yaw, float partial, float scale) {
            Direction side = animal.cling();
            if (side == null) {
                super.setupRotations(animal, pose, bob, yaw, partial, scale);
                // nose up or down with the jet
                float pitch = Mth.lerp(partial, animal.xRotO, animal.getXRot());
                pose.mulPose(Axis.XP.rotationDegrees(-pitch * animal.swimAmount(partial)));
                return;
            }
            float half = side.getAxis().isVertical() ? animal.getBbHeight() / 2.0F : animal.getBbWidth() / 2.0F;
            pose.translate(side.getStepX() * half, animal.getBbHeight() / 2.0F + side.getStepY() * half, side.getStepZ() * half);
            if (side == Direction.DOWN) {
                pose.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));
            } else if (side == Direction.UP) {
                pose.mulPose(Axis.YP.rotationDegrees(180.0F - yaw));
                pose.mulPose(Axis.ZP.rotationDegrees(180.0F));
            } else {
                float away = (float) Math.toDegrees(Math.atan2(-side.getStepX(), -side.getStepZ()));
                pose.mulPose(Axis.YP.rotationDegrees(away));
                pose.mulPose(Axis.XP.rotationDegrees(90.0F));
            }
        }

        @Override
        protected float getFlipDegrees(GiantOctopus animal) { return 0.0F; }
    }
}
