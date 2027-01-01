package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;

// Draws the chosen block squashed down to the thickness of the plate. It is drawn the way the world
// draws placed blocks, so shading, corner shadows, tints and random turns match the real thing.
public class FacadeRenderer implements BlockEntityRenderer<FacadeBlockEntity> {
    // only some faces of a block's model
    private static final class Faces extends BakedModelWrapper<BakedModel> {
        private final Predicate<Direction> keep;
        private final Direction front;

        Faces(BakedModel model, Predicate<Direction> keep, Direction front) {
            super(model);
            this.keep = keep;
            this.front = front;
        }

        private List<BakedQuad> only(List<BakedQuad> quads) {
            return quads.stream().filter(q -> keep.test(q.getDirection()))
                    .map(q -> q.getDirection().getAxis() == front.getAxis() ? q : slice(q, front)).toList();
        }

        @Override
        public List<BakedQuad> getQuads(BlockState state, Direction side, RandomSource random) {
            return only(originalModel.getQuads(state, side, random));
        }

        @Override
        public List<BakedQuad> getQuads(BlockState state, Direction side, RandomSource random, ModelData data,
                RenderType type) {
            return only(originalModel.getQuads(state, side, random, data, type));
        }
    }

    // Squashing a whole side face into the rim would cram the full texture into one pixel. Instead the rim
    // shows just the strip a real block has next to its front face, as if the plate were cut off one.
    private static BakedQuad slice(BakedQuad quad, Direction front) {
        int[] old = quad.getVertices(), cut = old.clone();
        int stride = old.length / 4, axis = front.getAxis().ordinal();
        float t = 1.0F / 16.0F, from = front.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 1.0F - t : 0.0F;
        for (int v = 0; v < 4; v++) {
            int other = partner(old, stride, v, axis);
            if (other < 0) return quad;
            float a = at(old, v * stride + axis), b = at(old, other * stride + axis);
            float f = (from + a * t - a) / (b - a);      // how far along the edge the texture is taken from
            for (int uv = 4; uv < 6; uv++) {
                cut[v * stride + uv] = Float.floatToRawIntBits(Mth.lerp(f, at(old, v * stride + uv), at(old, other * stride + uv)));
            }
        }
        return new BakedQuad(cut, quad.getTintIndex(), quad.getDirection(), quad.getSprite(), quad.isShade());
    }

    private static float at(int[] data, int i) { return Float.intBitsToFloat(data[i]); }

    // the corner of the same face that differs from this one only along the given axis
    private static int partner(int[] data, int stride, int v, int axis) {
        for (int o = 0; o < 4; o++) {
            boolean same = Math.abs(at(data, o * stride + axis) - at(data, v * stride + axis)) > 1.0E-4F;
            for (int k = 0; k < 3; k++) {
                if (k != axis && Math.abs(at(data, o * stride + k) - at(data, v * stride + k)) > 1.0E-4F) same = false;
            }
            if (same) return o;
        }
        return -1;
    }

    @Override
    public void render(FacadeBlockEntity facade, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        Level level = facade.getLevel();
        if (level == null) return;
        BlockPos here = facade.getBlockPos();
        float t = 1.0F / 16.0F;
        for (Direction side : Direction.values()) {
            if (!FacadeBlock.has(facade.getBlockState(), side)) continue;
            BlockState look = facade.look(side);
            // plain stone until a block is pressed onto it
            if (look.isAir() || look.getRenderShape() != RenderShape.MODEL) look = Blocks.SMOOTH_STONE.defaultBlockState();
            pose.pushPose();
            pose.translate(side.getStepX() > 0 ? 1 - t : 0, side.getStepY() > 0 ? 1 - t : 0, side.getStepZ() > 0 ? 1 - t : 0);
            pose.scale(side.getStepX() != 0 ? t : 1, side.getStepY() != 0 ? t : 1, side.getStepZ() != 0 ? t : 1);
            Direction front = side.getOpposite();
            // The front is lit as the face of a block sitting just behind the plate would be, which is
            // what makes it match its neighbours. The back and rim are lit from the open air around it.
            draw(level, look, here.relative(side), here.relative(side), d -> d == front, front, pose, buffers);
            draw(level, look, here.relative(front), here.relative(side), d -> d == side, front, pose, buffers);
            draw(level, look, here, here.relative(side), d -> d != side && d != front, front, pose, buffers);
            pose.popPose();
        }
    }

    private static void draw(Level level, BlockState look, BlockPos litAs, BlockPos turnedAs,
            Predicate<Direction> faces, Direction front, PoseStack pose, MultiBufferSource buffers) {
        BlockRenderDispatcher blocks = Minecraft.getInstance().getBlockRenderer();
        blocks.getModelRenderer().tesselateBlock(level, new Faces(blocks.getBlockModel(look), faces, front), look, litAs, pose,
                buffers.getBuffer(ItemBlockRenderTypes.getMovingBlockRenderType(look)), false, RandomSource.create(),
                look.getSeed(turnedAs), OverlayTexture.NO_OVERLAY);
    }

    // big tank walls should not blank out from across the room
    @Override
    public int getViewDistance() { return 256; }
}
