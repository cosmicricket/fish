package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SunbeamBlockEntity extends BlockEntity {
    public SunbeamBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.SUNBEAM_ENTITY.get(), pos, state);
    }
}
