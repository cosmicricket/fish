package com.example.guitarfish;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import java.util.List;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

// /resize <size>            the animal you are looking at
// /resize <targets> <size>  any selector, for example @e[type=minecraft:cod]
// 1 is normal size. Works on any living thing, from any mod.
class Resize {
    static void register() {
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> event.getDispatcher().register(
                Commands.literal("resize").requires(source -> source.hasPermission(2))
                        .then(Commands.argument("size", DoubleArgumentType.doubleArg(0.0625D, 16.0D))
                                .executes(Resize::lookedAt))
                        .then(Commands.argument("targets", EntityArgument.entities())
                                .then(Commands.argument("size", DoubleArgumentType.doubleArg(0.0625D, 16.0D))
                                        .executes(c -> apply(c, EntityArgument.getEntities(c, "targets")))))));
    }

    private static int lookedAt(CommandContext<CommandSourceStack> c) throws CommandSyntaxException {
        ServerPlayer player = c.getSource().getPlayerOrException();
        Vec3 from = player.getEyePosition();
        Vec3 reach = player.getViewVector(1.0F).scale(24.0D);
        EntityHitResult hit = ProjectileUtil.getEntityHitResult(player, from, from.add(reach),
                player.getBoundingBox().expandTowards(reach).inflate(1.0D),
                e -> e instanceof LivingEntity && !e.isSpectator(), 24.0D * 24.0D);
        if (hit == null) {
            c.getSource().sendFailure(Component.literal("Look straight at an animal first"));
            return 0;
        }
        return apply(c, List.of(hit.getEntity()));
    }

    private static int apply(CommandContext<CommandSourceStack> c, Collection<? extends Entity> targets) {
        double size = DoubleArgumentType.getDouble(c, "size");
        int changed = 0;
        for (Entity target : targets) {
            if (!(target instanceof LivingEntity living) || target instanceof ServerPlayer) continue;
            AttributeInstance scale = living.getAttribute(Attributes.SCALE);
            if (scale == null) continue;
            scale.setBaseValue(size);
            changed++;
        }
        int count = changed;
        c.getSource().sendSuccess(() -> Component.literal("Resized " + count + " to " + size), true);
        return count;
    }
}
