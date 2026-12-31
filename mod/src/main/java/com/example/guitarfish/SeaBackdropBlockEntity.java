package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SeaBackdropBlockEntity extends BlockEntity {
    // for each side: highest and lowest block of the joined wall, and when that was last looked up
    final int[] top = new int[6], bottom = new int[6];
    final long[] measured = { -100, -100, -100, -100, -100, -100 };

    public SeaBackdropBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.BACKDROP_ENTITY.get(), pos, state);
    }
}
