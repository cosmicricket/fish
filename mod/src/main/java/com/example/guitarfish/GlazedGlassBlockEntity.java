package com.example.guitarfish;

import net.minecraft.core.BlockPos;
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

// remembers the block standing behind the glass
public class GlazedGlassBlockEntity extends BlockEntity {
    private BlockState look = Blocks.AIR.defaultBlockState();
    private boolean tank;

    public GlazedGlassBlockEntity(BlockPos pos, BlockState state) {
        super(TankBlocks.GLAZED_ENTITY.get(), pos, state);
    }

    BlockState look() { return look; }

    boolean fromTank() { return tank; }

    void set(BlockState state, boolean fromTank) {
        look = state;
        tank = fromTank;
        setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("look", NbtUtils.writeBlockState(look));
        tag.putBoolean("tank", tank);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        look = NbtUtils.readBlockState(registries.lookupOrThrow(Registries.BLOCK), tag.getCompound("look"));
        tank = tag.getBoolean("tank");
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) { return saveWithoutMetadata(registries); }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
