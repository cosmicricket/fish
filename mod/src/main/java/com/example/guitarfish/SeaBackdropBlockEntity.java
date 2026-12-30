package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SeaBackdropBlockEntity extends BlockEntity {
    public SeaBackdropBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.BACKDROP_ENTITY.get(), pos, state);
    }
}
