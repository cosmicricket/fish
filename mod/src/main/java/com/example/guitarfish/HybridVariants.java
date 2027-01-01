package com.example.guitarfish;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.CustomModelData;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

// A spawn egg for each Hybrid Aquatic variant, and natural colours for their starfish.
class HybridVariants {
    private record Look(String name, String type, int overlay, int body, int pattern, int skin) {}

    private static final Look[] STARS = {
        new Look("Purple Ochre Starfish", "medium", 4, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Rust Ochre Starfish", "medium", 6, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Royal Starfish", "medium", 0, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Chocolate Chip Starfish", "medium", 0, 0xFFFEFEFD, 0xFFFEFEFD, 1),
        new Look("Blue Linckia Starfish", "small", 0, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Leather Starfish", "medium", 3, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Violet Starfish", "small", 1, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Bat Starfish", "small", 5, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Giant Spined Starfish", "medium", 2, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Purple Brittlestar Starfish", "brittlestar", 0, 0xFFFEFEFE, 0xFFFEFEFE, 0),
        new Look("Red Brittlestar Starfish", "brittlestar", 0, 0xFFFEFEFD, 0xFFFEFEFD, 1),
        new Look("Orange Brittlestar Starfish", "brittlestar", 0, 0xFFFEFEFC, 0xFFFEFEFC, 2)
    };

    // animal, the variant as Hybrid Aquatic saves it, the egg's name
    private static final String[][] ALL = {
        { "cuttlefish", "red", "Red Cuttlefish" },
        { "octopus", "octopus", "Common Octopus" },
        { "octopus", "coconut", "Coconut Octopus" },
        { "octopus", "blue_ringed", "Blue Ringed Octopus" },
        { "sea_cucumber", "common", "Common Sea Cucumber" },
        { "sea_cucumber", "sea_pig", "Sea Pig Sea Cucumber" },
        { "sea_slug", "spotted_sea_hare", "Spotted Sea Hare Sea Slug" },
        { "sea_slug", "nudibranch", "Nudibranch Sea Slug" },
        { "sea_urchin", "small", "Small Sea Urchin" },
        { "sea_urchin", "large", "Large Sea Urchin" },
        { "boxfish", "longhorn_cowfish", "Longhorn Cowfish Boxfish" },
        { "boxfish", "whitespotted", "Whitespotted Boxfish" },
        { "carp", "common", "Common Carp" },
        { "carp", "prussian", "Prussian Carp" },
        { "carp", "koi", "Koi Carp" },
        { "clownfish", "ocellaris", "Ocellaris Clownfish" },
        { "clownfish", "clarkii", "Clarkii Clownfish" },
        { "clownfish", "tomato", "Tomato Clownfish" },
        { "clownfish", "pink_skunk", "Pink Skunk Clownfish" },
        { "clownfish", "orange_skunk", "Orange Skunk Clownfish" },
        { "clownfish", "cinnamon", "Cinnamon Clownfish" },
        { "clownfish", "percula", "Percula Clownfish" },
        { "clownfish", "whiteband", "Whiteband Clownfish" },
        { "goldfish", "fantail_goldfish", "Fantail Goldfish" },
        { "goldfish", "ryukin_goldfish", "Ryukin Goldfish" },
        { "goldfish", "telescope_goldfish", "Telescope Goldfish" },
        { "goldfish", "bubble_eye_goldfish", "Bubble Eye Goldfish" },
        { "goldfish", "common_goldfish", "Common Goldfish" },
        { "goldfish", "shubunkin_goldfish", "Shubunkin Goldfish" },
        { "mahi", "mahi", "Mahi Mahi" },
        { "mahi", "pompano", "Pompano Mahi" },
        { "ocean_sunfish", "ocean", "Common Ocean Sunfish" },
        { "ocean_sunfish", "hoodwinker", "Hoodwinker Ocean Sunfish" },
        { "ocean_sunfish", "sharptail", "Sharptail Ocean Sunfish" },
        { "ocean_sunfish", "giant", "Giant Ocean Sunfish" },
        { "pleco", "common", "Common Pleco" },
        { "pleco", "bristlenose", "Bristlenose Pleco" },
        { "rockfish", "vermilion", "Vermilion Rockfish" },
        { "rockfish", "copper", "Copper Rockfish" },
        { "rockfish", "yelloweye", "Yelloweye Rockfish" },
        { "seadragon", "leafy", "Leafy Seadragon" },
        { "seadragon", "weedy", "Weedy Seadragon" },
        { "seadragon", "ruby", "Ruby Seadragon" },
        { "seahorse", "common", "Common Seahorse" },
        { "seahorse", "pygmy", "Pygmy Seahorse" },
        { "seahorse", "thorny", "Thorny Seahorse" },
        { "seahorse", "big_belly", "Big Belly Seahorse" },
        { "stingray", "spotted_eagle", "Spotted Eagle Stingray" },
        { "stingray", "blue_spotted", "Blue Spotted Stingray" },
        { "surgeonfish", "blue_tang", "Blue Tang Surgeonfish" },
        { "surgeonfish", "powder_blue_tang", "Powder Blue Tang Surgeonfish" },
        { "surgeonfish", "yellow_tang", "Yellow Tang Surgeonfish" },
        { "surgeonfish", "lined", "Lined Surgeonfish" },
        { "surgeonfish", "orangeshoulder", "Orangeshoulder Surgeonfish" },
        { "surgeonfish", "sohal", "Sohal Surgeonfish" },
        { "surgeonfish", "unicornfish", "Unicornfish Surgeonfish" },
        { "tetra", "neon_tetra", "Neon Tetra" },
        { "tetra", "black_neon_tetra", "Black Neon Tetra" },
        { "tetra", "green_neon_tetra", "Green Neon Tetra" },
        { "tetra", "cardinal_tetra", "Cardinal Tetra" },
        { "tetra", "rummynose_tetra", "Rummynose Tetra" },
        { "tetra", "ember_tetra", "Ember Tetra" },
        { "tetra", "glowlight_tetra", "Glowlight Tetra" },
        { "tetra", "blind_cave_tetra", "Blind Cave Tetra" },
        { "trout", "bull_trout", "Bull Trout" },
        { "trout", "redband_trout", "Redband Trout" },
        { "tuna", "yellowfin", "Yellowfin Tuna" },
        { "tuna", "bluefin", "Bluefin Tuna" },
        { "wrasse", "california_sheepshead", "California Sheepshead Wrasse" },
        { "cepheidae_jellyfish", "cauliflower", "Cauliflower Jellyfish" },
        { "cepheidae_jellyfish", "fried_egg", "Fried Egg Jellyfish" },
        { "comb_jelly", "sea_walnut", "Sea Walnut Comb Jelly" },
        { "comb_jelly", "bloodybelly", "Bloodybelly Comb Jelly" },
        { "sea_nettle", "pacific", "Pacific Sea Nettle" },
        { "sea_nettle", "compass", "Compass Sea Nettle" },
        { "dugong", "plain", "Plain Dugong" },
        { "dugong", "mossy", "Mossy Dugong" },
        { "manatee", "plain", "Plain Manatee" },
        { "manatee", "mossy", "Mossy Manatee" },
        { "orca", "black", "Black Orca" },
        { "orca", "gray", "Gray Orca" },
        { "orca", "navy", "Navy Orca" },
        { "orca", "purple", "Purple Orca" },
        { "orca", "tan", "Tan Orca" },
        { "orca", "brown", "Brown Orca" },
        { "otter", "river", "River Otter" },
        { "otter", "sea", "Sea Otter" }
    };

    // Hybrid Aquatic's ten shrimp colours, repainted, in the order their code picks them
    private static final String[] SHRIMP = { "Vent Shrimp", "Blue Bolt Shrimp", "Coonstripe Shrimp", "Broken-back Shrimp", "Rockpool Prawn", "Skunk Cleaner Shrimp", "Deep Scarlet Prawn", "Cherry Shrimp", "Ghost Shrimp", "Sand Shrimp" };

    // their thirteen decorator crab skins, repainted, in the order their code picks them
    private static final String[] DECORATORS = { "Sponge Cap Decorator Crab", "Orange Sponge Decorator Crab", "Coralline Algae Decorator Crab", "Sea Fan Decorator Crab", "Hydroid Decorator Crab", "Mossy Debris Decorator Crab", "Graceful Decorator Crab", "Barnacle Rubble Decorator Crab", "Anemone Carrier Decorator Crab", "Plumose Anemone Decorator Crab", "Strawberry Anemone Decorator Crab", "Zoanthid Decorator Crab", "Staghorn Coral Decorator Crab" };

    // their six umbrella octopus colours repainted as small octopuses, in the order their code picks them
    private static final String[] SMALL_OCTOPUSES = { "Algae Octopus", "Atlantic Pygmy Octopus", "Flapjack Octopus", "Dumbo Octopus", "Mimic Octopus", "Star-sucker Pygmy Octopus" };

    static List<ItemStack> eggs() {
        List<ItemStack> eggs = new ArrayList<>();
        for (String[] row : ALL) {
            CompoundTag animal = new CompoundTag();
            animal.putString("Type", row[1]);
            add(eggs, row[0], row[2], animal);
        }
        // their own lobsters with new skins; the two clawless skins are told apart by a tag on the egg
        lobster(eggs, "American Lobster", "clawed", -1);
        lobster(eggs, "California Spiny Lobster", "clawless", 1);
        lobster(eggs, "Hawaiian Spiny Lobster", "clawless", 0);
        lobster(eggs, "Hawaiian Regal Slipper Lobster", "regal_slipper", -1);
        for (int i = 0; i < SHRIMP.length; i++) {
            CompoundTag animal = new CompoundTag();
            tagSkin(animal, i);
            add(eggs, "shrimp", SHRIMP[i], animal);
        }
        for (int i = 0; i < DECORATORS.length; i++) {
            CompoundTag animal = new CompoundTag();
            animal.putString("Type", "coral");
            tagSkin(animal, i);
            add(eggs, "decorator_crab", DECORATORS[i], animal);
        }
        for (int i = 0; i < SMALL_OCTOPUSES.length; i++) {
            CompoundTag animal = new CompoundTag();
            tagSkin(animal, i);
            add(eggs, "umbrella_octopus", SMALL_OCTOPUSES[i], animal);
        }
        for (Look look : STARS) {
            CompoundTag animal = new CompoundTag();
            paint(animal, look);
            add(eggs, "starfish", look.name(), animal);
        }
        return eggs;
    }

    // the most exact name there is for an animal: the variant where Hybrid Aquatic has one
    static String species(Entity animal) {
        String plain = animal.getType().getDescription().getString();
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(animal.getType());
        if (!id.getNamespace().equals("hybrid_aquatic")) return plain;
        if (id.getPath().equals("shrimp")) return SHRIMP[skin(animal.getUUID().getLeastSignificantBits(), SHRIMP.length)];
        if (id.getPath().equals("decorator_crab")) return DECORATORS[skin(animal.getUUID().getLeastSignificantBits(), DECORATORS.length)];
        if (id.getPath().equals("umbrella_octopus")) return SMALL_OCTOPUSES[skin(animal.getUUID().getLeastSignificantBits(), SMALL_OCTOPUSES.length)];
        CompoundTag tag = animal.saveWithoutId(new CompoundTag());
        String type = tag.getString("Type");
        if (type.isEmpty()) return plain;
        if (id.getPath().equals("starfish")) {
            for (Look look : STARS) {
                if (look.type().equals(type) && tag.getInt("Overlay") == look.overlay()
                        && tag.getInt("Starfish_Color") == look.body()) return look.name();
            }
        }
        if (id.getPath().equals("lobster")) {
            if (type.equals("clawed")) return "American Lobster";
            if (type.equals("regal_slipper")) return "Hawaiian Regal Slipper Lobster";
            if (type.equals("clawless")) {
                return skin(animal.getUUID().getLeastSignificantBits(), 2) == 1 ? "California Spiny Lobster" : "Hawaiian Spiny Lobster";
            }
        }
        for (String[] row : ALL) {
            if (row[0].equals(id.getPath()) && row[1].equals(type)) return row[2];
        }
        StringBuilder words = new StringBuilder();
        for (String word : type.split("_")) {
            if (!word.isEmpty()) words.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(' ');
        }
        return words.toString().endsWith(plain + " ") ? words.toString().trim() : words + plain;
    }

    private static void lobster(List<ItemStack> eggs, String name, String type, int skin) {
        CompoundTag animal = new CompoundTag();
        animal.putString("Type", type);
        if (skin >= 0) tagSkin(animal, skin);
        add(eggs, "lobster", name, animal);
    }

    private static void tagSkin(CompoundTag animal, int skin) {
        ListTag tags = new ListTag();
        tags.add(StringTag.valueOf("guitarfish_skin_" + skin));
        animal.put("Tags", tags);
    }

    private static void add(List<ItemStack> eggs, String id, String name, CompoundTag animal) {
        var egg = BuiltInRegistries.ITEM.getOptional(ResourceLocation.fromNamespaceAndPath("hybrid_aquatic", id + "_spawn_egg"));
        if (egg.isEmpty()) return;
        animal.putString("id", "hybrid_aquatic:" + id);
        ItemStack stack = new ItemStack(egg.get());
        stack.set(DataComponents.ENTITY_DATA, CustomData.of(animal));
        Integer look = EggLooks.NUMBERS.get(name);
        if (look != null) stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(look));
        stack.set(DataComponents.ITEM_NAME, Component.literal(grouped(id, name) + " Spawn Egg"));
        eggs.add(stack);
    }

    // "Lobster: American", so that kinds sharing an egg sit together in the list
    private static String grouped(String id, String name) {
        StringBuilder group = new StringBuilder();
        for (String word : (id.equals("cepheidae_jellyfish") ? "jellyfish" : id).split("_")) {
            if (group.length() > 0) group.append(' ');
            group.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        String end = " " + group;
        String variant = !name.equals("Mahi Mahi") && name.endsWith(end) ? name.substring(0, name.length() - end.length()) : name;
        if (id.equals("umbrella_octopus")) return "Small Octopus: " + name.replace(" Octopus", "");
        return group + ": " + variant;
    }

    private static void paint(CompoundTag tag, Look look) {
        tag.putString("Type", look.type());
        tag.putInt("Overlay", look.overlay());
        tag.putInt("Starfish_Color", look.body());
        tag.putInt("Overlay_Color", look.pattern());
    }

    // any starfish of theirs not already in one of these colourings is given one, new or old
    static void recolour(EntityJoinLevelEvent event) {
        Entity star = event.getEntity();
        if (event.getLevel().isClientSide()) return;
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(star.getType());
        if (!id.getNamespace().equals("hybrid_aquatic")) return;
        if (id.getPath().equals("lobster") || id.getPath().equals("shrimp") || id.getPath().equals("decorator_crab") || id.getPath().equals("umbrella_octopus")) {
            // Hybrid Aquatic picks the skin from the UUID: two clawless lobsters, ten shrimp, thirteen decorators
            int skins = id.getPath().equals("shrimp") ? SHRIMP.length : id.getPath().equals("lobster") ? 2
                    : id.getPath().equals("umbrella_octopus") ? SMALL_OCTOPUSES.length : DECORATORS.length;
            for (int want = 0; want < skins; want++) {
                if (!star.getTags().contains("guitarfish_skin_" + want)) continue;
                while (skin(star.getUUID().getLeastSignificantBits(), skins) != want) star.setUUID(UUID.randomUUID());
            }
            return;
        }
        if (!id.getPath().equals("starfish")) return;
        CompoundTag tag = star.saveWithoutId(new CompoundTag());
        String type = tag.getString("Type");
        List<Look> fitting = new ArrayList<>();
        for (Look look : STARS) {
            if (!look.type().equals(type)) continue;
            if (tag.getInt("Overlay") == look.overlay() && tag.getInt("Starfish_Color") == look.body() && tag.getInt("Overlay_Color") == look.pattern()) {
                fitShape(star, look);
                return;
            }
            fitting.add(look);
        }
        if (fitting.isEmpty()) return;
        // the same animal always gets the same one
        Look look = fitting.get(Math.floorMod(star.getUUID().hashCode(), fitting.size()));
        paint(tag, look);
        star.load(tag);
        fitShape(star, look);
    }

    // Hybrid Aquatic picks a starfish's skin from its UUID, so choose a UUID that gets the right one
    private static void fitShape(Entity star, Look look) {
        int skins = look.type().equals("medium") ? 2 : look.type().equals("brittlestar") ? 3 : 0;
        if (skins == 0) return;
        while (skin(star.getUUID().getLeastSignificantBits(), skins) != look.skin()) star.setUUID(UUID.randomUUID());
    }

    // the first nextInt(n) of Kotlin's Random(seed), for the small n used here
    private static int skin(long seed, int n) {
        int x = (int) seed, y = (int) (seed >> 32), z = 0, w = 0, v = ~x, addend = (x << 10) ^ (y >>> 4);
        for (int i = 0; ; i++) {
            int t = x;
            t ^= t >>> 2;
            x = y;
            y = z;
            z = w;
            int v0 = v;
            w = v0;
            t = (t ^ (t << 1)) ^ v0 ^ (v0 << 4);
            v = t;
            addend += 362437;
            if (i < 64) continue;           // Kotlin throws the first 64 away
            int out = t + addend;
            if (n == 2) return out >>> 31;
            int bits = out >>> 1;
            if (bits - bits % n + (n - 1) >= 0) return bits % n;
        }
    }
}
