package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// Tank glass cut in half and stood upright: full height, half a block deep, against the side you face.
public class VerticalTankGlassBlock extends ThinGlassBlock {
    public VerticalTankGlassBlock(Properties properties) { super(properties); }

    @Override
    protected boolean turns() { return false; }

    @Override
    protected Direction side(BlockPlaceContext context) {
        Direction side = Sides.pick(context);
        return side.getAxis().isHorizontal() ? side : context.getHorizontalDirection();
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) { return false; }

    @Override
    protected VoxelShape panes(BlockState state) {
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (!state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d))) continue;
            int x = d.getStepX(), z = d.getStepZ();
            return Shapes.box(x > 0 ? 0.5D : 0, 0, z > 0 ? 0.5D : 0, x < 0 ? 0.5D : 1, 1, z < 0 ? 0.5D : 1);
        }
        return Shapes.empty();
    }
}
