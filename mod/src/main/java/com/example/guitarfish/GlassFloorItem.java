package com.example.guitarfish;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

// Clicking on open water sets the pane into that top layer of water. Sneaking places normally.
public class GlassFloorItem extends BlockItem {
    public GlassFloorItem(Block block, Item.Properties properties) { super(block, properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player != null && !player.isShiftKeyDown()) {
            InteractionResult result = intoWater(context.getLevel(), player, context.getHand());
            if (result != null) return result;
        }
        return super.useOn(context);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = player.isShiftKeyDown() ? null : intoWater(level, player, hand);
        if (result == null) return super.use(level, player, hand);
        return new InteractionResultHolder<>(result, player.getItemInHand(hand));
    }

    private InteractionResult intoWater(Level level, Player player, InteractionHand hand) {
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK || hit.getDirection() != Direction.UP
                || !level.getBlockState(hit.getBlockPos()).is(Blocks.WATER)) return null;
        return place(new BlockPlaceContext(player, hand, player.getItemInHand(hand), hit));
    }
}
