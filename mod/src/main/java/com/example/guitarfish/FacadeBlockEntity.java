package com.example.guitarfish;

import java.util.Arrays;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

// remembers which block a facade is showing
public class FacadeBlockEntity extends BlockEntity {
    private final BlockState[] looks = new BlockState[6];

    public FacadeBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.FACADE_ENTITY.get(), pos, state);
        Arrays.fill(looks, Blocks.AIR.defaultBlockState());
    }

    BlockState look(Direction side) { return looks[side.get3DDataValue()]; }

    void setLook(Direction side, BlockState state) {
        looks[side.get3DDataValue()] = state;
        setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        for (int i = 0; i < 6; i++) tag.put("look" + i, NbtUtils.writeBlockState(looks[i]));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        for (int i = 0; i < 6; i++) {
            looks[i] = NbtUtils.readBlockState(registries.lookupOrThrow(Registries.BLOCK), tag.getCompound("look" + i));
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
