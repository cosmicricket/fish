package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

// Vanilla shaped signs in plain colours with a clean font
class ExhibitSigns {
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GuitarfishMod.ID);
    static final DeferredRegister<BlockEntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, GuitarfishMod.ID);
    static final List<WoodType> TYPES = new ArrayList<>();
    private static final List<DeferredBlock<? extends Block>> ALL = new ArrayList<>();
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<ExhibitSignBlockEntity>> ENTITY;

    static {
        sign("charcoal", 0xEDEAE3);
        sign("slate", 0xF4F4F0);
        sign("white", 0x26292E);
        sign("sand", 0x2E2A24);
        ENTITY = ENTITIES.register("exhibit_sign", () -> BlockEntityType.Builder
                .of(ExhibitSignBlockEntity::new, ALL.stream().map(DeferredHolder::get).toArray(Block[]::new)).build(null));
    }

    private static void sign(String color, int ink) {
        WoodType type = WoodType.register(new WoodType(GuitarfishMod.ID + ":" + color, BlockSetType.OAK));
        TYPES.add(type);
        DeferredBlock<ExhibitSignBlock> standing = BLOCKS.register(color + "_sign",
                () -> new ExhibitSignBlock(type, ink, properties()));
        DeferredBlock<ExhibitWallSignBlock> wall = BLOCKS.register(color + "_wall_sign",
                () -> new ExhibitWallSignBlock(type, ink, properties()));
        ALL.add(standing);
        ALL.add(wall);
        DeferredItem<SignItem> item = GuitarfishMod.ITEMS.register(color + "_sign",
                () -> new SignItem(new Item.Properties().stacksTo(64), standing.get(), wall.get()));
        TankBlocks.ITEMS.add(item);
    }

    private static BlockBehaviour.Properties properties() {
        return BlockBehaviour.Properties.of().forceSolidOn().noCollission().strength(0.6F).sound(SoundType.WOOD);
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ENTITIES.register(bus);
    }
}
