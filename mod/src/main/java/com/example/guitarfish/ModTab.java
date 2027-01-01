package com.example.guitarfish;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

// The mod's own creative tab: the stun stick, then every spawn egg in alphabetical order.
// Modded tabs can be sorted by id, so its id starts with aaa to come first.
class ModTab {
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "aaa_guitarfish");

    static void register(IEventBus bus) {
        TABS.register("animals", () -> CreativeModeTab.builder()
                .title(Component.literal("Guitarfish Animals"))
                .withTabsBefore(net.minecraft.world.item.CreativeModeTabs.SPAWN_EGGS)
                .icon(() -> new ItemStack(GuitarfishMod.GUITARFISH_EGG.get()))
                .displayItems((parameters, output) -> {
                    output.accept(StunStick.ITEM.get());
                    Tools.ALL.forEach(item -> output.accept(item.get()));
                    List<ItemStack> eggs = new ArrayList<>(HybridVariants.eggs());
                    GuitarfishMod.ITEMS.getEntries().forEach(entry -> {
                        if (entry.get() instanceof SpawnEggItem) eggs.add(new ItemStack(entry.get()));
                    });
                    eggs.sort(Comparator.comparing(stack -> stack.getHoverName().getString(), String.CASE_INSENSITIVE_ORDER));
                    eggs.forEach(output::accept);
                })
                .build());
        TABS.register(bus);
    }
}
