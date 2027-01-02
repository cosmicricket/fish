package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

// A mussel bed on a floor, wall, ceiling or facade; click again for more, like sea pickles
public class MusselBlock extends Block implements EntityBlock, SimpleWaterloggedBlock {
    // the side the bed is stuck to
    static final DirectionProperty SIDE = BlockStateProperties.FACING;
    static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);

    public MusselBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(SIDE, Direction.DOWN).setValue(COUNT, 1)
                .setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SIDE, COUNT, BlockStateProperties.WATERLOGGED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        if (old.is(this)) return old.setValue(COUNT, Math.min(4, old.getValue(COUNT) + 1));
        BlockState state = defaultBlockState().setValue(SIDE, context.getClickedFace().getOpposite())
                .setValue(BlockStateProperties.WATERLOGGED,
                        context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
        return state.canSurvive(context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return !context.isSecondaryUseActive() && context.getItemInHand().is(asItem()) && state.getValue(COUNT) < 4;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos on = pos.relative(state.getValue(SIDE));
        BlockState support = level.getBlockState(on);
        return support.getBlock() instanceof FacadeBlock || !support.getCollisionShape(level, on).isEmpty();
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbour, LevelAccessor level,
            BlockPos pos, BlockPos neighbourPos) {
        if (side == state.getValue(SIDE) && !state.canSurvive(level, pos)) return Blocks.AIR.defaultBlockState();
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }

    // the bed reaches across any gap to its support: the top of a bottom slab, or a facade plate
    static double reach(BlockState state, BlockGetter level, BlockPos pos) {
        Direction side = state.getValue(SIDE);
        BlockPos on = pos.relative(side);
        BlockState support = level.getBlockState(on);
        if (support.getBlock() instanceof FacadeBlock) return FacadeBlock.has(support, side) ? 0.9375D : 0.0D;
        VoxelShape shape = support.getCollisionShape(level, on);
        if (shape.isEmpty()) return 0.0D;
        double gap = side.getAxisDirection() == Direction.AxisDirection.POSITIVE
                ? shape.min(side.getAxis()) : 1.0D - shape.max(side.getAxis());
        return net.minecraft.util.Mth.clamp(gap, 0.0D, 0.9375D);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = switch (state.getValue(SIDE)) {
            case DOWN -> Block.box(2, 0, 2, 14, 6, 14);
            case UP -> Block.box(2, 10, 2, 14, 16, 14);
            case NORTH -> Block.box(2, 2, 0, 14, 14, 6);
            case SOUTH -> Block.box(2, 2, 10, 14, 14, 16);
            case WEST -> Block.box(0, 2, 2, 6, 14, 14);
            case EAST -> Block.box(10, 2, 2, 16, 14, 14);
        };
        double reach = reach(state, level, pos);
        Direction side = state.getValue(SIDE);
        return shape.move(side.getStepX() * reach, side.getStepY() * reach, side.getStepZ() * reach);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return net.minecraft.world.phys.shapes.Shapes.empty();
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.ENTITYBLOCK_ANIMATED; }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new MusselBlockEntity(pos, state); }
}
