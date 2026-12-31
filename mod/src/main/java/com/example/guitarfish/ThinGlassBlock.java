package com.example.guitarfish;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A pane on one side of a block space. The rest of the space stays free, and more
// sides can be added to the same space.
public class ThinGlassBlock extends Block implements SimpleWaterloggedBlock {
    private static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;

    // on while there is no more glass above, draws the thin top edge
    public static final BooleanProperty RIM = BooleanProperty.create("rim");

    // 0 is plain water, anything else is one of the dye colours held behind the glass
    public static final IntegerProperty TINT = IntegerProperty.create("tint", 0, WaterColors.TINT.length);

    public ThinGlassBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any().setValue(BlockStateProperties.WATERLOGGED, false);
        for (BooleanProperty side : SIDES.values()) state = state.setValue(side, false);
        registerDefaultState(state.setValue(RIM, true).setValue(TINT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.WATERLOGGED, RIM, TINT);
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        BlockState state = old.is(this) ? old : defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
        BlockState above = context.getLevel().getBlockState(context.getClickedPos().above());
        if (!old.is(this) && state.getValue(BlockStateProperties.WATERLOGGED)) {
            state = state.setValue(TINT, WaterDyeItem.tintAt(context.getLevel(), context.getClickedPos()));
        }
        return state.setValue(SIDES.get(side(context)), true).setValue(RIM, !(above.getBlock() instanceof ThinGlassBlock));
    }

    protected Direction side(BlockPlaceContext context) { return Sides.pick(context); }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return context.getItemInHand().is(asItem()) && !state.getValue(SIDES.get(side(context)));
    }

    protected VoxelShape panes(BlockState state) {
        VoxelShape shape = Shapes.empty();
        for (Direction d : Direction.values()) {
            if (state.getValue(SIDES.get(d))) shape = Shapes.or(shape, Sides.slab(d));
        }
        return shape;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return panes(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return panes(state);
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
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
        if (side == Direction.UP) state = state.setValue(RIM, !(next.getBlock() instanceof ThinGlassBlock));
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }

    @Override
    protected boolean skipRendering(BlockState state, BlockState next, Direction side) {
        int colour = WaterColors.of(state);
        return colour >= 0 && WaterColors.of(next) == colour;
    }
}
