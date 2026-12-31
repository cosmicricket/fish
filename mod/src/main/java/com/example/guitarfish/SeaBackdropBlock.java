package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

// A thin painted sea for the back wall, floor or ceiling. Stacked ones share one smooth fade from surface to deep.
public class SeaBackdropBlock extends Block implements EntityBlock, SimpleWaterloggedBlock {
    final String id;

    public SeaBackdropBlock(String id, Properties properties) {
        super(properties);
        this.id = id;
        registerDefaultState(stateDefinition.any()
                .setValue(BlockStateProperties.FACING, Direction.NORTH)
                .setValue(BlockStateProperties.WATERLOGGED, false));
        BlockState state = defaultBlockState();
        for (BooleanProperty side : PipeBlock.PROPERTY_BY_DIRECTION.values()) state = state.setValue(side, false);
        registerDefaultState(state);
    }

    // the boundaries of this space that are painted: the first one placed, plus any added after
    static boolean has(BlockState state, Direction side) {
        return state.getValue(BlockStateProperties.FACING) == side.getOpposite()
                || state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side));
    }

    // the side you are looking toward; mostly down is the floor, mostly up the ceiling
    private static Direction side(BlockPlaceContext context) {
        Direction looking = context.getNearestLookingDirection();
        return looking.getAxis().isVertical() ? looking : context.getHorizontalDirection();
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return context.getItemInHand().is(asItem()) && !has(state, side(context));
    }

    @Override
    protected java.util.List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        int count = 0;
        for (Direction d : Direction.values()) if (has(state, d)) count++;
        java.util.List<ItemStack> drops = super.getDrops(state, params);
        for (ItemStack stack : drops) stack.setCount(count);
        return drops;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.FACING, BlockStateProperties.WATERLOGGED);
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        if (old.is(this)) return old.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side(context)), true);
        return defaultBlockState()
                .setValue(BlockStateProperties.FACING, side(context).getOpposite())
                .setValue(BlockStateProperties.WATERLOGGED,
                        context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Shapes.empty();
        for (Direction d : Direction.values()) if (has(state, d)) shape = Shapes.or(shape, Sides.slab(d));
        return shape;
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
            BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new SeaBackdropBlockEntity(pos, state); }
}
