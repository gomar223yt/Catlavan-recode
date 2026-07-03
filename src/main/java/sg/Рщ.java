package sg;

import com.google.common.collect.UnmodifiableIterator;
import java.util.function.ToIntFunction;

public class Рщ implements Ж弟 {
   Лм AIR;
   Лм STONE;
   Лм GRANITE;
   Лм POLISHED_GRANITE;
   Лм DIORITE;
   Лм POLISHED_DIORITE;
   Лм ANDESITE;
   Лм POLISHED_ANDESITE;
   Лм GRASS_BLOCK;
   Лм DIRT;
   Лм COARSE_DIRT;
   Лм PODZOL;
   Лм COBBLESTONE;
   Лм OAK_PLANKS;
   Лм SPRUCE_PLANKS;
   Лм BIRCH_PLANKS;
   Лм JUNGLE_PLANKS;
   Лм ACACIA_PLANKS;
   Лм DARK_OAK_PLANKS;
   Лм OAK_SAPLING;
   Лм SPRUCE_SAPLING;
   Лм BIRCH_SAPLING;
   Лм JUNGLE_SAPLING;
   Лм ACACIA_SAPLING;
   Лм DARK_OAK_SAPLING;
   Лм BEDROCK;
   Лм WATER;
   Лм LAVA;
   Лм SAND;
   Лм RED_SAND;
   Лм GRAVEL;
   Лм GOLD_ORE;
   Лм IRON_ORE;
   Лм COAL_ORE;
   Лм NETHER_GOLD_ORE;
   Лм OAK_LOG;
   Лм SPRUCE_LOG;
   Лм BIRCH_LOG;
   Лм JUNGLE_LOG;
   Лм ACACIA_LOG;
   Лм DARK_OAK_LOG;
   Лм STRIPPED_SPRUCE_LOG;
   Лм STRIPPED_BIRCH_LOG;
   Лм STRIPPED_JUNGLE_LOG;
   Лм STRIPPED_ACACIA_LOG;
   Лм STRIPPED_DARK_OAK_LOG;
   Лм STRIPPED_OAK_LOG;
   Лм OAK_WOOD;
   Лм SPRUCE_WOOD;
   Лм BIRCH_WOOD;
   Лм JUNGLE_WOOD;
   Лм ACACIA_WOOD;
   Лм DARK_OAK_WOOD;
   Лм STRIPPED_OAK_WOOD;
   Лм STRIPPED_SPRUCE_WOOD;
   Лм STRIPPED_BIRCH_WOOD;
   Лм STRIPPED_JUNGLE_WOOD;
   Лм STRIPPED_ACACIA_WOOD;
   Лм STRIPPED_DARK_OAK_WOOD;
   Лм OAK_LEAVES;
   Лм SPRUCE_LEAVES;
   Лм BIRCH_LEAVES;
   Лм JUNGLE_LEAVES;
   Лм ACACIA_LEAVES;
   Лм DARK_OAK_LEAVES;
   Лм SPONGE;
   Лм WET_SPONGE;
   Лм GLASS;
   Лм LAPIS_ORE;
   Лм LAPIS_BLOCK;
   Лм DISPENSER;
   Лм SANDSTONE;
   Лм CHISELED_SANDSTONE;
   Лм CUT_SANDSTONE;
   Лм NOTE_BLOCK;
   Лм WHITE_BED;
   Лм ORANGE_BED;
   Лм MAGENTA_BED;
   Лм LIGHT_BLUE_BED;
   Лм YELLOW_BED;
   Лм LIME_BED;
   Лм PINK_BED;
   Лм GRAY_BED;
   Лм LIGHT_GRAY_BED;
   Лм CYAN_BED;
   Лм PURPLE_BED;
   Лм BLUE_BED;
   Лм BROWN_BED;
   Лм GREEN_BED;
   Лм RED_BED;
   Лм BLACK_BED;
   Лм POWERED_RAIL;
   Лм DETECTOR_RAIL;
   Лм STICKY_PISTON;
   Лм COBWEB;
   Лм GRASS;
   Лм FERN;
   Лм DEAD_BUSH;
   Лм SEAGRASS;
   Лм TALL_SEAGRASS;
   Лм PISTON;
   Лм PISTON_HEAD;
   Лм WHITE_WOOL;
   Лм ORANGE_WOOL;
   Лм MAGENTA_WOOL;
   Лм LIGHT_BLUE_WOOL;
   Лм YELLOW_WOOL;
   Лм LIME_WOOL;
   Лм PINK_WOOL;
   Лм GRAY_WOOL;
   Лм LIGHT_GRAY_WOOL;
   Лм CYAN_WOOL;
   Лм PURPLE_WOOL;
   Лм BLUE_WOOL;
   Лм BROWN_WOOL;
   Лм GREEN_WOOL;
   Лм RED_WOOL;
   Лм BLACK_WOOL;
   Лм MOVING_PISTON;
   Лм DANDELION;
   Лм POPPY;
   Лм BLUE_ORCHID;
   Лм ALLIUM;
   Лм AZURE_BLUET;
   Лм RED_TULIP;
   Лм ORANGE_TULIP;
   Лм WHITE_TULIP;
   Лм PINK_TULIP;
   Лм OXEYE_DAISY;
   Лм CORNFLOWER;
   Лм WITHER_ROSE;
   Лм LILY_OF_THE_VALLEY;
   Лм BROWN_MUSHROOM;
   Лм RED_MUSHROOM;
   Лм GOLD_BLOCK;
   Лм IRON_BLOCK;
   Лм BRICKS;
   Лм TNT;
   Лм BOOKSHELF;
   Лм MOSSY_COBBLESTONE;
   Лм OBSIDIAN;
   Лм TORCH;
   Лм WALL_TORCH;
   Лм FIRE;
   Лм SOUL_FIRE;
   Лм SPAWNER;
   Лм OAK_STAIRS;
   Лм CHEST;
   Лм REDSTONE_WIRE;
   Лм DIAMOND_ORE;
   Лм DIAMOND_BLOCK;
   Лм CRAFTING_TABLE;
   Лм WHEAT;
   Лм FARMLAND;
   Лм FURNACE;
   Лм OAK_SIGN;
   Лм SPRUCE_SIGN;
   Лм BIRCH_SIGN;
   Лм ACACIA_SIGN;
   Лм JUNGLE_SIGN;
   Лм DARK_OAK_SIGN;
   Лм OAK_DOOR;
   Лм LADDER;
   Лм RAIL;
   Лм COBBLESTONE_STAIRS;
   Лм OAK_WALL_SIGN;
   Лм SPRUCE_WALL_SIGN;
   Лм BIRCH_WALL_SIGN;
   Лм ACACIA_WALL_SIGN;
   Лм JUNGLE_WALL_SIGN;
   Лм DARK_OAK_WALL_SIGN;
   Лм LEVER;
   Лм STONE_PRESSURE_PLATE;
   Лм IRON_DOOR;
   Лм OAK_PRESSURE_PLATE;
   Лм SPRUCE_PRESSURE_PLATE;
   Лм BIRCH_PRESSURE_PLATE;
   Лм JUNGLE_PRESSURE_PLATE;
   Лм ACACIA_PRESSURE_PLATE;
   Лм DARK_OAK_PRESSURE_PLATE;
   Лм REDSTONE_ORE;
   Лм REDSTONE_TORCH;
   Лм REDSTONE_WALL_TORCH;
   Лм STONE_BUTTON;
   Лм SNOW;
   Лм ICE;
   Лм SNOW_BLOCK;
   Лм CACTUS;
   Лм CLAY;
   Лм SUGAR_CANE;
   Лм JUKEBOX;
   Лм OAK_FENCE;
   Лм PUMPKIN;
   Лм NETHERRACK;
   Лм SOUL_SAND;
   Лм SOUL_SOIL;
   Лм BASALT;
   Лм POLISHED_BASALT;
   Лм SOUL_TORCH;
   Лм SOUL_WALL_TORCH;
   Лм GLOWSTONE;
   Лм NETHER_PORTAL;
   Лм CARVED_PUMPKIN;
   Лм JACK_O_LANTERN;
   Лм CAKE;
   Лм REPEATER;
   Лм WHITE_STAINED_GLASS;
   Лм ORANGE_STAINED_GLASS;
   Лм MAGENTA_STAINED_GLASS;
   Лм LIGHT_BLUE_STAINED_GLASS;
   Лм YELLOW_STAINED_GLASS;
   Лм LIME_STAINED_GLASS;
   Лм PINK_STAINED_GLASS;
   Лм GRAY_STAINED_GLASS;
   Лм LIGHT_GRAY_STAINED_GLASS;
   Лм CYAN_STAINED_GLASS;
   Лм PURPLE_STAINED_GLASS;
   Лм BLUE_STAINED_GLASS;
   Лм BROWN_STAINED_GLASS;
   Лм GREEN_STAINED_GLASS;
   Лм RED_STAINED_GLASS;
   Лм BLACK_STAINED_GLASS;
   Лм OAK_TRAPDOOR;
   Лм SPRUCE_TRAPDOOR;
   Лм BIRCH_TRAPDOOR;
   Лм JUNGLE_TRAPDOOR;
   Лм ACACIA_TRAPDOOR;
   Лм DARK_OAK_TRAPDOOR;
   Лм STONE_BRICKS;
   Лм MOSSY_STONE_BRICKS;
   Лм CRACKED_STONE_BRICKS;
   Лм CHISELED_STONE_BRICKS;
   Лм INFESTED_STONE;
   Лм INFESTED_COBBLESTONE;
   Лм INFESTED_STONE_BRICKS;
   Лм INFESTED_MOSSY_STONE_BRICKS;
   Лм INFESTED_CRACKED_STONE_BRICKS;
   Лм INFESTED_CHISELED_STONE_BRICKS;
   Лм BROWN_MUSHROOM_BLOCK;
   Лм RED_MUSHROOM_BLOCK;
   Лм MUSHROOM_STEM;
   Лм IRON_BARS;
   Лм CHAIN;
   Лм GLASS_PANE;
   Лм MELON;
   Лм ATTACHED_PUMPKIN_STEM;
   Лм ATTACHED_MELON_STEM;
   Лм PUMPKIN_STEM;
   Лм MELON_STEM;
   Лм VINE;
   Лм OAK_FENCE_GATE;
   Лм BRICK_STAIRS;
   Лм STONE_BRICK_STAIRS;
   Лм MYCELIUM;
   Лм LILY_PAD;
   Лм NETHER_BRICKS;
   Лм NETHER_BRICK_FENCE;
   Лм NETHER_BRICK_STAIRS;
   Лм NETHER_WART;
   Лм ENCHANTING_TABLE;
   Лм BREWING_STAND;
   Лм CAULDRON;
   Лм END_PORTAL;
   Лм END_PORTAL_FRAME;
   Лм END_STONE;
   Лм DRAGON_EGG;
   Лм REDSTONE_LAMP;
   Лм COCOA;
   Лм SANDSTONE_STAIRS;
   Лм EMERALD_ORE;
   Лм ENDER_CHEST;
   Лм TRIPWIRE_HOOK;
   Лм TRIPWIRE;
   Лм EMERALD_BLOCK;
   Лм SPRUCE_STAIRS;
   Лм BIRCH_STAIRS;
   Лм JUNGLE_STAIRS;
   Лм COMMAND_BLOCK;
   Лм BEACON;
   Лм COBBLESTONE_WALL;
   Лм MOSSY_COBBLESTONE_WALL;
   Лм FLOWER_POT;
   Лм POTTED_OAK_SAPLING;
   Лм POTTED_SPRUCE_SAPLING;
   Лм POTTED_BIRCH_SAPLING;
   Лм POTTED_JUNGLE_SAPLING;
   Лм POTTED_ACACIA_SAPLING;
   Лм POTTED_DARK_OAK_SAPLING;
   Лм POTTED_FERN;
   Лм POTTED_DANDELION;
   Лм POTTED_POPPY;
   Лм POTTED_BLUE_ORCHID;
   Лм POTTED_ALLIUM;
   Лм POTTED_AZURE_BLUET;
   Лм POTTED_RED_TULIP;
   Лм POTTED_ORANGE_TULIP;
   Лм POTTED_WHITE_TULIP;
   Лм POTTED_PINK_TULIP;
   Лм POTTED_OXEYE_DAISY;
   Лм POTTED_CORNFLOWER;
   Лм POTTED_LILY_OF_THE_VALLEY;
   Лм POTTED_WITHER_ROSE;
   Лм POTTED_RED_MUSHROOM;
   Лм POTTED_BROWN_MUSHROOM;
   Лм POTTED_DEAD_BUSH;
   Лм POTTED_CACTUS;
   Лм CARROTS;
   Лм POTATOES;
   Лм OAK_BUTTON;
   Лм SPRUCE_BUTTON;
   Лм BIRCH_BUTTON;
   Лм JUNGLE_BUTTON;
   Лм ACACIA_BUTTON;
   Лм DARK_OAK_BUTTON;
   Лм SKELETON_SKULL;
   Лм SKELETON_WALL_SKULL;
   Лм WITHER_SKELETON_SKULL;
   Лм WITHER_SKELETON_WALL_SKULL;
   Лм ZOMBIE_HEAD;
   Лм ZOMBIE_WALL_HEAD;
   Лм PLAYER_HEAD;
   Лм PLAYER_WALL_HEAD;
   Лм CREEPER_HEAD;
   Лм CREEPER_WALL_HEAD;
   Лм DRAGON_HEAD;
   Лм DRAGON_WALL_HEAD;
   Лм ANVIL;
   Лм CHIPPED_ANVIL;
   Лм DAMAGED_ANVIL;
   Лм TRAPPED_CHEST;
   Лм LIGHT_WEIGHTED_PRESSURE_PLATE;
   Лм HEAVY_WEIGHTED_PRESSURE_PLATE;
   Лм COMPARATOR;
   Лм DAYLIGHT_DETECTOR;
   Лм REDSTONE_BLOCK;
   Лм NETHER_QUARTZ_ORE;
   Лм HOPPER;
   Лм QUARTZ_BLOCK;
   Лм CHISELED_QUARTZ_BLOCK;
   Лм QUARTZ_PILLAR;
   Лм QUARTZ_STAIRS;
   Лм ACTIVATOR_RAIL;
   Лм DROPPER;
   Лм WHITE_TERRACOTTA;
   Лм ORANGE_TERRACOTTA;
   Лм MAGENTA_TERRACOTTA;
   Лм LIGHT_BLUE_TERRACOTTA;
   Лм YELLOW_TERRACOTTA;
   Лм LIME_TERRACOTTA;
   Лм PINK_TERRACOTTA;
   Лм GRAY_TERRACOTTA;
   Лм LIGHT_GRAY_TERRACOTTA;
   Лм CYAN_TERRACOTTA;
   Лм PURPLE_TERRACOTTA;
   Лм BLUE_TERRACOTTA;
   Лм BROWN_TERRACOTTA;
   Лм GREEN_TERRACOTTA;
   Лм RED_TERRACOTTA;
   Лм BLACK_TERRACOTTA;
   Лм WHITE_STAINED_GLASS_PANE;
   Лм ORANGE_STAINED_GLASS_PANE;
   Лм MAGENTA_STAINED_GLASS_PANE;
   Лм LIGHT_BLUE_STAINED_GLASS_PANE;
   Лм YELLOW_STAINED_GLASS_PANE;
   Лм LIME_STAINED_GLASS_PANE;
   Лм PINK_STAINED_GLASS_PANE;
   Лм GRAY_STAINED_GLASS_PANE;
   Лм LIGHT_GRAY_STAINED_GLASS_PANE;
   Лм CYAN_STAINED_GLASS_PANE;
   Лм PURPLE_STAINED_GLASS_PANE;
   Лм BLUE_STAINED_GLASS_PANE;
   Лм BROWN_STAINED_GLASS_PANE;
   Лм GREEN_STAINED_GLASS_PANE;
   Лм RED_STAINED_GLASS_PANE;
   Лм BLACK_STAINED_GLASS_PANE;
   Лм ACACIA_STAIRS;
   Лм DARK_OAK_STAIRS;
   Лм SLIME_BLOCK;
   Лм BARRIER;
   Лм IRON_TRAPDOOR;
   Лм PRISMARINE;
   Лм PRISMARINE_BRICKS;
   Лм DARK_PRISMARINE;
   Лм PRISMARINE_STAIRS;
   Лм PRISMARINE_BRICK_STAIRS;
   Лм DARK_PRISMARINE_STAIRS;
   Лм PRISMARINE_SLAB;
   Лм PRISMARINE_BRICK_SLAB;
   Лм DARK_PRISMARINE_SLAB;
   Лм SEA_LANTERN;
   Лм HAY_BLOCK;
   Лм WHITE_CARPET;
   Лм ORANGE_CARPET;
   Лм MAGENTA_CARPET;
   Лм LIGHT_BLUE_CARPET;
   Лм YELLOW_CARPET;
   Лм LIME_CARPET;
   Лм PINK_CARPET;
   Лм GRAY_CARPET;
   Лм LIGHT_GRAY_CARPET;
   Лм CYAN_CARPET;
   Лм PURPLE_CARPET;
   Лм BLUE_CARPET;
   Лм BROWN_CARPET;
   Лм GREEN_CARPET;
   Лм RED_CARPET;
   Лм BLACK_CARPET;
   Лм TERRACOTTA;
   Лм COAL_BLOCK;
   Лм PACKED_ICE;
   Лм SUNFLOWER;
   Лм LILAC;
   Лм ROSE_BUSH;
   Лм PEONY;
   Лм TALL_GRASS;
   Лм LARGE_FERN;
   Лм WHITE_BANNER;
   Лм ORANGE_BANNER;
   Лм MAGENTA_BANNER;
   Лм LIGHT_BLUE_BANNER;
   Лм YELLOW_BANNER;
   Лм LIME_BANNER;
   Лм PINK_BANNER;
   Лм GRAY_BANNER;
   Лм LIGHT_GRAY_BANNER;
   Лм CYAN_BANNER;
   Лм PURPLE_BANNER;
   Лм BLUE_BANNER;
   Лм BROWN_BANNER;
   Лм GREEN_BANNER;
   Лм RED_BANNER;
   Лм BLACK_BANNER;
   Лм WHITE_WALL_BANNER;
   Лм ORANGE_WALL_BANNER;
   Лм MAGENTA_WALL_BANNER;
   Лм LIGHT_BLUE_WALL_BANNER;
   Лм YELLOW_WALL_BANNER;
   Лм LIME_WALL_BANNER;
   Лм PINK_WALL_BANNER;
   Лм GRAY_WALL_BANNER;
   Лм LIGHT_GRAY_WALL_BANNER;
   Лм CYAN_WALL_BANNER;
   Лм PURPLE_WALL_BANNER;
   Лм BLUE_WALL_BANNER;
   Лм BROWN_WALL_BANNER;
   Лм GREEN_WALL_BANNER;
   Лм RED_WALL_BANNER;
   Лм BLACK_WALL_BANNER;
   Лм RED_SANDSTONE;
   Лм CHISELED_RED_SANDSTONE;
   Лм CUT_RED_SANDSTONE;
   Лм RED_SANDSTONE_STAIRS;
   Лм OAK_SLAB;
   Лм SPRUCE_SLAB;
   Лм BIRCH_SLAB;
   Лм JUNGLE_SLAB;
   Лм ACACIA_SLAB;
   Лм DARK_OAK_SLAB;
   Лм STONE_SLAB;
   Лм SMOOTH_STONE_SLAB;
   Лм SANDSTONE_SLAB;
   Лм CUT_SANDSTONE_SLAB;
   Лм PETRIFIED_OAK_SLAB;
   Лм COBBLESTONE_SLAB;
   Лм BRICK_SLAB;
   Лм STONE_BRICK_SLAB;
   Лм NETHER_BRICK_SLAB;
   Лм QUARTZ_SLAB;
   Лм RED_SANDSTONE_SLAB;
   Лм CUT_RED_SANDSTONE_SLAB;
   Лм PURPUR_SLAB;
   Лм SMOOTH_STONE;
   Лм SMOOTH_SANDSTONE;
   Лм SMOOTH_QUARTZ;
   Лм SMOOTH_RED_SANDSTONE;
   Лм SPRUCE_FENCE_GATE;
   Лм BIRCH_FENCE_GATE;
   Лм JUNGLE_FENCE_GATE;
   Лм ACACIA_FENCE_GATE;
   Лм DARK_OAK_FENCE_GATE;
   Лм SPRUCE_FENCE;
   Лм BIRCH_FENCE;
   Лм JUNGLE_FENCE;
   Лм ACACIA_FENCE;
   Лм DARK_OAK_FENCE;
   Лм SPRUCE_DOOR;
   Лм BIRCH_DOOR;
   Лм JUNGLE_DOOR;
   Лм ACACIA_DOOR;
   Лм DARK_OAK_DOOR;
   Лм END_ROD;
   Лм CHORUS_PLANT;
   Лм CHORUS_FLOWER;
   Лм PURPUR_BLOCK;
   Лм PURPUR_PILLAR;
   Лм PURPUR_STAIRS;
   Лм END_STONE_BRICKS;
   Лм BEETROOTS;
   Лм GRASS_PATH;
   Лм END_GATEWAY;
   Лм REPEATING_COMMAND_BLOCK;
   Лм CHAIN_COMMAND_BLOCK;
   Лм FROSTED_ICE;
   Лм MAGMA_BLOCK;
   Лм NETHER_WART_BLOCK;
   Лм RED_NETHER_BRICKS;
   Лм BONE_BLOCK;
   Лм STRUCTURE_VOID;
   Лм OBSERVER;
   Лм SHULKER_BOX;
   Лм WHITE_SHULKER_BOX;
   Лм ORANGE_SHULKER_BOX;
   Лм MAGENTA_SHULKER_BOX;
   Лм LIGHT_BLUE_SHULKER_BOX;
   Лм YELLOW_SHULKER_BOX;
   Лм LIME_SHULKER_BOX;
   Лм PINK_SHULKER_BOX;
   Лм GRAY_SHULKER_BOX;
   Лм LIGHT_GRAY_SHULKER_BOX;
   Лм CYAN_SHULKER_BOX;
   Лм PURPLE_SHULKER_BOX;
   Лм BLUE_SHULKER_BOX;
   Лм BROWN_SHULKER_BOX;
   Лм GREEN_SHULKER_BOX;
   Лм RED_SHULKER_BOX;
   Лм BLACK_SHULKER_BOX;
   Лм WHITE_GLAZED_TERRACOTTA;
   Лм ORANGE_GLAZED_TERRACOTTA;
   Лм MAGENTA_GLAZED_TERRACOTTA;
   Лм LIGHT_BLUE_GLAZED_TERRACOTTA;
   Лм YELLOW_GLAZED_TERRACOTTA;
   Лм LIME_GLAZED_TERRACOTTA;
   Лм PINK_GLAZED_TERRACOTTA;
   Лм GRAY_GLAZED_TERRACOTTA;
   Лм LIGHT_GRAY_GLAZED_TERRACOTTA;
   Лм CYAN_GLAZED_TERRACOTTA;
   Лм PURPLE_GLAZED_TERRACOTTA;
   Лм BLUE_GLAZED_TERRACOTTA;
   Лм BROWN_GLAZED_TERRACOTTA;
   Лм GREEN_GLAZED_TERRACOTTA;
   Лм RED_GLAZED_TERRACOTTA;
   Лм BLACK_GLAZED_TERRACOTTA;
   Лм WHITE_CONCRETE;
   Лм ORANGE_CONCRETE;
   Лм MAGENTA_CONCRETE;
   Лм LIGHT_BLUE_CONCRETE;
   Лм YELLOW_CONCRETE;
   Лм LIME_CONCRETE;
   Лм PINK_CONCRETE;
   Лм GRAY_CONCRETE;
   Лм LIGHT_GRAY_CONCRETE;
   Лм CYAN_CONCRETE;
   Лм PURPLE_CONCRETE;
   Лм BLUE_CONCRETE;
   Лм BROWN_CONCRETE;
   Лм GREEN_CONCRETE;
   Лм RED_CONCRETE;
   Лм BLACK_CONCRETE;
   Лм WHITE_CONCRETE_POWDER;
   Лм ORANGE_CONCRETE_POWDER;
   Лм MAGENTA_CONCRETE_POWDER;
   Лм LIGHT_BLUE_CONCRETE_POWDER;
   Лм YELLOW_CONCRETE_POWDER;
   Лм LIME_CONCRETE_POWDER;
   Лм PINK_CONCRETE_POWDER;
   Лм GRAY_CONCRETE_POWDER;
   Лм LIGHT_GRAY_CONCRETE_POWDER;
   Лм CYAN_CONCRETE_POWDER;
   Лм PURPLE_CONCRETE_POWDER;
   Лм BLUE_CONCRETE_POWDER;
   Лм BROWN_CONCRETE_POWDER;
   Лм GREEN_CONCRETE_POWDER;
   Лм RED_CONCRETE_POWDER;
   Лм BLACK_CONCRETE_POWDER;
   Лм KELP;
   Лм KELP_PLANT;
   Лм DRIED_KELP_BLOCK;
   Лм TURTLE_EGG;
   Лм DEAD_TUBE_CORAL_BLOCK;
   Лм DEAD_BRAIN_CORAL_BLOCK;
   Лм DEAD_BUBBLE_CORAL_BLOCK;
   Лм DEAD_FIRE_CORAL_BLOCK;
   Лм DEAD_HORN_CORAL_BLOCK;
   Лм TUBE_CORAL_BLOCK;
   Лм BRAIN_CORAL_BLOCK;
   Лм BUBBLE_CORAL_BLOCK;
   Лм FIRE_CORAL_BLOCK;
   Лм HORN_CORAL_BLOCK;
   Лм DEAD_TUBE_CORAL;
   Лм DEAD_BRAIN_CORAL;
   Лм DEAD_BUBBLE_CORAL;
   Лм DEAD_FIRE_CORAL;
   Лм DEAD_HORN_CORAL;
   Лм TUBE_CORAL;
   Лм BRAIN_CORAL;
   Лм BUBBLE_CORAL;
   Лм FIRE_CORAL;
   Лм HORN_CORAL;
   Лм DEAD_TUBE_CORAL_FAN;
   Лм DEAD_BRAIN_CORAL_FAN;
   Лм DEAD_BUBBLE_CORAL_FAN;
   Лм DEAD_FIRE_CORAL_FAN;
   Лм DEAD_HORN_CORAL_FAN;
   Лм TUBE_CORAL_FAN;
   Лм BRAIN_CORAL_FAN;
   Лм BUBBLE_CORAL_FAN;
   Лм FIRE_CORAL_FAN;
   Лм HORN_CORAL_FAN;
   Лм DEAD_TUBE_CORAL_WALL_FAN;
   Лм DEAD_BRAIN_CORAL_WALL_FAN;
   Лм DEAD_BUBBLE_CORAL_WALL_FAN;
   Лм DEAD_FIRE_CORAL_WALL_FAN;
   Лм DEAD_HORN_CORAL_WALL_FAN;
   Лм TUBE_CORAL_WALL_FAN;
   Лм BRAIN_CORAL_WALL_FAN;
   Лм BUBBLE_CORAL_WALL_FAN;
   Лм FIRE_CORAL_WALL_FAN;
   Лм HORN_CORAL_WALL_FAN;
   Лм SEA_PICKLE;
   Лм BLUE_ICE;
   Лм CONDUIT;
   Лм BAMBOO_SAPLING;
   Лм BAMBOO;
   Лм POTTED_BAMBOO;
   Лм VOID_AIR;
   Лм CAVE_AIR;
   Лм BUBBLE_COLUMN;
   Лм POLISHED_GRANITE_STAIRS;
   Лм SMOOTH_RED_SANDSTONE_STAIRS;
   Лм MOSSY_STONE_BRICK_STAIRS;
   Лм POLISHED_DIORITE_STAIRS;
   Лм MOSSY_COBBLESTONE_STAIRS;
   Лм END_STONE_BRICK_STAIRS;
   Лм STONE_STAIRS;
   Лм SMOOTH_SANDSTONE_STAIRS;
   Лм SMOOTH_QUARTZ_STAIRS;
   Лм GRANITE_STAIRS;
   Лм ANDESITE_STAIRS;
   Лм RED_NETHER_BRICK_STAIRS;
   Лм POLISHED_ANDESITE_STAIRS;
   Лм DIORITE_STAIRS;
   Лм POLISHED_GRANITE_SLAB;
   Лм SMOOTH_RED_SANDSTONE_SLAB;
   Лм MOSSY_STONE_BRICK_SLAB;
   Лм POLISHED_DIORITE_SLAB;
   Лм MOSSY_COBBLESTONE_SLAB;
   Лм END_STONE_BRICK_SLAB;
   Лм SMOOTH_SANDSTONE_SLAB;
   Лм SMOOTH_QUARTZ_SLAB;
   Лм GRANITE_SLAB;
   Лм ANDESITE_SLAB;
   Лм RED_NETHER_BRICK_SLAB;
   Лм POLISHED_ANDESITE_SLAB;
   Лм DIORITE_SLAB;
   Лм BRICK_WALL;
   Лм PRISMARINE_WALL;
   Лм RED_SANDSTONE_WALL;
   Лм MOSSY_STONE_BRICK_WALL;
   Лм GRANITE_WALL;
   Лм STONE_BRICK_WALL;
   Лм NETHER_BRICK_WALL;
   Лм ANDESITE_WALL;
   Лм RED_NETHER_BRICK_WALL;
   Лм SANDSTONE_WALL;
   Лм END_STONE_BRICK_WALL;
   Лм DIORITE_WALL;
   Лм SCAFFOLDING;
   Лм LOOM;
   Лм BARREL;
   Лм SMOKER;
   Лм BLAST_FURNACE;
   Лм CARTOGRAPHY_TABLE;
   Лм FLETCHING_TABLE;
   Лм GRINDSTONE;
   Лм LECTERN;
   Лм SMITHING_TABLE;
   Лм STONECUTTER;
   Лм BELL;
   Лм LANTERN;
   Лм SOUL_LANTERN;
   Лм CAMPFIRE;
   Лм SOUL_CAMPFIRE;
   Лм SWEET_BERRY_BUSH;
   Лм WARPED_STEM;
   Лм STRIPPED_WARPED_STEM;
   Лм WARPED_HYPHAE;
   Лм STRIPPED_WARPED_HYPHAE;
   Лм WARPED_NYLIUM;
   Лм WARPED_FUNGUS;
   Лм WARPED_WART_BLOCK;
   Лм WARPED_ROOTS;
   Лм NETHER_SPROUTS;
   Лм CRIMSON_STEM;
   Лм STRIPPED_CRIMSON_STEM;
   Лм CRIMSON_HYPHAE;
   Лм STRIPPED_CRIMSON_HYPHAE;
   Лм CRIMSON_NYLIUM;
   Лм CRIMSON_FUNGUS;
   Лм SHROOMLIGHT;
   Лм WEEPING_VINES;
   Лм WEEPING_VINES_PLANT;
   Лм TWISTING_VINES;
   Лм TWISTING_VINES_PLANT;
   Лм CRIMSON_ROOTS;
   Лм CRIMSON_PLANKS;
   Лм WARPED_PLANKS;
   Лм CRIMSON_SLAB;
   Лм WARPED_SLAB;
   Лм CRIMSON_PRESSURE_PLATE;
   Лм WARPED_PRESSURE_PLATE;
   Лм CRIMSON_FENCE;
   Лм WARPED_FENCE;
   Лм CRIMSON_TRAPDOOR;
   Лм WARPED_TRAPDOOR;
   Лм CRIMSON_FENCE_GATE;
   Лм WARPED_FENCE_GATE;
   Лм CRIMSON_STAIRS;
   Лм WARPED_STAIRS;
   Лм CRIMSON_BUTTON;
   Лм WARPED_BUTTON;
   Лм CRIMSON_DOOR;
   Лм WARPED_DOOR;
   Лм CRIMSON_SIGN;
   Лм WARPED_SIGN;
   Лм CRIMSON_WALL_SIGN;
   Лм WARPED_WALL_SIGN;
   Лм STRUCTURE_BLOCK;
   Лм JIGSAW;
   Лм COMPOSTER;
   Лм TARGET;
   Лм BEE_NEST;
   Лм BEEHIVE;
   Лм HONEY_BLOCK;
   Лм HONEYCOMB_BLOCK;
   Лм NETHERITE_BLOCK;
   Лм ANCIENT_DEBRIS;
   Лм CRYING_OBSIDIAN;
   Лм RESPAWN_ANCHOR;
   Лм POTTED_CRIMSON_FUNGUS;
   Лм POTTED_WARPED_FUNGUS;
   Лм POTTED_CRIMSON_ROOTS;
   Лм POTTED_WARPED_ROOTS;
   Лм LODESTONE;
   Лм BLACKSTONE;
   Лм BLACKSTONE_STAIRS;
   Лм BLACKSTONE_WALL;
   Лм BLACKSTONE_SLAB;
   Лм POLISHED_BLACKSTONE;
   Лм POLISHED_BLACKSTONE_BRICKS;
   Лм CRACKED_POLISHED_BLACKSTONE_BRICKS;
   Лм CHISELED_POLISHED_BLACKSTONE;
   Лм POLISHED_BLACKSTONE_BRICK_SLAB;
   Лм POLISHED_BLACKSTONE_BRICK_STAIRS;
   Лм POLISHED_BLACKSTONE_BRICK_WALL;
   Лм GILDED_BLACKSTONE;
   Лм POLISHED_BLACKSTONE_STAIRS;
   Лм POLISHED_BLACKSTONE_SLAB;
   Лм POLISHED_BLACKSTONE_PRESSURE_PLATE;
   Лм POLISHED_BLACKSTONE_BUTTON;
   Лм POLISHED_BLACKSTONE_WALL;
   Лм CHISELED_NETHER_BRICKS;
   Лм CRACKED_NETHER_BRICKS;
   Лм QUARTZ_BRICKS;

   private static КI createBedFromColor(лЗ var0) {
      return new КI(
         var0, щя$ф.create(щЩ.WOOL, var1 -> var1.get(КI.PART) == РИ.FOOT ? var0.getMapColor() : Чг.WOOL).sound(诶ш.WOOD).hardnessAndResistance(0.2F).notSolid()
      );
   }

   private static Boolean neverAllowSpawn(йщ var0, O0 var1, цМ var2, 1Х var3) {
      return false;
   }

   private static Лм createRotatableNetherBlock(Чг var0) {
      return new ЬВ(щя$ф.create(щЩ.NETHER_WOOD, var1 -> var0).hardnessAndResistance(2.0F).sound(诶ш.HYPHAE));
   }

   private static ац createLeavesBlock() {
      return new ац(
         щя$ф.create(щЩ.LEAVES)
            .hardnessAndResistance(0.2F)
            .tickRandomly()
            .sound(诶ш.PLANT)
            .notSolid()
            .setAllowsSpawn(Рщ::allowsSpawnOnLeaves)
            .setSuffocates(Рщ::isntSolid)
            .setBlocksVision(Рщ::isntSolid)
      );
   }

   private static о7 createShulkerBoxFromColorAndProperties(лЗ var0, щя$ф var1) {
      щя$ы var2 = (var0x, var1x, var2x) -> {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.StackOverflowError
         //   at java.base/java.util.concurrent.ConcurrentHashMap.computeIfAbsent(ConcurrentHashMap.java:1721)
         //   at org.jetbrains.java.decompiler.struct.StructContext.getClass(StructContext.java:77)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:282)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:292)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //   at org.jetbrains.java.decompiler.struct.StructContext.instanceOf(StructContext.java:300)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 2
         // 02: invokeinterface sg/O0.getTileEntity (Lsg/цМ;)Lsg/ев; 2
         // 07: astore 3
         // 08: aload 3
         // 09: instanceof sg/1Д
         // 0c: ifne 11
         // 0f: bipush 1
         // 10: ireturn
         // 11: aload 3
         // 12: checkcast sg/1Д
         // 15: astore 4
         // 17: aload 4
         // 19: invokevirtual sg/1Д.func_235676_l_ ()Z
         // 1c: ireturn
      };
      return new о7(var0, var1.hardnessAndResistance(2.0F).variableOpacity().notSolid().setSuffocates(var2).setBlocksVision(var2));
   }

   private static Boolean allowsSpawnOnLeaves(йщ var0, O0 var1, цМ var2, 1Х var3) {
      return var3 == 1Х.OCELOT || var3 == 1Х.PARROT;
   }

   private static ЬВ createLogBlock(Чг var0, Чг var1) {
      return new ЬВ(щя$ф.create(щЩ.WOOD, var2 -> var2.get(ЬВ.AXIS) == 弟l$ы.Y ? var0 : var1).hardnessAndResistance(2.0F).sound(诶ш.WOOD));
   }

   private static БЕ createStainedGlassFromColor(лЗ var0) {
      return new БЕ(
         var0,
         щя$ф.create(щЩ.GLASS, var0)
            .hardnessAndResistance(0.3F)
            .sound(诶ш.GLASS)
            .notSolid()
            .setAllowsSpawn(Рщ::neverAllowSpawn)
            .setOpaque(Рщ::isntSolid)
            .setSuffocates(Рщ::isntSolid)
            .setBlocksVision(Рщ::isntSolid)
      );
   }

   private static Лм register(String var0, Лм var1) {
      return (Лм)2У.register(2У.BLOCK, var0, var1);
   }

   private static Boolean alwaysAllowSpawn(йщ var0, O0 var1, цМ var2, 1Х var3) {
      return true;
   }

   private static пр createPiston(boolean var0) {
      щя$ы var1 = (var0x, var1x, var2) -> !(Boolean)var0x.get(пр.EXTENDED);
      return new пр(var0, щя$ф.create(щЩ.PISTON).hardnessAndResistance(1.5F).setOpaque(Рщ::isntSolid).setSuffocates(var1).setBlocksVision(var1));
   }

   public static void cacheBlockStates() {
      Лм.BLOCK_STATE_IDS.forEach(щя$И::cacheState);
   }

   private static ToIntFunction getLightValueLit(int var0) {
      return var1 -> var1.get(Бм.LIT) ? var0 : 0;
   }

   private static boolean isntSolid(йщ var0, O0 var1, цМ var2) {
      return false;
   }

   public static void ЧТ() {
      AIR = register("air", new нь(щя$ф.create(щЩ.AIR).doesNotBlockMovement().noDrops().setAir()));
      STONE = register("stone", new Лм(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      GRANITE = register("granite", new Лм(щя$ф.create(щЩ.ROCK, Чг.DIRT).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      POLISHED_GRANITE = register("polished_granite", new Лм(щя$ф.create(щЩ.ROCK, Чг.DIRT).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DIORITE = register("diorite", new Лм(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      POLISHED_DIORITE = register("polished_diorite", new Лм(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      ANDESITE = register("andesite", new Лм(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      POLISHED_ANDESITE = register("polished_andesite", new Лм(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      GRASS_BLOCK = register("grass_block", new Ди(щя$ф.create(щЩ.ORGANIC).tickRandomly().hardnessAndResistance(0.6F).sound(诶ш.PLANT)));
      DIRT = register("dirt", new Лм(щя$ф.create(щЩ.EARTH, Чг.DIRT).hardnessAndResistance(0.5F).sound(诶ш.GROUND)));
      COARSE_DIRT = register("coarse_dirt", new Лм(щя$ф.create(щЩ.EARTH, Чг.DIRT).hardnessAndResistance(0.5F).sound(诶ш.GROUND)));
      PODZOL = register("podzol", new ЧС(щя$ф.create(щЩ.EARTH, Чг.OBSIDIAN).hardnessAndResistance(0.5F).sound(诶ш.GROUND)));
      COBBLESTONE = register("cobblestone", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      OAK_PLANKS = register("oak_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.WOOD).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      SPRUCE_PLANKS = register("spruce_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      BIRCH_PLANKS = register("birch_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.SAND).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      JUNGLE_PLANKS = register("jungle_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      ACACIA_PLANKS = register("acacia_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.ADOBE).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      DARK_OAK_PLANKS = register("dark_oak_planks", new Лм(щя$ф.create(щЩ.WOOD, Чг.BROWN).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      OAK_SAPLING = register(
         "oak_sapling", new но(new 34(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      SPRUCE_SAPLING = register(
         "spruce_sapling", new но(new иС(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      BIRCH_SAPLING = register(
         "birch_sapling", new но(new Ао(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      JUNGLE_SAPLING = register(
         "jungle_sapling", new но(new _3(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      ACACIA_SAPLING = register(
         "acacia_sapling", new но(new 6н(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      DARK_OAK_SAPLING = register(
         "dark_oak_sapling", new но(new ХВ(), щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      BEDROCK = register("bedrock", new Лм(щя$ф.create(щЩ.ROCK).hardnessAndResistance(-1.0F, 3600000.0F).noDrops().setAllowsSpawn(Рщ::neverAllowSpawn)));
      WATER = register("water", new 63(яЙ.WATER, щя$ф.create(щЩ.WATER).doesNotBlockMovement().hardnessAndResistance(100.0F).noDrops()));
      LAVA = register(
         "lava", new 63(яЙ.LAVA, щя$ф.create(щЩ.LAVA).doesNotBlockMovement().tickRandomly().hardnessAndResistance(100.0F).setLightLevel(var0 -> 15).noDrops())
      );
      SAND = register("sand", new лГ(14406560, щя$ф.create(щЩ.SAND, Чг.SAND).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      RED_SAND = register("red_sand", new лГ(11098145, щя$ф.create(щЩ.SAND, Чг.ADOBE).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      GRAVEL = register("gravel", new пп(щя$ф.create(щЩ.SAND, Чг.STONE).hardnessAndResistance(0.6F).sound(诶ш.GROUND)));
      GOLD_ORE = register("gold_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      IRON_ORE = register("iron_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      COAL_ORE = register("coal_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      NETHER_GOLD_ORE = register(
         "nether_gold_ore", new _I(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F).sound(诶ш.NETHER_GOLD))
      );
      OAK_LOG = register("oak_log", createLogBlock(Чг.WOOD, Чг.OBSIDIAN));
      SPRUCE_LOG = register("spruce_log", createLogBlock(Чг.OBSIDIAN, Чг.BROWN));
      BIRCH_LOG = register("birch_log", createLogBlock(Чг.SAND, Чг.QUARTZ));
      JUNGLE_LOG = register("jungle_log", createLogBlock(Чг.DIRT, Чг.OBSIDIAN));
      ACACIA_LOG = register("acacia_log", createLogBlock(Чг.ADOBE, Чг.STONE));
      DARK_OAK_LOG = register("dark_oak_log", createLogBlock(Чг.BROWN, Чг.BROWN));
      STRIPPED_SPRUCE_LOG = register("stripped_spruce_log", createLogBlock(Чг.OBSIDIAN, Чг.OBSIDIAN));
      STRIPPED_BIRCH_LOG = register("stripped_birch_log", createLogBlock(Чг.SAND, Чг.SAND));
      STRIPPED_JUNGLE_LOG = register("stripped_jungle_log", createLogBlock(Чг.DIRT, Чг.DIRT));
      STRIPPED_ACACIA_LOG = register("stripped_acacia_log", createLogBlock(Чг.ADOBE, Чг.ADOBE));
      STRIPPED_DARK_OAK_LOG = register("stripped_dark_oak_log", createLogBlock(Чг.BROWN, Чг.BROWN));
      STRIPPED_OAK_LOG = register("stripped_oak_log", createLogBlock(Чг.WOOD, Чг.WOOD));
      OAK_WOOD = register("oak_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.WOOD).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      SPRUCE_WOOD = register("spruce_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      BIRCH_WOOD = register("birch_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.SAND).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      JUNGLE_WOOD = register("jungle_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      ACACIA_WOOD = register("acacia_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.GRAY).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      DARK_OAK_WOOD = register("dark_oak_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.BROWN).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_OAK_WOOD = register("stripped_oak_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.WOOD).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_SPRUCE_WOOD = register("stripped_spruce_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_BIRCH_WOOD = register("stripped_birch_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.SAND).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_JUNGLE_WOOD = register("stripped_jungle_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_ACACIA_WOOD = register("stripped_acacia_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.ADOBE).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      STRIPPED_DARK_OAK_WOOD = register("stripped_dark_oak_wood", new ЬВ(щя$ф.create(щЩ.WOOD, Чг.BROWN).hardnessAndResistance(2.0F).sound(诶ш.WOOD)));
      OAK_LEAVES = register("oak_leaves", createLeavesBlock());
      SPRUCE_LEAVES = register("spruce_leaves", createLeavesBlock());
      BIRCH_LEAVES = register("birch_leaves", createLeavesBlock());
      JUNGLE_LEAVES = register("jungle_leaves", createLeavesBlock());
      ACACIA_LEAVES = register("acacia_leaves", createLeavesBlock());
      DARK_OAK_LEAVES = register("dark_oak_leaves", createLeavesBlock());
      SPONGE = register("sponge", new 0ы(щя$ф.create(щЩ.SPONGE).hardnessAndResistance(0.6F).sound(诶ш.PLANT)));
      WET_SPONGE = register("wet_sponge", new ра(щя$ф.create(щЩ.SPONGE).hardnessAndResistance(0.6F).sound(诶ш.PLANT)));
      GLASS = register(
         "glass",
         new ЬН(
            щя$ф.create(щЩ.GLASS)
               .hardnessAndResistance(0.3F)
               .sound(诶ш.GLASS)
               .notSolid()
               .setAllowsSpawn(Рщ::neverAllowSpawn)
               .setOpaque(Рщ::isntSolid)
               .setSuffocates(Рщ::isntSolid)
               .setBlocksVision(Рщ::isntSolid)
         )
      );
      LAPIS_ORE = register("lapis_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      LAPIS_BLOCK = register("lapis_block", new Лм(щя$ф.create(щЩ.IRON, Чг.LAPIS).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      DISPENSER = register("dispenser", new О(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F)));
      SANDSTONE = register("sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(0.8F)));
      CHISELED_SANDSTONE = register("chiseled_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(0.8F)));
      CUT_SANDSTONE = register("cut_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(0.8F)));
      NOTE_BLOCK = register("note_block", new х3(щя$ф.create(щЩ.WOOD).sound(诶ш.WOOD).hardnessAndResistance(0.8F)));
      WHITE_BED = register("white_bed", createBedFromColor(лЗ.WHITE));
      ORANGE_BED = register("orange_bed", createBedFromColor(лЗ.ORANGE));
      MAGENTA_BED = register("magenta_bed", createBedFromColor(лЗ.MAGENTA));
      LIGHT_BLUE_BED = register("light_blue_bed", createBedFromColor(лЗ.LIGHT_BLUE));
      YELLOW_BED = register("yellow_bed", createBedFromColor(лЗ.YELLOW));
      LIME_BED = register("lime_bed", createBedFromColor(лЗ.LIME));
      PINK_BED = register("pink_bed", createBedFromColor(лЗ.PINK));
      GRAY_BED = register("gray_bed", createBedFromColor(лЗ.GRAY));
      LIGHT_GRAY_BED = register("light_gray_bed", createBedFromColor(лЗ.LIGHT_GRAY));
      CYAN_BED = register("cyan_bed", createBedFromColor(лЗ.CYAN));
      PURPLE_BED = register("purple_bed", createBedFromColor(лЗ.PURPLE));
      BLUE_BED = register("blue_bed", createBedFromColor(лЗ.BLUE));
      BROWN_BED = register("brown_bed", createBedFromColor(лЗ.BROWN));
      GREEN_BED = register("green_bed", createBedFromColor(лЗ.GREEN));
      RED_BED = register("red_bed", createBedFromColor(лЗ.RED));
      BLACK_BED = register("black_bed", createBedFromColor(лЗ.BLACK));
      POWERED_RAIL = register("powered_rail", new 必П(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.7F).sound(诶ш.METAL)));
      DETECTOR_RAIL = register("detector_rail", new ЗИ(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.7F).sound(诶ш.METAL)));
      STICKY_PISTON = register("sticky_piston", createPiston(true));
      COBWEB = register("cobweb", new 0(щя$ф.create(щЩ.WEB).doesNotBlockMovement().setRequiresTool().hardnessAndResistance(4.0F)));
      GRASS = register("grass", new КЮ(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      FERN = register("fern", new КЮ(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      DEAD_BUSH = register("dead_bush", new Х2(щя$ф.create(щЩ.TALL_PLANTS, Чг.WOOD).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      SEAGRASS = register("seagrass", new ОН(щя$ф.create(щЩ.SEA_GRASS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS)));
      TALL_SEAGRASS = register("tall_seagrass", new ъ弟(щя$ф.create(щЩ.SEA_GRASS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS)));
      PISTON = register("piston", createPiston(false));
      PISTON_HEAD = register("piston_head", new Чд(щя$ф.create(щЩ.PISTON).hardnessAndResistance(1.5F).noDrops()));
      WHITE_WOOL = register("white_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.SNOW).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      ORANGE_WOOL = register("orange_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.ADOBE).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      MAGENTA_WOOL = register("magenta_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.MAGENTA).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      LIGHT_BLUE_WOOL = register("light_blue_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.LIGHT_BLUE).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      YELLOW_WOOL = register("yellow_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.YELLOW).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      LIME_WOOL = register("lime_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.LIME).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      PINK_WOOL = register("pink_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.PINK).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      GRAY_WOOL = register("gray_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.GRAY).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      LIGHT_GRAY_WOOL = register("light_gray_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.LIGHT_GRAY).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      CYAN_WOOL = register("cyan_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.CYAN).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      PURPLE_WOOL = register("purple_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.PURPLE).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      BLUE_WOOL = register("blue_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.BLUE).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      BROWN_WOOL = register("brown_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.BROWN).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      GREEN_WOOL = register("green_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.GREEN).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      RED_WOOL = register("red_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.RED).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      BLACK_WOOL = register("black_wool", new Лм(щя$ф.create(щЩ.WOOL, Чг.BLACK).hardnessAndResistance(0.8F).sound(诶ш.CLOTH)));
      MOVING_PISTON = register(
         "moving_piston",
         new _З(
            щя$ф.create(щЩ.PISTON)
               .hardnessAndResistance(-1.0F)
               .variableOpacity()
               .noDrops()
               .notSolid()
               .setOpaque(Рщ::isntSolid)
               .setSuffocates(Рщ::isntSolid)
               .setBlocksVision(Рщ::isntSolid)
         )
      );
      DANDELION = register("dandelion", new аГ(кЕ.SATURATION, 7, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      POPPY = register("poppy", new аГ(кЕ.NIGHT_VISION, 5, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      BLUE_ORCHID = register("blue_orchid", new аГ(кЕ.SATURATION, 7, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      ALLIUM = register("allium", new аГ(кЕ.FIRE_RESISTANCE, 4, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      AZURE_BLUET = register("azure_bluet", new аГ(кЕ.BLINDNESS, 8, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      RED_TULIP = register("red_tulip", new аГ(кЕ.WEAKNESS, 9, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      ORANGE_TULIP = register("orange_tulip", new аГ(кЕ.WEAKNESS, 9, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      WHITE_TULIP = register("white_tulip", new аГ(кЕ.WEAKNESS, 9, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      PINK_TULIP = register("pink_tulip", new аГ(кЕ.WEAKNESS, 9, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      OXEYE_DAISY = register(
         "oxeye_daisy", new аГ(кЕ.REGENERATION, 8, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      CORNFLOWER = register("cornflower", new аГ(кЕ.JUMP_BOOST, 6, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      WITHER_ROSE = register("wither_rose", new 33(кЕ.WITHER, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      LILY_OF_THE_VALLEY = register(
         "lily_of_the_valley", new аГ(кЕ.POISON, 12, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT))
      );
      BROWN_MUSHROOM = register(
         "brown_mushroom",
         new ЫХ(
            щя$ф.create(щЩ.PLANTS, Чг.BROWN)
               .doesNotBlockMovement()
               .tickRandomly()
               .zeroHardnessAndResistance()
               .sound(诶ш.PLANT)
               .setLightLevel(var0 -> 1)
               .setNeedsPostProcessing(Рщ::needsPostProcessing)
         )
      );
      RED_MUSHROOM = register(
         "red_mushroom",
         new ЫХ(
            щя$ф.create(щЩ.PLANTS, Чг.RED)
               .doesNotBlockMovement()
               .tickRandomly()
               .zeroHardnessAndResistance()
               .sound(诶ш.PLANT)
               .setNeedsPostProcessing(Рщ::needsPostProcessing)
         )
      );
      GOLD_BLOCK = register("gold_block", new Лм(щя$ф.create(щЩ.IRON, Чг.GOLD).setRequiresTool().hardnessAndResistance(3.0F, 6.0F).sound(诶ш.METAL)));
      IRON_BLOCK = register("iron_block", new Лм(щя$ф.create(щЩ.IRON, Чг.IRON).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.METAL)));
      BRICKS = register("bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.RED).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      TNT = register("tnt", new ИI(щя$ф.create(щЩ.TNT).zeroHardnessAndResistance().sound(诶ш.PLANT)));
      BOOKSHELF = register("bookshelf", new Лм(щя$ф.create(щЩ.WOOD).hardnessAndResistance(1.5F).sound(诶ш.WOOD)));
      MOSSY_COBBLESTONE = register("mossy_cobblestone", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      OBSIDIAN = register("obsidian", new Лм(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(50.0F, 1200.0F)));
      TORCH = register(
         "torch", new 3Д(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 14).sound(诶ш.WOOD), ъН.FLAME)
      );
      WALL_TORCH = register(
         "wall_torch",
         new 5В(
            щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 14).sound(诶ш.WOOD).lootFrom(TORCH), ъН.FLAME
         )
      );
      FIRE = register("fire", new 1а(щя$ф.create(щЩ.FIRE, Чг.TNT).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 15).sound(诶ш.CLOTH)));
      SOUL_FIRE = register(
         "soul_fire", new ПЕ(щя$ф.create(щЩ.FIRE, Чг.LIGHT_BLUE).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 10).sound(诶ш.CLOTH))
      );
      SPAWNER = register("spawner", new к9(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(5.0F).sound(诶ш.METAL).notSolid()));
      OAK_STAIRS = register("oak_stairs", new у1(OAK_PLANKS.getDefaultState(), щя$ф.from(OAK_PLANKS)));
      CHEST = register("chest", new мт(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD), () -> ЮЮ.CHEST));
      REDSTONE_WIRE = register("redstone_wire", new уФ(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance()));
      DIAMOND_ORE = register("diamond_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      DIAMOND_BLOCK = register("diamond_block", new Лм(щя$ф.create(щЩ.IRON, Чг.DIAMOND).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.METAL)));
      CRAFTING_TABLE = register("crafting_table", new кк(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      WHEAT = register("wheat", new Йк(щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.CROP)));
      FARMLAND = register(
         "farmland",
         new 6А(
            щя$ф.create(щЩ.EARTH)
               .tickRandomly()
               .hardnessAndResistance(0.6F)
               .sound(诶ш.GROUND)
               .setBlocksVision(Рщ::needsPostProcessing)
               .setSuffocates(Рщ::needsPostProcessing)
         )
      );
      FURNACE = register("furnace", new юЩ(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F).setLightLevel(getLightValueLit(13))));
      OAK_SIGN = register("oak_sign", new цР(щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.OAK));
      SPRUCE_SIGN = register(
         "spruce_sign",
         new цР(щя$ф.create(щЩ.WOOD, SPRUCE_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.SPRUCE)
      );
      BIRCH_SIGN = register("birch_sign", new цР(щя$ф.create(щЩ.WOOD, Чг.SAND).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.BIRCH));
      ACACIA_SIGN = register("acacia_sign", new цР(щя$ф.create(щЩ.WOOD, Чг.ADOBE).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.ACACIA));
      JUNGLE_SIGN = register(
         "jungle_sign",
         new цР(щя$ф.create(щЩ.WOOD, JUNGLE_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.JUNGLE)
      );
      DARK_OAK_SIGN = register(
         "dark_oak_sign",
         new цР(щя$ф.create(щЩ.WOOD, DARK_OAK_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.DARK_OAK)
      );
      OAK_DOOR = register("oak_door", new Г必(щя$ф.create(щЩ.WOOD, OAK_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid()));
      LADDER = register("ladder", new р诶(щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(0.4F).sound(诶ш.LADDER).notSolid()));
      RAIL = register("rail", new оа(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.7F).sound(诶ш.METAL)));
      COBBLESTONE_STAIRS = register("cobblestone_stairs", new у1(COBBLESTONE.getDefaultState(), щя$ф.from(COBBLESTONE)));
      OAK_WALL_SIGN = register(
         "oak_wall_sign", new ПС(щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(OAK_SIGN), ЗЪ.OAK)
      );
      SPRUCE_WALL_SIGN = register(
         "spruce_wall_sign",
         new ПС(
            щя$ф.create(щЩ.WOOD, SPRUCE_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(SPRUCE_SIGN),
            ЗЪ.SPRUCE
         )
      );
      BIRCH_WALL_SIGN = register(
         "birch_wall_sign",
         new ПС(щя$ф.create(щЩ.WOOD, Чг.SAND).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(BIRCH_SIGN), ЗЪ.BIRCH)
      );
      ACACIA_WALL_SIGN = register(
         "acacia_wall_sign",
         new ПС(щя$ф.create(щЩ.WOOD, Чг.ADOBE).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(ACACIA_SIGN), ЗЪ.ACACIA)
      );
      JUNGLE_WALL_SIGN = register(
         "jungle_wall_sign",
         new ПС(
            щя$ф.create(щЩ.WOOD, JUNGLE_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(JUNGLE_SIGN),
            ЗЪ.JUNGLE
         )
      );
      DARK_OAK_WALL_SIGN = register(
         "dark_oak_wall_sign",
         new ПС(
            щя$ф.create(щЩ.WOOD, DARK_OAK_LOG.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(DARK_OAK_SIGN),
            ЗЪ.DARK_OAK
         )
      );
      LEVER = register("lever", new е(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      STONE_PRESSURE_PLATE = register(
         "stone_pressure_plate", new йф(Чь.MOBS, щя$ф.create(щЩ.ROCK).setRequiresTool().doesNotBlockMovement().hardnessAndResistance(0.5F))
      );
      IRON_DOOR = register("iron_door", new Г必(щя$ф.create(щЩ.IRON, Чг.IRON).setRequiresTool().hardnessAndResistance(5.0F).sound(诶ш.METAL).notSolid()));
      OAK_PRESSURE_PLATE = register(
         "oak_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, OAK_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      SPRUCE_PRESSURE_PLATE = register(
         "spruce_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, SPRUCE_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      BIRCH_PRESSURE_PLATE = register(
         "birch_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, BIRCH_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      JUNGLE_PRESSURE_PLATE = register(
         "jungle_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, JUNGLE_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      ACACIA_PRESSURE_PLATE = register(
         "acacia_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, ACACIA_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      DARK_OAK_PRESSURE_PLATE = register(
         "dark_oak_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.WOOD, DARK_OAK_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      REDSTONE_ORE = register(
         "redstone_ore", new юЧ(щя$ф.create(щЩ.ROCK).setRequiresTool().tickRandomly().setLightLevel(getLightValueLit(9)).hardnessAndResistance(3.0F, 3.0F))
      );
      REDSTONE_TORCH = register(
         "redstone_torch",
         new Уъ(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(getLightValueLit(7)).sound(诶ш.WOOD))
      );
      REDSTONE_WALL_TORCH = register(
         "redstone_wall_torch",
         new Ад(
            щя$ф.create(щЩ.MISCELLANEOUS)
               .doesNotBlockMovement()
               .zeroHardnessAndResistance()
               .setLightLevel(getLightValueLit(7))
               .sound(诶ш.WOOD)
               .lootFrom(REDSTONE_TORCH)
         )
      );
      STONE_BUTTON = register("stone_button", new хЪ(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F)));
      SNOW = register("snow", new Oф(щя$ф.create(щЩ.SNOW).tickRandomly().hardnessAndResistance(0.1F).setRequiresTool().sound(诶ш.SNOW)));
      ICE = register(
         "ice",
         new чБ(
            щя$ф.create(щЩ.ICE)
               .slipperiness(0.98F)
               .tickRandomly()
               .hardnessAndResistance(0.5F)
               .sound(诶ш.GLASS)
               .notSolid()
               .setAllowsSpawn((var0, var1x, var2x, var3x) -> var3x == 1Х.POLAR_BEAR)
         )
      );
      SNOW_BLOCK = register("snow_block", new Лм(щя$ф.create(щЩ.SNOW_BLOCK).setRequiresTool().hardnessAndResistance(0.2F).sound(诶ш.SNOW)));
      CACTUS = register("cactus", new ыл(щя$ф.create(щЩ.CACTUS).tickRandomly().hardnessAndResistance(0.4F).sound(诶ш.CLOTH)));
      CLAY = register("clay", new Лм(щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.6F).sound(诶ш.GROUND)));
      SUGAR_CANE = register("sugar_cane", new ъЙ(щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      JUKEBOX = register("jukebox", new 1А(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(2.0F, 6.0F)));
      OAK_FENCE = register("oak_fence", new ХХ(щя$ф.create(щЩ.WOOD, OAK_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      PUMPKIN = register("pumpkin", new у2(щя$ф.create(щЩ.GOURD, Чг.ADOBE).hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      NETHERRACK = register("netherrack", new lТ(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(0.4F).sound(诶ш.NETHERRACK)));
      SOUL_SAND = register(
         "soul_sand",
         new Уя(
            щя$ф.create(щЩ.SAND, Чг.BROWN)
               .hardnessAndResistance(0.5F)
               .speedFactor(0.4F)
               .sound(诶ш.SOUL_SAND)
               .setAllowsSpawn(Рщ::alwaysAllowSpawn)
               .setOpaque(Рщ::needsPostProcessing)
               .setBlocksVision(Рщ::needsPostProcessing)
               .setSuffocates(Рщ::needsPostProcessing)
         )
      );
      SOUL_SOIL = register("soul_soil", new Лм(щя$ф.create(щЩ.EARTH, Чг.BROWN).hardnessAndResistance(0.5F).sound(诶ш.SOUL_SOIL)));
      BASALT = register("basalt", new ЬВ(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(1.25F, 4.2F).sound(诶ш.BASALT)));
      POLISHED_BASALT = register(
         "polished_basalt", new ЬВ(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(1.25F, 4.2F).sound(诶ш.BASALT))
      );
      SOUL_TORCH = register(
         "soul_torch",
         new 3Д(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 10).sound(诶ш.WOOD), ъН.SOUL_FIRE_FLAME)
      );
      SOUL_WALL_TORCH = register(
         "soul_wall_torch",
         new 5В(
            щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().zeroHardnessAndResistance().setLightLevel(var0 -> 10).sound(诶ш.WOOD).lootFrom(SOUL_TORCH),
            ъН.SOUL_FIRE_FLAME
         )
      );
      GLOWSTONE = register("glowstone", new Лм(щя$ф.create(щЩ.GLASS, Чг.SAND).hardnessAndResistance(0.3F).sound(诶ш.GLASS).setLightLevel(var0 -> 15)));
      NETHER_PORTAL = register(
         "nether_portal",
         new тл(щя$ф.create(щЩ.PORTAL).doesNotBlockMovement().tickRandomly().hardnessAndResistance(-1.0F).sound(诶ш.GLASS).setLightLevel(var0 -> 11))
      );
      CARVED_PUMPKIN = register(
         "carved_pumpkin", new хЧ(щя$ф.create(щЩ.GOURD, Чг.ADOBE).hardnessAndResistance(1.0F).sound(诶ш.WOOD).setAllowsSpawn(Рщ::alwaysAllowSpawn))
      );
      JACK_O_LANTERN = register(
         "jack_o_lantern",
         new хЧ(щя$ф.create(щЩ.GOURD, Чг.ADOBE).hardnessAndResistance(1.0F).sound(诶ш.WOOD).setLightLevel(var0 -> 15).setAllowsSpawn(Рщ::alwaysAllowSpawn))
      );
      CAKE = register("cake", new l2(щя$ф.create(щЩ.CAKE).hardnessAndResistance(0.5F).sound(诶ш.CLOTH)));
      REPEATER = register("repeater", new эO(щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().sound(诶ш.WOOD)));
      WHITE_STAINED_GLASS = register("white_stained_glass", createStainedGlassFromColor(лЗ.WHITE));
      ORANGE_STAINED_GLASS = register("orange_stained_glass", createStainedGlassFromColor(лЗ.ORANGE));
      MAGENTA_STAINED_GLASS = register("magenta_stained_glass", createStainedGlassFromColor(лЗ.MAGENTA));
      LIGHT_BLUE_STAINED_GLASS = register("light_blue_stained_glass", createStainedGlassFromColor(лЗ.LIGHT_BLUE));
      YELLOW_STAINED_GLASS = register("yellow_stained_glass", createStainedGlassFromColor(лЗ.YELLOW));
      LIME_STAINED_GLASS = register("lime_stained_glass", createStainedGlassFromColor(лЗ.LIME));
      PINK_STAINED_GLASS = register("pink_stained_glass", createStainedGlassFromColor(лЗ.PINK));
      GRAY_STAINED_GLASS = register("gray_stained_glass", createStainedGlassFromColor(лЗ.GRAY));
      LIGHT_GRAY_STAINED_GLASS = register("light_gray_stained_glass", createStainedGlassFromColor(лЗ.LIGHT_GRAY));
      CYAN_STAINED_GLASS = register("cyan_stained_glass", createStainedGlassFromColor(лЗ.CYAN));
      PURPLE_STAINED_GLASS = register("purple_stained_glass", createStainedGlassFromColor(лЗ.PURPLE));
      BLUE_STAINED_GLASS = register("blue_stained_glass", createStainedGlassFromColor(лЗ.BLUE));
      BROWN_STAINED_GLASS = register("brown_stained_glass", createStainedGlassFromColor(лЗ.BROWN));
      GREEN_STAINED_GLASS = register("green_stained_glass", createStainedGlassFromColor(лЗ.GREEN));
      RED_STAINED_GLASS = register("red_stained_glass", createStainedGlassFromColor(лЗ.RED));
      BLACK_STAINED_GLASS = register("black_stained_glass", createStainedGlassFromColor(лЗ.BLACK));
      OAK_TRAPDOOR = register(
         "oak_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.WOOD).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      SPRUCE_TRAPDOOR = register(
         "spruce_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      BIRCH_TRAPDOOR = register(
         "birch_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.SAND).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      JUNGLE_TRAPDOOR = register(
         "jungle_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      ACACIA_TRAPDOOR = register(
         "acacia_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.ADOBE).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      DARK_OAK_TRAPDOOR = register(
         "dark_oak_trapdoor", new 诶l(щя$ф.create(щЩ.WOOD, Чг.BROWN).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      STONE_BRICKS = register("stone_bricks", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      MOSSY_STONE_BRICKS = register("mossy_stone_bricks", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      CRACKED_STONE_BRICKS = register("cracked_stone_bricks", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      CHISELED_STONE_BRICKS = register("chiseled_stone_bricks", new Лм(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      INFESTED_STONE = register("infested_stone", new Яl(STONE, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F)));
      INFESTED_COBBLESTONE = register("infested_cobblestone", new Яl(COBBLESTONE, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F)));
      INFESTED_STONE_BRICKS = register("infested_stone_bricks", new Яl(STONE_BRICKS, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F)));
      INFESTED_MOSSY_STONE_BRICKS = register("infested_mossy_stone_bricks", new Яl(MOSSY_STONE_BRICKS, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F)));
      INFESTED_CRACKED_STONE_BRICKS = register(
         "infested_cracked_stone_bricks", new Яl(CRACKED_STONE_BRICKS, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F))
      );
      INFESTED_CHISELED_STONE_BRICKS = register(
         "infested_chiseled_stone_bricks", new Яl(CHISELED_STONE_BRICKS, щя$ф.create(щЩ.CLAY).hardnessAndResistance(0.0F, 0.75F))
      );
      BROWN_MUSHROOM_BLOCK = register("brown_mushroom_block", new щх(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(0.2F).sound(诶ш.WOOD)));
      RED_MUSHROOM_BLOCK = register("red_mushroom_block", new щх(щя$ф.create(щЩ.WOOD, Чг.RED).hardnessAndResistance(0.2F).sound(诶ш.WOOD)));
      MUSHROOM_STEM = register("mushroom_stem", new щх(щя$ф.create(щЩ.WOOD, Чг.WOOL).hardnessAndResistance(0.2F).sound(诶ш.WOOD)));
      IRON_BARS = register("iron_bars", new А5(щя$ф.create(щЩ.IRON, Чг.AIR).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.METAL).notSolid()));
      CHAIN = register("chain", new М弟(щя$ф.create(щЩ.IRON, Чг.AIR).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.CHAIN).notSolid()));
      GLASS_PANE = register("glass_pane", new А5(щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid()));
      MELON = register("melon", new IЕ(щя$ф.create(щЩ.GOURD, Чг.LIME).hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      ATTACHED_PUMPKIN_STEM = register(
         "attached_pumpkin_stem", new ф2((7O)PUMPKIN, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WOOD))
      );
      ATTACHED_MELON_STEM = register(
         "attached_melon_stem", new ф2((7O)MELON, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WOOD))
      );
      PUMPKIN_STEM = register(
         "pumpkin_stem", new У5((7O)PUMPKIN, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.STEM))
      );
      MELON_STEM = register(
         "melon_stem", new У5((7O)MELON, щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.STEM))
      );
      VINE = register("vine", new Щ5(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().tickRandomly().hardnessAndResistance(0.2F).sound(诶ш.VINE)));
      OAK_FENCE_GATE = register("oak_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, OAK_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      BRICK_STAIRS = register("brick_stairs", new у1(BRICKS.getDefaultState(), щя$ф.from(BRICKS)));
      STONE_BRICK_STAIRS = register("stone_brick_stairs", new у1(STONE_BRICKS.getDefaultState(), щя$ф.from(STONE_BRICKS)));
      MYCELIUM = register("mycelium", new Эт(щя$ф.create(щЩ.ORGANIC, Чг.PURPLE).tickRandomly().hardnessAndResistance(0.6F).sound(诶ш.PLANT)));
      LILY_PAD = register("lily_pad", new о0(щя$ф.create(щЩ.PLANTS).zeroHardnessAndResistance().sound(诶ш.LILY_PADS).notSolid()));
      NETHER_BRICKS = register(
         "nether_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      NETHER_BRICK_FENCE = register(
         "nether_brick_fence", new ХХ(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      NETHER_BRICK_STAIRS = register("nether_brick_stairs", new у1(NETHER_BRICKS.getDefaultState(), щя$ф.from(NETHER_BRICKS)));
      NETHER_WART = register("nether_wart", new Дц(щя$ф.create(щЩ.PLANTS, Чг.RED).doesNotBlockMovement().tickRandomly().sound(诶ш.NETHER_WART)));
      ENCHANTING_TABLE = register("enchanting_table", new яШ(щя$ф.create(щЩ.ROCK, Чг.RED).setRequiresTool().hardnessAndResistance(5.0F, 1200.0F)));
      BREWING_STAND = register("brewing_stand", new я8(щя$ф.create(щЩ.IRON).setRequiresTool().hardnessAndResistance(0.5F).setLightLevel(var0 -> 1).notSolid()));
      CAULDRON = register("cauldron", new г8(щя$ф.create(щЩ.IRON, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F).notSolid()));
      END_PORTAL = register(
         "end_portal",
         new 弟Ь(щя$ф.create(щЩ.PORTAL, Чг.BLACK).doesNotBlockMovement().setLightLevel(var0 -> 15).hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      END_PORTAL_FRAME = register(
         "end_portal_frame", new тР(щя$ф.create(щЩ.ROCK, Чг.GREEN).sound(诶ш.GLASS).setLightLevel(var0 -> 1).hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      END_STONE = register("end_stone", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(3.0F, 9.0F)));
      DRAGON_EGG = register("dragon_egg", new Ъа(щя$ф.create(щЩ.DRAGON_EGG, Чг.BLACK).hardnessAndResistance(3.0F, 9.0F).setLightLevel(var0 -> 1).notSolid()));
      REDSTONE_LAMP = register(
         "redstone_lamp",
         new тТ(
            щя$ф.create(щЩ.REDSTONE_LIGHT).setLightLevel(getLightValueLit(15)).hardnessAndResistance(0.3F).sound(诶ш.GLASS).setAllowsSpawn(Рщ::alwaysAllowSpawn)
         )
      );
      COCOA = register("cocoa", new lД(щя$ф.create(щЩ.PLANTS).tickRandomly().hardnessAndResistance(0.2F, 3.0F).sound(诶ш.WOOD).notSolid()));
      SANDSTONE_STAIRS = register("sandstone_stairs", new у1(SANDSTONE.getDefaultState(), щя$ф.from(SANDSTONE)));
      EMERALD_ORE = register("emerald_ore", new _I(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));
      ENDER_CHEST = register("ender_chest", new Шщ(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(22.5F, 600.0F).setLightLevel(var0 -> 7)));
      TRIPWIRE_HOOK = register("tripwire_hook", new жК(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement()));
      TRIPWIRE = register("tripwire", new РГ((жК)TRIPWIRE_HOOK, щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement()));
      EMERALD_BLOCK = register("emerald_block", new Лм(щя$ф.create(щЩ.IRON, Чг.EMERALD).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.METAL)));
      SPRUCE_STAIRS = register("spruce_stairs", new у1(SPRUCE_PLANKS.getDefaultState(), щя$ф.from(SPRUCE_PLANKS)));
      BIRCH_STAIRS = register("birch_stairs", new у1(BIRCH_PLANKS.getDefaultState(), щя$ф.from(BIRCH_PLANKS)));
      JUNGLE_STAIRS = register("jungle_stairs", new у1(JUNGLE_PLANKS.getDefaultState(), щя$ф.from(JUNGLE_PLANKS)));
      COMMAND_BLOCK = register("command_block", new ЗМ(щя$ф.create(щЩ.IRON, Чг.BROWN).setRequiresTool().hardnessAndResistance(-1.0F, 3600000.0F).noDrops()));
      BEACON = register(
         "beacon", new фф(щя$ф.create(щЩ.GLASS, Чг.DIAMOND).hardnessAndResistance(3.0F).setLightLevel(var0 -> 15).notSolid().setOpaque(Рщ::isntSolid))
      );
      COBBLESTONE_WALL = register("cobblestone_wall", new 5У(щя$ф.from(COBBLESTONE)));
      MOSSY_COBBLESTONE_WALL = register("mossy_cobblestone_wall", new 5У(щя$ф.from(COBBLESTONE)));
      FLOWER_POT = register("flower_pot", new ЛЦ(AIR, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_OAK_SAPLING = register("potted_oak_sapling", new ЛЦ(OAK_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_SPRUCE_SAPLING = register("potted_spruce_sapling", new ЛЦ(SPRUCE_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_BIRCH_SAPLING = register("potted_birch_sapling", new ЛЦ(BIRCH_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_JUNGLE_SAPLING = register("potted_jungle_sapling", new ЛЦ(JUNGLE_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_ACACIA_SAPLING = register("potted_acacia_sapling", new ЛЦ(ACACIA_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_DARK_OAK_SAPLING = register(
         "potted_dark_oak_sapling", new ЛЦ(DARK_OAK_SAPLING, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid())
      );
      POTTED_FERN = register("potted_fern", new ЛЦ(FERN, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_DANDELION = register("potted_dandelion", new ЛЦ(DANDELION, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_POPPY = register("potted_poppy", new ЛЦ(POPPY, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_BLUE_ORCHID = register("potted_blue_orchid", new ЛЦ(BLUE_ORCHID, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_ALLIUM = register("potted_allium", new ЛЦ(ALLIUM, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_AZURE_BLUET = register("potted_azure_bluet", new ЛЦ(AZURE_BLUET, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_RED_TULIP = register("potted_red_tulip", new ЛЦ(RED_TULIP, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_ORANGE_TULIP = register("potted_orange_tulip", new ЛЦ(ORANGE_TULIP, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_WHITE_TULIP = register("potted_white_tulip", new ЛЦ(WHITE_TULIP, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_PINK_TULIP = register("potted_pink_tulip", new ЛЦ(PINK_TULIP, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_OXEYE_DAISY = register("potted_oxeye_daisy", new ЛЦ(OXEYE_DAISY, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_CORNFLOWER = register("potted_cornflower", new ЛЦ(CORNFLOWER, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_LILY_OF_THE_VALLEY = register(
         "potted_lily_of_the_valley", new ЛЦ(LILY_OF_THE_VALLEY, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid())
      );
      POTTED_WITHER_ROSE = register("potted_wither_rose", new ЛЦ(WITHER_ROSE, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_RED_MUSHROOM = register("potted_red_mushroom", new ЛЦ(RED_MUSHROOM, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_BROWN_MUSHROOM = register("potted_brown_mushroom", new ЛЦ(BROWN_MUSHROOM, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_DEAD_BUSH = register("potted_dead_bush", new ЛЦ(DEAD_BUSH, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_CACTUS = register("potted_cactus", new ЛЦ(CACTUS, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      CARROTS = register("carrots", new зя(щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.CROP)));
      POTATOES = register("potatoes", new 2西(щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.CROP)));
      OAK_BUTTON = register("oak_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      SPRUCE_BUTTON = register("spruce_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      BIRCH_BUTTON = register("birch_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      JUNGLE_BUTTON = register("jungle_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      ACACIA_BUTTON = register("acacia_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      DARK_OAK_BUTTON = register("dark_oak_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      SKELETON_SKULL = register("skeleton_skull", new гг(ьЕ.SKELETON, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      SKELETON_WALL_SKULL = register(
         "skeleton_wall_skull", new Р2(ьЕ.SKELETON, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(SKELETON_SKULL))
      );
      WITHER_SKELETON_SKULL = register("wither_skeleton_skull", new бМ(щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      WITHER_SKELETON_WALL_SKULL = register(
         "wither_skeleton_wall_skull", new аС(щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(WITHER_SKELETON_SKULL))
      );
      ZOMBIE_HEAD = register("zombie_head", new гг(ьЕ.ZOMBIE, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      ZOMBIE_WALL_HEAD = register("zombie_wall_head", new Р2(ьЕ.ZOMBIE, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(ZOMBIE_HEAD)));
      PLAYER_HEAD = register("player_head", new Хъ(щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      PLAYER_WALL_HEAD = register("player_wall_head", new эЗ(щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(PLAYER_HEAD)));
      CREEPER_HEAD = register("creeper_head", new гг(ьЕ.CREEPER, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      CREEPER_WALL_HEAD = register("creeper_wall_head", new Р2(ьЕ.CREEPER, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(CREEPER_HEAD)));
      DRAGON_HEAD = register("dragon_head", new гг(ьЕ.DRAGON, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F)));
      DRAGON_WALL_HEAD = register("dragon_wall_head", new Р2(ьЕ.DRAGON, щя$ф.create(щЩ.MISCELLANEOUS).hardnessAndResistance(1.0F).lootFrom(DRAGON_HEAD)));
      ANVIL = register("anvil", new э衣(щя$ф.create(щЩ.ANVIL, Чг.IRON).setRequiresTool().hardnessAndResistance(5.0F, 1200.0F).sound(诶ш.ANVIL)));
      CHIPPED_ANVIL = register("chipped_anvil", new э衣(щя$ф.create(щЩ.ANVIL, Чг.IRON).setRequiresTool().hardnessAndResistance(5.0F, 1200.0F).sound(诶ш.ANVIL)));
      DAMAGED_ANVIL = register("damaged_anvil", new э衣(щя$ф.create(щЩ.ANVIL, Чг.IRON).setRequiresTool().hardnessAndResistance(5.0F, 1200.0F).sound(诶ш.ANVIL)));
      TRAPPED_CHEST = register("trapped_chest", new 40(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      LIGHT_WEIGHTED_PRESSURE_PLATE = register(
         "light_weighted_pressure_plate",
         new Ж6(15, щя$ф.create(щЩ.IRON, Чг.GOLD).setRequiresTool().doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      HEAVY_WEIGHTED_PRESSURE_PLATE = register(
         "heavy_weighted_pressure_plate", new Ж6(150, щя$ф.create(щЩ.IRON).setRequiresTool().doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      COMPARATOR = register("comparator", new фЪ(щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().sound(诶ш.WOOD)));
      DAYLIGHT_DETECTOR = register("daylight_detector", new КЧ(щя$ф.create(щЩ.WOOD).hardnessAndResistance(0.2F).sound(诶ш.WOOD)));
      REDSTONE_BLOCK = register(
         "redstone_block", new _й(щя$ф.create(щЩ.IRON, Чг.TNT).setRequiresTool().hardnessAndResistance(5.0F, 6.0F).sound(诶ш.METAL).setOpaque(Рщ::isntSolid))
      );
      NETHER_QUARTZ_ORE = register(
         "nether_quartz_ore", new _I(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(3.0F, 3.0F).sound(诶ш.NETHER_ORE))
      );
      HOPPER = register("hopper", new Ьт(щя$ф.create(щЩ.IRON, Чг.STONE).setRequiresTool().hardnessAndResistance(3.0F, 4.8F).sound(诶ш.METAL).notSolid()));
      QUARTZ_BLOCK = register("quartz_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(0.8F)));
      CHISELED_QUARTZ_BLOCK = register("chiseled_quartz_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(0.8F)));
      QUARTZ_PILLAR = register("quartz_pillar", new ЬВ(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(0.8F)));
      QUARTZ_STAIRS = register("quartz_stairs", new у1(QUARTZ_BLOCK.getDefaultState(), щя$ф.from(QUARTZ_BLOCK)));
      ACTIVATOR_RAIL = register("activator_rail", new 必П(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.7F).sound(诶ш.METAL)));
      DROPPER = register("dropper", new 7л(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F)));
      WHITE_TERRACOTTA = register("white_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.WHITE_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      ORANGE_TERRACOTTA = register("orange_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.ORANGE_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      MAGENTA_TERRACOTTA = register(
         "magenta_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.MAGENTA_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F))
      );
      LIGHT_BLUE_TERRACOTTA = register(
         "light_blue_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.LIGHT_BLUE_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F))
      );
      YELLOW_TERRACOTTA = register("yellow_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.YELLOW_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      LIME_TERRACOTTA = register("lime_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.LIME_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      PINK_TERRACOTTA = register("pink_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.PINK_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      GRAY_TERRACOTTA = register("gray_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      LIGHT_GRAY_TERRACOTTA = register(
         "light_gray_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.LIGHT_GRAY_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F))
      );
      CYAN_TERRACOTTA = register("cyan_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.CYAN_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      PURPLE_TERRACOTTA = register("purple_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.PURPLE_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      BLUE_TERRACOTTA = register("blue_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.BLUE_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      BROWN_TERRACOTTA = register("brown_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.BROWN_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      GREEN_TERRACOTTA = register("green_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.GREEN_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      RED_TERRACOTTA = register("red_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.RED_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      BLACK_TERRACOTTA = register("black_terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.BLACK_TERRACOTTA).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      WHITE_STAINED_GLASS_PANE = register(
         "white_stained_glass_pane", new 7Т(лЗ.WHITE, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      ORANGE_STAINED_GLASS_PANE = register(
         "orange_stained_glass_pane", new 7Т(лЗ.ORANGE, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      MAGENTA_STAINED_GLASS_PANE = register(
         "magenta_stained_glass_pane", new 7Т(лЗ.MAGENTA, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      LIGHT_BLUE_STAINED_GLASS_PANE = register(
         "light_blue_stained_glass_pane", new 7Т(лЗ.LIGHT_BLUE, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      YELLOW_STAINED_GLASS_PANE = register(
         "yellow_stained_glass_pane", new 7Т(лЗ.YELLOW, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      LIME_STAINED_GLASS_PANE = register(
         "lime_stained_glass_pane", new 7Т(лЗ.LIME, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      PINK_STAINED_GLASS_PANE = register(
         "pink_stained_glass_pane", new 7Т(лЗ.PINK, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      GRAY_STAINED_GLASS_PANE = register(
         "gray_stained_glass_pane", new 7Т(лЗ.GRAY, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      LIGHT_GRAY_STAINED_GLASS_PANE = register(
         "light_gray_stained_glass_pane", new 7Т(лЗ.LIGHT_GRAY, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      CYAN_STAINED_GLASS_PANE = register(
         "cyan_stained_glass_pane", new 7Т(лЗ.CYAN, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      PURPLE_STAINED_GLASS_PANE = register(
         "purple_stained_glass_pane", new 7Т(лЗ.PURPLE, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      BLUE_STAINED_GLASS_PANE = register(
         "blue_stained_glass_pane", new 7Т(лЗ.BLUE, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      BROWN_STAINED_GLASS_PANE = register(
         "brown_stained_glass_pane", new 7Т(лЗ.BROWN, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      GREEN_STAINED_GLASS_PANE = register(
         "green_stained_glass_pane", new 7Т(лЗ.GREEN, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      RED_STAINED_GLASS_PANE = register("red_stained_glass_pane", new 7Т(лЗ.RED, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid()));
      BLACK_STAINED_GLASS_PANE = register(
         "black_stained_glass_pane", new 7Т(лЗ.BLACK, щя$ф.create(щЩ.GLASS).hardnessAndResistance(0.3F).sound(诶ш.GLASS).notSolid())
      );
      ACACIA_STAIRS = register("acacia_stairs", new у1(ACACIA_PLANKS.getDefaultState(), щя$ф.from(ACACIA_PLANKS)));
      DARK_OAK_STAIRS = register("dark_oak_stairs", new у1(DARK_OAK_PLANKS.getDefaultState(), щя$ф.from(DARK_OAK_PLANKS)));
      SLIME_BLOCK = register("slime_block", new УП(щя$ф.create(щЩ.CLAY, Чг.GRASS).slipperiness(0.8F).sound(诶ш.SLIME).notSolid()));
      BARRIER = register(
         "barrier", new 8Ь(щя$ф.create(щЩ.BARRIER).hardnessAndResistance(-1.0F, 3600000.8F).noDrops().notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      IRON_TRAPDOOR = register(
         "iron_trapdoor",
         new 诶l(щя$ф.create(щЩ.IRON).setRequiresTool().hardnessAndResistance(5.0F).sound(诶ш.METAL).notSolid().setAllowsSpawn(Рщ::neverAllowSpawn))
      );
      PRISMARINE = register("prismarine", new Лм(щя$ф.create(щЩ.ROCK, Чг.CYAN).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      PRISMARINE_BRICKS = register("prismarine_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.DIAMOND).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DARK_PRISMARINE = register("dark_prismarine", new Лм(щя$ф.create(щЩ.ROCK, Чг.DIAMOND).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      PRISMARINE_STAIRS = register("prismarine_stairs", new у1(PRISMARINE.getDefaultState(), щя$ф.from(PRISMARINE)));
      PRISMARINE_BRICK_STAIRS = register("prismarine_brick_stairs", new у1(PRISMARINE_BRICKS.getDefaultState(), щя$ф.from(PRISMARINE_BRICKS)));
      DARK_PRISMARINE_STAIRS = register("dark_prismarine_stairs", new у1(DARK_PRISMARINE.getDefaultState(), щя$ф.from(DARK_PRISMARINE)));
      PRISMARINE_SLAB = register("prismarine_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.CYAN).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      PRISMARINE_BRICK_SLAB = register("prismarine_brick_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.DIAMOND).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DARK_PRISMARINE_SLAB = register("dark_prismarine_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.DIAMOND).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      SEA_LANTERN = register("sea_lantern", new Лм(щя$ф.create(щЩ.GLASS, Чг.QUARTZ).hardnessAndResistance(0.3F).sound(诶ш.GLASS).setLightLevel(var0 -> 15)));
      HAY_BLOCK = register("hay_block", new эг(щя$ф.create(щЩ.ORGANIC, Чг.YELLOW).hardnessAndResistance(0.5F).sound(诶ш.PLANT)));
      WHITE_CARPET = register("white_carpet", new кЙ(лЗ.WHITE, щя$ф.create(щЩ.CARPET, Чг.SNOW).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      ORANGE_CARPET = register("orange_carpet", new кЙ(лЗ.ORANGE, щя$ф.create(щЩ.CARPET, Чг.ADOBE).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      MAGENTA_CARPET = register("magenta_carpet", new кЙ(лЗ.MAGENTA, щя$ф.create(щЩ.CARPET, Чг.MAGENTA).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      LIGHT_BLUE_CARPET = register(
         "light_blue_carpet", new кЙ(лЗ.LIGHT_BLUE, щя$ф.create(щЩ.CARPET, Чг.LIGHT_BLUE).hardnessAndResistance(0.1F).sound(诶ш.CLOTH))
      );
      YELLOW_CARPET = register("yellow_carpet", new кЙ(лЗ.YELLOW, щя$ф.create(щЩ.CARPET, Чг.YELLOW).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      LIME_CARPET = register("lime_carpet", new кЙ(лЗ.LIME, щя$ф.create(щЩ.CARPET, Чг.LIME).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      PINK_CARPET = register("pink_carpet", new кЙ(лЗ.PINK, щя$ф.create(щЩ.CARPET, Чг.PINK).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      GRAY_CARPET = register("gray_carpet", new кЙ(лЗ.GRAY, щя$ф.create(щЩ.CARPET, Чг.GRAY).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      LIGHT_GRAY_CARPET = register(
         "light_gray_carpet", new кЙ(лЗ.LIGHT_GRAY, щя$ф.create(щЩ.CARPET, Чг.LIGHT_GRAY).hardnessAndResistance(0.1F).sound(诶ш.CLOTH))
      );
      CYAN_CARPET = register("cyan_carpet", new кЙ(лЗ.CYAN, щя$ф.create(щЩ.CARPET, Чг.CYAN).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      PURPLE_CARPET = register("purple_carpet", new кЙ(лЗ.PURPLE, щя$ф.create(щЩ.CARPET, Чг.PURPLE).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      BLUE_CARPET = register("blue_carpet", new кЙ(лЗ.BLUE, щя$ф.create(щЩ.CARPET, Чг.BLUE).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      BROWN_CARPET = register("brown_carpet", new кЙ(лЗ.BROWN, щя$ф.create(щЩ.CARPET, Чг.BROWN).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      GREEN_CARPET = register("green_carpet", new кЙ(лЗ.GREEN, щя$ф.create(щЩ.CARPET, Чг.GREEN).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      RED_CARPET = register("red_carpet", new кЙ(лЗ.RED, щя$ф.create(щЩ.CARPET, Чг.RED).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      BLACK_CARPET = register("black_carpet", new кЙ(лЗ.BLACK, щя$ф.create(щЩ.CARPET, Чг.BLACK).hardnessAndResistance(0.1F).sound(诶ш.CLOTH)));
      TERRACOTTA = register("terracotta", new Лм(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(1.25F, 4.2F)));
      COAL_BLOCK = register("coal_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(5.0F, 6.0F)));
      PACKED_ICE = register("packed_ice", new Лм(щя$ф.create(щЩ.PACKED_ICE).slipperiness(0.98F).hardnessAndResistance(0.5F).sound(诶ш.GLASS)));
      SUNFLOWER = register("sunflower", new мб(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      LILAC = register("lilac", new мб(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      ROSE_BUSH = register("rose_bush", new мб(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      PEONY = register("peony", new мб(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      TALL_GRASS = register("tall_grass", new Юх(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      LARGE_FERN = register("large_fern", new Юх(щя$ф.create(щЩ.TALL_PLANTS).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.PLANT)));
      WHITE_BANNER = register("white_banner", new 弟8(лЗ.WHITE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      ORANGE_BANNER = register("orange_banner", new 弟8(лЗ.ORANGE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      MAGENTA_BANNER = register("magenta_banner", new 弟8(лЗ.MAGENTA, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      LIGHT_BLUE_BANNER = register(
         "light_blue_banner", new 弟8(лЗ.LIGHT_BLUE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD))
      );
      YELLOW_BANNER = register("yellow_banner", new 弟8(лЗ.YELLOW, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      LIME_BANNER = register("lime_banner", new 弟8(лЗ.LIME, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      PINK_BANNER = register("pink_banner", new 弟8(лЗ.PINK, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      GRAY_BANNER = register("gray_banner", new 弟8(лЗ.GRAY, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      LIGHT_GRAY_BANNER = register(
         "light_gray_banner", new 弟8(лЗ.LIGHT_GRAY, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD))
      );
      CYAN_BANNER = register("cyan_banner", new 弟8(лЗ.CYAN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      PURPLE_BANNER = register("purple_banner", new 弟8(лЗ.PURPLE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      BLUE_BANNER = register("blue_banner", new 弟8(лЗ.BLUE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      BROWN_BANNER = register("brown_banner", new 弟8(лЗ.BROWN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      GREEN_BANNER = register("green_banner", new 弟8(лЗ.GREEN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      RED_BANNER = register("red_banner", new 弟8(лЗ.RED, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      BLACK_BANNER = register("black_banner", new 弟8(лЗ.BLACK, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD)));
      WHITE_WALL_BANNER = register(
         "white_wall_banner", new 6л(лЗ.WHITE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(WHITE_BANNER))
      );
      ORANGE_WALL_BANNER = register(
         "orange_wall_banner",
         new 6л(лЗ.ORANGE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(ORANGE_BANNER))
      );
      MAGENTA_WALL_BANNER = register(
         "magenta_wall_banner",
         new 6л(лЗ.MAGENTA, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(MAGENTA_BANNER))
      );
      LIGHT_BLUE_WALL_BANNER = register(
         "light_blue_wall_banner",
         new 6л(лЗ.LIGHT_BLUE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(LIGHT_BLUE_BANNER))
      );
      YELLOW_WALL_BANNER = register(
         "yellow_wall_banner",
         new 6л(лЗ.YELLOW, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(YELLOW_BANNER))
      );
      LIME_WALL_BANNER = register(
         "lime_wall_banner", new 6л(лЗ.LIME, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(LIME_BANNER))
      );
      PINK_WALL_BANNER = register(
         "pink_wall_banner", new 6л(лЗ.PINK, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(PINK_BANNER))
      );
      GRAY_WALL_BANNER = register(
         "gray_wall_banner", new 6л(лЗ.GRAY, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(GRAY_BANNER))
      );
      LIGHT_GRAY_WALL_BANNER = register(
         "light_gray_wall_banner",
         new 6л(лЗ.LIGHT_GRAY, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(LIGHT_GRAY_BANNER))
      );
      CYAN_WALL_BANNER = register(
         "cyan_wall_banner", new 6л(лЗ.CYAN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(CYAN_BANNER))
      );
      PURPLE_WALL_BANNER = register(
         "purple_wall_banner",
         new 6л(лЗ.PURPLE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(PURPLE_BANNER))
      );
      BLUE_WALL_BANNER = register(
         "blue_wall_banner", new 6л(лЗ.BLUE, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(BLUE_BANNER))
      );
      BROWN_WALL_BANNER = register(
         "brown_wall_banner", new 6л(лЗ.BROWN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(BROWN_BANNER))
      );
      GREEN_WALL_BANNER = register(
         "green_wall_banner", new 6л(лЗ.GREEN, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(GREEN_BANNER))
      );
      RED_WALL_BANNER = register(
         "red_wall_banner", new 6л(лЗ.RED, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(RED_BANNER))
      );
      BLACK_WALL_BANNER = register(
         "black_wall_banner", new 6л(лЗ.BLACK, щя$ф.create(щЩ.WOOD).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD).lootFrom(BLACK_BANNER))
      );
      RED_SANDSTONE = register("red_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(0.8F)));
      CHISELED_RED_SANDSTONE = register("chiseled_red_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(0.8F)));
      CUT_RED_SANDSTONE = register("cut_red_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(0.8F)));
      RED_SANDSTONE_STAIRS = register("red_sandstone_stairs", new у1(RED_SANDSTONE.getDefaultState(), щя$ф.from(RED_SANDSTONE)));
      OAK_SLAB = register("oak_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.WOOD).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      SPRUCE_SLAB = register("spruce_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      BIRCH_SLAB = register("birch_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.SAND).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      JUNGLE_SLAB = register("jungle_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.DIRT).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      ACACIA_SLAB = register("acacia_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.ADOBE).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      DARK_OAK_SLAB = register("dark_oak_slab", new ЮЧ(щя$ф.create(щЩ.WOOD, Чг.BROWN).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      STONE_SLAB = register("stone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SMOOTH_STONE_SLAB = register("smooth_stone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SANDSTONE_SLAB = register("sandstone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      CUT_SANDSTONE_SLAB = register("cut_sandstone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      PETRIFIED_OAK_SLAB = register("petrified_oak_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.WOOD).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      COBBLESTONE_SLAB = register("cobblestone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      BRICK_SLAB = register("brick_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.RED).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      STONE_BRICK_SLAB = register("stone_brick_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      NETHER_BRICK_SLAB = register(
         "nether_brick_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      QUARTZ_SLAB = register("quartz_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      RED_SANDSTONE_SLAB = register("red_sandstone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      CUT_RED_SANDSTONE_SLAB = register("cut_red_sandstone_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      PURPUR_SLAB = register("purpur_slab", new ЮЧ(щя$ф.create(щЩ.ROCK, Чг.MAGENTA).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SMOOTH_STONE = register("smooth_stone", new Лм(щя$ф.create(щЩ.ROCK, Чг.STONE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SMOOTH_SANDSTONE = register("smooth_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SMOOTH_QUARTZ = register("smooth_quartz", new Лм(щя$ф.create(щЩ.ROCK, Чг.QUARTZ).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SMOOTH_RED_SANDSTONE = register("smooth_red_sandstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.ADOBE).setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
      SPRUCE_FENCE_GATE = register(
         "spruce_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, SPRUCE_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      BIRCH_FENCE_GATE = register(
         "birch_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, BIRCH_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      JUNGLE_FENCE_GATE = register(
         "jungle_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, JUNGLE_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      ACACIA_FENCE_GATE = register(
         "acacia_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, ACACIA_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      DARK_OAK_FENCE_GATE = register(
         "dark_oak_fence_gate", new ОГ(щя$ф.create(щЩ.WOOD, DARK_OAK_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      SPRUCE_FENCE = register("spruce_fence", new ХХ(щя$ф.create(щЩ.WOOD, SPRUCE_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      BIRCH_FENCE = register("birch_fence", new ХХ(щя$ф.create(щЩ.WOOD, BIRCH_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      JUNGLE_FENCE = register("jungle_fence", new ХХ(щя$ф.create(щЩ.WOOD, JUNGLE_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      ACACIA_FENCE = register("acacia_fence", new ХХ(щя$ф.create(щЩ.WOOD, ACACIA_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      DARK_OAK_FENCE = register(
         "dark_oak_fence", new ХХ(щя$ф.create(щЩ.WOOD, DARK_OAK_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      SPRUCE_DOOR = register(
         "spruce_door", new Г必(щя$ф.create(щЩ.WOOD, SPRUCE_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      BIRCH_DOOR = register("birch_door", new Г必(щя$ф.create(щЩ.WOOD, BIRCH_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid()));
      JUNGLE_DOOR = register(
         "jungle_door", new Г必(щя$ф.create(щЩ.WOOD, JUNGLE_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      ACACIA_DOOR = register(
         "acacia_door", new Г必(щя$ф.create(щЩ.WOOD, ACACIA_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      DARK_OAK_DOOR = register(
         "dark_oak_door", new Г必(щя$ф.create(щЩ.WOOD, DARK_OAK_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      END_ROD = register("end_rod", new 0西(щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().setLightLevel(var0 -> 14).sound(诶ш.WOOD).notSolid()));
      CHORUS_PLANT = register("chorus_plant", new чъ(щя$ф.create(щЩ.PLANTS, Чг.PURPLE).hardnessAndResistance(0.4F).sound(诶ш.WOOD).notSolid()));
      CHORUS_FLOWER = register(
         "chorus_flower", new Иэ((чъ)CHORUS_PLANT, щя$ф.create(щЩ.PLANTS, Чг.PURPLE).tickRandomly().hardnessAndResistance(0.4F).sound(诶ш.WOOD).notSolid())
      );
      PURPUR_BLOCK = register("purpur_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.MAGENTA).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      PURPUR_PILLAR = register("purpur_pillar", new ЬВ(щя$ф.create(щЩ.ROCK, Чг.MAGENTA).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      PURPUR_STAIRS = register("purpur_stairs", new у1(PURPUR_BLOCK.getDefaultState(), щя$ф.from(PURPUR_BLOCK)));
      END_STONE_BRICKS = register("end_stone_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(3.0F, 9.0F)));
      BEETROOTS = register("beetroots", new О弟(щя$ф.create(щЩ.PLANTS).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.CROP)));
      GRASS_PATH = register(
         "grass_path",
         new 06(
            щя$ф.create(щЩ.EARTH).hardnessAndResistance(0.65F).sound(诶ш.PLANT).setBlocksVision(Рщ::needsPostProcessing).setSuffocates(Рщ::needsPostProcessing)
         )
      );
      END_GATEWAY = register(
         "end_gateway",
         new _П(щя$ф.create(щЩ.PORTAL, Чг.BLACK).doesNotBlockMovement().setLightLevel(var0 -> 15).hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      REPEATING_COMMAND_BLOCK = register(
         "repeating_command_block", new ЗМ(щя$ф.create(щЩ.IRON, Чг.PURPLE).setRequiresTool().hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      CHAIN_COMMAND_BLOCK = register(
         "chain_command_block", new ЗМ(щя$ф.create(щЩ.IRON, Чг.GREEN).setRequiresTool().hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      FROSTED_ICE = register(
         "frosted_ice",
         new Пп(
            щя$ф.create(щЩ.ICE)
               .slipperiness(0.98F)
               .tickRandomly()
               .hardnessAndResistance(0.5F)
               .sound(诶ш.GLASS)
               .notSolid()
               .setAllowsSpawn((var0, var1x, var2x, var3x) -> var3x == 1Х.POLAR_BEAR)
         )
      );
      MAGMA_BLOCK = register(
         "magma_block",
         new 诶弟(
            щя$ф.create(щЩ.ROCK, Чг.NETHERRACK)
               .setRequiresTool()
               .setLightLevel(var0 -> 3)
               .tickRandomly()
               .hardnessAndResistance(0.5F)
               .setAllowsSpawn((var0, var1x, var2x, var3x) -> var3x.isImmuneToFire())
               .setNeedsPostProcessing(Рщ::needsPostProcessing)
               .setEmmisiveRendering(Рщ::needsPostProcessing)
         )
      );
      NETHER_WART_BLOCK = register("nether_wart_block", new Лм(щя$ф.create(щЩ.ORGANIC, Чг.RED).hardnessAndResistance(1.0F).sound(诶ш.WART)));
      RED_NETHER_BRICKS = register(
         "red_nether_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      BONE_BLOCK = register("bone_block", new ЬВ(щя$ф.create(щЩ.ROCK, Чг.SAND).setRequiresTool().hardnessAndResistance(2.0F).sound(诶ш.BONE)));
      STRUCTURE_VOID = register("structure_void", new ЙЫ(щя$ф.create(щЩ.STRUCTURE_VOID).doesNotBlockMovement().noDrops()));
      OBSERVER = register("observer", new 4в(щя$ф.create(щЩ.ROCK).hardnessAndResistance(3.0F).setRequiresTool().setOpaque(Рщ::isntSolid)));
      SHULKER_BOX = register("shulker_box", createShulkerBoxFromColorAndProperties((лЗ)null, щя$ф.create(щЩ.SHULKER)));
      WHITE_SHULKER_BOX = register("white_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.WHITE, щя$ф.create(щЩ.SHULKER, Чг.SNOW)));
      ORANGE_SHULKER_BOX = register("orange_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.ORANGE, щя$ф.create(щЩ.SHULKER, Чг.ADOBE)));
      MAGENTA_SHULKER_BOX = register("magenta_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.MAGENTA, щя$ф.create(щЩ.SHULKER, Чг.MAGENTA)));
      LIGHT_BLUE_SHULKER_BOX = register("light_blue_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.LIGHT_BLUE, щя$ф.create(щЩ.SHULKER, Чг.LIGHT_BLUE)));
      YELLOW_SHULKER_BOX = register("yellow_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.YELLOW, щя$ф.create(щЩ.SHULKER, Чг.YELLOW)));
      LIME_SHULKER_BOX = register("lime_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.LIME, щя$ф.create(щЩ.SHULKER, Чг.LIME)));
      PINK_SHULKER_BOX = register("pink_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.PINK, щя$ф.create(щЩ.SHULKER, Чг.PINK)));
      GRAY_SHULKER_BOX = register("gray_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.GRAY, щя$ф.create(щЩ.SHULKER, Чг.GRAY)));
      LIGHT_GRAY_SHULKER_BOX = register("light_gray_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.LIGHT_GRAY, щя$ф.create(щЩ.SHULKER, Чг.LIGHT_GRAY)));
      CYAN_SHULKER_BOX = register("cyan_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.CYAN, щя$ф.create(щЩ.SHULKER, Чг.CYAN)));
      PURPLE_SHULKER_BOX = register("purple_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.PURPLE, щя$ф.create(щЩ.SHULKER, Чг.PURPLE_TERRACOTTA)));
      BLUE_SHULKER_BOX = register("blue_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.BLUE, щя$ф.create(щЩ.SHULKER, Чг.BLUE)));
      BROWN_SHULKER_BOX = register("brown_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.BROWN, щя$ф.create(щЩ.SHULKER, Чг.BROWN)));
      GREEN_SHULKER_BOX = register("green_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.GREEN, щя$ф.create(щЩ.SHULKER, Чг.GREEN)));
      RED_SHULKER_BOX = register("red_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.RED, щя$ф.create(щЩ.SHULKER, Чг.RED)));
      BLACK_SHULKER_BOX = register("black_shulker_box", createShulkerBoxFromColorAndProperties(лЗ.BLACK, щя$ф.create(щЩ.SHULKER, Чг.BLACK)));
      WHITE_GLAZED_TERRACOTTA = register("white_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.WHITE).setRequiresTool().hardnessAndResistance(1.4F)));
      ORANGE_GLAZED_TERRACOTTA = register("orange_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.ORANGE).setRequiresTool().hardnessAndResistance(1.4F)));
      MAGENTA_GLAZED_TERRACOTTA = register("magenta_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.MAGENTA).setRequiresTool().hardnessAndResistance(1.4F)));
      LIGHT_BLUE_GLAZED_TERRACOTTA = register(
         "light_blue_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.LIGHT_BLUE).setRequiresTool().hardnessAndResistance(1.4F))
      );
      YELLOW_GLAZED_TERRACOTTA = register("yellow_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.YELLOW).setRequiresTool().hardnessAndResistance(1.4F)));
      LIME_GLAZED_TERRACOTTA = register("lime_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.LIME).setRequiresTool().hardnessAndResistance(1.4F)));
      PINK_GLAZED_TERRACOTTA = register("pink_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.PINK).setRequiresTool().hardnessAndResistance(1.4F)));
      GRAY_GLAZED_TERRACOTTA = register("gray_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.GRAY).setRequiresTool().hardnessAndResistance(1.4F)));
      LIGHT_GRAY_GLAZED_TERRACOTTA = register(
         "light_gray_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.LIGHT_GRAY).setRequiresTool().hardnessAndResistance(1.4F))
      );
      CYAN_GLAZED_TERRACOTTA = register("cyan_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.CYAN).setRequiresTool().hardnessAndResistance(1.4F)));
      PURPLE_GLAZED_TERRACOTTA = register("purple_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.PURPLE).setRequiresTool().hardnessAndResistance(1.4F)));
      BLUE_GLAZED_TERRACOTTA = register("blue_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.BLUE).setRequiresTool().hardnessAndResistance(1.4F)));
      BROWN_GLAZED_TERRACOTTA = register("brown_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.BROWN).setRequiresTool().hardnessAndResistance(1.4F)));
      GREEN_GLAZED_TERRACOTTA = register("green_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.GREEN).setRequiresTool().hardnessAndResistance(1.4F)));
      RED_GLAZED_TERRACOTTA = register("red_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.RED).setRequiresTool().hardnessAndResistance(1.4F)));
      BLACK_GLAZED_TERRACOTTA = register("black_glazed_terracotta", new _м(щя$ф.create(щЩ.ROCK, лЗ.BLACK).setRequiresTool().hardnessAndResistance(1.4F)));
      WHITE_CONCRETE = register("white_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.WHITE).setRequiresTool().hardnessAndResistance(1.8F)));
      ORANGE_CONCRETE = register("orange_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.ORANGE).setRequiresTool().hardnessAndResistance(1.8F)));
      MAGENTA_CONCRETE = register("magenta_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.MAGENTA).setRequiresTool().hardnessAndResistance(1.8F)));
      LIGHT_BLUE_CONCRETE = register("light_blue_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.LIGHT_BLUE).setRequiresTool().hardnessAndResistance(1.8F)));
      YELLOW_CONCRETE = register("yellow_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.YELLOW).setRequiresTool().hardnessAndResistance(1.8F)));
      LIME_CONCRETE = register("lime_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.LIME).setRequiresTool().hardnessAndResistance(1.8F)));
      PINK_CONCRETE = register("pink_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.PINK).setRequiresTool().hardnessAndResistance(1.8F)));
      GRAY_CONCRETE = register("gray_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.GRAY).setRequiresTool().hardnessAndResistance(1.8F)));
      LIGHT_GRAY_CONCRETE = register("light_gray_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.LIGHT_GRAY).setRequiresTool().hardnessAndResistance(1.8F)));
      CYAN_CONCRETE = register("cyan_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.CYAN).setRequiresTool().hardnessAndResistance(1.8F)));
      PURPLE_CONCRETE = register("purple_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.PURPLE).setRequiresTool().hardnessAndResistance(1.8F)));
      BLUE_CONCRETE = register("blue_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.BLUE).setRequiresTool().hardnessAndResistance(1.8F)));
      BROWN_CONCRETE = register("brown_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.BROWN).setRequiresTool().hardnessAndResistance(1.8F)));
      GREEN_CONCRETE = register("green_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.GREEN).setRequiresTool().hardnessAndResistance(1.8F)));
      RED_CONCRETE = register("red_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.RED).setRequiresTool().hardnessAndResistance(1.8F)));
      BLACK_CONCRETE = register("black_concrete", new Лм(щя$ф.create(щЩ.ROCK, лЗ.BLACK).setRequiresTool().hardnessAndResistance(1.8F)));
      WHITE_CONCRETE_POWDER = register(
         "white_concrete_powder", new Лх(WHITE_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.WHITE).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      ORANGE_CONCRETE_POWDER = register(
         "orange_concrete_powder", new Лх(ORANGE_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.ORANGE).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      MAGENTA_CONCRETE_POWDER = register(
         "magenta_concrete_powder", new Лх(MAGENTA_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.MAGENTA).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      LIGHT_BLUE_CONCRETE_POWDER = register(
         "light_blue_concrete_powder", new Лх(LIGHT_BLUE_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.LIGHT_BLUE).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      YELLOW_CONCRETE_POWDER = register(
         "yellow_concrete_powder", new Лх(YELLOW_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.YELLOW).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      LIME_CONCRETE_POWDER = register("lime_concrete_powder", new Лх(LIME_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.LIME).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      PINK_CONCRETE_POWDER = register("pink_concrete_powder", new Лх(PINK_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.PINK).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      GRAY_CONCRETE_POWDER = register("gray_concrete_powder", new Лх(GRAY_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.GRAY).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      LIGHT_GRAY_CONCRETE_POWDER = register(
         "light_gray_concrete_powder", new Лх(LIGHT_GRAY_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.LIGHT_GRAY).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      CYAN_CONCRETE_POWDER = register("cyan_concrete_powder", new Лх(CYAN_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.CYAN).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      PURPLE_CONCRETE_POWDER = register(
         "purple_concrete_powder", new Лх(PURPLE_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.PURPLE).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      BLUE_CONCRETE_POWDER = register("blue_concrete_powder", new Лх(BLUE_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.BLUE).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      BROWN_CONCRETE_POWDER = register(
         "brown_concrete_powder", new Лх(BROWN_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.BROWN).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      GREEN_CONCRETE_POWDER = register(
         "green_concrete_powder", new Лх(GREEN_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.GREEN).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      RED_CONCRETE_POWDER = register("red_concrete_powder", new Лх(RED_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.RED).hardnessAndResistance(0.5F).sound(诶ш.SAND)));
      BLACK_CONCRETE_POWDER = register(
         "black_concrete_powder", new Лх(BLACK_CONCRETE, щя$ф.create(щЩ.SAND, лЗ.BLACK).hardnessAndResistance(0.5F).sound(诶ш.SAND))
      );
      KELP = register("kelp", new лВ(щя$ф.create(щЩ.OCEAN_PLANT).doesNotBlockMovement().tickRandomly().zeroHardnessAndResistance().sound(诶ш.WET_GRASS)));
      KELP_PLANT = register("kelp_plant", new лг(щя$ф.create(щЩ.OCEAN_PLANT).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS)));
      DRIED_KELP_BLOCK = register("dried_kelp_block", new Лм(щя$ф.create(щЩ.ORGANIC, Чг.GREEN).hardnessAndResistance(0.5F, 2.5F).sound(诶ш.PLANT)));
      TURTLE_EGG = register("turtle_egg", new В弟(щя$ф.create(щЩ.DRAGON_EGG, Чг.SAND).hardnessAndResistance(0.5F).sound(诶ш.METAL).tickRandomly().notSolid()));
      DEAD_TUBE_CORAL_BLOCK = register("dead_tube_coral_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DEAD_BRAIN_CORAL_BLOCK = register("dead_brain_coral_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DEAD_BUBBLE_CORAL_BLOCK = register("dead_bubble_coral_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DEAD_FIRE_CORAL_BLOCK = register("dead_fire_coral_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      DEAD_HORN_CORAL_BLOCK = register("dead_horn_coral_block", new Лм(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      TUBE_CORAL_BLOCK = register(
         "tube_coral_block", new Щэ(DEAD_TUBE_CORAL_BLOCK, щя$ф.create(щЩ.ROCK, Чг.BLUE).setRequiresTool().hardnessAndResistance(1.5F, 6.0F).sound(诶ш.CORAL))
      );
      BRAIN_CORAL_BLOCK = register(
         "brain_coral_block", new Щэ(DEAD_BRAIN_CORAL_BLOCK, щя$ф.create(щЩ.ROCK, Чг.PINK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F).sound(诶ш.CORAL))
      );
      BUBBLE_CORAL_BLOCK = register(
         "bubble_coral_block",
         new Щэ(DEAD_BUBBLE_CORAL_BLOCK, щя$ф.create(щЩ.ROCK, Чг.PURPLE).setRequiresTool().hardnessAndResistance(1.5F, 6.0F).sound(诶ш.CORAL))
      );
      FIRE_CORAL_BLOCK = register(
         "fire_coral_block", new Щэ(DEAD_FIRE_CORAL_BLOCK, щя$ф.create(щЩ.ROCK, Чг.RED).setRequiresTool().hardnessAndResistance(1.5F, 6.0F).sound(诶ш.CORAL))
      );
      HORN_CORAL_BLOCK = register(
         "horn_coral_block", new Щэ(DEAD_HORN_CORAL_BLOCK, щя$ф.create(щЩ.ROCK, Чг.YELLOW).setRequiresTool().hardnessAndResistance(1.5F, 6.0F).sound(诶ш.CORAL))
      );
      DEAD_TUBE_CORAL = register("dead_tube_coral", new тД(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance()));
      DEAD_BRAIN_CORAL = register(
         "dead_brain_coral", new тД(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_BUBBLE_CORAL = register(
         "dead_bubble_coral", new тД(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_FIRE_CORAL = register("dead_fire_coral", new тД(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance()));
      DEAD_HORN_CORAL = register("dead_horn_coral", new тД(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance()));
      TUBE_CORAL = register(
         "tube_coral", new щъ(DEAD_TUBE_CORAL, щя$ф.create(щЩ.OCEAN_PLANT, Чг.BLUE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      BRAIN_CORAL = register(
         "brain_coral", new щъ(DEAD_BRAIN_CORAL, щя$ф.create(щЩ.OCEAN_PLANT, Чг.PINK).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      BUBBLE_CORAL = register(
         "bubble_coral",
         new щъ(DEAD_BUBBLE_CORAL, щя$ф.create(щЩ.OCEAN_PLANT, Чг.PURPLE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      FIRE_CORAL = register(
         "fire_coral", new щъ(DEAD_FIRE_CORAL, щя$ф.create(щЩ.OCEAN_PLANT, Чг.RED).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      HORN_CORAL = register(
         "horn_coral", new щъ(DEAD_HORN_CORAL, щя$ф.create(щЩ.OCEAN_PLANT, Чг.YELLOW).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      DEAD_TUBE_CORAL_FAN = register(
         "dead_tube_coral_fan", new lа(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_BRAIN_CORAL_FAN = register(
         "dead_brain_coral_fan", new lа(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_BUBBLE_CORAL_FAN = register(
         "dead_bubble_coral_fan", new lа(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_FIRE_CORAL_FAN = register(
         "dead_fire_coral_fan", new lа(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      DEAD_HORN_CORAL_FAN = register(
         "dead_horn_coral_fan", new lа(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance())
      );
      TUBE_CORAL_FAN = register(
         "tube_coral_fan",
         new пШ(DEAD_TUBE_CORAL_FAN, щя$ф.create(щЩ.OCEAN_PLANT, Чг.BLUE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      BRAIN_CORAL_FAN = register(
         "brain_coral_fan",
         new пШ(DEAD_BRAIN_CORAL_FAN, щя$ф.create(щЩ.OCEAN_PLANT, Чг.PINK).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      BUBBLE_CORAL_FAN = register(
         "bubble_coral_fan",
         new пШ(DEAD_BUBBLE_CORAL_FAN, щя$ф.create(щЩ.OCEAN_PLANT, Чг.PURPLE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      FIRE_CORAL_FAN = register(
         "fire_coral_fan",
         new пШ(DEAD_FIRE_CORAL_FAN, щя$ф.create(щЩ.OCEAN_PLANT, Чг.RED).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      HORN_CORAL_FAN = register(
         "horn_coral_fan",
         new пШ(DEAD_HORN_CORAL_FAN, щя$ф.create(щЩ.OCEAN_PLANT, Чг.YELLOW).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS))
      );
      DEAD_TUBE_CORAL_WALL_FAN = register(
         "dead_tube_coral_wall_fan",
         new еЭ(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance().lootFrom(DEAD_TUBE_CORAL_FAN))
      );
      DEAD_BRAIN_CORAL_WALL_FAN = register(
         "dead_brain_coral_wall_fan",
         new еЭ(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance().lootFrom(DEAD_BRAIN_CORAL_FAN))
      );
      DEAD_BUBBLE_CORAL_WALL_FAN = register(
         "dead_bubble_coral_wall_fan",
         new еЭ(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance().lootFrom(DEAD_BUBBLE_CORAL_FAN))
      );
      DEAD_FIRE_CORAL_WALL_FAN = register(
         "dead_fire_coral_wall_fan",
         new еЭ(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance().lootFrom(DEAD_FIRE_CORAL_FAN))
      );
      DEAD_HORN_CORAL_WALL_FAN = register(
         "dead_horn_coral_wall_fan",
         new еЭ(щя$ф.create(щЩ.ROCK, Чг.GRAY).setRequiresTool().doesNotBlockMovement().zeroHardnessAndResistance().lootFrom(DEAD_HORN_CORAL_FAN))
      );
      TUBE_CORAL_WALL_FAN = register(
         "tube_coral_wall_fan",
         new 8н(
            DEAD_TUBE_CORAL_WALL_FAN,
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.BLUE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS).lootFrom(TUBE_CORAL_FAN)
         )
      );
      BRAIN_CORAL_WALL_FAN = register(
         "brain_coral_wall_fan",
         new 8н(
            DEAD_BRAIN_CORAL_WALL_FAN,
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.PINK).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS).lootFrom(BRAIN_CORAL_FAN)
         )
      );
      BUBBLE_CORAL_WALL_FAN = register(
         "bubble_coral_wall_fan",
         new 8н(
            DEAD_BUBBLE_CORAL_WALL_FAN,
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.PURPLE).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS).lootFrom(BUBBLE_CORAL_FAN)
         )
      );
      FIRE_CORAL_WALL_FAN = register(
         "fire_coral_wall_fan",
         new 8н(
            DEAD_FIRE_CORAL_WALL_FAN,
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.RED).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS).lootFrom(FIRE_CORAL_FAN)
         )
      );
      HORN_CORAL_WALL_FAN = register(
         "horn_coral_wall_fan",
         new 8н(
            DEAD_HORN_CORAL_WALL_FAN,
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.YELLOW).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.WET_GRASS).lootFrom(HORN_CORAL_FAN)
         )
      );
      SEA_PICKLE = register(
         "sea_pickle",
         new г6(
            щя$ф.create(щЩ.OCEAN_PLANT, Чг.GREEN)
               .setLightLevel(var0 -> г6.isInBadEnvironment(var0) ? 0 : 3 + 3 * (Integer)var0.get(г6.PICKLES))
               .sound(诶ш.SLIME)
               .notSolid()
         )
      );
      BLUE_ICE = register("blue_ice", new зъ(щя$ф.create(щЩ.PACKED_ICE).hardnessAndResistance(2.8F).slipperiness(0.989F).sound(诶ш.GLASS)));
      CONDUIT = register("conduit", new йЭ(щя$ф.create(щЩ.GLASS, Чг.DIAMOND).hardnessAndResistance(3.0F).setLightLevel(var0 -> 15).notSolid()));
      BAMBOO_SAPLING = register(
         "bamboo_sapling",
         new АШ(
            щя$ф.create(щЩ.BAMBOO_SAPLING)
               .tickRandomly()
               .zeroHardnessAndResistance()
               .doesNotBlockMovement()
               .hardnessAndResistance(1.0F)
               .sound(诶ш.BAMBOO_SAPLING)
         )
      );
      BAMBOO = register(
         "bamboo",
         new Кь(щя$ф.create(щЩ.BAMBOO, Чг.FOLIAGE).tickRandomly().zeroHardnessAndResistance().hardnessAndResistance(1.0F).sound(诶ш.BAMBOO).notSolid())
      );
      POTTED_BAMBOO = register("potted_bamboo", new ЛЦ(BAMBOO, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      VOID_AIR = register("void_air", new нь(щя$ф.create(щЩ.AIR).doesNotBlockMovement().noDrops().setAir()));
      CAVE_AIR = register("cave_air", new нь(щя$ф.create(щЩ.AIR).doesNotBlockMovement().noDrops().setAir()));
      BUBBLE_COLUMN = register("bubble_column", new Гю(щя$ф.create(щЩ.BUBBLE_COLUMN).doesNotBlockMovement().noDrops()));
      POLISHED_GRANITE_STAIRS = register("polished_granite_stairs", new у1(POLISHED_GRANITE.getDefaultState(), щя$ф.from(POLISHED_GRANITE)));
      SMOOTH_RED_SANDSTONE_STAIRS = register("smooth_red_sandstone_stairs", new у1(SMOOTH_RED_SANDSTONE.getDefaultState(), щя$ф.from(SMOOTH_RED_SANDSTONE)));
      MOSSY_STONE_BRICK_STAIRS = register("mossy_stone_brick_stairs", new у1(MOSSY_STONE_BRICKS.getDefaultState(), щя$ф.from(MOSSY_STONE_BRICKS)));
      POLISHED_DIORITE_STAIRS = register("polished_diorite_stairs", new у1(POLISHED_DIORITE.getDefaultState(), щя$ф.from(POLISHED_DIORITE)));
      MOSSY_COBBLESTONE_STAIRS = register("mossy_cobblestone_stairs", new у1(MOSSY_COBBLESTONE.getDefaultState(), щя$ф.from(MOSSY_COBBLESTONE)));
      END_STONE_BRICK_STAIRS = register("end_stone_brick_stairs", new у1(END_STONE_BRICKS.getDefaultState(), щя$ф.from(END_STONE_BRICKS)));
      STONE_STAIRS = register("stone_stairs", new у1(STONE.getDefaultState(), щя$ф.from(STONE)));
      SMOOTH_SANDSTONE_STAIRS = register("smooth_sandstone_stairs", new у1(SMOOTH_SANDSTONE.getDefaultState(), щя$ф.from(SMOOTH_SANDSTONE)));
      SMOOTH_QUARTZ_STAIRS = register("smooth_quartz_stairs", new у1(SMOOTH_QUARTZ.getDefaultState(), щя$ф.from(SMOOTH_QUARTZ)));
      GRANITE_STAIRS = register("granite_stairs", new у1(GRANITE.getDefaultState(), щя$ф.from(GRANITE)));
      ANDESITE_STAIRS = register("andesite_stairs", new у1(ANDESITE.getDefaultState(), щя$ф.from(ANDESITE)));
      RED_NETHER_BRICK_STAIRS = register("red_nether_brick_stairs", new у1(RED_NETHER_BRICKS.getDefaultState(), щя$ф.from(RED_NETHER_BRICKS)));
      POLISHED_ANDESITE_STAIRS = register("polished_andesite_stairs", new у1(POLISHED_ANDESITE.getDefaultState(), щя$ф.from(POLISHED_ANDESITE)));
      DIORITE_STAIRS = register("diorite_stairs", new у1(DIORITE.getDefaultState(), щя$ф.from(DIORITE)));
      POLISHED_GRANITE_SLAB = register("polished_granite_slab", new ЮЧ(щя$ф.from(POLISHED_GRANITE)));
      SMOOTH_RED_SANDSTONE_SLAB = register("smooth_red_sandstone_slab", new ЮЧ(щя$ф.from(SMOOTH_RED_SANDSTONE)));
      MOSSY_STONE_BRICK_SLAB = register("mossy_stone_brick_slab", new ЮЧ(щя$ф.from(MOSSY_STONE_BRICKS)));
      POLISHED_DIORITE_SLAB = register("polished_diorite_slab", new ЮЧ(щя$ф.from(POLISHED_DIORITE)));
      MOSSY_COBBLESTONE_SLAB = register("mossy_cobblestone_slab", new ЮЧ(щя$ф.from(MOSSY_COBBLESTONE)));
      END_STONE_BRICK_SLAB = register("end_stone_brick_slab", new ЮЧ(щя$ф.from(END_STONE_BRICKS)));
      SMOOTH_SANDSTONE_SLAB = register("smooth_sandstone_slab", new ЮЧ(щя$ф.from(SMOOTH_SANDSTONE)));
      SMOOTH_QUARTZ_SLAB = register("smooth_quartz_slab", new ЮЧ(щя$ф.from(SMOOTH_QUARTZ)));
      GRANITE_SLAB = register("granite_slab", new ЮЧ(щя$ф.from(GRANITE)));
      ANDESITE_SLAB = register("andesite_slab", new ЮЧ(щя$ф.from(ANDESITE)));
      RED_NETHER_BRICK_SLAB = register("red_nether_brick_slab", new ЮЧ(щя$ф.from(RED_NETHER_BRICKS)));
      POLISHED_ANDESITE_SLAB = register("polished_andesite_slab", new ЮЧ(щя$ф.from(POLISHED_ANDESITE)));
      DIORITE_SLAB = register("diorite_slab", new ЮЧ(щя$ф.from(DIORITE)));
      BRICK_WALL = register("brick_wall", new 5У(щя$ф.from(BRICKS)));
      PRISMARINE_WALL = register("prismarine_wall", new 5У(щя$ф.from(PRISMARINE)));
      RED_SANDSTONE_WALL = register("red_sandstone_wall", new 5У(щя$ф.from(RED_SANDSTONE)));
      MOSSY_STONE_BRICK_WALL = register("mossy_stone_brick_wall", new 5У(щя$ф.from(MOSSY_STONE_BRICKS)));
      GRANITE_WALL = register("granite_wall", new 5У(щя$ф.from(GRANITE)));
      STONE_BRICK_WALL = register("stone_brick_wall", new 5У(щя$ф.from(STONE_BRICKS)));
      NETHER_BRICK_WALL = register("nether_brick_wall", new 5У(щя$ф.from(NETHER_BRICKS)));
      ANDESITE_WALL = register("andesite_wall", new 5У(щя$ф.from(ANDESITE)));
      RED_NETHER_BRICK_WALL = register("red_nether_brick_wall", new 5У(щя$ф.from(RED_NETHER_BRICKS)));
      SANDSTONE_WALL = register("sandstone_wall", new 5У(щя$ф.from(SANDSTONE)));
      END_STONE_BRICK_WALL = register("end_stone_brick_wall", new 5У(щя$ф.from(END_STONE_BRICKS)));
      DIORITE_WALL = register("diorite_wall", new 5У(щя$ф.from(DIORITE)));
      SCAFFOLDING = register("scaffolding", new э西(щя$ф.create(щЩ.MISCELLANEOUS, Чг.SAND).doesNotBlockMovement().sound(诶ш.SCAFFOLDING).variableOpacity()));
      LOOM = register("loom", new ю2(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      BARREL = register("barrel", new 3и(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      SMOKER = register("smoker", new УЦ(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F).setLightLevel(getLightValueLit(13))));
      BLAST_FURNACE = register("blast_furnace", new Е2(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F).setLightLevel(getLightValueLit(13))));
      CARTOGRAPHY_TABLE = register("cartography_table", new гд(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      FLETCHING_TABLE = register("fletching_table", new 52(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      GRINDSTONE = register("grindstone", new ЕИ(щя$ф.create(щЩ.ANVIL, Чг.IRON).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.STONE)));
      LECTERN = register("lectern", new Нм(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      SMITHING_TABLE = register("smithing_table", new дЛ(щя$ф.create(щЩ.WOOD).hardnessAndResistance(2.5F).sound(诶ш.WOOD)));
      STONECUTTER = register("stonecutter", new гЛ(щя$ф.create(щЩ.ROCK).setRequiresTool().hardnessAndResistance(3.5F)));
      BELL = register("bell", new 诶4(щя$ф.create(щЩ.IRON, Чг.GOLD).setRequiresTool().hardnessAndResistance(5.0F).sound(诶ш.ANVIL)));
      LANTERN = register(
         "lantern", new йм(щя$ф.create(щЩ.IRON).setRequiresTool().hardnessAndResistance(3.5F).sound(诶ш.LANTERN).setLightLevel(var0 -> 15).notSolid())
      );
      SOUL_LANTERN = register(
         "soul_lantern", new йм(щя$ф.create(щЩ.IRON).setRequiresTool().hardnessAndResistance(3.5F).sound(诶ш.LANTERN).setLightLevel(var0 -> 10).notSolid())
      );
      CAMPFIRE = register(
         "campfire",
         new НВ(true, 1, щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F).sound(诶ш.WOOD).setLightLevel(getLightValueLit(15)).notSolid())
      );
      SOUL_CAMPFIRE = register(
         "soul_campfire",
         new НВ(false, 2, щя$ф.create(щЩ.WOOD, Чг.OBSIDIAN).hardnessAndResistance(2.0F).sound(诶ш.WOOD).setLightLevel(getLightValueLit(10)).notSolid())
      );
      SWEET_BERRY_BUSH = register("sweet_berry_bush", new УЖ(щя$ф.create(щЩ.PLANTS).tickRandomly().doesNotBlockMovement().sound(诶ш.SWEET_BERRY_BUSH)));
      WARPED_STEM = register("warped_stem", createRotatableNetherBlock(Чг.WARPED_STEM));
      STRIPPED_WARPED_STEM = register("stripped_warped_stem", createRotatableNetherBlock(Чг.WARPED_STEM));
      WARPED_HYPHAE = register("warped_hyphae", new ЬВ(щя$ф.create(щЩ.NETHER_WOOD, Чг.WARPED_HYPHAE).hardnessAndResistance(2.0F).sound(诶ш.HYPHAE)));
      STRIPPED_WARPED_HYPHAE = register(
         "stripped_warped_hyphae", new ЬВ(щя$ф.create(щЩ.NETHER_WOOD, Чг.WARPED_HYPHAE).hardnessAndResistance(2.0F).sound(诶ш.HYPHAE))
      );
      WARPED_NYLIUM = register(
         "warped_nylium", new 必弟(щя$ф.create(щЩ.ROCK, Чг.WARPED_NYLIUM).setRequiresTool().hardnessAndResistance(0.4F).sound(诶ш.NYLIUM).tickRandomly())
      );
      WARPED_FUNGUS = register(
         "warped_fungus",
         new 3м(щя$ф.create(щЩ.PLANTS, Чг.CYAN).zeroHardnessAndResistance().doesNotBlockMovement().sound(诶ш.FUNGUS), () -> 西С.WARPED_FUNGI_PLANTED)
      );
      WARPED_WART_BLOCK = register("warped_wart_block", new Лм(щя$ф.create(щЩ.ORGANIC, Чг.WARPED_WART).hardnessAndResistance(1.0F).sound(诶ш.WART)));
      WARPED_ROOTS = register("warped_roots", new сЯ(щя$ф.create(щЩ.NETHER_PLANTS, Чг.CYAN).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.ROOT)));
      NETHER_SPROUTS = register(
         "nether_sprouts", new 弟Н(щя$ф.create(щЩ.NETHER_PLANTS, Чг.CYAN).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.NETHER_SPROUT))
      );
      CRIMSON_STEM = register("crimson_stem", createRotatableNetherBlock(Чг.CRIMSON_STEM));
      STRIPPED_CRIMSON_STEM = register("stripped_crimson_stem", createRotatableNetherBlock(Чг.CRIMSON_STEM));
      CRIMSON_HYPHAE = register("crimson_hyphae", new ЬВ(щя$ф.create(щЩ.NETHER_WOOD, Чг.CRIMSON_HYPHAE).hardnessAndResistance(2.0F).sound(诶ш.HYPHAE)));
      STRIPPED_CRIMSON_HYPHAE = register(
         "stripped_crimson_hyphae", new ЬВ(щя$ф.create(щЩ.NETHER_WOOD, Чг.CRIMSON_HYPHAE).hardnessAndResistance(2.0F).sound(诶ш.HYPHAE))
      );
      CRIMSON_NYLIUM = register(
         "crimson_nylium", new 必弟(щя$ф.create(щЩ.ROCK, Чг.CRIMSON_NYLIUM).setRequiresTool().hardnessAndResistance(0.4F).sound(诶ш.NYLIUM).tickRandomly())
      );
      CRIMSON_FUNGUS = register(
         "crimson_fungus",
         new 3м(щя$ф.create(щЩ.PLANTS, Чг.NETHERRACK).zeroHardnessAndResistance().doesNotBlockMovement().sound(诶ш.FUNGUS), () -> 西С.CRIMSON_FUNGI_PLANTED)
      );
      SHROOMLIGHT = register("shroomlight", new Лм(щя$ф.create(щЩ.ORGANIC, Чг.RED).hardnessAndResistance(1.0F).sound(诶ш.SHROOMLIGHT).setLightLevel(var0 -> 15)));
      WEEPING_VINES = register(
         "weeping_vines", new 6В(щя$ф.create(щЩ.PLANTS, Чг.NETHERRACK).tickRandomly().doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.NETHER_VINE))
      );
      WEEPING_VINES_PLANT = register(
         "weeping_vines_plant", new Ъц(щя$ф.create(щЩ.PLANTS, Чг.NETHERRACK).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.NETHER_VINE))
      );
      TWISTING_VINES = register(
         "twisting_vines", new дO(щя$ф.create(щЩ.PLANTS, Чг.CYAN).tickRandomly().doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.NETHER_VINE))
      );
      TWISTING_VINES_PLANT = register(
         "twisting_vines_plant", new _必(щя$ф.create(щЩ.PLANTS, Чг.CYAN).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.NETHER_VINE))
      );
      CRIMSON_ROOTS = register(
         "crimson_roots", new сЯ(щя$ф.create(щЩ.NETHER_PLANTS, Чг.NETHERRACK).doesNotBlockMovement().zeroHardnessAndResistance().sound(诶ш.ROOT))
      );
      CRIMSON_PLANKS = register("crimson_planks", new Лм(щя$ф.create(щЩ.NETHER_WOOD, Чг.CRIMSON_STEM).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      WARPED_PLANKS = register("warped_planks", new Лм(щя$ф.create(щЩ.NETHER_WOOD, Чг.WARPED_STEM).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD)));
      CRIMSON_SLAB = register(
         "crimson_slab", new ЮЧ(щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      WARPED_SLAB = register(
         "warped_slab", new ЮЧ(щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      CRIMSON_PRESSURE_PLATE = register(
         "crimson_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      WARPED_PRESSURE_PLATE = register(
         "warped_pressure_plate",
         new йф(Чь.EVERYTHING, щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD))
      );
      CRIMSON_FENCE = register(
         "crimson_fence", new ХХ(щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      WARPED_FENCE = register(
         "warped_fence", new ХХ(щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      CRIMSON_TRAPDOOR = register(
         "crimson_trapdoor",
         new 诶l(
            щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor())
               .hardnessAndResistance(3.0F)
               .sound(诶ш.WOOD)
               .notSolid()
               .setAllowsSpawn(Рщ::neverAllowSpawn)
         )
      );
      WARPED_TRAPDOOR = register(
         "warped_trapdoor",
         new 诶l(
            щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor())
               .hardnessAndResistance(3.0F)
               .sound(诶ш.WOOD)
               .notSolid()
               .setAllowsSpawn(Рщ::neverAllowSpawn)
         )
      );
      CRIMSON_FENCE_GATE = register(
         "crimson_fence_gate", new ОГ(щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      WARPED_FENCE_GATE = register(
         "warped_fence_gate", new ОГ(щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).hardnessAndResistance(2.0F, 3.0F).sound(诶ш.WOOD))
      );
      CRIMSON_STAIRS = register("crimson_stairs", new у1(CRIMSON_PLANKS.getDefaultState(), щя$ф.from(CRIMSON_PLANKS)));
      WARPED_STAIRS = register("warped_stairs", new у1(WARPED_PLANKS.getDefaultState(), щя$ф.from(WARPED_PLANKS)));
      CRIMSON_BUTTON = register("crimson_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      WARPED_BUTTON = register("warped_button", new ДА(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F).sound(诶ш.WOOD)));
      CRIMSON_DOOR = register(
         "crimson_door", new Г必(щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      WARPED_DOOR = register(
         "warped_door", new Г必(щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).hardnessAndResistance(3.0F).sound(诶ш.WOOD).notSolid())
      );
      CRIMSON_SIGN = register(
         "crimson_sign",
         new цР(щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.CRIMSON)
      );
      WARPED_SIGN = register(
         "warped_sign",
         new цР(щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor()).doesNotBlockMovement().hardnessAndResistance(1.0F).sound(诶ш.WOOD), ЗЪ.WARPED)
      );
      CRIMSON_WALL_SIGN = register(
         "crimson_wall_sign",
         new ПС(
            щя$ф.create(щЩ.NETHER_WOOD, CRIMSON_PLANKS.getMaterialColor())
               .doesNotBlockMovement()
               .hardnessAndResistance(1.0F)
               .sound(诶ш.WOOD)
               .lootFrom(CRIMSON_SIGN),
            ЗЪ.CRIMSON
         )
      );
      WARPED_WALL_SIGN = register(
         "warped_wall_sign",
         new ПС(
            щя$ф.create(щЩ.NETHER_WOOD, WARPED_PLANKS.getMaterialColor())
               .doesNotBlockMovement()
               .hardnessAndResistance(1.0F)
               .sound(诶ш.WOOD)
               .lootFrom(WARPED_SIGN),
            ЗЪ.WARPED
         )
      );
      STRUCTURE_BLOCK = register(
         "structure_block", new 3Ф(щя$ф.create(щЩ.IRON, Чг.LIGHT_GRAY).setRequiresTool().hardnessAndResistance(-1.0F, 3600000.0F).noDrops())
      );
      JIGSAW = register("jigsaw", new т衣(щя$ф.create(щЩ.IRON, Чг.LIGHT_GRAY).setRequiresTool().hardnessAndResistance(-1.0F, 3600000.0F).noDrops()));
      COMPOSTER = register("composter", new 必Я(щя$ф.create(щЩ.WOOD).hardnessAndResistance(0.6F).sound(诶ш.WOOD)));
      TARGET = register("target", new 诶1(щя$ф.create(щЩ.ORGANIC, Чг.QUARTZ).hardnessAndResistance(0.5F).sound(诶ш.PLANT)));
      BEE_NEST = register("bee_nest", new 0I(щя$ф.create(щЩ.WOOD, Чг.YELLOW).hardnessAndResistance(0.3F).sound(诶ш.WOOD)));
      BEEHIVE = register("beehive", new 0I(щя$ф.create(щЩ.WOOD).hardnessAndResistance(0.6F).sound(诶ш.WOOD)));
      HONEY_BLOCK = register("honey_block", new ыЛ(щя$ф.create(щЩ.CLAY, Чг.ADOBE).speedFactor(0.4F).jumpFactor(0.5F).notSolid().sound(诶ш.HONEY)));
      HONEYCOMB_BLOCK = register("honeycomb_block", new Лм(щя$ф.create(щЩ.CLAY, Чг.ADOBE).hardnessAndResistance(0.6F).sound(诶ш.CORAL)));
      NETHERITE_BLOCK = register(
         "netherite_block", new Лм(щя$ф.create(щЩ.IRON, Чг.BLACK).setRequiresTool().hardnessAndResistance(50.0F, 1200.0F).sound(诶ш.NETHERITE))
      );
      ANCIENT_DEBRIS = register(
         "ancient_debris", new Лм(щя$ф.create(щЩ.IRON, Чг.BLACK).setRequiresTool().hardnessAndResistance(30.0F, 1200.0F).sound(诶ш.ANCIENT_DEBRIS))
      );
      CRYING_OBSIDIAN = register(
         "crying_obsidian", new ян(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(50.0F, 1200.0F).setLightLevel(var0 -> 10))
      );
      RESPAWN_ANCHOR = register(
         "respawn_anchor",
         new БН(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(50.0F, 1200.0F).setLightLevel(var0 -> БН.getChargeScale(var0, 15)))
      );
      POTTED_CRIMSON_FUNGUS = register("potted_crimson_fungus", new ЛЦ(CRIMSON_FUNGUS, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_WARPED_FUNGUS = register("potted_warped_fungus", new ЛЦ(WARPED_FUNGUS, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_CRIMSON_ROOTS = register("potted_crimson_roots", new ЛЦ(CRIMSON_ROOTS, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      POTTED_WARPED_ROOTS = register("potted_warped_roots", new ЛЦ(WARPED_ROOTS, щя$ф.create(щЩ.MISCELLANEOUS).zeroHardnessAndResistance().notSolid()));
      LODESTONE = register("lodestone", new Лм(щя$ф.create(щЩ.ANVIL).setRequiresTool().hardnessAndResistance(3.5F).sound(诶ш.LODESTONE)));
      BLACKSTONE = register("blackstone", new Лм(щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().hardnessAndResistance(1.5F, 6.0F)));
      BLACKSTONE_STAIRS = register("blackstone_stairs", new у1(BLACKSTONE.getDefaultState(), щя$ф.from(BLACKSTONE)));
      BLACKSTONE_WALL = register("blackstone_wall", new 5У(щя$ф.from(BLACKSTONE)));
      BLACKSTONE_SLAB = register("blackstone_slab", new ЮЧ(щя$ф.from(BLACKSTONE).hardnessAndResistance(2.0F, 6.0F)));
      POLISHED_BLACKSTONE = register("polished_blackstone", new Лм(щя$ф.from(BLACKSTONE).hardnessAndResistance(2.0F, 6.0F)));
      POLISHED_BLACKSTONE_BRICKS = register("polished_blackstone_bricks", new Лм(щя$ф.from(POLISHED_BLACKSTONE).hardnessAndResistance(1.5F, 6.0F)));
      CRACKED_POLISHED_BLACKSTONE_BRICKS = register("cracked_polished_blackstone_bricks", new Лм(щя$ф.from(POLISHED_BLACKSTONE_BRICKS)));
      CHISELED_POLISHED_BLACKSTONE = register("chiseled_polished_blackstone", new Лм(щя$ф.from(POLISHED_BLACKSTONE).hardnessAndResistance(1.5F, 6.0F)));
      POLISHED_BLACKSTONE_BRICK_SLAB = register(
         "polished_blackstone_brick_slab", new ЮЧ(щя$ф.from(POLISHED_BLACKSTONE_BRICKS).hardnessAndResistance(2.0F, 6.0F))
      );
      POLISHED_BLACKSTONE_BRICK_STAIRS = register(
         "polished_blackstone_brick_stairs", new у1(POLISHED_BLACKSTONE_BRICKS.getDefaultState(), щя$ф.from(POLISHED_BLACKSTONE_BRICKS))
      );
      POLISHED_BLACKSTONE_BRICK_WALL = register("polished_blackstone_brick_wall", new 5У(щя$ф.from(POLISHED_BLACKSTONE_BRICKS)));
      GILDED_BLACKSTONE = register("gilded_blackstone", new Лм(щя$ф.from(BLACKSTONE).sound(诶ш.GILDED_BLACKSTONE)));
      POLISHED_BLACKSTONE_STAIRS = register("polished_blackstone_stairs", new у1(POLISHED_BLACKSTONE.getDefaultState(), щя$ф.from(POLISHED_BLACKSTONE)));
      POLISHED_BLACKSTONE_SLAB = register("polished_blackstone_slab", new ЮЧ(щя$ф.from(POLISHED_BLACKSTONE)));
      POLISHED_BLACKSTONE_PRESSURE_PLATE = register(
         "polished_blackstone_pressure_plate",
         new йф(Чь.MOBS, щя$ф.create(щЩ.ROCK, Чг.BLACK).setRequiresTool().doesNotBlockMovement().hardnessAndResistance(0.5F))
      );
      POLISHED_BLACKSTONE_BUTTON = register(
         "polished_blackstone_button", new хЪ(щя$ф.create(щЩ.MISCELLANEOUS).doesNotBlockMovement().hardnessAndResistance(0.5F))
      );
      POLISHED_BLACKSTONE_WALL = register("polished_blackstone_wall", new 5У(щя$ф.from(POLISHED_BLACKSTONE)));
      CHISELED_NETHER_BRICKS = register(
         "chiseled_nether_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      CRACKED_NETHER_BRICKS = register(
         "cracked_nether_bricks", new Лм(щя$ф.create(щЩ.ROCK, Чг.NETHERRACK).setRequiresTool().hardnessAndResistance(2.0F, 6.0F).sound(诶ш.NETHER_BRICK))
      );
      QUARTZ_BRICKS = register("quartz_bricks", new Лм(щя$ф.from(QUARTZ_BLOCK)));

      for (Лм var1 : 2У.BLOCK) {
         UnmodifiableIterator var2 = var1.getStateContainer().getValidStates().iterator();

         while (var2.hasNext()) {
            йщ var3 = (йщ)var2.next();
            Лм.BLOCK_STATE_IDS.add(var3);
         }

         var1.getLootTable();
      }
   }

   private static boolean needsPostProcessing(йщ var0, O0 var1, цМ var2) {
      return true;
   }
}
