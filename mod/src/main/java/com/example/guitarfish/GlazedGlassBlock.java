package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

// A block and glass in the same space: the panes stay on their sides and the block sits behind them.
// Breaking takes the block out first and leaves the glass.
public class GlazedGlassBlock extends ThinGlassBlock implements EntityBlock {
    public GlazedGlassBlock(Properties properties) { super(properties); }

    @Override
    protected boolean turns() { return false; }

    @Override
    protected boolean holdsWater() { return false; }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new GlazedGlassBlockEntity(pos, state); }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) { return false; }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.block();
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = panes(state);
        if (level.getBlockEntity(pos) instanceof GlazedGlassBlockEntity glazed) {
            shape = Shapes.or(shape, glazed.look().getCollisionShape(level, pos));
        }
        return Sides.tall(shape, context, d -> state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)));
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player,
            boolean willHarvest, FluidState fluid) {
        if (!(level.getBlockEntity(pos) instanceof GlazedGlassBlockEntity glazed)) {
            return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
        }
        if (!level.isClientSide) {
            if (!player.isCreative()) Block.popResource(level, pos, new ItemStack(glazed.look().getBlock()));
            BlockState back;
            if (glazed.fromTank()) {
                back = TankBlocks.GLASS.get().defaultBlockState().setValue(ThinGlassBlock.TINT, state.getValue(ThinGlassBlock.TINT));
                for (Direction d : Direction.values()) {
                    back = back.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d)));
                }
            } else {
                back = TankBlocks.THIN_GLASS.get().withPropertiesOf(state);
            }
            level.setBlock(pos, back, 3);
        }
        return false;
    }

    private static boolean takesBlocks(BlockState state) {
        Block block = state.getBlock();
        return block instanceof TankGlassBlock
                || block instanceof ThinGlassBlock && !(block instanceof HalfThinGlassBlock) && !(block instanceof VerticalTankGlassBlock) && !(block instanceof GlazedGlassBlock);
    }

    // using a block on glass puts it into the glass's space; sneak to place beside the glass as usual
    static void onUse(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (player.isShiftKeyDown() || !player.mayBuild()) return;
        if (!(stack.getItem() instanceof BlockItem item) || item instanceof AtopWaterItem || item instanceof WaterDyeItem) return;
        Block block = item.getBlock();
        if (block instanceof FacadeBlock || block instanceof TankGlassBlock || block instanceof ThinGlassBlock
                || block instanceof FramedGlassBlock || block instanceof GlassFloorBlock) return;
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (!takesBlocks(level.getBlockState(pos))) pos = pos.relative(event.getHitVec().getDirection());
        BlockState old = level.getBlockState(pos);
        if (!takesBlocks(old)) return;
        BlockState look = block.getStateForPlacement(new BlockPlaceContext(player, event.getHand(), stack, event.getHitVec()));
        if (look == null || look.getRenderShape() != RenderShape.MODEL || look.hasBlockEntity()
                || look.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) return;
        if (!level.isClientSide) {
            boolean tank = old.getBlock() instanceof TankGlassBlock;
            BlockState glazed = TankBlocks.GLAZED.get().defaultBlockState()
                    .setValue(ThinGlassBlock.TINT, old.getValue(ThinGlassBlock.TINT))
                    .setValue(ThinGlassBlock.RIM, !(level.getBlockState(pos.above()).getBlock() instanceof ThinGlassBlock));
            for (Direction d : Direction.values()) {
                boolean set = old.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d));
                // tank glass remembers its joined sides, so its walls are the other ones
                glazed = glazed.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), tank != set);
            }
            level.setBlock(pos, glazed, 3);
            if (level.getBlockEntity(pos) instanceof GlazedGlassBlockEntity entity) entity.set(look, tank);
            level.playSound(null, pos, look.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
            stack.consume(1, player);
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
    }
}
