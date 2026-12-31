package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SeaBackdropBlockEntity extends BlockEntity {
    int top, bottom;          // highest and lowest block of the joined wall
    long measured = -100;

    public SeaBackdropBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.BACKDROP_ENTITY.get(), pos, state);
    }
}
