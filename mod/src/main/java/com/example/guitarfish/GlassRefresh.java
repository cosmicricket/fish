package com.example.guitarfish;

import java.util.ArrayDeque;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

// When a chunk loads, any thin glass in it is redrawn with the current edges.
public class GlassRefresh {
    private record Spot(ServerLevel level, BlockPos pos) {}

    private static final ArrayDeque<Spot> WAITING = new ArrayDeque<>();

    static synchronized void load(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getChunk() instanceof LevelChunk chunk)) return;
        LevelChunkSection[] sections = chunk.getSections();
        for (int i = 0; i < sections.length; i++) {
            LevelChunkSection section = sections[i];
            if (section.hasOnlyAir() || !section.maybeHas(state -> state.getBlock() instanceof ThinGlassBlock)) continue;
            int bottom = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(i));
            for (int x = 0; x < 16; x++) {
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {
                        if (section.getBlockState(x, y, z).getBlock() instanceof ThinGlassBlock) {
                            WAITING.add(new Spot(level, new BlockPos(chunk.getPos().getMinBlockX() + x, bottom + y,
                                    chunk.getPos().getMinBlockZ() + z)));
                        }
                    }
                }
            }
        }
    }

    static synchronized void tick(ServerTickEvent.Post event) {
        for (int n = 0; n < 512 && !WAITING.isEmpty(); n++) {
            Spot spot = WAITING.poll();
            if (spot.level().isLoaded(spot.pos())) ThinGlassBlock.refresh(spot.level(), spot.pos());
        }
    }
}
