package com.example.guitarfish;

import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.HalfTransparentBlock;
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
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A pane on one side of a block space. The rest of the space stays free, and more
// sides can be added to the same space.
public class ThinGlassBlock extends HalfTransparentBlock implements SimpleWaterloggedBlock {
    private static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;

    // on while there is no more glass above, draws the thin top edge
    public static final BooleanProperty RIM = BooleanProperty.create("rim");

    // on where a wall stops or turns, seen from inside the space looking at it: draws the side edge
    public static final BooleanProperty LEFT = BooleanProperty.create("left");
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");

    public ThinGlassBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any().setValue(BlockStateProperties.WATERLOGGED, false);
        for (BooleanProperty side : SIDES.values()) state = state.setValue(side, false);
        registerDefaultState(state.setValue(RIM, true).setValue(LEFT, false).setValue(RIGHT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.WATERLOGGED, RIM, LEFT, RIGHT);
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState old = context.getLevel().getBlockState(context.getClickedPos());
        BlockState state = old.is(this) ? old : defaultBlockState().setValue(BlockStateProperties.WATERLOGGED,
                context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
        BlockState above = context.getLevel().getBlockState(context.getClickedPos().above());
        // the space next door already has glass on this boundary
        if (Sides.doubled(context, side(context))) return null;
        state = state.setValue(SIDES.get(side(context)), true);
        if (turns()) state = Sides.corner(state, context.getLevel(), context.getClickedPos());
        state = state.setValue(RIM, rim(state, above));
        return edges(state, context.getLevel(), context.getClickedPos());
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
        return Sides.tall(panes(state), context, d -> state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)));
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

    // Flowing water stops at the edge of a glass space and leaves a gap, so a pane with still water
    // next to one of its open sides takes the water in and it reaches right up to the glass
    static void soak(BlockState state, ServerLevel level, BlockPos pos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) return;
        for (Direction d : Direction.values()) {
            if (d != Direction.UP && !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)) && open(level, pos.relative(d))) {
                return;
            }
        }
        for (Direction d : new Direction[] { Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST }) {
            if (state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) continue;
            BlockPos beside = pos.relative(d);
            FluidState water = level.getFluidState(beside);
            if (!water.is(FluidTags.WATER) || !water.isSource()) continue;
            // water behind a neighbour's glass stays behind it
            BlockState next = level.getBlockState(beside);
            if (next.getBlock() instanceof TankGlassBlock) continue;
            if ((next.getBlock() instanceof ThinGlassBlock || next.getBlock() instanceof FramedGlassBlock)
                    && next.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d.getOpposite()))) continue;
            level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 3);
            return;
        }
    }

    // air, grass, a torch: nothing there that would hold water in
    private static boolean open(ServerLevel level, BlockPos pos) {
        return level.getFluidState(pos).isEmpty() && level.getBlockState(pos).getCollisionShape(level, pos).isEmpty();
    }

    // the top edge shows unless every wall here carries straight on upward
    static boolean rim(BlockState state, BlockState above) {
        if (!(above.getBlock() instanceof ThinGlassBlock)) return true;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (state.getValue(SIDES.get(d)) && !above.getValue(SIDES.get(d))) return true;
        }
        return false;
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player,
            boolean willHarvest, FluidState fluid) {
        Direction side = Sides.aimed(state, pos, player, java.util.Arrays.asList(Direction.values()));
        if (side == null) return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
        BlockState left = state.setValue(SIDES.get(side), false);
        left = left.setValue(RIM, rim(left, level.getBlockState(pos.above())));
        level.setBlock(pos, edges(left, level, pos), 3);
        level.levelEvent(player, 2001, pos, Block.getId(state));
        if (!level.isClientSide && !player.isCreative() && !(this instanceof VerticalTankGlassBlock)) {
            popResource(level, pos, new ItemStack(this));
        }
        return false;
    }

    static BlockState edges(BlockState state, BlockGetter level, BlockPos pos) {
        boolean left = false, right = false;
        for (Direction wall : Direction.Plane.HORIZONTAL) {
            if (!state.getValue(SIDES.get(wall))) continue;
            left |= ends(state, level, pos, wall, wall.getCounterClockWise());
            right |= ends(state, level, pos, wall, wall.getClockWise());
        }
        return state.setValue(LEFT, left).setValue(RIGHT, right);
    }

    private static boolean ends(BlockState state, BlockGetter level, BlockPos pos, Direction wall, Direction way) {
        if (state.getValue(SIDES.get(way))) return false;      // the corner already has its own edge
        BlockState next = level.getBlockState(pos.relative(way));
        return !((next.getBlock() instanceof ThinGlassBlock || next.getBlock() instanceof FramedGlassBlock)
                && next.getValue(SIDES.get(wall)));
    }

    // brings glass placed before an update up to date
    static void refresh(ServerLevel level, BlockPos pos) {
        BlockState old = level.getBlockState(pos);
        if (!(old.getBlock() instanceof ThinGlassBlock glass)) return;
        BlockState state = old.setValue(RIM, rim(old, level.getBlockState(pos.above())));
        state = edges(state, level, pos);
        if (state != old) level.setBlock(pos, state, 2 | 16);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) { return true; }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) { refresh(level, pos); }

    protected boolean holdsWater() { return true; }

    // whether it closes corners by itself
    protected boolean turns() { return true; }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        if (!old.is(this) && holdsWater()) level.scheduleTick(pos, this, 2);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (holdsWater()) soak(state, level, pos);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        if (holdsWater()) level.scheduleTick(pos, this, 2);
        // where two runs of glass meet, the corner closes itself
        if (turns()) state = Sides.corner(state, level, pos);
        if (side == Direction.UP) state = state.setValue(RIM, rim(state, next));
        return edges(state, level, pos);
    }

    // every pane is drawn, even against another one
    @Override
    protected boolean skipRendering(BlockState state, BlockState next, Direction side) { return false; }

    // glass water stays where it is: it is filled without being told to flow
    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, net.minecraft.world.level.material.FluidState fluid) {
        if (state.getValue(BlockStateProperties.WATERLOGGED) || fluid.getType() != Fluids.WATER) return false;
        if (!level.isClientSide()) level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 3);
        return true;
    }
}
