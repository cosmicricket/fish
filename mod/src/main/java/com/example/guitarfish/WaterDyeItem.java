package com.example.guitarfish;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

// Right click water to recolour the whole connected body. Sneak right click places one block.
public class WaterDyeItem extends BlockItem {
    private static final int LIMIT = 32768;

    public WaterDyeItem(Block block, Item.Properties properties) { super(block, properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) { return InteractionResult.PASS; }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        // standing or swimming in water dyes all of it, wherever you aim
        if (!player.isShiftKeyDown()) {
            BlockPos in = BlockPos.containing(player.getEyePosition());
            if (!wet(level.getBlockState(in))) in = player.blockPosition();
            if (wet(level.getBlockState(in))) {
                if (!level.isClientSide) fill(level, in, getBlock());
                level.playSound(player, in, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
                return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
            }
        }
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK) return InteractionResultHolder.pass(stack);
        BlockPos pos = hit.getBlockPos();
        if (player.isShiftKeyDown()) {
            if (!level.getBlockState(pos).canBeReplaced()) pos = pos.relative(hit.getDirection());
            if (!player.mayUseItemAt(pos, hit.getDirection(), stack)
                    || !level.getBlockState(pos).canBeReplaced()) return InteractionResultHolder.fail(stack);
            if (!level.isClientSide) paint(level, pos, getBlock());
        } else {
            if (!wet(level.getBlockState(pos))) pos = pos.relative(hit.getDirection());
            if (!wet(level.getBlockState(pos))) return InteractionResultHolder.pass(stack);
            if (!level.isClientSide) fill(level, pos, getBlock());
        }
        level.playSound(player, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private static int number(Block to) {
        String id = BuiltInRegistries.BLOCK.getKey(to).getPath();
        for (int i = 0; i < WaterColors.IDS.length; i++) if (WaterColors.IDS[i].equals(id)) return i + 1;
        return 0;
    }

    // the dye number held here, or in the water right under or beside it
    static int tintAt(Level level, BlockPos pos) {
        for (Direction d : new Direction[] {null, Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
            BlockState state = level.getBlockState(d == null ? pos : pos.relative(d));
            if (state.getBlock() instanceof TintedWaterBlock) return number(state.getBlock());
            if (state.hasProperty(ThinGlassBlock.TINT) && state.getValue(ThinGlassBlock.TINT) > 0) {
                return state.getValue(ThinGlassBlock.TINT);
            }
            int seen = WaterColors.at(level, d == null ? pos : pos.relative(d));
            for (int i = 0; i < WaterColors.TINT.length; i++) if (WaterColors.TINT[i] == seen) return i + 1;
        }
        return 0;
    }

    static boolean dyeable(BlockState state) {
        return state.getBlock() instanceof TintedWaterBlock
                || (state.is(Blocks.WATER) && state.getFluidState().isSource())
                || state.getBlock() instanceof TankGlassBlock
                || wetGlass(state);
    }

    // water the dye can travel through, whether or not the block itself changes
    static boolean wet(BlockState state) { return dyeable(state) || WaterColors.decor(state); }

    private static boolean wetGlass(BlockState state) {
        return (state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock)
                && state.getValue(BlockStateProperties.WATERLOGGED);
    }

    static boolean pane(BlockState state, Direction side) {
        return (state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock)
                && state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side));
    }

    static void fill(Level level, BlockPos start, Block to) {
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> seen = new HashSet<>();
        int was = WaterColors.at(level, start);
        queue.add(start);
        seen.add(start);
        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            if (dyeable(level.getBlockState(pos))) paint(level, pos, to);
            for (Direction d : Direction.values()) {
                BlockPos next = pos.relative(d);
                if (seen.size() < LIMIT && level.isLoaded(next) && wet(level.getBlockState(next))
                        // the colour stays on its own side of a pane
                        && seen.add(next)) {
                    if (!pane(level.getBlockState(pos), d) && !pane(level.getBlockState(next), d.getOpposite())) {
                        queue.add(next);
                    } else if (wetGlass(level.getBlockState(next))
                            && (level.getBlockState(next).getValue(ThinGlassBlock.TINT) == 0
                                    || WaterColors.of(level.getBlockState(next)) == was)) {
                        paint(level, next, to);      // the water sharing that wall's space
                    } else {
                        seen.remove(next);           // may still be reached the long way round
                    }
                }
            }
        }
    }

    static void paint(Level level, BlockPos pos, Block to) {
        BlockState old = level.getBlockState(pos);
        if (wetGlass(old) || old.getBlock() instanceof TankGlassBlock) {
            level.setBlock(pos, old.setValue(ThinGlassBlock.TINT, number(to)), 2 | 16);
            return;
        }
        BlockState state = to.defaultBlockState();
        if (to instanceof TintedWaterBlock) {
            state = state.setValue(TintedWaterBlock.SURFACE,
                    !level.getFluidState(pos.above()).getType().isSame(Fluids.WATER));
        }
        level.setBlock(pos, state, 2 | 16);
    }
}
