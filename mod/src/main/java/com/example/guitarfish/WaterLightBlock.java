package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A coloured light with nothing to see, in water or in air. To soften it, one placed light puts four
// weaker copies of itself a few blocks around, so there is no single bright spot.
public class WaterLightBlock extends Block implements SimpleWaterloggedBlock {
    // the one you placed, or one of its copies
    public enum Part implements StringRepresentable {
        CORE, COPY;

        @Override
        public String getSerializedName() { return name().toLowerCase(java.util.Locale.ROOT); }
    }

    public static final EnumProperty<Part> PART = EnumProperty.create("part", Part.class);
    private static final Direction[] WAYS = { Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST };
    private static final int APART = 3;

    public WaterLightBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(PART, Part.CORE).setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART, BlockStateProperties.WATERLOGGED);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        if (level.isClientSide || old.is(this) || state.getValue(PART) != Part.CORE) return;
        for (Direction d : WAYS) {
            BlockPos to = pos;
            boolean clear = true;
            // a copy never goes through glass or a wall
            for (int i = 1; i <= APART && clear; i++) {
                to = pos.relative(d, i);
                BlockState there = level.getBlockState(to);
                clear = level.isLoaded(to) && (there.isAir() || there.is(Blocks.WATER) && there.getFluidState().isSource());
            }
            if (!clear) continue;
            level.setBlock(to, defaultBlockState().setValue(PART, Part.COPY)
                    .setValue(BlockStateProperties.WATERLOGGED, level.getBlockState(to).is(Blocks.WATER)), 3);
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moved) {
        if (!level.isClientSide && !next.is(this) && state.getValue(PART) == Part.CORE) {
            for (Direction d : WAYS) {
                BlockPos to = pos.relative(d, APART);
                BlockState there = level.getBlockState(to);
                if (there.is(this) && there.getValue(PART) == Part.COPY) {
                    level.setBlock(to, there.getValue(BlockStateProperties.WATERLOGGED)
                            ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState(), 3);
                }
            }
        }
        super.onRemove(state, level, pos, next, moved);
    }

    // copies give way to anything built into them
    @Override
    protected boolean canBeReplaced(BlockState state, net.minecraft.world.item.context.BlockPlaceContext context) {
        return state.getValue(PART) != Part.CORE;
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    // outlined only while a water light is in hand, like the game's own light block
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(PART) == Part.CORE && context.isHoldingItem(asItem())
                ? Block.box(4, 4, 4, 12, 12, 12) : Shapes.empty();
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }
}
