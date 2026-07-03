package sg;

import java.util.function.Supplier;

public class 诶Т implements Supplier {
   public static void withLavaAndWaterSprings(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_WATER);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA);
   }

   public static void withOverworldOres(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_COAL);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_IRON);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_GOLD);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_REDSTONE);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_DIAMOND);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_LAPIS);
   }

   public static void withInfestedStone(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_INFESTED);
   }

   public static void withMushroomBiomeVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.MUSHROOM_FIELD_VEGETATION);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BROWN_MUSHROOM_TAIGA);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.RED_MUSHROOM_TAIGA);
   }

   public static void withColdKelp(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.KELP_COLD);
   }

   public static void withBadlandsOakTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.OAK_BADLANDS);
   }

   public static void withNormalMushroomGeneration(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BROWN_MUSHROOM_NORMAL);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.RED_MUSHROOM_NORMAL);
   }

   public static void withSparseBerries(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_BERRY_SPARSE);
   }

   public static void withOceanMobs(д6$Л var0, int var1, int var2, int var3) {
      var0.withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.SQUID, var1, 1, var2));
      var0.withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.COD, var3, 3, 6));
      withBatsAndHostiles(var0);
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.DROWNED, 5, 1, 1));
   }

   public static void withTallBirches(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BIRCH_TALL);
   }

   public static void withTaigaGrassVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_TAIGA_2);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BROWN_MUSHROOM_TAIGA);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.RED_MUSHROOM_TAIGA);
   }

   public static void withBadlandsGrassAndBush(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_BADLANDS);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_DEAD_BUSH_BADLANDS);
   }

   public static void withDebrisOre(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_DEBRIS_LARGE);
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_DEBRIS_SMALL);
   }

   public static void withCommonOverworldBlocks(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_DIRT);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_GRAVEL);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_GRANITE);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_DIORITE);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_ANDESITE);
   }

   public static void withShatteredSavannaTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_SHATTERED_SAVANNA);
   }

   public static void withDisks(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.DISK_SAND);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.DISK_CLAY);
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.DISK_GRAVEL);
   }

   public static void withBambooVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BAMBOO);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BAMBOO_VEGETATION);
   }

   public static void withBadlandsStructures(цО$西 var0) {
      var0.withStructure(фФ.field_244137_c);
      var0.withStructure(фФ.field_244145_k);
   }

   public static void withChanceBerries(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_BERRY_DECORATED);
   }

   public static void withJungleTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_JUNGLE);
   }

   public static void withNoiseTallGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_TALL_GRASS_2);
   }

   public static void withSavannaGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_SAVANNA);
   }

   public static void withAllForestFlowerGeneration(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.FOREST_FLOWER_VEGETATION);
   }

   public static void withLavaAndWaterLakes(цО$西 var0) {
      var0.withFeature(ДO.LAKES, 西С.LAKE_WATER);
      var0.withFeature(ДO.LAKES, 西С.LAKE_LAVA);
   }

   public static void withBadlandsGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_BADLANDS);
   }

   public static void withNormalGrassPatch(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_NORMAL);
   }

   public static void withStrongholdAndMineshaft(цО$西 var0) {
      var0.withStructure(фФ.field_244136_b);
      var0.withStructure(фФ.field_244145_k);
   }

   public static void withSpawnsWithExtraChickens(д6$Л var0) {
      withPassiveMobs(var0);
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.CHICKEN, 10, 4, 4));
      withBatsAndHostiles(var0);
   }

   public static void withWarmKelp(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.KELP_WARM);
   }

   public static void withCommonNetherBlocks(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_GRAVEL_NETHER);
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_BLACKSTONE);
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_GOLD_NETHER);
      var0.withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_QUARTZ_NETHER);
      withDebrisOre(var0);
   }

   public static void withEmeraldOre(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_EMERALD);
   }

   public static void withHostileMobs(д6$Л var0, int var1, int var2, int var3) {
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.SPIDER, 100, 4, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.ZOMBIE, var1, 4, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.ZOMBIE_VILLAGER, var2, 1, 1));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.SKELETON, var3, 4, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.CREEPER, 100, 4, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.SLIME, 100, 4, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.ENDERMAN, 10, 1, 4));
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.WITCH, 5, 1, 1));
   }

   public static void withLargeFern(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_LARGE_FERN);
   }

   public static void withSimpleSeagrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.SEAGRASS_SIMPLE);
   }

   public static void withWarmFlowers(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.FLOWER_WARM);
   }

   public static void withOceanCavesAndCanyons(цО$西 var0) {
      var0.withCarver(Ъ5$西.AIR, Н西.field_243769_c);
      var0.withCarver(Ъ5$西.AIR, Н西.field_243768_b);
      var0.withCarver(Ъ5$西.LIQUID, Н西.field_243770_d);
      var0.withCarver(Ъ5$西.LIQUID, Н西.field_243771_e);
   }

   public static void withSnowySpruces(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.SPRUCE_SNOWY);
   }

   public static void withSwampSugarcaneAndPumpkin(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUGAR_CANE_SWAMP);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_PUMPKIN);
   }

   public static void withTreesInWater(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_WATER);
   }

   public static void withExtraGoldOre(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.ORE_GOLD_EXTRA);
   }

   public static void withLavaLakes(цО$西 var0) {
      var0.withFeature(ДO.LAKES, 西С.LAKE_LAVA);
   }

   public static void withGiantTaigaGrassVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_TAIGA);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_DEAD_BUSH);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BROWN_MUSHROOM_GIANT);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.RED_MUSHROOM_GIANT);
   }

   public static void withMountainEdgeTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_MOUNTAIN_EDGE);
   }

   public static void withIcebergs(цО$西 var0) {
      var0.withFeature(ДO.LOCAL_MODIFICATIONS, 西С.ICEBERG_PACKED);
      var0.withFeature(ДO.LOCAL_MODIFICATIONS, 西С.ICEBERG_BLUE);
   }

   public static void withTaigaVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TAIGA_VEGETATION);
   }

   public static void withEndermen(д6$Л var0) {
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.ENDERMAN, 10, 4, 4));
   }

   public static void withMonsterRoom(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_STRUCTURES, 西С.MONSTER_ROOM);
   }

   public static void withCavesAndCanyons(цО$西 var0) {
      var0.withCarver(Ъ5$西.AIR, Н西.field_243767_a);
      var0.withCarver(Ъ5$西.AIR, Н西.field_243768_b);
   }

   public static void withSpawnsWithHorseAndDonkey(д6$Л var0) {
      withPassiveMobs(var0);
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.HORSE, 5, 2, 6));
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.DONKEY, 1, 1, 3));
      withBatsAndHostiles(var0);
   }

   public static void withDefaultFlowers(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.FLOWER_DEFAULT);
   }

   public static void withMountainTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_MOUNTAIN);
   }

   public static void withTallGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_TALL_GRASS);
   }

   public static void withBirchTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_BIRCH);
   }

   public static void withSwampVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.SWAMP_TREE);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.FLOWER_SWAMP);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_NORMAL);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_DEAD_BUSH);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_WATERLILLY);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BROWN_MUSHROOM_SWAMP);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.RED_MUSHROOM_SWAMP);
   }

   public static void withJungleEdgeTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_JUNGLE_EDGE);
   }

   public static void withBadlandsVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUGAR_CANE_BADLANDS);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_PUMPKIN);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_CACTUS_DECORATED);
   }

   public static void withForestRocks(цО$西 var0) {
      var0.withFeature(ДO.LOCAL_MODIFICATIONS, 西С.FOREST_ROCK);
   }

   public static void withDesertWells(цО$西 var0) {
      var0.withFeature(ДO.SURFACE_STRUCTURES, 西С.DESERT_WELL);
   }

   public static void withFossils(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_STRUCTURES, 西С.FOSSIL);
   }

   public static void withSnowyBiomeMobs(д6$Л var0) {
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.RABBIT, 10, 2, 3));
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.POLAR_BEAR, 1, 1, 2));
      withBats(var0);
      withHostileMobs(var0, 95, 5, 20);
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.STRAY, 80, 4, 4));
   }

   public static void withPassiveMobs(д6$Л var0) {
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.SHEEP, 12, 4, 4));
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.PIG, 10, 4, 4));
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.CHICKEN, 10, 4, 4));
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.COW, 8, 4, 4));
   }

   public static void withOceanStructures(цО$西 var0) {
      var0.withStructure(фФ.field_244136_b);
      var0.withStructure(фФ.field_244142_h);
   }

   public static void withBlueIce(цО$西 var0) {
      var0.withFeature(ДO.SURFACE_STRUCTURES, 西С.BLUE_ICE);
   }

   public static void withForestBirchTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BIRCH_OTHER);
   }

   public static void withMooshroomsAndBats(д6$Л var0) {
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.MOOSHROOM, 8, 4, 8));
      withBats(var0);
   }

   public static void withLightBambooVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.BAMBOO_LIGHT);
   }

   public static void withDesertVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUGAR_CANE_DESERT);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_PUMPKIN);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_CACTUS_DESERT);
   }

   public static void withForestGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_FOREST);
   }

   public static void withBats(д6$Л var0) {
      var0.withSpawner(вЦ.AMBIENT, new д6$ф(1Х.BAT, 10, 8, 8));
   }

   public static void withDesertMobs(д6$Л var0) {
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.RABBIT, 4, 2, 3));
      withBats(var0);
      withHostileMobs(var0, 19, 1, 100);
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.HUSK, 80, 4, 4));
   }

   public static void withFrozenTopLayer(цО$西 var0) {
      var0.withFeature(ДO.TOP_LAYER_MODIFICATION, 西С.FREEZE_TOP_LAYER);
   }

   public static void withSugarCaneAndPumpkins(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUGAR_CANE);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_PUMPKIN);
   }

   public static void withMelonPatchesAndVines(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_MELON);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.VINES);
   }

   public static void withBatsAndHostiles(д6$Л var0) {
      withBats(var0);
      withHostileMobs(var0, 95, 5, 100);
   }

   public static void withJungleGrass(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_JUNGLE);
   }

   public static void withClayDisks(цО$西 var0) {
      var0.withFeature(ДO.UNDERGROUND_ORES, 西С.DISK_CLAY);
   }

   public static void withDesertDeadBushes(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_DEAD_BUSH_2);
   }

   public static void withWarmOceanMobs(д6$Л var0, int var1, int var2) {
      var0.withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.SQUID, var1, var2, 4));
      var0.withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.TROPICAL_FISH, 25, 8, 8));
      var0.withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.DOLPHIN, 2, 1, 2));
      withBatsAndHostiles(var0);
   }

   public static void withPlainGrassVegetation(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PLAIN_VEGETATION);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.FLOWER_PLAIN_DECORATED);
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_GRASS_PLAIN);
   }

   public static void withSavannaTrees(цО$西 var0) {
      var0.withFeature(ДO.VEGETAL_DECORATION, 西С.TREES_SAVANNA);
   }
}
