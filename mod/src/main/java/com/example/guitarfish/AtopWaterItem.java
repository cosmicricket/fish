package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

// Glass that can be set straight on a water surface, like a lily pad. A pane goes on
// the edge of the space nearest the aim point. Sneaking keeps the normal placing.
public class AtopWaterItem extends BlockItem {
    public AtopWaterItem(Block block, Item.Properties properties) { super(block, properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player != null && !player.isShiftKeyDown()) {
            InteractionResult result = atop(context.getLevel(), player, context.getHand());
            if (result != null) return result;
        }
        return super.useOn(context);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResult result = player.isShiftKeyDown() ? null : atop(level, player, hand);
        if (result == null) return super.use(level, player, hand);
        return new InteractionResultHolder<>(result, player.getItemInHand(hand));
    }

    // null when the player is not looking down onto open water
    private InteractionResult atop(Level level, Player player, InteractionHand hand) {
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK || hit.getDirection() != Direction.UP || hit.isInside()) return null;
        BlockPos water = hit.getBlockPos();
        BlockPos above = water.above();
        if (!level.getFluidState(water).is(FluidTags.WATER) || !level.getFluidState(above).isEmpty()) return null;
        Vec3 spot = hit.getLocation();
        double x = spot.x - water.getX() - 0.5D, z = spot.z - water.getZ() - 0.5D;
        Direction edge = Math.abs(x) > Math.abs(z) ? (x > 0 ? Direction.EAST : Direction.WEST)
                : (z > 0 ? Direction.SOUTH : Direction.NORTH);
        BlockPlaceContext place = new BlockPlaceContext(player, hand, player.getItemInHand(hand),
                new BlockHitResult(new Vec3(spot.x, above.getY(), spot.z), edge.getOpposite(), above, false));
        if (!place.getClickedPos().equals(above) || !place.canPlace()) return null;
        return place(place);
    }
}
