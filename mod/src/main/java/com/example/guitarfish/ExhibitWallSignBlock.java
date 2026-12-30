package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class ExhibitWallSignBlock extends WallSignBlock {
    final int ink;

    public ExhibitWallSignBlock(WoodType type, int ink, Properties properties) {
        super(type, properties);
        this.ink = ink;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new ExhibitSignBlockEntity(pos, state); }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (type != ExhibitSigns.ENTITY.get()) return null;
        return (l, p, s, sign) -> SignBlockEntity.tick(l, p, s, (SignBlockEntity) sign);
    }
}
