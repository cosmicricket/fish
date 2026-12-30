package com.example.guitarfish;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;

// Per world switch: /gamerule noWildSpawns true
class WildSpawns {
    static final GameRules.Key<GameRules.BooleanValue> NO_WILD_SPAWNS = GameRules.register(
            "noWildSpawns", GameRules.Category.SPAWNING, GameRules.BooleanValue.create(false));

    static void init() {
        NeoForge.EVENT_BUS.addListener(WildSpawns::onFinalize);
        NeoForge.EVENT_BUS.addListener(WildSpawns::onJoin);
    }

    private static boolean on(Level level) {
        return !level.isClientSide && level.getGameRules().getBoolean(NO_WILD_SPAWNS);
    }

    // spawn eggs, commands, buckets, breeding, spawners and village villagers are left alone
    private static boolean wild(MobSpawnType type) {
        return type == MobSpawnType.NATURAL || type == MobSpawnType.CHUNK_GENERATION
                || type == MobSpawnType.PATROL || type == MobSpawnType.EVENT
                || type == MobSpawnType.JOCKEY || type == MobSpawnType.REINFORCEMENT;
    }

    private static void onFinalize(FinalizeSpawnEvent e) {
        if (on(e.getEntity().level()) && wild(e.getSpawnType())) e.setSpawnCancelled(true);
    }

    private static void onJoin(EntityJoinLevelEvent e) {
        if (e.loadedFromDisk() || !(e.getEntity() instanceof Mob mob) || !on(e.getLevel())) return;
        MobSpawnType type = mob.getSpawnType();
        if (wild(type)) {
            e.setCanceled(true);
        } else if (type == null && !mob.hasCustomName() && !mob.isPersistenceRequired()
                && !BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getNamespace().equals("minecraft")) {
            e.setCanceled(true);       // modded mobs that are dropped straight into the world
        }
    }
}
