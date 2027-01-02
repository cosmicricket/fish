package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

// Water poured at glass goes on the side of the pane you clicked, not wherever the pane's space happens to be.
class Pour {
    // the space just in front of the face that was hit
    static BlockPos front(BlockHitResult hit) {
        BlockPos pos = hit.getBlockPos();
        Direction face = hit.getDirection();
        Vec3 at = hit.getLocation();
        if (face == Direction.UP && at.y - pos.getY() > 0.99D) return pos;       // the top edge of a pane
        return BlockPos.containing(at.x + face.getStepX() * 0.02D, at.y + face.getStepY() * 0.02D,
                at.z + face.getStepZ() * 0.02D);
    }

    static boolean glass(BlockState state) {
        return state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock;
    }

    static boolean takes(BlockState state) {
        if (state.getBlock() instanceof HalfThinGlassBlock) return false;
        if (glass(state)) return !state.getValue(BlockStateProperties.WATERLOGGED);
        return state.canBeReplaced();
    }

    // an ordinary water bucket used on glass
    static void bucket(PlayerInteractEvent.RightClickItem event) {
        ItemStack stack = event.getItemStack();
        if (!stack.is(Items.WATER_BUCKET)) return;
        Level level = event.getLevel();
        Player player = event.getEntity();
        Vec3 from = player.getEyePosition();
        Vec3 to = from.add(player.getViewVector(1.0F).scale(player.blockInteractionRange()));
        BlockHitResult hit = level.clip(new ClipContext(from, to, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        if (hit.getType() == HitResult.Type.BLOCK) TankFill.pour(level, front(hit));
        if (hit.getType() != HitResult.Type.BLOCK || !glass(level.getBlockState(hit.getBlockPos()))) return;
        BlockPos pos = front(hit);
        BlockState state = level.getBlockState(pos);
        event.setCanceled(true);
        if (!takes(state) || !player.mayUseItemAt(pos, hit.getDirection(), stack)) {
            event.setCancellationResult(InteractionResult.FAIL);
            return;
        }
        if (!level.isClientSide) {
            if (glass(state)) level.setBlock(pos, state.setValue(BlockStateProperties.WATERLOGGED, true), 3);
            else level.setBlock(pos, Blocks.WATER.defaultBlockState(), 3);
            level.scheduleTick(pos, Fluids.WATER, 5);
            if (!player.hasInfiniteMaterials()) player.setItemInHand(event.getHand(), new ItemStack(Items.BUCKET));
        }
        level.playSound(player, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
    }
}
