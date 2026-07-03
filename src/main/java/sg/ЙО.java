package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class ЙО implements BiFunction {
   BiFunction SCHEMA_FACTORY;
   BiFunction NAMESPACED_SCHEMA_FACTORY;
   static DataFixer DATA_FIXER;

   private static DataFixer createFixer() {
      DataFixerBuilder var0 = new DataFixerBuilder(Тщ.getVersion().getWorldVersion());
      addFixers(var0);
      return var0.build(诶У.getBootstrapService());
   }

   public static void жс() {
      SCHEMA_FACTORY = Schema::new;
      NAMESPACED_SCHEMA_FACTORY = СГ::new;
      DATA_FIXER = createFixer();
   }

   private static void addFixers(DataFixerBuilder var0) {
      Schema var1 = var0.addSchema(99, 8Ы::new);
      Schema var2 = var0.addSchema(100, Еп::new);
      var0.addFixer(new ъИ(var2, true));
      Schema var3 = var0.addSchema(101, SCHEMA_FACTORY);
      var0.addFixer(new _0(var3, false));
      Schema var4 = var0.addSchema(102, гщ::new);
      var0.addFixer(new ыс(var4, true));
      var0.addFixer(new 西н(var4, false));
      Schema var5 = var0.addSchema(105, SCHEMA_FACTORY);
      var0.addFixer(new 西о(var5, true));
      Schema var6 = var0.addSchema(106, lЗ::new);
      var0.addFixer(new l8(var6, true));
      Schema var7 = var0.addSchema(107, 3О::new);
      var0.addFixer(new ЛЗ(var7, true));
      Schema var8 = var0.addSchema(108, SCHEMA_FACTORY);
      var0.addFixer(new 9х(var8, true));
      Schema var9 = var0.addSchema(109, SCHEMA_FACTORY);
      var0.addFixer(new 5西(var9, true));
      Schema var10 = var0.addSchema(110, SCHEMA_FACTORY);
      var0.addFixer(new пу(var10, true));
      Schema var11 = var0.addSchema(111, SCHEMA_FACTORY);
      var0.addFixer(new лУ(var11, true));
      Schema var12 = var0.addSchema(113, SCHEMA_FACTORY);
      var0.addFixer(new 必衣(var12, true));
      Schema var13 = var0.addSchema(135, х6::new);
      var0.addFixer(new як(var13, true));
      Schema var14 = var0.addSchema(143, М_::new);
      var0.addFixer(new цН(var14, true));
      Schema var15 = var0.addSchema(147, SCHEMA_FACTORY);
      var0.addFixer(new ХI(var15, true));
      Schema var16 = var0.addSchema(165, SCHEMA_FACTORY);
      var0.addFixer(new 西Ь(var16, true));
      Schema var17 = var0.addSchema(501, 衣1::new);
      var0.addFixer(new O西(var17, "Add 1.10 entities fix", 7з.ENTITY));
      Schema var18 = var0.addSchema(502, SCHEMA_FACTORY);
      var0.addFixer(
         ас.create(
            var18,
            "cooked_fished item renamer",
            var0x -> Objects.equals(СГ.ensureNamespaced(var0x), "minecraft:cooked_fished") ? "minecraft:cooked_fish" : var0x
         )
      );
      var0.addFixer(new а1(var18, false));
      Schema var19 = var0.addSchema(505, SCHEMA_FACTORY);
      var0.addFixer(new ФХ(var19, false));
      Schema var20 = var0.addSchema(700, Лб::new);
      var0.addFixer(new уВ(var20, true));
      Schema var21 = var0.addSchema(701, МН::new);
      var0.addFixer(new МЛ(var21, true));
      Schema var22 = var0.addSchema(702, Уь::new);
      var0.addFixer(new кч(var22, true));
      Schema var23 = var0.addSchema(703, Гф::new);
      var0.addFixer(new дч(var23, true));
      Schema var24 = var0.addSchema(704, оГ::new);
      var0.addFixer(new Св(var24, true));
      Schema var25 = var0.addSchema(705, 弟1::new);
      var0.addFixer(new Ьг(var25, true));
      Schema var26 = var0.addSchema(804, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new жп(var26, true));
      Schema var27 = var0.addSchema(806, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ю5(var27, false));
      Schema var28 = var0.addSchema(808, ее::new);
      var0.addFixer(new O西(var28, "added shulker box", 7з.BLOCK_ENTITY));
      Schema var29 = var0.addSchema(808, 1, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new РЕ(var29, false));
      Schema var30 = var0.addSchema(813, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Фщ(var30, false));
      var0.addFixer(new о弟(var30, false));
      Schema var31 = var0.addSchema(816, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ТИ(var31, false));
      Schema var32 = var0.addSchema(820, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(ас.create(var32, "totem item renamer", rename("minecraft:totem", "minecraft:totem_of_undying")));
      Schema var33 = var0.addSchema(1022, Юи::new);
      var0.addFixer(new щК(var33, "added shoulder entities to players", 7з.PLAYER));
      Schema var34 = var0.addSchema(1125, Ъш::new);
      var0.addFixer(new 3И(var34, true));
      var0.addFixer(new 6Й(var34, false));
      Schema var35 = var0.addSchema(1344, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new лБ(var35, false));
      Schema var36 = var0.addSchema(1446, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЫГ(var36, false));
      Schema var37 = var0.addSchema(1450, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 91(var37, false));
      Schema var38 = var0.addSchema(1451, Ц7::new);
      var0.addFixer(new O西(var38, "AddTrappedChestFix", 7з.BLOCK_ENTITY));
      Schema var39 = var0.addSchema(1451, 1, 6т::new);
      var0.addFixer(new 9诶(var39, true));
      Schema var40 = var0.addSchema(1451, 2, ь弟::new);
      var0.addFixer(new ШИ(var40, true));
      Schema var41 = var0.addSchema(1451, 3, л0::new);
      var0.addFixer(new Ч必(var41, true));
      var0.addFixer(new чч(var41, false));
      Schema var42 = var0.addSchema(1451, 4, Г_::new);
      var0.addFixer(new ЩI(var42, true));
      var0.addFixer(new 3в(var42, false));
      Schema var43 = var0.addSchema(1451, 5, АО::new);
      var0.addFixer(new O西(var43, "RemoveNoteBlockFlowerPotFix", 7з.BLOCK_ENTITY));
      var0.addFixer(new Б1(var43, false));
      var0.addFixer(new юш(var43, false));
      var0.addFixer(new РI(var43, false));
      var0.addFixer(new _Б(var43, false));
      Schema var44 = var0.addSchema(1451, 6, чЩ::new);
      var0.addFixer(new ИЖ(var44, true));
      var0.addFixer(new 2з(var44, false));
      Schema var45 = var0.addSchema(1451, 7, 西Я::new);
      var0.addFixer(new ДЧ(var45, true));
      Schema var46 = var0.addSchema(1451, 7, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new К9(var46, false));
      Schema var47 = var0.addSchema(1456, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Йх(var47, false));
      Schema var48 = var0.addSchema(1458, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 16(var48, false));
      var0.addFixer(new ог(var48, false));
      var0.addFixer(new 28(var48, false));
      Schema var49 = var0.addSchema(1460, Ш衣::new);
      var0.addFixer(new ЮШ(var49, false));
      Schema var50 = var0.addSchema(1466, гш::new);
      var0.addFixer(new ь衣(var50, true));
      Schema var51 = var0.addSchema(1470, Ээ::new);
      var0.addFixer(new O西(var51, "Add 1.13 entities fix", 7з.ENTITY));
      Schema var52 = var0.addSchema(1474, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new дш(var52, false));
      var0.addFixer(
         НК.create(
            var52,
            "Colorless shulker block fixer",
            var0x -> Objects.equals(СГ.ensureNamespaced(var0x), "minecraft:purple_shulker_box") ? "minecraft:shulker_box" : var0x
         )
      );
      var0.addFixer(
         ас.create(
            var52,
            "Colorless shulker item fixer",
            var0x -> Objects.equals(СГ.ensureNamespaced(var0x), "minecraft:purple_shulker_box") ? "minecraft:shulker_box" : var0x
         )
      );
      Schema var53 = var0.addSchema(1475, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         НК.create(var53, "Flowing fixer", rename(ImmutableMap.of("minecraft:flowing_water", "minecraft:water", "minecraft:flowing_lava", "minecraft:lava")))
      );
      Schema var54 = var0.addSchema(1480, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(НК.create(var54, "Rename coral blocks", rename(Цп.field_204918_a)));
      var0.addFixer(ас.create(var54, "Rename coral items", rename(Цп.field_204918_a)));
      Schema var55 = var0.addSchema(1481, 8а::new);
      var0.addFixer(new O西(var55, "Add conduit", 7з.BLOCK_ENTITY));
      Schema var56 = var0.addSchema(1483, 5и::new);
      var0.addFixer(new Юр(var56, true));
      var0.addFixer(ас.create(var56, "Rename pufferfish egg item", rename(Юр.field_207461_a)));
      Schema var57 = var0.addSchema(1484, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         ас.create(
            var57,
            "Rename seagrass items",
            rename(ImmutableMap.of("minecraft:sea_grass", "minecraft:seagrass", "minecraft:tall_sea_grass", "minecraft:tall_seagrass"))
         )
      );
      var0.addFixer(
         НК.create(
            var57,
            "Rename seagrass blocks",
            rename(ImmutableMap.of("minecraft:sea_grass", "minecraft:seagrass", "minecraft:tall_sea_grass", "minecraft:tall_seagrass"))
         )
      );
      var0.addFixer(new фХ(var57, false));
      Schema var58 = var0.addSchema(1486, ъж::new);
      var0.addFixer(new йМ(var58, true));
      var0.addFixer(ас.create(var58, "Rename cod/salmon egg items", rename(йМ.field_209759_b)));
      Schema var59 = var0.addSchema(1487, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         ас.create(
            var59,
            "Rename prismarine_brick(s)_* blocks",
            rename(
               ImmutableMap.of(
                  "minecraft:prismarine_bricks_slab",
                  "minecraft:prismarine_brick_slab",
                  "minecraft:prismarine_bricks_stairs",
                  "minecraft:prismarine_brick_stairs"
               )
            )
         )
      );
      var0.addFixer(
         НК.create(
            var59,
            "Rename prismarine_brick(s)_* items",
            rename(
               ImmutableMap.of(
                  "minecraft:prismarine_bricks_slab",
                  "minecraft:prismarine_brick_slab",
                  "minecraft:prismarine_bricks_stairs",
                  "minecraft:prismarine_brick_stairs"
               )
            )
         )
      );
      Schema var60 = var0.addSchema(1488, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         НК.create(var60, "Rename kelp/kelptop", rename(ImmutableMap.of("minecraft:kelp_top", "minecraft:kelp", "minecraft:kelp", "minecraft:kelp_plant")))
      );
      var0.addFixer(ас.create(var60, "Rename kelptop", rename("minecraft:kelp_top", "minecraft:kelp")));
      var0.addFixer(new lК(var60, false, "Command block block entity custom name fix", 7з.BLOCK_ENTITY, "minecraft:command_block"));
      var0.addFixer(new гр(var60, false, "Command block minecart custom name fix", 7з.ENTITY, "minecraft:commandblock_minecart"));
      var0.addFixer(new рС(var60, false));
      Schema var61 = var0.addSchema(1490, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(НК.create(var61, "Rename melon_block", rename("minecraft:melon_block", "minecraft:melon")));
      var0.addFixer(
         ас.create(
            var61,
            "Rename melon_block/melon/speckled_melon",
            rename(
               ImmutableMap.of(
                  "minecraft:melon_block",
                  "minecraft:melon",
                  "minecraft:melon",
                  "minecraft:melon_slice",
                  "minecraft:speckled_melon",
                  "minecraft:glistering_melon_slice"
               )
            )
         )
      );
      Schema var62 = var0.addSchema(1492, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new В7(var62, false));
      Schema var63 = var0.addSchema(1494, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Кт(var63, false));
      Schema var64 = var0.addSchema(1496, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new хо(var64, false));
      Schema var65 = var0.addSchema(1500, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ец(var65, false));
      Schema var66 = var0.addSchema(1501, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЮЯ(var66, false));
      Schema var67 = var0.addSchema(1502, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЧТ(var67, false));
      Schema var68 = var0.addSchema(1506, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 8Х(var68, false));
      Schema var69 = var0.addSchema(1510, юХ::new);
      var0.addFixer(НК.create(var69, "Block renamening fix", rename(ШO.BLOCK_RENAME_MAP)));
      var0.addFixer(ас.create(var69, "Item renamening fix", rename(ШO.ITEM_RENAME_MAP)));
      var0.addFixer(new ШК(var69, false));
      var0.addFixer(new ШO(var69, true));
      var0.addFixer(new еш(var69, false));
      Schema var70 = var0.addSchema(1514, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Дн(var70, false));
      var0.addFixer(new ЮФ(var70, false));
      var0.addFixer(new а3(var70, false));
      Schema var71 = var0.addSchema(1515, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(НК.create(var71, "Rename coral fan blocks", rename(яР.field_211870_a)));
      Schema var72 = var0.addSchema(1624, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ч_(var72, false));
      Schema var73 = var0.addSchema(1800, в诶::new);
      var0.addFixer(new O西(var73, "Added 1.14 mobs fix", 7з.ENTITY));
      var0.addFixer(ас.create(var73, "Rename dye items", rename(ПФ.field_219828_a)));
      Schema var74 = var0.addSchema(1801, 弟л::new);
      var0.addFixer(new O西(var74, "Added Illager Beast", 7з.ENTITY));
      Schema var75 = var0.addSchema(1802, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         НК.create(
            var75,
            "Rename sign blocks & stone slabs",
            rename(
               ImmutableMap.of(
                  "minecraft:stone_slab",
                  "minecraft:smooth_stone_slab",
                  "minecraft:sign",
                  "minecraft:oak_sign",
                  "minecraft:wall_sign",
                  "minecraft:oak_wall_sign"
               )
            )
         )
      );
      var0.addFixer(
         ас.create(
            var75,
            "Rename sign item & stone slabs",
            rename(ImmutableMap.of("minecraft:stone_slab", "minecraft:smooth_stone_slab", "minecraft:sign", "minecraft:oak_sign"))
         )
      );
      Schema var76 = var0.addSchema(1803, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Ъь(var76, false));
      Schema var77 = var0.addSchema(1904, 衣Л::new);
      var0.addFixer(new O西(var77, "Added Cats", 7з.ENTITY));
      var0.addFixer(new эс(var77, false));
      Schema var78 = var0.addSchema(1905, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new IП(var78, false));
      Schema var79 = var0.addSchema(1906, ЮТ::new);
      var0.addFixer(new O西(var79, "Add POI Blocks", 7з.BLOCK_ENTITY));
      Schema var80 = var0.addSchema(1909, ФЦ::new);
      var0.addFixer(new O西(var80, "Add jigsaw", 7з.BLOCK_ENTITY));
      Schema var81 = var0.addSchema(1911, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new л(var81, false));
      Schema var82 = var0.addSchema(1917, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЦЙ(var82, false));
      Schema var83 = var0.addSchema(1918, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ыЮ(var83, "minecraft:villager"));
      var0.addFixer(new ыЮ(var83, "minecraft:zombie_villager"));
      Schema var84 = var0.addSchema(1920, ЛН::new);
      var0.addFixer(new OУ(var84, false));
      var0.addFixer(new O西(var84, "Add campfire", 7з.BLOCK_ENTITY));
      Schema var85 = var0.addSchema(1925, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Юь(var85, false));
      Schema var86 = var0.addSchema(1928, Тр::new);
      var0.addFixer(new тф(var86, true));
      var0.addFixer(ас.create(var86, "Rename ravager egg item", rename(тф.field_219829_a)));
      Schema var87 = var0.addSchema(1929, 0Н::new);
      var0.addFixer(new O西(var87, "Add Wandering Trader and Trader Llama", 7з.ENTITY));
      Schema var88 = var0.addSchema(1931, иР::new);
      var0.addFixer(new O西(var88, "Added Fox", 7з.ENTITY));
      Schema var89 = var0.addSchema(1936, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Г6(var89, false));
      Schema var90 = var0.addSchema(1946, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new у衣(var90, false));
      Schema var91 = var0.addSchema(1948, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЫМ(var91, false));
      Schema var92 = var0.addSchema(1953, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new зщ(var92, false));
      Schema var93 = var0.addSchema(1955, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new А西(var93, false));
      var0.addFixer(new Пч(var93, false));
      Schema var94 = var0.addSchema(1961, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 2诶(var94, false));
      Schema var95 = var0.addSchema(1963, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new п8(var95, false));
      Schema var96 = var0.addSchema(2100, ПН::new);
      var0.addFixer(new O西(var96, "Added Bee and Bee Stinger", 7з.ENTITY));
      var0.addFixer(new O西(var96, "Add beehive", 7з.BLOCK_ENTITY));
      var0.addFixer(new нз(var96, false, "Rename sugar recipe", rename("minecraft:sugar", "sugar_from_sugar_cane")));
      var0.addFixer(
         new нВ(var96, false, "Rename sugar recipe advancement", rename("minecraft:recipes/misc/sugar", "minecraft:recipes/misc/sugar_from_sugar_cane"))
      );
      Schema var97 = var0.addSchema(2202, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЭЮ(var97, false));
      Schema var98 = var0.addSchema(2209, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(ас.create(var98, "Rename bee_hive item to beehive", rename("minecraft:bee_hive", "minecraft:beehive")));
      var0.addFixer(new 弟Й(var98));
      var0.addFixer(НК.create(var98, "Rename bee_hive block to beehive", rename("minecraft:bee_hive", "minecraft:beehive")));
      Schema var99 = var0.addSchema(2211, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 2Я(var99, false));
      Schema var100 = var0.addSchema(2218, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new юы(var100, false));
      Schema var101 = var0.addSchema(2501, ВИ::new);
      var0.addFixer(new К西(var101, true));
      Schema var102 = var0.addSchema(2502, яй::new);
      var0.addFixer(new O西(var102, "Added Hoglin", 7з.ENTITY));
      Schema var103 = var0.addSchema(2503, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new лЛ(var103, false));
      var0.addFixer(new нВ(var103, false, "Composter category change", rename("minecraft:recipes/misc/composter", "minecraft:recipes/decorations/composter")));
      Schema var104 = var0.addSchema(2505, _6::new);
      var0.addFixer(new O西(var104, "Added Piglin", 7з.ENTITY));
      var0.addFixer(new С0(var104, "minecraft:villager"));
      Schema var105 = var0.addSchema(2508, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         ас.create(
            var105,
            "Renamed fungi items to fungus",
            rename(ImmutableMap.of("minecraft:warped_fungi", "minecraft:warped_fungus", "minecraft:crimson_fungi", "minecraft:crimson_fungus"))
         )
      );
      var0.addFixer(
         НК.create(
            var105,
            "Renamed fungi blocks to fungus",
            rename(ImmutableMap.of("minecraft:warped_fungi", "minecraft:warped_fungus", "minecraft:crimson_fungi", "minecraft:crimson_fungus"))
         )
      );
      Schema var106 = var0.addSchema(2509, жХ::new);
      var0.addFixer(new Щж(var106));
      var0.addFixer(ас.create(var106, "Rename zombie pigman egg item", rename(Щж.field_233242_a_)));
      Schema var107 = var0.addSchema(2511, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 西м(var107));
      Schema var108 = var0.addSchema(2514, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new яЬ(var108));
      var0.addFixer(new дЕ(var108));
      var0.addFixer(new И_(var108));
      var0.addFixer(new Юс(var108));
      var0.addFixer(new Ош(var108));
      var0.addFixer(new ЖМ(var108));
      Schema var109 = var0.addSchema(2516, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new жц(var109, "minecraft:villager"));
      var0.addFixer(new жц(var109, "minecraft:zombie_villager"));
      Schema var110 = var0.addSchema(2518, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new вч(var110, false));
      var0.addFixer(new Лк(var110, false));
      Schema var111 = var0.addSchema(2519, ыИ::new);
      var0.addFixer(new O西(var111, "Added Strider", 7з.ENTITY));
      Schema var112 = var0.addSchema(2522, 4Н::new);
      var0.addFixer(new O西(var112, "Added Zoglin", 7з.ENTITY));
      Schema var113 = var0.addSchema(2523, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЗЯ(var113));
      Schema var114 = var0.addSchema(2527, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new фЮ(var114));
      Schema var115 = var0.addSchema(2528, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(
         ас.create(
            var115,
            "Rename soul fire torch and soul fire lantern",
            rename(ImmutableMap.of("minecraft:soul_fire_torch", "minecraft:soul_torch", "minecraft:soul_fire_lantern", "minecraft:soul_lantern"))
         )
      );
      var0.addFixer(
         НК.create(
            var115,
            "Rename soul fire torch and soul fire lantern",
            rename(
               ImmutableMap.of(
                  "minecraft:soul_fire_torch",
                  "minecraft:soul_torch",
                  "minecraft:soul_fire_wall_torch",
                  "minecraft:soul_wall_torch",
                  "minecraft:soul_fire_lantern",
                  "minecraft:soul_lantern"
               )
            )
         )
      );
      Schema var116 = var0.addSchema(2529, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new д西(var116, false));
      Schema var117 = var0.addSchema(2531, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 诶е(var117));
      Schema var118 = var0.addSchema(2533, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Мв(var118));
      Schema var119 = var0.addSchema(2535, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new А1(var119));
      Schema var120 = var0.addSchema(2550, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new щп(var120));
      Schema var121 = var0.addSchema(2551, аю::new);
      var0.addFixer(new щК(var121, "add types to WorldGenData", 7з.WORLD_GEN_SETTINGS));
      Schema var122 = var0.addSchema(2552, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new ЦЧ(var122, false, "Nether biome rename", ImmutableMap.of("minecraft:nether", "minecraft:nether_wastes")));
      Schema var123 = var0.addSchema(2553, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new 0弟(var123, false));
      Schema var124 = var0.addSchema(2558, NAMESPACED_SCHEMA_FACTORY);
      var0.addFixer(new Шl(var124, false));
      var0.addFixer(new нУ(var124, false, "Rename swapHands setting", "key_key.swapHands", "key_key.swapOffhand"));
      Schema var125 = var0.addSchema(2568, 6Ч::new);
      var0.addFixer(new O西(var125, "Added Piglin Brute", 7з.ENTITY));
   }

   public static DataFixer getDataFixer() {
      return DATA_FIXER;
   }

   private static UnaryOperator rename(String var0, String var1) {
      return var2 -> Objects.equals(var2, var0) ? var1 : var2;
   }

   private static UnaryOperator rename(Map var0) {
      return var1 -> var0.getOrDefault(var1, var1);
   }
}
