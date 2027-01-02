package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A plant or shellfish on the floor or on a bottom slab. Seagrass and oysters take more with each click.
public class ClumpBlock extends Block implements SimpleWaterloggedBlock {
    // sits half a block down, on a bottom slab
    public static final BooleanProperty LOW = BooleanProperty.create("low");

    public ClumpBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any().setValue(LOW, false).setValue(BlockStateProperties.WATERLOGGED, false);
        if (count() != null) state = state.setValue(count(), 1);
        registerDefaultState(state);
    }

    // how many can share a block; null for a single plant
    protected IntegerProperty count() { return null; }

    protected int most() { return 1; }

    protected int height() { return 14; }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LOW, BlockStateProperties.WATERLOGGED);
        if (count() != null) builder.add(count());
    }

    private static boolean slab(BlockState under) {
        return under.getBlock() instanceof SlabBlock && under.getValue(SlabBlock.TYPE) == SlabType.BOTTOM;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        if (old.is(this) && count() != null) return old.setValue(count(), Math.min(most(), old.getValue(count()) + 1));
        BlockState under = context.getLevel().getBlockState(context.getClickedPos().below());
        BlockState state = defaultBlockState().setValue(LOW, slab(under)).setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
        return state.canSurvive(context.getLevel(), context.getClickedPos()) ? state : null;
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return count() != null && !context.isSecondaryUseActive() && context.getItemInHand().is(asItem())
                && state.getValue(count()) < most();
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState under = level.getBlockState(pos.below());
        return slab(under) || under.isFaceSturdy(level, pos.below(), Direction.UP);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        if (side != Direction.DOWN) return state;
        if (!state.canSurvive(level, pos)) {
            return state.getValue(BlockStateProperties.WATERLOGGED) ? Blocks.WATER.defaultBlockState()
                    : Blocks.AIR.defaultBlockState();
        }
        return state.setValue(LOW, slab(next));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Block.box(2, 0, 2, 14, height(), 14);
        return state.getValue(LOW) ? shape.move(0.0D, -0.5D, 0.0D) : shape;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    public static class Seagrass extends ClumpBlock {
        private static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 5);

        public Seagrass(Properties properties) { super(properties); }

        @Override
        protected IntegerProperty count() { return COUNT; }

        @Override
        protected int most() { return 5; }
    }

    public static class Oysters extends ClumpBlock {
        private static final IntegerProperty COUNT = IntegerProperty.create("count", 1, 4);

        public Oysters(Properties properties) { super(properties); }

        @Override
        protected IntegerProperty count() { return COUNT; }

        @Override
        protected int most() { return 4; }

        @Override
        protected int height() { return 5; }
    }
}
