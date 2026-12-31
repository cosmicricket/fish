package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

// A flat pane lying at water height, for glass bottomed boats, docks and walkways.
// Put into the top layer of water, the water reaches right up under it.
public class GlassFloorBlock extends HalfTransparentBlock implements SimpleWaterloggedBlock {
    private static final VoxelShape PANE = Block.box(0, 14, 0, 16, 15, 16);

    public GlassFloorBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any().setValue(BlockStateProperties.WATERLOGGED, false);
        for (Direction d : Direction.Plane.HORIZONTAL) state = state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), false);
        registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.WATERLOGGED);
        for (Direction d : Direction.Plane.HORIZONTAL) builder.add(PipeBlock.PROPERTY_BY_DIRECTION.get(d));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        BlockState state = defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(pos).getType() == Fluids.WATER);
        for (Direction d : Direction.Plane.HORIZONTAL) {
            state = state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), context.getLevel().getBlockState(pos.relative(d)).is(this));
        }
        return state;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        return side.getAxis().isHorizontal() ? state.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side), next.is(this)) : state;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return PANE; }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    // glass water stays where it is: it is filled without being told to flow
    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, net.minecraft.world.level.material.FluidState fluid) {
        if (state.getValue(BlockStateProperties.WATERLOGGED) || fluid.getType() != Fluids.WATER) return false;
        if (!level.isClientSide()) level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 3);
        return true;
    }
}
