package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

// the surging wave top: foams where the wave runs into something, and SurgePush moves what is under it
public class SurgeTopBlock extends WaveTopBlock {
    public static final BooleanProperty FOAM = BooleanProperty.create("foam");

    public SurgeTopBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FOAM, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FOAM);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(FOAM, wall(state, context.getLevel(), context.getClickedPos()));
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState neighbor, LevelAccessor level,
            BlockPos pos, BlockPos neighborPos) {
        BlockState next = super.updateShape(state, side, neighbor, level, pos, neighborPos);
        return next.getBlock() == this ? next.setValue(FOAM, wall(next, level, pos)) : next;
    }

    // a wall of the tank stands ahead, either level with this block or level with the water under it
    private static boolean wall(BlockState state, BlockGetter level, BlockPos pos) {
        BlockPos ahead = pos.relative(state.getValue(FACING));
        return solid(level, ahead) || solid(level, ahead.below());
    }

    private static boolean solid(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !(state.getBlock() instanceof WaveTopBlock) && !state.getCollisionShape(level, pos).isEmpty();
    }
}
