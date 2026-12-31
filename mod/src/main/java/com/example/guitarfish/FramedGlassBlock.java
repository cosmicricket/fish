package com.example.guitarfish;

import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.HalfTransparentBlock;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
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
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// Thin tank wall with a slim dark frame, full or half height. Its water sits just under the rim.
public class FramedGlassBlock extends HalfTransparentBlock implements SimpleWaterloggedBlock {
    private static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;
    private final boolean half;

    public FramedGlassBlock(Properties properties, boolean half) {
        super(properties);
        this.half = half;
        BlockState state = stateDefinition.any().setValue(BlockStateProperties.WATERLOGGED, false);
        for (Direction d : Direction.values()) state = state.setValue(SIDES.get(d), false);
        registerDefaultState(state.setValue(ThinGlassBlock.TINT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.WATERLOGGED, ThinGlassBlock.TINT);
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
    }

    // the same aiming as thin glass, but always upright
    private static Direction side(BlockPlaceContext context) {
        Direction side = Sides.pick(context);
        return side.getAxis().isHorizontal() ? side : context.getHorizontalDirection().getOpposite();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        BlockState old = context.getLevel().getBlockState(pos);
        BlockState state = old.is(this) ? old : defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(pos).getType() == Fluids.WATER);
        if (!old.is(this) && state.getValue(BlockStateProperties.WATERLOGGED)) {
            state = state.setValue(ThinGlassBlock.TINT, WaterDyeItem.tintAt(context.getLevel(), pos));
        }
        if (Sides.doubled(context, side(context))) return null;
        return Sides.corner(state.setValue(SIDES.get(side(context)), true)
                .setValue(SIDES.get(Direction.UP), context.getLevel().getBlockState(pos.above()).is(this))
                .setValue(SIDES.get(Direction.DOWN), context.getLevel().getBlockState(pos.below()).is(this)), context.getLevel(), pos);
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return context.getItemInHand().is(asItem()) && !state.getValue(SIDES.get(side(context)));
    }

    private VoxelShape walls(BlockState state) {
        VoxelShape shape = Shapes.empty();
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (state.getValue(SIDES.get(d))) shape = Shapes.or(shape, Sides.slab(d));
        }
        if (half) shape = Shapes.join(shape, Shapes.box(0, 0, 0, 1, 0.5D, 1), net.minecraft.world.phys.shapes.BooleanOp.AND);
        return shape;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return walls(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Sides.tall(walls(state), context, d -> state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)));
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    @Override
    protected FluidState getFluidState(BlockState state) {
        if (!state.getValue(BlockStateProperties.WATERLOGGED)) return super.getFluidState(state);
        // the half tank holds still water at half depth
        return half ? Fluids.FLOWING_WATER.getFlowing(4, false) : Fluids.WATER.getSource(false);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        if (!old.is(this) && !half) level.scheduleTick(pos, this, 2);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!half) ThinGlassBlock.soak(state, level, pos);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        if (!half) level.scheduleTick(pos, this, 2);
        state = Sides.corner(state, level, pos);
        if (side.getAxis() == Direction.Axis.Y) return state.setValue(SIDES.get(side), next.is(this));
        return state;
    }

    @Override
    protected boolean skipRendering(BlockState state, BlockState next, Direction side) {
        int colour = WaterColors.of(state);
        if (colour >= 0 && WaterColors.decor(next) && !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side))) return true;
        return colour >= 0 && WaterColors.of(next) == colour;
    }

    // glass water stays where it is: it is filled without being told to flow
    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, net.minecraft.world.level.material.FluidState fluid) {
        if (state.getValue(BlockStateProperties.WATERLOGGED) || fluid.getType() != Fluids.WATER) return false;
        if (!level.isClientSide()) level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 3);
        return true;
    }
}
