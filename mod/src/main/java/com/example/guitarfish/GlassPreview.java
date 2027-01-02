package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.network.PacketDistributor;

// The glass builder's ghost: the space you are aiming at, and once a corner is set, the whole sheet, in black outline.
@EventBusSubscriber(modid = "guitarfish", value = Dist.CLIENT)
public class GlassPreview {
    private static final int GRID = 600;     // past this many panes only the outer edge is drawn

    @SubscribeEvent
    public static void scroll(InputEvent.MouseScrollingEvent event) {
        Minecraft game = Minecraft.getInstance();
        LocalPlayer player = game.player;
        if (player == null || game.screen != null || !player.isShiftKeyDown() ) return;
        // some systems turn a sneak scroll sideways
        double by = event.getScrollDeltaY() != 0.0D ? event.getScrollDeltaY() : event.getScrollDeltaX();
        if (by == 0.0D) return;
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof GlassBuilder)) return;
        PacketDistributor.sendToServer(new GlassReach(by > 0.0D ? 1 : -1));
        event.setCanceled(true);     // the hotbar stays where it is
    }

    @SubscribeEvent
    public static void draw(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES) return;
        Minecraft game = Minecraft.getInstance();
        LocalPlayer player = game.player;
        if (player == null) return;
        ItemStack stack = player.getMainHandItem();
        if (!(stack.getItem() instanceof GlassBuilder)) return;

        BlockPos at = GlassBuilder.aim(player, stack);
        BlockPos a = GlassBuilder.corner(player.level(), stack);
        PoseStack pose = event.getPoseStack();
        MultiBufferSource.BufferSource buffers = game.renderBuffers().bufferSource();
        Vec3 camera = event.getCamera().getPosition();
        pose.pushPose();
        pose.translate(-camera.x, -camera.y, -camera.z);
        // before the first corner this is the one pane a click would start from
        GlassBuilder.Plan plan = GlassBuilder.plan(player, a == null ? at : a, at);
        if (plan.size() <= 32768L) {
            boolean half = plan.block() instanceof HalfThinGlassBlock;
            if (!half) box(pose, buffers, pane(new AABB(plan.a()).minmax(new AABB(plan.b())), plan.side()));
            if (half || plan.size() <= GRID) {
                for (BlockPos next : BlockPos.betweenClosed(plan.a(), plan.b())) {
                    AABB cell = new AABB(next);
                    if (half) cell = new AABB(cell.minX, cell.minY, cell.minZ, cell.maxX, cell.minY + 0.5D, cell.maxZ);
                    box(pose, buffers, pane(cell, plan.side()));
                }
            }
        }
        pose.popPose();
        buffers.endBatch(RenderType.lines());
    }

    // squashed onto the face of the block where the glass will stand
    private static AABB pane(AABB box, Direction side) {
        double thin = 0.0625D;
        if (side == null) return new AABB(box.minX, box.maxY - 0.125D, box.minZ, box.maxX, box.maxY - 0.0625D, box.maxZ);
        return switch (side) {
            case NORTH -> new AABB(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.minZ + thin);
            case SOUTH -> new AABB(box.minX, box.minY, box.maxZ - thin, box.maxX, box.maxY, box.maxZ);
            case WEST -> new AABB(box.minX, box.minY, box.minZ, box.minX + thin, box.maxY, box.maxZ);
            default -> new AABB(box.maxX - thin, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ);
        };
    }

    private static void box(PoseStack pose, MultiBufferSource buffers, AABB b) {
        LevelRenderer.renderLineBox(pose, buffers.getBuffer(RenderType.lines()),
                b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, 0.0F, 0.0F, 0.0F, 1.0F);
    }
}
