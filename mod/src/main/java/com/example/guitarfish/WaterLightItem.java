package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

// placed against a block as usual, or a few blocks ahead in open water or air
public class WaterLightItem extends BlockItem {
    public WaterLightItem(Block block, Properties properties) { super(block, properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockPos at = BlockPos.containing(player.getEyePosition().add(player.getViewVector(1.0F).scale(4.0D)));
        BlockState there = level.getBlockState(at);
        boolean water = there.is(Blocks.WATER) && there.getFluidState().isSource();
        if (!there.isAir() && !water) return InteractionResultHolder.pass(stack);
        if (!level.isClientSide) {
            level.setBlock(at, getBlock().defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, water), 3);
            level.playSound(null, at, SoundEvents.GLASS_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
            stack.consume(1, player);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, java.util.List<Component> lines, TooltipFlag flag) {
        lines.add(Component.literal("Soft coloured light. Colour needs the Water Lights shader pack.")
                .withStyle(net.minecraft.ChatFormatting.GRAY));
    }
}
