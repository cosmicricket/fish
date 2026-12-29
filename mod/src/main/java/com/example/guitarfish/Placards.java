package com.example.guitarfish;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

class Placards {
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GuitarfishMod.ID);

    static final DeferredBlock<PlacardBlock> PLACARD = BLOCKS.register("placard", () -> new PlacardBlock(properties()));
    static final DeferredBlock<WidePlacardBlock> WIDE_PLACARD =
            BLOCKS.register("wide_placard", () -> new WidePlacardBlock(properties()));
    static final DeferredItem<BlockItem> PLACARD_ITEM = GuitarfishMod.ITEMS.registerSimpleBlockItem(PLACARD);
    static final DeferredItem<BlockItem> WIDE_PLACARD_ITEM = GuitarfishMod.ITEMS.registerSimpleBlockItem(WIDE_PLACARD);

    private static BlockBehaviour.Properties properties() {
        return BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.METAL).noOcclusion();
    }

    static void register(IEventBus bus) { BLOCKS.register(bus); }
}
