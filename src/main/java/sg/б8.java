package sg;

import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.function.Function;

public abstract class б8 implements Function {
   Int2ObjectMap idToKeyMap;
   1У PLAINS;
   1У THE_VOID;

   public static void ЩГ() {
      idToKeyMap = new Int2ObjectArrayMap();
      PLAINS = register(1, Бк.PLAINS, щ1.makePlainsBiome(false));
      THE_VOID = register(127, Бк.THE_VOID, щ1.makeVoidBiome());
      register(0, Бк.OCEAN, щ1.makeOceanBiome(false));
      register(2, Бк.DESERT, щ1.makeDesertBiome(0.125F, 0.05F, true, true, true));
      register(3, Бк.MOUNTAINS, щ1.makeMountainBiome(1.0F, 0.5F, чЧ.field_244181_m, false));
      register(4, Бк.FOREST, щ1.makeForestBiome(0.1F, 0.2F));
      register(5, Бк.TAIGA, щ1.makeTaigaBiome(0.2F, 0.2F, false, false, true, false));
      register(6, Бк.SWAMP, щ1.makeGenericSwampBiome(-0.2F, 0.1F, false));
      register(7, Бк.RIVER, щ1.makeRiverBiome(-0.5F, 0.0F, 0.5F, 4159204, false));
      register(8, Бк.NETHER_WASTES, щ1.makeNetherWastesBiome());
      register(9, Бк.THE_END, щ1.makeTheEndBiome());
      register(10, Бк.FROZEN_OCEAN, щ1.makeFrozenOceanBiome(false));
      register(11, Бк.FROZEN_RIVER, щ1.makeRiverBiome(-0.5F, 0.0F, 0.0F, 3750089, true));
      register(12, Бк.SNOWY_TUNDRA, щ1.makeSnowyBiome(0.125F, 0.05F, false, false));
      register(13, Бк.SNOWY_MOUNTAINS, щ1.makeSnowyBiome(0.45F, 0.3F, false, true));
      register(14, Бк.MUSHROOM_FIELDS, щ1.makeMushroomBiome(0.2F, 0.3F));
      register(15, Бк.MUSHROOM_FIELD_SHORE, щ1.makeMushroomBiome(0.0F, 0.025F));
      register(16, Бк.BEACH, щ1.makeGenericBeachBiome(0.0F, 0.025F, 0.8F, 0.4F, 4159204, false, false));
      register(17, Бк.DESERT_HILLS, щ1.makeDesertBiome(0.45F, 0.3F, false, true, false));
      register(18, Бк.WOODED_HILLS, щ1.makeForestBiome(0.45F, 0.3F));
      register(19, Бк.TAIGA_HILLS, щ1.makeTaigaBiome(0.45F, 0.3F, false, false, false, false));
      register(20, Бк.MOUNTAIN_EDGE, щ1.makeMountainBiome(0.8F, 0.3F, чЧ.field_244178_j, true));
      register(21, Бк.JUNGLE, щ1.makeJungleBiome());
      register(22, Бк.JUNGLE_HILLS, щ1.makeJungleHillsBiome());
      register(23, Бк.JUNGLE_EDGE, щ1.makeJungleEdgeBiome());
      register(24, Бк.DEEP_OCEAN, щ1.makeOceanBiome(true));
      register(25, Бк.STONE_SHORE, щ1.makeGenericBeachBiome(0.1F, 0.8F, 0.2F, 0.3F, 4159204, false, true));
      register(26, Бк.SNOWY_BEACH, щ1.makeGenericBeachBiome(0.0F, 0.025F, 0.05F, 0.3F, 4020182, true, false));
      register(27, Бк.BIRCH_FOREST, щ1.makeBirchForestBiome(0.1F, 0.2F, false));
      register(28, Бк.BIRCH_FOREST_HILLS, щ1.makeBirchForestBiome(0.45F, 0.3F, false));
      register(29, Бк.DARK_FOREST, щ1.makeDarkForestBiome(0.1F, 0.2F, false));
      register(30, Бк.SNOWY_TAIGA, щ1.makeTaigaBiome(0.2F, 0.2F, true, false, false, true));
      register(31, Бк.SNOWY_TAIGA_HILLS, щ1.makeTaigaBiome(0.45F, 0.3F, true, false, false, false));
      register(32, Бк.GIANT_TREE_TAIGA, щ1.makeGiantTaigaBiome(0.2F, 0.2F, 0.3F, false));
      register(33, Бк.GIANT_TREE_TAIGA_HILLS, щ1.makeGiantTaigaBiome(0.45F, 0.3F, 0.3F, false));
      register(34, Бк.WOODED_MOUNTAINS, щ1.makeMountainBiome(1.0F, 0.5F, чЧ.field_244178_j, true));
      register(35, Бк.SAVANNA, щ1.makeGenericSavannaBiome(0.125F, 0.05F, 1.2F, false, false));
      register(36, Бк.SAVANNA_PLATEAU, щ1.makeSavannaPlateauBiome());
      register(37, Бк.BADLANDS, щ1.makeBadlandsBiome(0.1F, 0.2F, false));
      register(38, Бк.WOODED_BADLANDS_PLATEAU, щ1.makeWoodedBadlandsPlateauBiome(1.5F, 0.025F));
      register(39, Бк.BADLANDS_PLATEAU, щ1.makeBadlandsBiome(1.5F, 0.025F, true));
      register(40, Бк.SMALL_END_ISLANDS, щ1.makeSmallEndIslandsBiome());
      register(41, Бк.END_MIDLANDS, щ1.makeEndMidlandsBiome());
      register(42, Бк.END_HIGHLANDS, щ1.makeEndHighlandsBiome());
      register(43, Бк.END_BARRENS, щ1.makeEndBarrensBiome());
      register(44, Бк.WARM_OCEAN, щ1.makeWarmOceanBiome());
      register(45, Бк.LUKEWARM_OCEAN, щ1.makeLukewarmOceanBiome(false));
      register(46, Бк.COLD_OCEAN, щ1.makeColdOceanBiome(false));
      register(47, Бк.DEEP_WARM_OCEAN, щ1.makeDeepWarmOceanBiome());
      register(48, Бк.DEEP_LUKEWARM_OCEAN, щ1.makeLukewarmOceanBiome(true));
      register(49, Бк.DEEP_COLD_OCEAN, щ1.makeColdOceanBiome(true));
      register(50, Бк.DEEP_FROZEN_OCEAN, щ1.makeFrozenOceanBiome(true));
      register(129, Бк.SUNFLOWER_PLAINS, щ1.makePlainsBiome(true));
      register(130, Бк.DESERT_LAKES, щ1.makeDesertBiome(0.225F, 0.25F, false, false, false));
      register(131, Бк.GRAVELLY_MOUNTAINS, щ1.makeMountainBiome(1.0F, 0.5F, чЧ.field_244179_k, false));
      register(132, Бк.FLOWER_FOREST, щ1.makeFlowerForestBiome());
      register(133, Бк.TAIGA_MOUNTAINS, щ1.makeTaigaBiome(0.3F, 0.4F, false, true, false, false));
      register(134, Бк.SWAMP_HILLS, щ1.makeGenericSwampBiome(-0.1F, 0.3F, true));
      register(140, Бк.ICE_SPIKES, щ1.makeSnowyBiome(0.425F, 0.45000002F, true, false));
      register(149, Бк.MODIFIED_JUNGLE, щ1.makeModifiedJungleBiome());
      register(151, Бк.MODIFIED_JUNGLE_EDGE, щ1.makeModifiedJungleEdgeBiome());
      register(155, Бк.TALL_BIRCH_FOREST, щ1.makeBirchForestBiome(0.2F, 0.4F, true));
      register(156, Бк.TALL_BIRCH_HILLS, щ1.makeBirchForestBiome(0.55F, 0.5F, true));
      register(157, Бк.DARK_FOREST_HILLS, щ1.makeDarkForestBiome(0.2F, 0.4F, true));
      register(158, Бк.SNOWY_TAIGA_MOUNTAINS, щ1.makeTaigaBiome(0.3F, 0.4F, true, true, false, false));
      register(160, Бк.GIANT_SPRUCE_TAIGA, щ1.makeGiantTaigaBiome(0.2F, 0.2F, 0.25F, true));
      register(161, Бк.GIANT_SPRUCE_TAIGA_HILLS, щ1.makeGiantTaigaBiome(0.2F, 0.2F, 0.25F, true));
      register(162, Бк.MODIFIED_GRAVELLY_MOUNTAINS, щ1.makeMountainBiome(1.0F, 0.5F, чЧ.field_244179_k, false));
      register(163, Бк.SHATTERED_SAVANNA, щ1.makeGenericSavannaBiome(0.3625F, 1.225F, 1.1F, true, true));
      register(164, Бк.SHATTERED_SAVANNA_PLATEAU, щ1.makeGenericSavannaBiome(1.05F, 1.2125001F, 1.0F, true, true));
      register(165, Бк.ERODED_BADLANDS, щ1.makeErodedBadlandsBiome());
      register(166, Бк.MODIFIED_WOODED_BADLANDS_PLATEAU, щ1.makeWoodedBadlandsPlateauBiome(0.45F, 0.3F));
      register(167, Бк.MODIFIED_BADLANDS_PLATEAU, щ1.makeBadlandsBiome(0.45F, 0.3F, true));
      register(168, Бк.BAMBOO_JUNGLE, щ1.makeBambooJungleBiome());
      register(169, Бк.BAMBOO_JUNGLE_HILLS, щ1.makeBambooJungleHillsBiome());
      register(170, Бк.SOUL_SAND_VALLEY, щ1.makeSoulSandValleyBiome());
      register(171, Бк.CRIMSON_FOREST, щ1.makeCrimsonForestBiome());
      register(172, Бк.WARPED_FOREST, щ1.makeWarpedForestBiome());
      register(173, Бк.BASALT_DELTAS, щ1.makeBasaltDeltasBiome());
   }

   public static мд getKeyFromID(int var0) {
      return (мд)idToKeyMap.get(var0);
   }

   private static 1У register(int var0, мд var1, 1У var2) {
      idToKeyMap.put(var0, var1);
      return (1У)кЯ.register(кЯ.BIOME, var0, var1, var2);
   }
}
