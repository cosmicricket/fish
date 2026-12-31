package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// Thin glass half a block tall, always on an edge. It does not hold water,
// because water would stand taller than the glass.
public class HalfThinGlassBlock extends ThinGlassBlock {
    public HalfThinGlassBlock(Properties properties) { super(properties); }

    @Override
    protected boolean holdsWater() { return false; }

    @Override
    protected Direction side(BlockPlaceContext context) {
        Direction side = Sides.pick(context);
        return side.getAxis().isHorizontal() ? side : context.getHorizontalDirection().getOpposite();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(BlockStateProperties.WATERLOGGED, false);
    }

    @Override
    protected VoxelShape panes(BlockState state) {
        return Shapes.join(super.panes(state), Shapes.box(0, 0, 0, 1, 0.5D, 1), BooleanOp.AND);
    }

    @Override
    public boolean canPlaceLiquid(Player player, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        return false;
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) { return false; }
}
