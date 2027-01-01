package com.example.guitarfish;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

// What all the keeper's tools share: a left click and a right click that both reach a long way.
abstract class ToolItem extends Item {
    static final double RANGE = 32.0D;
    private static final Map<UUID, Long> LAST_LEFT = new HashMap<>(), LAST_RIGHT = new HashMap<>();

    ToolItem() { super(new Item.Properties().stacksTo(1)); }

    void left(ServerPlayer player, ItemStack stack) {}

    void right(ServerPlayer player, ItemStack stack) {}

    abstract String help();

    private void swung(ItemStack stack, LivingEntity user) {
        if (user instanceof ServerPlayer player && rested(LAST_LEFT, player)) left(player, stack);
    }

    private static boolean rested(Map<UUID, Long> last, ServerPlayer player) {
        long now = player.level().getGameTime();
        Long then = last.get(player.getUUID());
        if (then != null && now >= then && now - then < 5) return false;
        last.put(player.getUUID(), now);
        return true;
    }

    private void clicked(Player user, ItemStack stack) {
        if (user instanceof ServerPlayer player && rested(LAST_RIGHT, player)) right(player, stack);
    }

    // a swing of the arm is the left click, whether it hits something or not
    public boolean onEntitySwing(ItemStack stack, LivingEntity entity, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) swung(stack, entity);
        return false;
    }

    public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
        swung(stack, entity);
        return false;
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        swung(stack, player);
        return true;                       // never an attack
    }

    @Override
    public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) { return false; }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        clicked(player, stack);
        return InteractionResultHolder.consume(stack);      // consume: no arm swing, so no left click
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.literal(help()).withStyle(net.minecraft.ChatFormatting.GRAY));
    }

    // blocks and animals close by do not get to take the right click for themselves
    static void onBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getItemStack().getItem() instanceof ToolItem tool)) return;
        tool.clicked(event.getEntity(), event.getItemStack());
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.CONSUME);
    }

    static void onEntity(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getItemStack().getItem() instanceof ToolItem tool)) return;
        tool.clicked(event.getEntity(), event.getItemStack());
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.CONSUME);
    }

    static void onEntityAt(PlayerInteractEvent.EntityInteractSpecific event) {
        if (!(event.getItemStack().getItem() instanceof ToolItem tool)) return;
        tool.clicked(event.getEntity(), event.getItemStack());
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.CONSUME);
    }

    // none of these tools ever breaks a block
    static void noBreaking(net.neoforged.neoforge.event.level.BlockEvent.BreakEvent event) {
        if (event.getPlayer().getMainHandItem().getItem() instanceof ToolItem) event.setCanceled(true);
    }

    // no block is ever broken with one of these in hand
    static void onBreak(net.neoforged.neoforge.event.level.BlockEvent.BreakEvent event) {
        if (event.getPlayer().getMainHandItem().getItem() instanceof ToolItem) event.setCanceled(true);
    }

    // the closest thing along the player's line of sight, seen straight through glass
    static Entity aimed(Player player, Predicate<Entity> wanted) {
        Vec3 from = player.getEyePosition();
        Vec3 to = from.add(player.getViewVector(1.0F).scale(RANGE));
        Entity best = null;
        double bestAt = Double.MAX_VALUE;
        for (Entity e : player.level().getEntities(player, player.getBoundingBox().expandTowards(to.subtract(from)).inflate(1.0D))) {
            if (e.isSpectator() || !wanted.test(e)) continue;
            var hit = e.getBoundingBox().inflate(0.3D).clip(from, to);
            double at = e.getBoundingBox().contains(from) ? 0.0D : hit.map(from::distanceToSqr).orElse(Double.MAX_VALUE);
            if (at < bestAt) {
                bestAt = at;
                best = e;
            }
        }
        return best;
    }

    static BlockHitResult block(Player player) {
        HitResult hit = player.pick(RANGE, 1.0F, false);
        return hit instanceof BlockHitResult found && found.getType() == HitResult.Type.BLOCK ? found : null;
    }

    static void tell(ServerPlayer player, String words) { player.displayClientMessage(Component.literal(words), true); }
}
