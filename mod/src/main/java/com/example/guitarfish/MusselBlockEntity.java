package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MusselBlockEntity extends BlockEntity {
    public MusselBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.MUSSEL_ENTITY.get(), pos, state);
    }
}
