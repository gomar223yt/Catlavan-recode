package sg;

import java.util.List;

public final class П_ implements Comparable {
   static зю collection;
   еъ$ы WOOL;
   еъ$ы PLANKS;
   еъ$ы STONE_BRICKS;
   еъ$ы WOODEN_BUTTONS;
   еъ$ы BUTTONS;
   еъ$ы CARPETS;
   еъ$ы WOODEN_DOORS;
   еъ$ы WOODEN_STAIRS;
   еъ$ы WOODEN_SLABS;
   еъ$ы WOODEN_FENCES;
   еъ$ы WOODEN_PRESSURE_PLATES;
   еъ$ы WOODEN_TRAPDOORS;
   еъ$ы DOORS;
   еъ$ы SAPLINGS;
   еъ$ы LOGS_THAT_BURN;
   еъ$ы LOGS;
   еъ$ы DARK_OAK_LOGS;
   еъ$ы OAK_LOGS;
   еъ$ы BIRCH_LOGS;
   еъ$ы ACACIA_LOGS;
   еъ$ы JUNGLE_LOGS;
   еъ$ы SPRUCE_LOGS;
   еъ$ы CRIMSON_STEMS;
   еъ$ы WARPED_STEMS;
   еъ$ы BANNERS;
   еъ$ы SAND;
   еъ$ы STAIRS;
   еъ$ы SLABS;
   еъ$ы WALLS;
   еъ$ы ANVIL;
   еъ$ы RAILS;
   еъ$ы LEAVES;
   еъ$ы TRAPDOORS;
   еъ$ы SMALL_FLOWERS;
   еъ$ы BEDS;
   еъ$ы FENCES;
   еъ$ы TALL_FLOWERS;
   еъ$ы FLOWERS;
   еъ$ы PIGLIN_REPELLENTS;
   еъ$ы PIGLIN_LOVED;
   еъ$ы GOLD_ORES;
   еъ$ы NON_FLAMMABLE_WOOD;
   еъ$ы SOUL_FIRE_BASE_BLOCKS;
   еъ$ы BOATS;
   еъ$ы FISHES;
   еъ$ы SIGNS;
   еъ$ы MUSIC_DISCS;
   еъ$ы CREEPER_DROP_MUSIC_DISCS;
   еъ$ы COALS;
   еъ$ы ARROWS;
   еъ$ы LECTERN_BOOKS;
   еъ$ы BEACON_PAYMENT_ITEMS;
   еъ$ы STONE_TOOL_MATERIALS;
   еъ$ы STONE_CRAFTING_MATERIALS;

   public static void 西щ() {
      collection = Щу.create(new до("item"), ца::getItemTags);
      WOOL = makeWrapperTag("wool");
      PLANKS = makeWrapperTag("planks");
      STONE_BRICKS = makeWrapperTag("stone_bricks");
      WOODEN_BUTTONS = makeWrapperTag("wooden_buttons");
      BUTTONS = makeWrapperTag("buttons");
      CARPETS = makeWrapperTag("carpets");
      WOODEN_DOORS = makeWrapperTag("wooden_doors");
      WOODEN_STAIRS = makeWrapperTag("wooden_stairs");
      WOODEN_SLABS = makeWrapperTag("wooden_slabs");
      WOODEN_FENCES = makeWrapperTag("wooden_fences");
      WOODEN_PRESSURE_PLATES = makeWrapperTag("wooden_pressure_plates");
      WOODEN_TRAPDOORS = makeWrapperTag("wooden_trapdoors");
      DOORS = makeWrapperTag("doors");
      SAPLINGS = makeWrapperTag("saplings");
      LOGS_THAT_BURN = makeWrapperTag("logs_that_burn");
      LOGS = makeWrapperTag("logs");
      DARK_OAK_LOGS = makeWrapperTag("dark_oak_logs");
      OAK_LOGS = makeWrapperTag("oak_logs");
      BIRCH_LOGS = makeWrapperTag("birch_logs");
      ACACIA_LOGS = makeWrapperTag("acacia_logs");
      JUNGLE_LOGS = makeWrapperTag("jungle_logs");
      SPRUCE_LOGS = makeWrapperTag("spruce_logs");
      CRIMSON_STEMS = makeWrapperTag("crimson_stems");
      WARPED_STEMS = makeWrapperTag("warped_stems");
      BANNERS = makeWrapperTag("banners");
      SAND = makeWrapperTag("sand");
      STAIRS = makeWrapperTag("stairs");
      SLABS = makeWrapperTag("slabs");
      WALLS = makeWrapperTag("walls");
      ANVIL = makeWrapperTag("anvil");
      RAILS = makeWrapperTag("rails");
      LEAVES = makeWrapperTag("leaves");
      TRAPDOORS = makeWrapperTag("trapdoors");
      SMALL_FLOWERS = makeWrapperTag("small_flowers");
      BEDS = makeWrapperTag("beds");
      FENCES = makeWrapperTag("fences");
      TALL_FLOWERS = makeWrapperTag("tall_flowers");
      FLOWERS = makeWrapperTag("flowers");
      PIGLIN_REPELLENTS = makeWrapperTag("piglin_repellents");
      PIGLIN_LOVED = makeWrapperTag("piglin_loved");
      GOLD_ORES = makeWrapperTag("gold_ores");
      NON_FLAMMABLE_WOOD = makeWrapperTag("non_flammable_wood");
      SOUL_FIRE_BASE_BLOCKS = makeWrapperTag("soul_fire_base_blocks");
      BOATS = makeWrapperTag("boats");
      FISHES = makeWrapperTag("fishes");
      SIGNS = makeWrapperTag("signs");
      MUSIC_DISCS = makeWrapperTag("music_discs");
      CREEPER_DROP_MUSIC_DISCS = makeWrapperTag("creeper_drop_music_discs");
      COALS = makeWrapperTag("coals");
      ARROWS = makeWrapperTag("arrows");
      LECTERN_BOOKS = makeWrapperTag("lectern_books");
      BEACON_PAYMENT_ITEMS = makeWrapperTag("beacon_payment_items");
      STONE_TOOL_MATERIALS = makeWrapperTag("stone_tool_materials");
      STONE_CRAFTING_MATERIALS = makeWrapperTag("stone_crafting_materials");
   }

   private static еъ$ы makeWrapperTag(String var0) {
      return collection.createTag(var0);
   }

   public static List getAllTags() {
      return collection.getTags();
   }

   public static Яе getCollection() {
      return collection.getCollection();
   }
}
