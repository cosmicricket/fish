package com.example.guitarfish;

import net.minecraft.world.level.block.HalfTransparentBlock;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

// A water filled glass cell. Each side that does not touch more tank glass gets a thin wall,
// so one block is a tiny aquarium and many join into one big one.
public class TankGlassBlock extends HalfTransparentBlock {
    private static final Map<Direction, BooleanProperty> SIDES = PipeBlock.PROPERTY_BY_DIRECTION;

    public TankGlassBlock(Properties properties) {
        super(properties);
        BlockState state = stateDefinition.any();
        for (BooleanProperty side : SIDES.values()) state = state.setValue(side, false);
        registerDefaultState(state.setValue(ThinGlassBlock.TINT, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        PipeBlock.PROPERTY_BY_DIRECTION.values().forEach(builder::add);
        builder.add(ThinGlassBlock.TINT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = defaultBlockState().setValue(ThinGlassBlock.TINT,
                WaterDyeItem.tintAt(context.getLevel(), context.getClickedPos()));
        for (Direction d : Direction.values()) {
            BlockState next = context.getLevel().getBlockState(context.getClickedPos().relative(d));
            state = state.setValue(SIDES.get(d), next.is(this) || next.getBlock() instanceof GlazedGlassBlock);
        }
        return state;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction side, BlockState next, LevelAccessor level,
            BlockPos pos, BlockPos nextPos) {
        return state.setValue(SIDES.get(side), next.is(this) || next.getBlock() instanceof GlazedGlassBlock);
    }

    private VoxelShape walls(BlockState state) {
        VoxelShape shape = Shapes.empty();
        for (Direction d : Direction.values()) {
            if (state.getValue(SIDES.get(d))) continue;
            double t = 1.0D / 16.0D;
            int x = d.getStepX(), y = d.getStepY(), z = d.getStepZ();
            shape = Shapes.or(shape, Shapes.box(x > 0 ? 1 - t : 0, y > 0 ? 1 - t : 0, z > 0 ? 1 - t : 0,
                    x < 0 ? t : 1, y < 0 ? t : 1, z < 0 ? t : 1));
        }
        return shape;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return walls(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Sides.tall(walls(state), context, d -> !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)));
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected FluidState getFluidState(BlockState state) { return Fluids.WATER.getSource(false); }

    @Override
    protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    @Override
    protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) { return true; }

    @Override
    protected boolean skipRendering(BlockState state, BlockState next, Direction side) {
        int colour = WaterColors.of(state);
        return colour >= 0 && WaterColors.of(next) == colour;
    }

    // spawn eggs put the animal inside
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (stack.getItem() instanceof SpawnEggItem egg) {
            if (level instanceof ServerLevel server) {
                Entity spawned = egg.getType(stack).spawn(server, stack, player, pos, MobSpawnType.SPAWN_EGG, false, false);
                if (spawned != null) {
                    spawned.setPos(pos.getX() + 0.5D, pos.getY() + 0.1D, pos.getZ() + 0.5D);
                    stack.consume(1, player);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    // breaking a cell takes its water with it
    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player,
            boolean willHarvest, FluidState fluid) {
        playerWillDestroy(level, pos, state, player);
        return level.setBlock(pos, Blocks.AIR.defaultBlockState(), level.isClientSide ? 11 : 3);
    }
}
