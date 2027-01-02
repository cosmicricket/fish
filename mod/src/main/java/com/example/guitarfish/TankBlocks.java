package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

class TankBlocks {
    static final String[] COLORS = {"red", "orange", "amber", "brown", "green", "teal", "cyan", "blue", "deep_blue", "purple", "pink", "black"};
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(GuitarfishMod.ID);
    static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GuitarfishMod.ID);
    static final List<DeferredBlock<TintedWaterBlock>> WATERS = new ArrayList<>();
    static final List<DeferredItem<? extends BlockItem>> ITEMS = new ArrayList<>();

    static DeferredBlock<TankGlassBlock> GLASS;
    static DeferredBlock<ThinGlassBlock> THIN_GLASS;
    static DeferredBlock<HalfThinGlassBlock> HALF_THIN_GLASS;
    static DeferredBlock<FramedGlassBlock> FRAMED_GLASS;
    static DeferredBlock<FramedGlassBlock> HALF_FRAMED_GLASS;
    static DeferredBlock<FacadeBlock> FACADE;
    static DeferredBlock<GlassFloorBlock> GLASS_FLOOR;
    static DeferredBlock<VerticalTankGlassBlock> VERTICAL_GLASS;
    static DeferredBlock<GlowWaterBlock> GLOW_WATER;
    static DeferredBlock<GlazedGlassBlock> GLAZED;
    static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, GuitarfishMod.ID);
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<FacadeBlockEntity>> FACADE_ENTITY;
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<GlazedGlassBlockEntity>> GLAZED_ENTITY;

    static DeferredHolder<BlockEntityType<?>, BlockEntityType<SeaBackdropBlockEntity>> BACKDROP_ENTITY;
    static DeferredBlock<SunbeamBlock> SUNBEAM;
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<SunbeamBlockEntity>> SUNBEAM_ENTITY;
    static final String[] BACKDROPS = {"sea_backdrop_crystal_beach", "sea_backdrop_lagoon", "sea_backdrop_reef_blue", "sea_backdrop_open_ocean", "sea_backdrop_deep_ocean", "sea_backdrop_cold_pacific", "sea_backdrop_kelp_forest", "sea_backdrop_mangrove"};

    static DeferredBlock<MusselBlock> MUSSELS;
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<MusselBlockEntity>> MUSSEL_ENTITY;

    static final List<DeferredBlock<? extends WaveTopBlock>> WAVES = new ArrayList<>();

    static {
        for (int i = 0; i < WaterColors.IDS.length; i++) {
            int light = WaterColors.LIGHT[i];
            int tint = WaterColors.TINT[i];
            DeferredBlock<TintedWaterBlock> water = BLOCKS.register(WaterColors.IDS[i], () -> new TintedWaterBlock(tint,
                    BlockBehaviour.Properties.of().replaceable().noCollission().noOcclusion().instabreak()
                            .lightLevel(s -> light).pushReaction(PushReaction.DESTROY)));
            WATERS.add(water);
            ITEMS.add(GuitarfishMod.ITEMS.register(WaterColors.IDS[i],
                    () -> new WaterDyeItem(water.get(), new Item.Properties())));
        }
        for (String id : WaterColors.IDS) {
            DeferredBlock<WaterLightBlock> light = BLOCKS.register(id + "_light", () -> new WaterLightBlock(
                    BlockBehaviour.Properties.of().noCollission().noOcclusion().instabreak()
                            .lightLevel(s -> 11).pushReaction(PushReaction.DESTROY)));
            ITEMS.add(GuitarfishMod.ITEMS.register(id + "_light", () -> new WaterLightItem(light.get(), new Item.Properties())));
        }
        ITEMS.add(GuitarfishMod.ITEMS.register("clear_water",
                () -> new WaterDyeItem(Blocks.WATER, new Item.Properties()) {
                    @Override
                    public String getDescriptionId() { return "item.guitarfish.clear_water"; }

                    @Override
                    public void registerBlocks(Map<Block, Item> map, Item item) { }
                }));
        for (String color : COLORS) {
            DeferredBlock<Block> lamp = BLOCKS.register(color + "_lamp", () -> new Block(
                    BlockBehaviour.Properties.of().strength(0.4F).sound(SoundType.GLASS).lightLevel(s -> 12)));
            ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(lamp));
        }
        THIN_GLASS = BLOCKS.register("thin_glass", () -> new ThinGlassBlock(BlockBehaviour.Properties.of()
                .strength(0.3F).sound(SoundType.GLASS).noOcclusion().dynamicShape()));
        ITEMS.add(GuitarfishMod.ITEMS.register("thin_glass",
                () -> new AtopWaterItem(THIN_GLASS.get(), new Item.Properties())));
        HALF_THIN_GLASS = BLOCKS.register("half_thin_glass", () -> new HalfThinGlassBlock(BlockBehaviour.Properties.of()
                .strength(0.3F).sound(SoundType.GLASS).noOcclusion().dynamicShape()));
        ITEMS.add(GuitarfishMod.ITEMS.register("half_thin_glass",
                () -> new AtopWaterItem(HALF_THIN_GLASS.get(), new Item.Properties())));
        GLASS_FLOOR = BLOCKS.register("glass_floor", () -> new GlassFloorBlock(BlockBehaviour.Properties.of()
                .strength(0.3F).sound(SoundType.GLASS).noOcclusion()));
        ITEMS.add(GuitarfishMod.ITEMS.register("glass_floor",
                () -> new GlassFloorItem(GLASS_FLOOR.get(), new Item.Properties())));
        GLOW_WATER = BLOCKS.register("glow_water", () -> new GlowWaterBlock(BlockBehaviour.Properties.of()
                .replaceable().noCollission().noOcclusion().instabreak().lightLevel(s -> 14)
                .pushReaction(PushReaction.DESTROY)));
        FACADE = BLOCKS.register("facade", () -> new FacadeBlock(BlockBehaviour.Properties.of()
                .strength(0.5F).sound(SoundType.WOOD).noOcclusion()));
        ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(FACADE));
        FACADE_ENTITY = BLOCK_ENTITIES.register("facade",
                () -> BlockEntityType.Builder.of(FacadeBlockEntity::new, FACADE.get()).build(null));
        List<DeferredBlock<SeaBackdropBlock>> backdrops = new ArrayList<>();
        for (String id : BACKDROPS) {
            DeferredBlock<SeaBackdropBlock> backdrop = BLOCKS.register(id, () -> new SeaBackdropBlock(id,
                    BlockBehaviour.Properties.of().strength(0.4F).sound(SoundType.WOOL).noOcclusion()));
            backdrops.add(backdrop);
            ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(backdrop));
        }
        BACKDROP_ENTITY = BLOCK_ENTITIES.register("sea_backdrop", () -> BlockEntityType.Builder.of(SeaBackdropBlockEntity::new,
                backdrops.stream().map(DeferredBlock::get).toArray(Block[]::new)).build(null));
        SUNBEAM = BLOCKS.register("sunbeam", () -> new SunbeamBlock(BlockBehaviour.Properties.of()
                .instabreak().noCollission().noOcclusion().lightLevel(s -> 13).pushReaction(PushReaction.DESTROY)));
        ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(SUNBEAM));
        SUNBEAM_ENTITY = BLOCK_ENTITIES.register("sunbeam",
                () -> BlockEntityType.Builder.of(SunbeamBlockEntity::new, SUNBEAM.get()).build(null));
        for (String id : new String[] {"tank_seagrass", "turkish_towel", "oarweed", "sargassum", "oysters",
                "eelgrass_bed", "surfgrass_bed", "sea_lettuce_bed", "rockweed_bed", "red_weed_bed", "coralline_turf"}) {
            BlockBehaviour.Properties plant = BlockBehaviour.Properties.of().instabreak().noCollission().noOcclusion()
                    .sound(id.equals("oysters") ? SoundType.STONE : SoundType.WET_GRASS).pushReaction(PushReaction.DESTROY);
            DeferredBlock<ClumpBlock> block = BLOCKS.register(id, () -> id.equals("oysters") ? new ClumpBlock.Oysters(plant)
                    : id.equals("tank_seagrass") || id.endsWith("_bed") || id.endsWith("_turf") ? new ClumpBlock.Seagrass(plant) : new ClumpBlock(plant));
            ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(block));
        }
        MUSSELS = BLOCKS.register("mussels", () -> new MusselBlock(BlockBehaviour.Properties.of()
                .strength(0.4F).sound(SoundType.STONE).noOcclusion().pushReaction(PushReaction.DESTROY)));
        ITEMS.add(GuitarfishMod.ITEMS.registerSimpleBlockItem(MUSSELS));
        MUSSEL_ENTITY = BLOCK_ENTITIES.register("mussels",
                () -> BlockEntityType.Builder.of(MusselBlockEntity::new, MUSSELS.get()).build(null));
        for (String style : new String[] {"gentle", "swell", "lap"}) {
            DeferredBlock<WaveTopBlock> wave = BLOCKS.register("wave_" + style, () -> new WaveTopBlock(
                    BlockBehaviour.Properties.of().instabreak().noCollission().noOcclusion().pushReaction(PushReaction.DESTROY)));
            WAVES.add(wave);
            ITEMS.add(GuitarfishMod.ITEMS.register("wave_" + style,
                    () -> new net.minecraft.world.item.PlaceOnWaterBlockItem(wave.get(), new Item.Properties())));
        }
        DeferredBlock<SurgeTopBlock> surge = BLOCKS.register("wave_surge", () -> new SurgeTopBlock(
                BlockBehaviour.Properties.of().instabreak().noCollission().noOcclusion().pushReaction(PushReaction.DESTROY)));
        WAVES.add(surge);
        ITEMS.add(GuitarfishMod.ITEMS.register("wave_surge",
                () -> new net.minecraft.world.item.PlaceOnWaterBlockItem(surge.get(), new Item.Properties())));
        TABS.register("tank", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.guitarfish.tank"))
                .icon(() -> new ItemStack(THIN_GLASS.get()))
                .displayItems((params, out) -> GuitarfishMod.ITEMS.getEntries().forEach(item -> out.accept(item.get())))
                .build());
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        TABS.register(bus);
        BLOCK_ENTITIES.register(bus);
    }
}
