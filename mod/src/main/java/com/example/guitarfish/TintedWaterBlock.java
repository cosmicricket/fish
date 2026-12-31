package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A block of water with a colour. Fish swim straight through it, and it only
// gets an outline while you hold the same block, so spawn eggs pass through.
public class TintedWaterBlock extends Block {
    // true on the top layer, so the colour stops at the water line
    public static final BooleanProperty SURFACE = BooleanProperty.create("surface");

    // set on the client once the water colour hook is in, so the flat overlay is no longer drawn
    public static boolean realTint;

    // the colour given to the water itself
    public final int tint;

    public TintedWaterBlock(int tint, Properties properties) {
        super(properties);
        this.tint = tint;
        registerDefaultState(stateDefinition.any().setValue(SURFACE, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(SURFACE); }

    @Override
    protected FluidState getFluidState(BlockState state) { return Fluids.WATER.getSource(false); }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return context.isHoldingItem(asItem()) ? Shapes.block() : Shapes.empty();
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }

    @Override
    protected boolean skipRendering(BlockState state, BlockState next, Direction side) { return WaterColors.of(next) == tint || WaterColors.decor(next); }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        if (side == Direction.UP) {
            state = state.setValue(SURFACE, !next.getFluidState().getType().isSame(Fluids.WATER));
        }
        return state;
    }
}
