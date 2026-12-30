package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

// Soft slanted shafts of light: all lean the same way like real sun rays, sway and
// brighten slowly as if the water above were moving, fade with depth and stop at solid blocks.
public class SunbeamRenderer implements BlockEntityRenderer<SunbeamBlockEntity> {
    private static final ResourceLocation RAY = ResourceLocation.fromNamespaceAndPath(
            GuitarfishMod.ID, "textures/misc/sunbeam_ray.png");
    private static final ResourceLocation POOL = ResourceLocation.fromNamespaceAndPath(
            GuitarfishMod.ID, "textures/misc/sunbeam_pool.png");
    private static final float REACH = 24.0F;
    private static final float STEP = 0.75F;
    private static final int RAYS = 4;

    @Override
    public void render(SunbeamBlockEntity entity, float partialTick, PoseStack poseStack, MultiBufferSource buffers,
            int packedLight, int packedOverlay) {
        Level level = entity.getLevel();
        if (level == null) return;
        BlockPos pos = entity.getBlockPos();
        Minecraft game = Minecraft.getInstance();
        if (game.player != null && (game.player.getMainHandItem().is(entity.getBlockState().getBlock().asItem())
                || game.player.getOffhandItem().is(entity.getBlockState().getBlock().asItem()))) {
            LevelRenderer.renderLineBox(poseStack, buffers.getBuffer(RenderType.lines()),
                    0.3D, 0.3D, 0.3D, 0.7D, 0.7D, 0.7D, 1.0F, 0.85F, 0.35F, 1.0F);
        }
        Vec3 camera = game.gameRenderer.getMainCamera().getPosition();
        float time = (level.getGameTime() % 24000L) + partialTick;
        long seed = pos.asLong() * 341873128712L;
        PoseStack.Pose pose = poseStack.last();

        for (int ray = 0; ray < RAYS; ray++) {
            long bits = (seed >> (ray * 9)) ^ (seed >> 31);
            float a = ((bits & 255L) / 255.0F) * Mth.TWO_PI;
            float ox = 0.5F + Mth.cos(ray * 1.7F + a) * 0.38F;
            float oz = 0.5F + Mth.sin(ray * 2.3F + a) * 0.38F;
            // shared lean, with a slow ripple of its own
            float sx = 0.22F + 0.028F * Mth.sin(time * 0.031F + a);
            float sz = 0.11F + 0.022F * Mth.sin(time * 0.023F + a * 2.0F);
            float glow = 0.78F + 0.22F * Mth.sin(time * (0.026F + ray * 0.004F) + a * 3.0F);
            float thick = 0.7F + ((bits >> 8) & 255L) / 255.0F * 0.7F;

            float length = 0.0F;
            boolean hit = false;
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            while (length < REACH) {
                float next = length + 0.25F;
                at.set(Mth.floor(pos.getX() + ox + sx * next), Mth.floor(pos.getY() + 0.5F - next),
                        Mth.floor(pos.getZ() + oz + sz * next));
                BlockState state = level.getBlockState(at);
                if (!at.equals(pos) && state.isSolidRender(level, at)) {
                    hit = true;
                    break;
                }
                length = next;
            }
            if (length < 0.5F) continue;

            VertexConsumer out = buffers.getBuffer(RenderType.beaconBeam(RAY, true));
            float t0 = 0.0F;
            int c0 = colour(level, pos, ox, oz, sx, sz, t0);
            while (t0 < length) {
                float t1 = Math.min(length, t0 + STEP);
                int c1 = colour(level, pos, ox, oz, sx, sz, t1);
                float x0 = ox + sx * t0, y0 = 0.5F - t0, z0 = oz + sz * t0;
                float x1 = ox + sx * t1, y1 = 0.5F - t1, z1 = oz + sz * t1;
                // each ribbon turns to face the viewer, so it never shows as a flat sheet edge on
                float vx = (float) (camera.x - pos.getX() - x0), vz = (float) (camera.z - pos.getZ() - z0);
                float far = Mth.sqrt(vx * vx + vz * vz);
                float px = far < 0.001F ? 1.0F : -vz / far, pz = far < 0.001F ? 0.0F : vx / far;
                float w0 = (0.09F + t0 * 0.018F) * thick, w1 = (0.09F + t1 * 0.018F) * thick;
                // ease the ray out close up, so walking through one does not flash the screen
                float near = Mth.clamp((far - 0.5F) / 2.0F, 0.15F, 1.0F);
                int al0 = (int) (alpha(t0, length, hit) * glow * near);
                int al1 = (int) (alpha(t1, length, hit) * glow * near);
                float v0 = t0 / length, v1 = t1 / length;
                vertex(out, pose, x0 - px * w0, y0, z0 - pz * w0, 0, v0, c0, al0);
                vertex(out, pose, x0 + px * w0, y0, z0 + pz * w0, 1, v0, c0, al0);
                vertex(out, pose, x1 + px * w1, y1, z1 + pz * w1, 1, v1, c1, al1);
                vertex(out, pose, x1 - px * w1, y1, z1 - pz * w1, 0, v1, c1, al1);
                vertex(out, pose, x1 - px * w1, y1, z1 - pz * w1, 0, v1, c1, al1);
                vertex(out, pose, x1 + px * w1, y1, z1 + pz * w1, 1, v1, c1, al1);
                vertex(out, pose, x0 + px * w0, y0, z0 + pz * w0, 1, v0, c0, al0);
                vertex(out, pose, x0 - px * w0, y0, z0 - pz * w0, 0, v0, c0, al0);
                t0 = t1;
                c0 = c1;
            }

            // a soft patch of light where the ray lands
            if (hit) {
                VertexConsumer pool = buffers.getBuffer(RenderType.beaconBeam(POOL, true));
                float x = ox + sx * length, z = oz + sz * length;
                float y = Mth.floor(pos.getY() + 0.5F - length - 0.25F) + 1.012F - pos.getY();
                float r = (0.3F + length * 0.025F) * thick;
                int al = (int) (70.0F * (float) Math.exp(-length / 16.0F) * glow);
                vertex(pool, pose, x - r, y, z - r, 0, 0, c0, al);
                vertex(pool, pose, x - r, y, z + r, 0, 1, c0, al);
                vertex(pool, pose, x + r, y, z + r, 1, 1, c0, al);
                vertex(pool, pose, x + r, y, z - r, 1, 0, c0, al);
            }
        }
    }

    // strongest just under the source, thinning with depth, with no hard end in open water
    private static float alpha(float t, float length, boolean hit) {
        float in = Mth.clamp(t / 1.2F, 0.0F, 1.0F);
        float out = hit ? 1.0F : Mth.clamp((length - t) / 6.0F, 0.0F, 1.0F);
        return 52.0F * in * out * (float) Math.exp(-t / 15.0F);
    }

    // warm white in air, taking on some of the water's own colour under water
    private static int colour(Level level, BlockPos pos, float ox, float oz, float sx, float sz, float t) {
        BlockPos at = BlockPos.containing(pos.getX() + ox + sx * t, pos.getY() + 0.5F - t, pos.getZ() + oz + sz * t);
        int r = 255, g = 244, b = 214;
        if (level.getFluidState(at).is(FluidTags.WATER)) {
            int water = BiomeColors.getAverageWaterColor(level, at);
            r = (r * 2 + (water >> 16 & 255)) / 3;
            g = (g * 2 + (water >> 8 & 255)) / 3;
            b = (b * 2 + (water & 255)) / 3;
        }
        return r << 16 | g << 8 | b;
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, float x, float y, float z, float u, float v,
            int colour, int alpha) {
        out.addVertex(pose, x, y, z).setColor(colour >> 16 & 255, colour >> 8 & 255, colour & 255, alpha).setUv(u, v)
                .setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0, 1, 0);
    }

    @Override
    public boolean shouldRenderOffScreen(SunbeamBlockEntity entity) { return true; }

    @Override
    public int getViewDistance() { return 96; }

    @Override
    public AABB getRenderBoundingBox(SunbeamBlockEntity entity) {
        BlockPos pos = entity.getBlockPos();
        return new AABB(pos).inflate(8.0D, 0.0D, 8.0D).expandTowards(0.0D, -REACH, 0.0D);
    }
}
