package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class 2е implements Comparable {
   static boolean fancyGraphics = true;
   static Map TYPES_BY_BLOCK;
   static Map TYPES_BY_FLUID;

   public static void setFancyGraphics(boolean var0) {
      fancyGraphics = var0;
   }

   public static void 必Я() {
      TYPES_BY_BLOCK = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         Аж var1 = Аж.getTripwire();
         var0.put(Рщ.TRIPWIRE, var1);
         Аж var2 = Аж.getCutoutMipped();
         var0.put(Рщ.GRASS_BLOCK, var2);
         var0.put(Рщ.IRON_BARS, var2);
         var0.put(Рщ.GLASS_PANE, var2);
         var0.put(Рщ.TRIPWIRE_HOOK, var2);
         var0.put(Рщ.HOPPER, var2);
         var0.put(Рщ.CHAIN, var2);
         var0.put(Рщ.JUNGLE_LEAVES, var2);
         var0.put(Рщ.OAK_LEAVES, var2);
         var0.put(Рщ.SPRUCE_LEAVES, var2);
         var0.put(Рщ.ACACIA_LEAVES, var2);
         var0.put(Рщ.BIRCH_LEAVES, var2);
         var0.put(Рщ.DARK_OAK_LEAVES, var2);
         Аж var3 = Аж.getCutout();
         var0.put(Рщ.OAK_SAPLING, var3);
         var0.put(Рщ.SPRUCE_SAPLING, var3);
         var0.put(Рщ.BIRCH_SAPLING, var3);
         var0.put(Рщ.JUNGLE_SAPLING, var3);
         var0.put(Рщ.ACACIA_SAPLING, var3);
         var0.put(Рщ.DARK_OAK_SAPLING, var3);
         var0.put(Рщ.GLASS, var3);
         var0.put(Рщ.WHITE_BED, var3);
         var0.put(Рщ.ORANGE_BED, var3);
         var0.put(Рщ.MAGENTA_BED, var3);
         var0.put(Рщ.LIGHT_BLUE_BED, var3);
         var0.put(Рщ.YELLOW_BED, var3);
         var0.put(Рщ.LIME_BED, var3);
         var0.put(Рщ.PINK_BED, var3);
         var0.put(Рщ.GRAY_BED, var3);
         var0.put(Рщ.LIGHT_GRAY_BED, var3);
         var0.put(Рщ.CYAN_BED, var3);
         var0.put(Рщ.PURPLE_BED, var3);
         var0.put(Рщ.BLUE_BED, var3);
         var0.put(Рщ.BROWN_BED, var3);
         var0.put(Рщ.GREEN_BED, var3);
         var0.put(Рщ.RED_BED, var3);
         var0.put(Рщ.BLACK_BED, var3);
         var0.put(Рщ.POWERED_RAIL, var3);
         var0.put(Рщ.DETECTOR_RAIL, var3);
         var0.put(Рщ.COBWEB, var3);
         var0.put(Рщ.GRASS, var3);
         var0.put(Рщ.FERN, var3);
         var0.put(Рщ.DEAD_BUSH, var3);
         var0.put(Рщ.SEAGRASS, var3);
         var0.put(Рщ.TALL_SEAGRASS, var3);
         var0.put(Рщ.DANDELION, var3);
         var0.put(Рщ.POPPY, var3);
         var0.put(Рщ.BLUE_ORCHID, var3);
         var0.put(Рщ.ALLIUM, var3);
         var0.put(Рщ.AZURE_BLUET, var3);
         var0.put(Рщ.RED_TULIP, var3);
         var0.put(Рщ.ORANGE_TULIP, var3);
         var0.put(Рщ.WHITE_TULIP, var3);
         var0.put(Рщ.PINK_TULIP, var3);
         var0.put(Рщ.OXEYE_DAISY, var3);
         var0.put(Рщ.CORNFLOWER, var3);
         var0.put(Рщ.WITHER_ROSE, var3);
         var0.put(Рщ.LILY_OF_THE_VALLEY, var3);
         var0.put(Рщ.BROWN_MUSHROOM, var3);
         var0.put(Рщ.RED_MUSHROOM, var3);
         var0.put(Рщ.TORCH, var3);
         var0.put(Рщ.WALL_TORCH, var3);
         var0.put(Рщ.SOUL_TORCH, var3);
         var0.put(Рщ.SOUL_WALL_TORCH, var3);
         var0.put(Рщ.FIRE, var3);
         var0.put(Рщ.SOUL_FIRE, var3);
         var0.put(Рщ.SPAWNER, var3);
         var0.put(Рщ.REDSTONE_WIRE, var3);
         var0.put(Рщ.WHEAT, var3);
         var0.put(Рщ.OAK_DOOR, var3);
         var0.put(Рщ.LADDER, var3);
         var0.put(Рщ.RAIL, var3);
         var0.put(Рщ.IRON_DOOR, var3);
         var0.put(Рщ.REDSTONE_TORCH, var3);
         var0.put(Рщ.REDSTONE_WALL_TORCH, var3);
         var0.put(Рщ.CACTUS, var3);
         var0.put(Рщ.SUGAR_CANE, var3);
         var0.put(Рщ.REPEATER, var3);
         var0.put(Рщ.OAK_TRAPDOOR, var3);
         var0.put(Рщ.SPRUCE_TRAPDOOR, var3);
         var0.put(Рщ.BIRCH_TRAPDOOR, var3);
         var0.put(Рщ.JUNGLE_TRAPDOOR, var3);
         var0.put(Рщ.ACACIA_TRAPDOOR, var3);
         var0.put(Рщ.DARK_OAK_TRAPDOOR, var3);
         var0.put(Рщ.CRIMSON_TRAPDOOR, var3);
         var0.put(Рщ.WARPED_TRAPDOOR, var3);
         var0.put(Рщ.ATTACHED_PUMPKIN_STEM, var3);
         var0.put(Рщ.ATTACHED_MELON_STEM, var3);
         var0.put(Рщ.PUMPKIN_STEM, var3);
         var0.put(Рщ.MELON_STEM, var3);
         var0.put(Рщ.VINE, var3);
         var0.put(Рщ.LILY_PAD, var3);
         var0.put(Рщ.NETHER_WART, var3);
         var0.put(Рщ.BREWING_STAND, var3);
         var0.put(Рщ.COCOA, var3);
         var0.put(Рщ.BEACON, var3);
         var0.put(Рщ.FLOWER_POT, var3);
         var0.put(Рщ.POTTED_OAK_SAPLING, var3);
         var0.put(Рщ.POTTED_SPRUCE_SAPLING, var3);
         var0.put(Рщ.POTTED_BIRCH_SAPLING, var3);
         var0.put(Рщ.POTTED_JUNGLE_SAPLING, var3);
         var0.put(Рщ.POTTED_ACACIA_SAPLING, var3);
         var0.put(Рщ.POTTED_DARK_OAK_SAPLING, var3);
         var0.put(Рщ.POTTED_FERN, var3);
         var0.put(Рщ.POTTED_DANDELION, var3);
         var0.put(Рщ.POTTED_POPPY, var3);
         var0.put(Рщ.POTTED_BLUE_ORCHID, var3);
         var0.put(Рщ.POTTED_ALLIUM, var3);
         var0.put(Рщ.POTTED_AZURE_BLUET, var3);
         var0.put(Рщ.POTTED_RED_TULIP, var3);
         var0.put(Рщ.POTTED_ORANGE_TULIP, var3);
         var0.put(Рщ.POTTED_WHITE_TULIP, var3);
         var0.put(Рщ.POTTED_PINK_TULIP, var3);
         var0.put(Рщ.POTTED_OXEYE_DAISY, var3);
         var0.put(Рщ.POTTED_CORNFLOWER, var3);
         var0.put(Рщ.POTTED_LILY_OF_THE_VALLEY, var3);
         var0.put(Рщ.POTTED_WITHER_ROSE, var3);
         var0.put(Рщ.POTTED_RED_MUSHROOM, var3);
         var0.put(Рщ.POTTED_BROWN_MUSHROOM, var3);
         var0.put(Рщ.POTTED_DEAD_BUSH, var3);
         var0.put(Рщ.POTTED_CACTUS, var3);
         var0.put(Рщ.CARROTS, var3);
         var0.put(Рщ.POTATOES, var3);
         var0.put(Рщ.COMPARATOR, var3);
         var0.put(Рщ.ACTIVATOR_RAIL, var3);
         var0.put(Рщ.IRON_TRAPDOOR, var3);
         var0.put(Рщ.SUNFLOWER, var3);
         var0.put(Рщ.LILAC, var3);
         var0.put(Рщ.ROSE_BUSH, var3);
         var0.put(Рщ.PEONY, var3);
         var0.put(Рщ.TALL_GRASS, var3);
         var0.put(Рщ.LARGE_FERN, var3);
         var0.put(Рщ.SPRUCE_DOOR, var3);
         var0.put(Рщ.BIRCH_DOOR, var3);
         var0.put(Рщ.JUNGLE_DOOR, var3);
         var0.put(Рщ.ACACIA_DOOR, var3);
         var0.put(Рщ.DARK_OAK_DOOR, var3);
         var0.put(Рщ.END_ROD, var3);
         var0.put(Рщ.CHORUS_PLANT, var3);
         var0.put(Рщ.CHORUS_FLOWER, var3);
         var0.put(Рщ.BEETROOTS, var3);
         var0.put(Рщ.KELP, var3);
         var0.put(Рщ.KELP_PLANT, var3);
         var0.put(Рщ.TURTLE_EGG, var3);
         var0.put(Рщ.DEAD_TUBE_CORAL, var3);
         var0.put(Рщ.DEAD_BRAIN_CORAL, var3);
         var0.put(Рщ.DEAD_BUBBLE_CORAL, var3);
         var0.put(Рщ.DEAD_FIRE_CORAL, var3);
         var0.put(Рщ.DEAD_HORN_CORAL, var3);
         var0.put(Рщ.TUBE_CORAL, var3);
         var0.put(Рщ.BRAIN_CORAL, var3);
         var0.put(Рщ.BUBBLE_CORAL, var3);
         var0.put(Рщ.FIRE_CORAL, var3);
         var0.put(Рщ.HORN_CORAL, var3);
         var0.put(Рщ.DEAD_TUBE_CORAL_FAN, var3);
         var0.put(Рщ.DEAD_BRAIN_CORAL_FAN, var3);
         var0.put(Рщ.DEAD_BUBBLE_CORAL_FAN, var3);
         var0.put(Рщ.DEAD_FIRE_CORAL_FAN, var3);
         var0.put(Рщ.DEAD_HORN_CORAL_FAN, var3);
         var0.put(Рщ.TUBE_CORAL_FAN, var3);
         var0.put(Рщ.BRAIN_CORAL_FAN, var3);
         var0.put(Рщ.BUBBLE_CORAL_FAN, var3);
         var0.put(Рщ.FIRE_CORAL_FAN, var3);
         var0.put(Рщ.HORN_CORAL_FAN, var3);
         var0.put(Рщ.DEAD_TUBE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.DEAD_BRAIN_CORAL_WALL_FAN, var3);
         var0.put(Рщ.DEAD_BUBBLE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.DEAD_FIRE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.DEAD_HORN_CORAL_WALL_FAN, var3);
         var0.put(Рщ.TUBE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.BRAIN_CORAL_WALL_FAN, var3);
         var0.put(Рщ.BUBBLE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.FIRE_CORAL_WALL_FAN, var3);
         var0.put(Рщ.HORN_CORAL_WALL_FAN, var3);
         var0.put(Рщ.SEA_PICKLE, var3);
         var0.put(Рщ.CONDUIT, var3);
         var0.put(Рщ.BAMBOO_SAPLING, var3);
         var0.put(Рщ.BAMBOO, var3);
         var0.put(Рщ.POTTED_BAMBOO, var3);
         var0.put(Рщ.SCAFFOLDING, var3);
         var0.put(Рщ.STONECUTTER, var3);
         var0.put(Рщ.LANTERN, var3);
         var0.put(Рщ.SOUL_LANTERN, var3);
         var0.put(Рщ.CAMPFIRE, var3);
         var0.put(Рщ.SOUL_CAMPFIRE, var3);
         var0.put(Рщ.SWEET_BERRY_BUSH, var3);
         var0.put(Рщ.WEEPING_VINES, var3);
         var0.put(Рщ.WEEPING_VINES_PLANT, var3);
         var0.put(Рщ.TWISTING_VINES, var3);
         var0.put(Рщ.TWISTING_VINES_PLANT, var3);
         var0.put(Рщ.NETHER_SPROUTS, var3);
         var0.put(Рщ.CRIMSON_FUNGUS, var3);
         var0.put(Рщ.WARPED_FUNGUS, var3);
         var0.put(Рщ.CRIMSON_ROOTS, var3);
         var0.put(Рщ.WARPED_ROOTS, var3);
         var0.put(Рщ.POTTED_CRIMSON_FUNGUS, var3);
         var0.put(Рщ.POTTED_WARPED_FUNGUS, var3);
         var0.put(Рщ.POTTED_CRIMSON_ROOTS, var3);
         var0.put(Рщ.POTTED_WARPED_ROOTS, var3);
         var0.put(Рщ.CRIMSON_DOOR, var3);
         var0.put(Рщ.WARPED_DOOR, var3);
         Аж var4 = Аж.getTranslucent();
         var0.put(Рщ.ICE, var4);
         var0.put(Рщ.NETHER_PORTAL, var4);
         var0.put(Рщ.WHITE_STAINED_GLASS, var4);
         var0.put(Рщ.ORANGE_STAINED_GLASS, var4);
         var0.put(Рщ.MAGENTA_STAINED_GLASS, var4);
         var0.put(Рщ.LIGHT_BLUE_STAINED_GLASS, var4);
         var0.put(Рщ.YELLOW_STAINED_GLASS, var4);
         var0.put(Рщ.LIME_STAINED_GLASS, var4);
         var0.put(Рщ.PINK_STAINED_GLASS, var4);
         var0.put(Рщ.GRAY_STAINED_GLASS, var4);
         var0.put(Рщ.LIGHT_GRAY_STAINED_GLASS, var4);
         var0.put(Рщ.CYAN_STAINED_GLASS, var4);
         var0.put(Рщ.PURPLE_STAINED_GLASS, var4);
         var0.put(Рщ.BLUE_STAINED_GLASS, var4);
         var0.put(Рщ.BROWN_STAINED_GLASS, var4);
         var0.put(Рщ.GREEN_STAINED_GLASS, var4);
         var0.put(Рщ.RED_STAINED_GLASS, var4);
         var0.put(Рщ.BLACK_STAINED_GLASS, var4);
         var0.put(Рщ.WHITE_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.ORANGE_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.MAGENTA_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.LIGHT_BLUE_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.YELLOW_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.LIME_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.PINK_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.GRAY_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.LIGHT_GRAY_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.CYAN_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.PURPLE_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.BLUE_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.BROWN_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.GREEN_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.RED_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.BLACK_STAINED_GLASS_PANE, var4);
         var0.put(Рщ.SLIME_BLOCK, var4);
         var0.put(Рщ.HONEY_BLOCK, var4);
         var0.put(Рщ.FROSTED_ICE, var4);
         var0.put(Рщ.BUBBLE_COLUMN, var4);
      });
      TYPES_BY_FLUID = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         Аж var1 = Аж.getTranslucent();
         var0.put(яЙ.FLOWING_WATER, var1);
         var0.put(яЙ.WATER, var1);
      });
   }

   public static Аж func_239219_a_(мЕ var0, boolean var1) {
      ф9 var2 = var0.getItem();
      if (var2 instanceof 8) {
         Лм var3 = ((8)var2).getBlock();
         return func_239220_a_(var3.getDefaultState(), var1);
      } else {
         return var1 ? рА.getTranslucentCullBlockType() : рА.getItemEntityTranslucentCullType();
      }
   }

   public static Аж func_239220_a_(йщ var0, boolean var1) {
      Аж var2 = getChunkRenderType(var0);
      if (var2 == Аж.getTranslucent()) {
         if (!西ж.isFabulousGraphicsEnabled()) {
            return рА.getTranslucentCullBlockType();
         } else {
            return var1 ? рА.getTranslucentCullBlockType() : рА.getItemEntityTranslucentCullType();
         }
      } else {
         return рА.getCutoutBlockType();
      }
   }

   public static Аж func_239221_b_(йщ var0) {
      Лм var1 = var0.getBlock();
      if (var1 instanceof ац) {
         return fancyGraphics ? Аж.getCutoutMipped() : Аж.getSolid();
      } else {
         Аж var2 = (Аж)TYPES_BY_BLOCK.get(var1);
         if (var2 != null) {
            return var2 == Аж.getTranslucent() ? Аж.getTranslucentMovingBlock() : var2;
         } else {
            return Аж.getSolid();
         }
      }
   }

   public static Аж getRenderType(Сй var0) {
      Аж var1 = (Аж)TYPES_BY_FLUID.get(var0.getFluid());
      return var1 != null ? var1 : Аж.getSolid();
   }

   public static Аж getChunkRenderType(йщ var0) {
      Лм var1 = var0.getBlock();
      if (var1 instanceof ац) {
         return fancyGraphics ? Аж.getCutoutMipped() : Аж.getSolid();
      } else {
         Аж var2 = (Аж)TYPES_BY_BLOCK.get(var1);
         return var2 != null ? var2 : Аж.getSolid();
      }
   }
}
