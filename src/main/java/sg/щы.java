package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class щы implements Consumer {
   Map VILLAGER_DEFAULT_TRADES;
   Int2ObjectMap field_221240_b;

   public static void Су() {
      VILLAGER_DEFAULT_TRADES = (Map)诶У.make(
         Maps.newHashMap(),
         var0 -> {
            var0.put(
               СХ.FARMER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{
                        new ьл(оТ.WHEAT, 20, 16, 2),
                        new ьл(оТ.POTATO, 26, 16, 2),
                        new ьл(оТ.CARROT, 22, 16, 2),
                        new ьл(оТ.BEETROOT, 15, 16, 2),
                        new Ъ3(оТ.BREAD, 1, 6, 16, 1)
                     },
                     2,
                     new Цж[]{new ьл(Рщ.PUMPKIN, 6, 12, 10), new Ъ3(оТ.PUMPKIN_PIE, 1, 4, 5), new Ъ3(оТ.APPLE, 1, 4, 16, 5)},
                     3,
                     new Цж[]{new Ъ3(оТ.COOKIE, 3, 18, 10), new ьл(Рщ.MELON, 4, 12, 20)},
                     4,
                     new Цж[]{
                        new Ъ3(Рщ.CAKE, 1, 1, 12, 15),
                        new ЮК(кЕ.NIGHT_VISION, 100, 15),
                        new ЮК(кЕ.JUMP_BOOST, 160, 15),
                        new ЮК(кЕ.WEAKNESS, 140, 15),
                        new ЮК(кЕ.BLINDNESS, 120, 15),
                        new ЮК(кЕ.POISON, 280, 15),
                        new ЮК(кЕ.SATURATION, 7, 15)
                     },
                     5,
                     new Цж[]{new Ъ3(оТ.GOLDEN_CARROT, 3, 3, 30), new Ъ3(оТ.GLISTERING_MELON_SLICE, 4, 3, 30)}
                  )
               )
            );
            var0.put(
               СХ.FISHERMAN,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{
                        new ьл(оТ.STRING, 20, 16, 2),
                        new ьл(оТ.COAL, 10, 16, 2),
                        new 9я(оТ.COD, 6, оТ.COOKED_COD, 6, 16, 1),
                        new Ъ3(оТ.COD_BUCKET, 3, 1, 16, 1)
                     },
                     2,
                     new Цж[]{new ьл(оТ.COD, 15, 16, 10), new 9я(оТ.SALMON, 6, оТ.COOKED_SALMON, 6, 16, 5), new Ъ3(оТ.CAMPFIRE, 2, 1, 5)},
                     3,
                     new Цж[]{new ьл(оТ.SALMON, 13, 16, 20), new хШ(оТ.FISHING_ROD, 3, 3, 10, 0.2F)},
                     4,
                     new Цж[]{new ьл(оТ.TROPICAL_FISH, 6, 12, 30)},
                     5,
                     new Цж[]{
                        new ьл(оТ.PUFFERFISH, 4, 12, 30),
                        new пГ(
                           1,
                           12,
                           30,
                           ImmutableMap.builder()
                              .put(кЧ.PLAINS, оТ.OAK_BOAT)
                              .put(кЧ.TAIGA, оТ.SPRUCE_BOAT)
                              .put(кЧ.SNOW, оТ.SPRUCE_BOAT)
                              .put(кЧ.DESERT, оТ.JUNGLE_BOAT)
                              .put(кЧ.JUNGLE, оТ.JUNGLE_BOAT)
                              .put(кЧ.SAVANNA, оТ.ACACIA_BOAT)
                              .put(кЧ.SWAMP, оТ.DARK_OAK_BOAT)
                              .build()
                        )
                     }
                  )
               )
            );
            var0.put(
               СХ.SHEPHERD,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{
                        new ьл(Рщ.WHITE_WOOL, 18, 16, 2),
                        new ьл(Рщ.BROWN_WOOL, 18, 16, 2),
                        new ьл(Рщ.BLACK_WOOL, 18, 16, 2),
                        new ьл(Рщ.GRAY_WOOL, 18, 16, 2),
                        new Ъ3(оТ.SHEARS, 2, 1, 1)
                     },
                     2,
                     new Цж[]{
                        new ьл(оТ.WHITE_DYE, 12, 16, 10),
                        new ьл(оТ.GRAY_DYE, 12, 16, 10),
                        new ьл(оТ.BLACK_DYE, 12, 16, 10),
                        new ьл(оТ.LIGHT_BLUE_DYE, 12, 16, 10),
                        new ьл(оТ.LIME_DYE, 12, 16, 10),
                        new Ъ3(Рщ.WHITE_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.ORANGE_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.MAGENTA_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.LIGHT_BLUE_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.YELLOW_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.LIME_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.PINK_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.GRAY_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.LIGHT_GRAY_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.CYAN_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.PURPLE_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.BLUE_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.BROWN_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.GREEN_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.RED_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.BLACK_WOOL, 1, 1, 16, 5),
                        new Ъ3(Рщ.WHITE_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.ORANGE_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.MAGENTA_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.LIGHT_BLUE_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.YELLOW_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.LIME_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.PINK_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.GRAY_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.LIGHT_GRAY_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.CYAN_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.PURPLE_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.BLUE_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.BROWN_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.GREEN_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.RED_CARPET, 1, 4, 16, 5),
                        new Ъ3(Рщ.BLACK_CARPET, 1, 4, 16, 5)
                     },
                     3,
                     new Цж[]{
                        new ьл(оТ.YELLOW_DYE, 12, 16, 20),
                        new ьл(оТ.LIGHT_GRAY_DYE, 12, 16, 20),
                        new ьл(оТ.ORANGE_DYE, 12, 16, 20),
                        new ьл(оТ.RED_DYE, 12, 16, 20),
                        new ьл(оТ.PINK_DYE, 12, 16, 20),
                        new Ъ3(Рщ.WHITE_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.YELLOW_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.RED_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.BLACK_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.BLUE_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.BROWN_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.CYAN_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.GRAY_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.GREEN_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.LIGHT_BLUE_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.LIGHT_GRAY_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.LIME_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.MAGENTA_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.ORANGE_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.PINK_BED, 3, 1, 12, 10),
                        new Ъ3(Рщ.PURPLE_BED, 3, 1, 12, 10)
                     },
                     4,
                     new Цж[]{
                        new ьл(оТ.BROWN_DYE, 12, 16, 30),
                        new ьл(оТ.PURPLE_DYE, 12, 16, 30),
                        new ьл(оТ.BLUE_DYE, 12, 16, 30),
                        new ьл(оТ.GREEN_DYE, 12, 16, 30),
                        new ьл(оТ.MAGENTA_DYE, 12, 16, 30),
                        new ьл(оТ.CYAN_DYE, 12, 16, 30),
                        new Ъ3(оТ.WHITE_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.BLUE_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.LIGHT_BLUE_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.RED_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.PINK_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.GREEN_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.LIME_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.GRAY_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.BLACK_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.PURPLE_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.MAGENTA_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.CYAN_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.BROWN_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.YELLOW_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.ORANGE_BANNER, 3, 1, 12, 15),
                        new Ъ3(оТ.LIGHT_GRAY_BANNER, 3, 1, 12, 15)
                     },
                     5,
                     new Цж[]{new Ъ3(оТ.PAINTING, 2, 3, 30)}
                  )
               )
            );
            var0.put(
               СХ.FLETCHER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.STICK, 32, 16, 2), new Ъ3(оТ.ARROW, 1, 16, 1), new 9я(Рщ.GRAVEL, 10, оТ.FLINT, 10, 12, 1)},
                     2,
                     new Цж[]{new ьл(оТ.FLINT, 26, 12, 10), new Ъ3(оТ.BOW, 2, 1, 5)},
                     3,
                     new Цж[]{new ьл(оТ.STRING, 14, 16, 20), new Ъ3(оТ.CROSSBOW, 3, 1, 10)},
                     4,
                     new Цж[]{new ьл(оТ.FEATHER, 24, 16, 30), new хШ(оТ.BOW, 2, 3, 15)},
                     5,
                     new Цж[]{new ьл(оТ.TRIPWIRE_HOOK, 8, 12, 30), new хШ(оТ.CROSSBOW, 3, 3, 15), new 5у(оТ.ARROW, 5, оТ.TIPPED_ARROW, 5, 2, 12, 30)}
                  )
               )
            );
            var0.put(
               СХ.LIBRARIAN,
               gatAsIntMap(
                  ImmutableMap.builder()
                     .put(1, new Цж[]{new ьл(оТ.PAPER, 24, 16, 2), new ру(1), new Ъ3(Рщ.BOOKSHELF, 9, 1, 12, 1)})
                     .put(2, new Цж[]{new ьл(оТ.BOOK, 4, 12, 10), new ру(5), new Ъ3(оТ.LANTERN, 1, 1, 5)})
                     .put(3, new Цж[]{new ьл(оТ.INK_SAC, 5, 12, 20), new ру(10), new Ъ3(оТ.GLASS, 1, 4, 10)})
                     .put(4, new Цж[]{new ьл(оТ.WRITABLE_BOOK, 2, 12, 30), new ру(15), new Ъ3(оТ.CLOCK, 5, 1, 15), new Ъ3(оТ.COMPASS, 4, 1, 15)})
                     .put(5, new Цж[]{new Ъ3(оТ.NAME_TAG, 20, 1, 30)})
                     .build()
               )
            );
            var0.put(
               СХ.CARTOGRAPHER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.PAPER, 24, 16, 2), new Ъ3(оТ.MAP, 7, 1, 1)},
                     2,
                     new Цж[]{new ьл(оТ.GLASS_PANE, 11, 16, 10), new Oл(13, Гь.field_236376_l_, цю.MONUMENT, 12, 5)},
                     3,
                     new Цж[]{new ьл(оТ.COMPASS, 1, 12, 20), new Oл(14, Гь.field_236368_d_, цю.MANSION, 12, 10)},
                     4,
                     new Цж[]{
                        new Ъ3(оТ.ITEM_FRAME, 7, 1, 15),
                        new Ъ3(оТ.WHITE_BANNER, 3, 1, 15),
                        new Ъ3(оТ.BLUE_BANNER, 3, 1, 15),
                        new Ъ3(оТ.LIGHT_BLUE_BANNER, 3, 1, 15),
                        new Ъ3(оТ.RED_BANNER, 3, 1, 15),
                        new Ъ3(оТ.PINK_BANNER, 3, 1, 15),
                        new Ъ3(оТ.GREEN_BANNER, 3, 1, 15),
                        new Ъ3(оТ.LIME_BANNER, 3, 1, 15),
                        new Ъ3(оТ.GRAY_BANNER, 3, 1, 15),
                        new Ъ3(оТ.BLACK_BANNER, 3, 1, 15),
                        new Ъ3(оТ.PURPLE_BANNER, 3, 1, 15),
                        new Ъ3(оТ.MAGENTA_BANNER, 3, 1, 15),
                        new Ъ3(оТ.CYAN_BANNER, 3, 1, 15),
                        new Ъ3(оТ.BROWN_BANNER, 3, 1, 15),
                        new Ъ3(оТ.YELLOW_BANNER, 3, 1, 15),
                        new Ъ3(оТ.ORANGE_BANNER, 3, 1, 15),
                        new Ъ3(оТ.LIGHT_GRAY_BANNER, 3, 1, 15)
                     },
                     5,
                     new Цж[]{new Ъ3(оТ.GLOBE_BANNER_PATTERN, 8, 1, 30)}
                  )
               )
            );
            var0.put(
               СХ.CLERIC,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.ROTTEN_FLESH, 32, 16, 2), new Ъ3(оТ.REDSTONE, 1, 2, 1)},
                     2,
                     new Цж[]{new ьл(оТ.GOLD_INGOT, 3, 12, 10), new Ъ3(оТ.LAPIS_LAZULI, 1, 1, 5)},
                     3,
                     new Цж[]{new ьл(оТ.RABBIT_FOOT, 2, 12, 20), new Ъ3(Рщ.GLOWSTONE, 4, 1, 12, 10)},
                     4,
                     new Цж[]{new ьл(оТ.SCUTE, 4, 12, 30), new ьл(оТ.GLASS_BOTTLE, 9, 12, 30), new Ъ3(оТ.ENDER_PEARL, 5, 1, 15)},
                     5,
                     new Цж[]{new ьл(оТ.NETHER_WART, 22, 12, 30), new Ъ3(оТ.EXPERIENCE_BOTTLE, 3, 1, 30)}
                  )
               )
            );
            var0.put(
               СХ.ARMORER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{
                        new ьл(оТ.COAL, 15, 16, 2),
                        new Ъ3(new мЕ(оТ.IRON_LEGGINGS), 7, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.IRON_BOOTS), 4, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.IRON_HELMET), 5, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.IRON_CHESTPLATE), 9, 1, 12, 1, 0.2F)
                     },
                     2,
                     new Цж[]{
                        new ьл(оТ.IRON_INGOT, 4, 12, 10),
                        new Ъ3(new мЕ(оТ.BELL), 36, 1, 12, 5, 0.2F),
                        new Ъ3(new мЕ(оТ.CHAINMAIL_BOOTS), 1, 1, 12, 5, 0.2F),
                        new Ъ3(new мЕ(оТ.CHAINMAIL_LEGGINGS), 3, 1, 12, 5, 0.2F)
                     },
                     3,
                     new Цж[]{
                        new ьл(оТ.LAVA_BUCKET, 1, 12, 20),
                        new ьл(оТ.DIAMOND, 1, 12, 20),
                        new Ъ3(new мЕ(оТ.CHAINMAIL_HELMET), 1, 1, 12, 10, 0.2F),
                        new Ъ3(new мЕ(оТ.CHAINMAIL_CHESTPLATE), 4, 1, 12, 10, 0.2F),
                        new Ъ3(new мЕ(оТ.SHIELD), 5, 1, 12, 10, 0.2F)
                     },
                     4,
                     new Цж[]{new хШ(оТ.DIAMOND_LEGGINGS, 14, 3, 15, 0.2F), new хШ(оТ.DIAMOND_BOOTS, 8, 3, 15, 0.2F)},
                     5,
                     new Цж[]{new хШ(оТ.DIAMOND_HELMET, 8, 3, 30, 0.2F), new хШ(оТ.DIAMOND_CHESTPLATE, 16, 3, 30, 0.2F)}
                  )
               )
            );
            var0.put(
               СХ.WEAPONSMITH,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.COAL, 15, 16, 2), new Ъ3(new мЕ(оТ.IRON_AXE), 3, 1, 12, 1, 0.2F), new хШ(оТ.IRON_SWORD, 2, 3, 1)},
                     2,
                     new Цж[]{new ьл(оТ.IRON_INGOT, 4, 12, 10), new Ъ3(new мЕ(оТ.BELL), 36, 1, 12, 5, 0.2F)},
                     3,
                     new Цж[]{new ьл(оТ.FLINT, 24, 12, 20)},
                     4,
                     new Цж[]{new ьл(оТ.DIAMOND, 1, 12, 30), new хШ(оТ.DIAMOND_AXE, 12, 3, 15, 0.2F)},
                     5,
                     new Цж[]{new хШ(оТ.DIAMOND_SWORD, 8, 3, 30, 0.2F)}
                  )
               )
            );
            var0.put(
               СХ.TOOLSMITH,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{
                        new ьл(оТ.COAL, 15, 16, 2),
                        new Ъ3(new мЕ(оТ.STONE_AXE), 1, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.STONE_SHOVEL), 1, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.STONE_PICKAXE), 1, 1, 12, 1, 0.2F),
                        new Ъ3(new мЕ(оТ.STONE_HOE), 1, 1, 12, 1, 0.2F)
                     },
                     2,
                     new Цж[]{new ьл(оТ.IRON_INGOT, 4, 12, 10), new Ъ3(new мЕ(оТ.BELL), 36, 1, 12, 5, 0.2F)},
                     3,
                     new Цж[]{
                        new ьл(оТ.FLINT, 30, 12, 20),
                        new хШ(оТ.IRON_AXE, 1, 3, 10, 0.2F),
                        new хШ(оТ.IRON_SHOVEL, 2, 3, 10, 0.2F),
                        new хШ(оТ.IRON_PICKAXE, 3, 3, 10, 0.2F),
                        new Ъ3(new мЕ(оТ.DIAMOND_HOE), 4, 1, 3, 10, 0.2F)
                     },
                     4,
                     new Цж[]{new ьл(оТ.DIAMOND, 1, 12, 30), new хШ(оТ.DIAMOND_AXE, 12, 3, 15, 0.2F), new хШ(оТ.DIAMOND_SHOVEL, 5, 3, 15, 0.2F)},
                     5,
                     new Цж[]{new хШ(оТ.DIAMOND_PICKAXE, 13, 3, 30, 0.2F)}
                  )
               )
            );
            var0.put(
               СХ.BUTCHER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.CHICKEN, 14, 16, 2), new ьл(оТ.PORKCHOP, 7, 16, 2), new ьл(оТ.RABBIT, 4, 16, 2), new Ъ3(оТ.RABBIT_STEW, 1, 1, 1)},
                     2,
                     new Цж[]{new ьл(оТ.COAL, 15, 16, 2), new Ъ3(оТ.COOKED_PORKCHOP, 1, 5, 16, 5), new Ъ3(оТ.COOKED_CHICKEN, 1, 8, 16, 5)},
                     3,
                     new Цж[]{new ьл(оТ.MUTTON, 7, 16, 20), new ьл(оТ.BEEF, 10, 16, 20)},
                     4,
                     new Цж[]{new ьл(оТ.DRIED_KELP_BLOCK, 10, 12, 30)},
                     5,
                     new Цж[]{new ьл(оТ.SWEET_BERRIES, 10, 12, 30)}
                  )
               )
            );
            var0.put(
               СХ.LEATHERWORKER,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.LEATHER, 6, 16, 2), new фу(оТ.LEATHER_LEGGINGS, 3), new фу(оТ.LEATHER_CHESTPLATE, 7)},
                     2,
                     new Цж[]{new ьл(оТ.FLINT, 26, 12, 10), new фу(оТ.LEATHER_HELMET, 5, 12, 5), new фу(оТ.LEATHER_BOOTS, 4, 12, 5)},
                     3,
                     new Цж[]{new ьл(оТ.RABBIT_HIDE, 9, 12, 20), new фу(оТ.LEATHER_CHESTPLATE, 7)},
                     4,
                     new Цж[]{new ьл(оТ.SCUTE, 4, 12, 30), new фу(оТ.LEATHER_HORSE_ARMOR, 6, 12, 15)},
                     5,
                     new Цж[]{new Ъ3(new мЕ(оТ.SADDLE), 6, 1, 12, 30, 0.2F), new фу(оТ.LEATHER_HELMET, 5, 12, 30)}
                  )
               )
            );
            var0.put(
               СХ.MASON,
               gatAsIntMap(
                  ImmutableMap.of(
                     1,
                     new Цж[]{new ьл(оТ.CLAY_BALL, 10, 16, 2), new Ъ3(оТ.BRICK, 1, 10, 16, 1)},
                     2,
                     new Цж[]{new ьл(Рщ.STONE, 20, 16, 10), new Ъ3(Рщ.CHISELED_STONE_BRICKS, 1, 4, 16, 5)},
                     3,
                     new Цж[]{
                        new ьл(Рщ.GRANITE, 16, 16, 20),
                        new ьл(Рщ.ANDESITE, 16, 16, 20),
                        new ьл(Рщ.DIORITE, 16, 16, 20),
                        new Ъ3(Рщ.POLISHED_ANDESITE, 1, 4, 16, 10),
                        new Ъ3(Рщ.POLISHED_DIORITE, 1, 4, 16, 10),
                        new Ъ3(Рщ.POLISHED_GRANITE, 1, 4, 16, 10)
                     },
                     4,
                     new Цж[]{
                        new ьл(оТ.QUARTZ, 12, 12, 30),
                        new Ъ3(Рщ.ORANGE_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.WHITE_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BLUE_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIGHT_BLUE_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.GRAY_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIGHT_GRAY_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BLACK_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.RED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.PINK_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.MAGENTA_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIME_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.GREEN_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.CYAN_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.PURPLE_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.YELLOW_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BROWN_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.ORANGE_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.WHITE_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BLUE_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIGHT_BLUE_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.GRAY_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIGHT_GRAY_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BLACK_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.RED_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.PINK_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.MAGENTA_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.LIME_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.GREEN_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.CYAN_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.PURPLE_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.YELLOW_GLAZED_TERRACOTTA, 1, 1, 12, 15),
                        new Ъ3(Рщ.BROWN_GLAZED_TERRACOTTA, 1, 1, 12, 15)
                     },
                     5,
                     new Цж[]{new Ъ3(Рщ.QUARTZ_PILLAR, 1, 1, 12, 30), new Ъ3(Рщ.QUARTZ_BLOCK, 1, 1, 12, 30)}
                  )
               )
            );
         }
      );
      field_221240_b = gatAsIntMap(
         ImmutableMap.of(
            1,
            new Цж[]{
               new Ъ3(оТ.SEA_PICKLE, 2, 1, 5, 1),
               new Ъ3(оТ.SLIME_BALL, 4, 1, 5, 1),
               new Ъ3(оТ.GLOWSTONE, 2, 1, 5, 1),
               new Ъ3(оТ.NAUTILUS_SHELL, 5, 1, 5, 1),
               new Ъ3(оТ.FERN, 1, 1, 12, 1),
               new Ъ3(оТ.SUGAR_CANE, 1, 1, 8, 1),
               new Ъ3(оТ.PUMPKIN, 1, 1, 4, 1),
               new Ъ3(оТ.KELP, 3, 1, 12, 1),
               new Ъ3(оТ.CACTUS, 3, 1, 8, 1),
               new Ъ3(оТ.DANDELION, 1, 1, 12, 1),
               new Ъ3(оТ.POPPY, 1, 1, 12, 1),
               new Ъ3(оТ.BLUE_ORCHID, 1, 1, 8, 1),
               new Ъ3(оТ.ALLIUM, 1, 1, 12, 1),
               new Ъ3(оТ.AZURE_BLUET, 1, 1, 12, 1),
               new Ъ3(оТ.RED_TULIP, 1, 1, 12, 1),
               new Ъ3(оТ.ORANGE_TULIP, 1, 1, 12, 1),
               new Ъ3(оТ.WHITE_TULIP, 1, 1, 12, 1),
               new Ъ3(оТ.PINK_TULIP, 1, 1, 12, 1),
               new Ъ3(оТ.OXEYE_DAISY, 1, 1, 12, 1),
               new Ъ3(оТ.CORNFLOWER, 1, 1, 12, 1),
               new Ъ3(оТ.LILY_OF_THE_VALLEY, 1, 1, 7, 1),
               new Ъ3(оТ.WHEAT_SEEDS, 1, 1, 12, 1),
               new Ъ3(оТ.BEETROOT_SEEDS, 1, 1, 12, 1),
               new Ъ3(оТ.PUMPKIN_SEEDS, 1, 1, 12, 1),
               new Ъ3(оТ.MELON_SEEDS, 1, 1, 12, 1),
               new Ъ3(оТ.ACACIA_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.BIRCH_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.DARK_OAK_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.JUNGLE_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.OAK_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.SPRUCE_SAPLING, 5, 1, 8, 1),
               new Ъ3(оТ.RED_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.WHITE_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.BLUE_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.PINK_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.BLACK_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.GREEN_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.LIGHT_GRAY_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.MAGENTA_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.YELLOW_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.GRAY_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.PURPLE_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.LIGHT_BLUE_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.LIME_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.ORANGE_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.BROWN_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.CYAN_DYE, 1, 3, 12, 1),
               new Ъ3(оТ.BRAIN_CORAL_BLOCK, 3, 1, 8, 1),
               new Ъ3(оТ.BUBBLE_CORAL_BLOCK, 3, 1, 8, 1),
               new Ъ3(оТ.FIRE_CORAL_BLOCK, 3, 1, 8, 1),
               new Ъ3(оТ.HORN_CORAL_BLOCK, 3, 1, 8, 1),
               new Ъ3(оТ.TUBE_CORAL_BLOCK, 3, 1, 8, 1),
               new Ъ3(оТ.VINE, 1, 1, 12, 1),
               new Ъ3(оТ.BROWN_MUSHROOM, 1, 1, 12, 1),
               new Ъ3(оТ.RED_MUSHROOM, 1, 1, 12, 1),
               new Ъ3(оТ.LILY_PAD, 1, 2, 5, 1),
               new Ъ3(оТ.SAND, 1, 8, 8, 1),
               new Ъ3(оТ.RED_SAND, 1, 4, 6, 1)
            },
            2,
            new Цж[]{
               new Ъ3(оТ.TROPICAL_FISH_BUCKET, 5, 1, 4, 1),
               new Ъ3(оТ.PUFFERFISH_BUCKET, 5, 1, 4, 1),
               new Ъ3(оТ.PACKED_ICE, 3, 1, 6, 1),
               new Ъ3(оТ.BLUE_ICE, 6, 1, 6, 1),
               new Ъ3(оТ.GUNPOWDER, 1, 1, 8, 1),
               new Ъ3(оТ.PODZOL, 3, 3, 6, 1)
            }
         )
      );
   }

   private static Int2ObjectMap gatAsIntMap(ImmutableMap var0) {
      return new Int2ObjectOpenHashMap(var0);
   }
}
