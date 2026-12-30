package com.example.guitarfish;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A flat plate, thin like an item frame, that shows whatever block you press onto it
public class FacadeBlock extends Block implements EntityBlock, SimpleWaterloggedBlock {
    // one plate per side, and a space can hold several
    private static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;

    public FacadeBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any().setValue(BlockStateProperties.WATERLOGGED, false);
        for (BooleanProperty side : SIDES.values()) state = state.setValue(side, false);
        registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.WATERLOGGED);
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
    }

    static boolean has(BlockState state, Direction side) { return state.getValue(SIDES.get(side)); }

    // sticks to whatever face you click, like an item frame
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        BlockState state = old.is(this) ? old : defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
        return state.setValue(SIDES.get(context.getClickedFace().getOpposite()), true);
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return context.getItemInHand().is(asItem()) && !has(state, context.getClickedFace().getOpposite());
    }

    // the plate the player actually clicked
    private Direction clicked(BlockState state, BlockPos pos, BlockHitResult hit) {
        Vec3 at = hit.getLocation().subtract(pos.getX(), pos.getY(), pos.getZ());
        Direction best = null;
        double bestGap = 9.0D;
        for (Direction d : Direction.values()) {
            if (!has(state, d)) continue;
            double v = at.get(d.getAxis());
            double gap = Math.max(0.0D, d.getAxisDirection() == Direction.AxisDirection.POSITIVE ? 0.9375D - v : v - 0.0625D);
            if (d == hit.getDirection().getOpposite()) gap -= 0.001D;
            if (gap < bestGap) {
                best = d;
                bestGap = gap;
            }
        }
        return best;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        // sneak to place things next to a facade instead of changing its look
        if (!(stack.getItem() instanceof BlockItem item) || item.getBlock() == this || player.isShiftKeyDown()) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        BlockState look = item.getBlock().getStateForPlacement(new BlockPlaceContext(player, hand, stack, hit));
        if (look == null) look = item.getBlock().defaultBlockState();
        Direction side = clicked(state, pos, hit);
        if (side == null || look.getRenderShape() != RenderShape.MODEL) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof FacadeBlockEntity facade) {
            facade.setLook(side, look);
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new FacadeBlockEntity(pos, state); }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Shapes.empty();
        for (Direction d : Direction.values()) {
            if (has(state, d)) shape = Shapes.or(shape, Sides.slab(d));
        }
        return shape;
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }
}
