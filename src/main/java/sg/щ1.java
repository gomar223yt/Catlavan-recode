package sg;

import java.util.function.Function;

public class щ1 implements Function {
   private static д6$Л getStandardMobSpawnBuilder() {
      д6$Л var0 = new д6$Л();
      诶Т.withPassiveMobs(var0);
      诶Т.withBatsAndHostiles(var0);
      return var0;
   }

   public static 1У makeVoidBiome() {
      цО$西 var0 = new цО$西().withSurfaceBuilder(чЧ.field_244184_p);
      var0.withFeature(ДO.TOP_LAYER_MODIFICATION, 西С.VOID_START_PLATFORM);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NONE)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(0.5F)
         .downfall(0.5F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.5F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(д6.EMPTY)
         .withGenerationSettings(var0.build())
         .build();
   }

   private static 1У makeGenericOceanBiome(д6$Л var0, int var1, int var2, boolean var3, цО$西 var4) {
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.OCEAN)
         .depth(var3 ? -1.8F : -1.0F)
         .scale(0.1F)
         .temperature(0.5F)
         .downfall(0.5F)
         .setEffects(
            new м1$И()
               .setWaterColor(var1)
               .setWaterFogColor(var2)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.5F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var0.copy())
         .withGenerationSettings(var4.build())
         .build();
   }

   private static цО$西 getOceanGenerationSettingsBuilder(ф5 var0, boolean var1, boolean var2, boolean var3) {
      цО$西 var4 = new цО$西().withSurfaceBuilder(var0);
      сI var5 = var2 ? фФ.field_244148_n : фФ.field_244147_m;
      if (var3) {
         if (var1) {
            var4.withStructure(фФ.field_244146_l);
         }

         诶Т.withOceanStructures(var4);
         var4.withStructure(var5);
      } else {
         var4.withStructure(var5);
         if (var1) {
            var4.withStructure(фФ.field_244146_l);
         }

         诶Т.withOceanStructures(var4);
      }

      var4.withStructure(фФ.field_244133_D);
      诶Т.withOceanCavesAndCanyons(var4);
      诶Т.withLavaAndWaterLakes(var4);
      诶Т.withMonsterRoom(var4);
      诶Т.withCommonOverworldBlocks(var4);
      诶Т.withOverworldOres(var4);
      诶Т.withDisks(var4);
      诶Т.withTreesInWater(var4);
      诶Т.withDefaultFlowers(var4);
      诶Т.withBadlandsGrass(var4);
      诶Т.withNormalMushroomGeneration(var4);
      诶Т.withSugarCaneAndPumpkins(var4);
      诶Т.withLavaAndWaterSprings(var4);
      return var4;
   }

   public static 1У makeForestBiome(float var0, float var1) {
      д6$Л var2 = getStandardMobSpawnBuilder().withSpawner(вЦ.CREATURE, new д6$ф(1Х.WOLF, 5, 4, 4)).isValidSpawnBiomeForPlayer();
      return makeGenericForestBiome(var0, var1, false, var2);
   }

   private static 1У makeGenericSavannaBiome(float var0, float var1, float var2, boolean var3, boolean var4, д6$Л var5) {
      цО$西 var6 = new цО$西().withSurfaceBuilder(var4 ? чЧ.field_244186_r : чЧ.field_244178_j);
      if (!var3 && !var4) {
         var6.withStructure(фФ.field_244156_v).withStructure(фФ.field_244135_a);
      }

      诶Т.withStrongholdAndMineshaft(var6);
      var6.withStructure(var3 ? фФ.field_244132_C : фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var6);
      诶Т.withLavaAndWaterLakes(var6);
      诶Т.withMonsterRoom(var6);
      if (!var4) {
         诶Т.withTallGrass(var6);
      }

      诶Т.withCommonOverworldBlocks(var6);
      诶Т.withOverworldOres(var6);
      诶Т.withDisks(var6);
      if (var4) {
         诶Т.withShatteredSavannaTrees(var6);
         诶Т.withDefaultFlowers(var6);
         诶Т.withNormalGrassPatch(var6);
      } else {
         诶Т.withSavannaTrees(var6);
         诶Т.withWarmFlowers(var6);
         诶Т.withSavannaGrass(var6);
      }

      诶Т.withNormalMushroomGeneration(var6);
      诶Т.withSugarCaneAndPumpkins(var6);
      诶Т.withLavaAndWaterSprings(var6);
      诶Т.withFrozenTopLayer(var6);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.SAVANNA)
         .depth(var0)
         .scale(var1)
         .temperature(var2)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var2))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var5.copy())
         .withGenerationSettings(var6.build())
         .build();
   }

   public static 1У makeSnowyBiome(float var0, float var1, boolean var2, boolean var3) {
      д6$Л var4 = new д6$Л().withCreatureSpawnProbability(0.07F);
      诶Т.withSnowyBiomeMobs(var4);
      цО$西 var5 = new цО$西().withSurfaceBuilder(var2 ? чЧ.field_244180_l : чЧ.field_244178_j);
      if (!var2 && !var3) {
         var5.withStructure(фФ.field_244157_w).withStructure(фФ.field_244141_g);
      }

      诶Т.withStrongholdAndMineshaft(var5);
      if (!var2 && !var3) {
         var5.withStructure(фФ.field_244135_a);
      }

      var5.withStructure(var3 ? фФ.field_244132_C : фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var5);
      诶Т.withLavaAndWaterLakes(var5);
      诶Т.withMonsterRoom(var5);
      if (var2) {
         var5.withFeature(ДO.SURFACE_STRUCTURES, 西С.ICE_SPIKE);
         var5.withFeature(ДO.SURFACE_STRUCTURES, 西С.ICE_PATCH);
      }

      诶Т.withCommonOverworldBlocks(var5);
      诶Т.withOverworldOres(var5);
      诶Т.withDisks(var5);
      诶Т.withSnowySpruces(var5);
      诶Т.withDefaultFlowers(var5);
      诶Т.withBadlandsGrass(var5);
      诶Т.withNormalMushroomGeneration(var5);
      诶Т.withSugarCaneAndPumpkins(var5);
      诶Т.withLavaAndWaterSprings(var5);
      诶Т.withFrozenTopLayer(var5);
      return new 1У$И()
         .precipitation(1У$Й.SNOW)
         .category(1У$ы.ICY)
         .depth(var0)
         .scale(var1)
         .temperature(0.0F)
         .downfall(0.5F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.0F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var4.copy())
         .withGenerationSettings(var5.build())
         .build();
   }

   public static 1У makeMountainBiome(float var0, float var1, ф5 var2, boolean var3) {
      д6$Л var4 = new д6$Л();
      诶Т.withPassiveMobs(var4);
      var4.withSpawner(вЦ.CREATURE, new д6$ф(1Х.LLAMA, 5, 4, 6));
      诶Т.withBatsAndHostiles(var4);
      цО$西 var5 = new цО$西().withSurfaceBuilder(var2);
      诶Т.withStrongholdAndMineshaft(var5);
      var5.withStructure(фФ.field_244132_C);
      诶Т.withCavesAndCanyons(var5);
      诶Т.withLavaAndWaterLakes(var5);
      诶Т.withMonsterRoom(var5);
      诶Т.withCommonOverworldBlocks(var5);
      诶Т.withOverworldOres(var5);
      诶Т.withDisks(var5);
      if (var3) {
         诶Т.withMountainEdgeTrees(var5);
      } else {
         诶Т.withMountainTrees(var5);
      }

      诶Т.withDefaultFlowers(var5);
      诶Т.withBadlandsGrass(var5);
      诶Т.withNormalMushroomGeneration(var5);
      诶Т.withSugarCaneAndPumpkins(var5);
      诶Т.withLavaAndWaterSprings(var5);
      诶Т.withEmeraldOre(var5);
      诶Т.withInfestedStone(var5);
      诶Т.withFrozenTopLayer(var5);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.EXTREME_HILLS)
         .depth(var0)
         .scale(var1)
         .temperature(0.2F)
         .downfall(0.3F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.2F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var4.copy())
         .withGenerationSettings(var5.build())
         .build();
   }

   public static 1У makeJungleHillsBiome() {
      return makeGenericJungleBiome(0.45F, 0.3F, 10, 1, 1);
   }

   public static 1У makeMushroomBiome(float var0, float var1) {
      д6$Л var2 = new д6$Л();
      诶Т.withMooshroomsAndBats(var2);
      цО$西 var3 = new цО$西().withSurfaceBuilder(чЧ.field_244182_n);
      诶Т.withStrongholdAndMineshaft(var3);
      var3.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var3);
      诶Т.withLavaAndWaterLakes(var3);
      诶Т.withMonsterRoom(var3);
      诶Т.withCommonOverworldBlocks(var3);
      诶Т.withOverworldOres(var3);
      诶Т.withDisks(var3);
      诶Т.withMushroomBiomeVegetation(var3);
      诶Т.withNormalMushroomGeneration(var3);
      诶Т.withSugarCaneAndPumpkins(var3);
      诶Т.withLavaAndWaterSprings(var3);
      诶Т.withFrozenTopLayer(var3);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.MUSHROOM)
         .depth(var0)
         .scale(var1)
         .temperature(0.9F)
         .downfall(1.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.9F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var2.copy())
         .withGenerationSettings(var3.build())
         .build();
   }

   public static 1У makeModifiedJungleBiome() {
      д6$Л var0 = new д6$Л();
      诶Т.withSpawnsWithExtraChickens(var0);
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.PARROT, 10, 1, 1)).withSpawner(вЦ.MONSTER, new д6$ф(1Х.OCELOT, 2, 1, 1));
      return makeTropicalBiome(0.2F, 0.4F, 0.9F, false, false, true, var0);
   }

   public static 1У makeGenericSavannaBiome(float var0, float var1, float var2, boolean var3, boolean var4) {
      д6$Л var5 = getSpawnsWithHorseAndDonkey();
      return makeGenericSavannaBiome(var0, var1, var2, var3, var4, var5);
   }

   public static 1У makeGenericSwampBiome(float var0, float var1, boolean var2) {
      д6$Л var3 = new д6$Л();
      诶Т.withPassiveMobs(var3);
      诶Т.withBatsAndHostiles(var3);
      var3.withSpawner(вЦ.MONSTER, new д6$ф(1Х.SLIME, 1, 1, 1));
      цО$西 var4 = new цО$西().withSurfaceBuilder(чЧ.field_244189_u);
      if (!var2) {
         var4.withStructure(фФ.field_244144_j);
      }

      var4.withStructure(фФ.field_244136_b);
      var4.withStructure(фФ.field_244131_B);
      诶Т.withCavesAndCanyons(var4);
      if (!var2) {
         诶Т.withFossils(var4);
      }

      诶Т.withLavaAndWaterLakes(var4);
      诶Т.withMonsterRoom(var4);
      诶Т.withCommonOverworldBlocks(var4);
      诶Т.withOverworldOres(var4);
      诶Т.withClayDisks(var4);
      诶Т.withSwampVegetation(var4);
      诶Т.withNormalMushroomGeneration(var4);
      诶Т.withSwampSugarcaneAndPumpkin(var4);
      诶Т.withLavaAndWaterSprings(var4);
      if (var2) {
         诶Т.withFossils(var4);
      } else {
         var4.withFeature(ДO.VEGETAL_DECORATION, 西С.SEAGRASS_SWAMP);
      }

      诶Т.withFrozenTopLayer(var4);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.SWAMP)
         .depth(var0)
         .scale(var1)
         .temperature(0.8F)
         .downfall(0.9F)
         .setEffects(
            new м1$И()
               .setWaterColor(6388580)
               .setWaterFogColor(2302743)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.8F))
               .withFoliageColor(6975545)
               .withGrassColorModifier(м1$西.SWAMP)
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var3.copy())
         .withGenerationSettings(var4.build())
         .build();
   }

   public static 1У makeDeepWarmOceanBiome() {
      д6$Л var0 = new д6$Л();
      诶Т.withWarmOceanMobs(var0, 5, 1);
      var0.withSpawner(вЦ.MONSTER, new д6$ф(1Х.DROWNED, 5, 1, 1));
      цО$西 var1 = getOceanGenerationSettingsBuilder(чЧ.field_244176_h, true, true, false).withFeature(ДO.VEGETAL_DECORATION, 西С.SEAGRASS_DEEP_WARM);
      诶Т.withSimpleSeagrass(var1);
      诶Т.withFrozenTopLayer(var1);
      return makeGenericOceanBiome(var0, 4445678, 270131, true, var1);
   }

   public static 1У makeErodedBadlandsBiome() {
      return makeGenericBadlandsBiome(чЧ.field_244174_f, 0.1F, 0.2F, true, false);
   }

   public static 1У makeGiantTaigaBiome(float var0, float var1, float var2, boolean var3) {
      д6$Л var4 = new д6$Л();
      诶Т.withPassiveMobs(var4);
      var4.withSpawner(вЦ.CREATURE, new д6$ф(1Х.WOLF, 8, 4, 4));
      var4.withSpawner(вЦ.CREATURE, new д6$ф(1Х.RABBIT, 4, 2, 3));
      var4.withSpawner(вЦ.CREATURE, new д6$ф(1Х.FOX, 8, 2, 4));
      if (var3) {
         诶Т.withBatsAndHostiles(var4);
      } else {
         诶Т.withBats(var4);
         诶Т.withHostileMobs(var4, 100, 25, 100);
      }

      цО$西 var5 = new цО$西().withSurfaceBuilder(чЧ.field_244177_i);
      诶Т.withStrongholdAndMineshaft(var5);
      var5.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var5);
      诶Т.withLavaAndWaterLakes(var5);
      诶Т.withMonsterRoom(var5);
      诶Т.withForestRocks(var5);
      诶Т.withLargeFern(var5);
      诶Т.withCommonOverworldBlocks(var5);
      诶Т.withOverworldOres(var5);
      诶Т.withDisks(var5);
      var5.withFeature(ДO.VEGETAL_DECORATION, var3 ? 西С.TREES_GIANT_SPRUCE : 西С.TREES_GIANT);
      诶Т.withDefaultFlowers(var5);
      诶Т.withGiantTaigaGrassVegetation(var5);
      诶Т.withNormalMushroomGeneration(var5);
      诶Т.withSugarCaneAndPumpkins(var5);
      诶Т.withLavaAndWaterSprings(var5);
      诶Т.withSparseBerries(var5);
      诶Т.withFrozenTopLayer(var5);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.TAIGA)
         .depth(var0)
         .scale(var1)
         .temperature(var2)
         .downfall(0.8F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var2))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var4.copy())
         .withGenerationSettings(var5.build())
         .build();
   }

   private static int getSkyColorWithTemperatureModifier(float var0) {
      float var1 = var0 / 3.0F;
      var1 = УХ.clamp(var1, -1.0F, 1.0F);
      return УХ.hsvToRGB(0.62222224F - var1 * 0.05F, 0.5F + var1 * 0.1F, 1.0F);
   }

   public static 1У makeBasaltDeltasBiome() {
      д6 var0 = new д6$Л()
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.GHAST, 40, 1, 1))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.MAGMA_CUBE, 100, 2, 5))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.STRIDER, 60, 1, 2))
         .copy();
      цО$西 var1 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244170_b)
         .withStructure(фФ.field_244134_E)
         .withCarver(Ъ5$西.AIR, Н西.field_243772_f)
         .withStructure(фФ.field_244149_o)
         .withFeature(ДO.SURFACE_STRUCTURES, 西С.DELTA)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA_DOUBLE)
         .withFeature(ДO.SURFACE_STRUCTURES, 西С.SMALL_BASALT_COLUMNS)
         .withFeature(ДO.SURFACE_STRUCTURES, 西С.LARGE_BASALT_COLUMNS)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.BASALT_BLOBS)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.BLACKSTONE_BLOBS)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_DELTA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_SOUL_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE_EXTRA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.BROWN_MUSHROOM_NETHER)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.RED_MUSHROOM_NETHER)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_MAGMA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_CLOSED_DOUBLE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_GOLD_DELTAS)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_QUARTZ_DELTAS);
      诶Т.withDebrisOre(var1);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NETHER)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(4341314)
               .setFogColor(6840176)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setParticle(new А弟(ъН.WHITE_ASH, 0.118093334F))
               .setAmbientSound(фы.AMBIENT_BASALT_DELTAS_LOOP)
               .setMoodSound(new 衣Г(фы.AMBIENT_BASALT_DELTAS_MOOD, 6000, 8, 2.0))
               .setAdditionsSound(new ъф(фы.AMBIENT_BASALT_DELTAS_ADDITIONS, 0.0111))
               .setMusic(1ы.getDefaultBackgroundMusicSelector(фы.MUSIC_NETHER_BASALT_DELTAS))
               .build()
         )
         .withMobSpawnSettings(var0)
         .withGenerationSettings(var1.build())
         .build();
   }

   public static 1У makeEndBarrensBiome() {
      цО$西 var0 = new цО$西().withSurfaceBuilder(чЧ.field_244173_e);
      return makeEndBiome(var0);
   }

   public static 1У makeSoulSandValleyBiome() {
      double var0 = 0.7;
      double var2 = 0.15;
      д6 var4 = new д6$Л()
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.SKELETON, 20, 5, 5))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.GHAST, 50, 4, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.ENDERMAN, 1, 4, 4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.STRIDER, 60, 1, 2))
         .withSpawnCost(1Х.SKELETON, 0.7, 0.15)
         .withSpawnCost(1Х.GHAST, 0.7, 0.15)
         .withSpawnCost(1Х.ENDERMAN, 0.7, 0.15)
         .withSpawnCost(1Х.STRIDER, 0.7, 0.15)
         .copy();
      цО$西 var5 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244187_s)
         .withStructure(фФ.field_244149_o)
         .withStructure(фФ.field_244150_p)
         .withStructure(фФ.field_244134_E)
         .withStructure(фФ.field_244153_s)
         .withCarver(Ъ5$西.AIR, Н西.field_243772_f)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA)
         .withFeature(ДO.LOCAL_MODIFICATIONS, 西С.BASALT_PILLAR)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_OPEN)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE_EXTRA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_CRIMSON_ROOTS)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_SOUL_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_MAGMA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_CLOSED)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_SOUL_SAND);
      诶Т.withCommonNetherBlocks(var5);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NETHER)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(1787717)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setParticle(new А弟(ъН.ASH, 0.00625F))
               .setAmbientSound(фы.AMBIENT_SOUL_SAND_VALLEY_LOOP)
               .setMoodSound(new 衣Г(фы.AMBIENT_SOUL_SAND_VALLEY_MOOD, 6000, 8, 2.0))
               .setAdditionsSound(new ъф(фы.AMBIENT_SOUL_SAND_VALLEY_ADDITIONS, 0.0111))
               .setMusic(1ы.getDefaultBackgroundMusicSelector(фы.MUSIC_NETHER_SOUL_SAND_VALLEY))
               .build()
         )
         .withMobSpawnSettings(var4)
         .withGenerationSettings(var5.build())
         .build();
   }

   public static 1У makeTaigaBiome(float var0, float var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      д6$Л var6 = new д6$Л();
      诶Т.withPassiveMobs(var6);
      var6.withSpawner(вЦ.CREATURE, new д6$ф(1Х.WOLF, 8, 4, 4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.RABBIT, 4, 2, 3))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.FOX, 8, 2, 4));
      if (!var2 && !var3) {
         var6.isValidSpawnBiomeForPlayer();
      }

      诶Т.withBatsAndHostiles(var6);
      float var7 = var2 ? -0.5F : 0.25F;
      цО$西 var8 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      if (var4) {
         var8.withStructure(фФ.field_244158_x);
         var8.withStructure(фФ.field_244135_a);
      }

      if (var5) {
         var8.withStructure(фФ.field_244141_g);
      }

      诶Т.withStrongholdAndMineshaft(var8);
      var8.withStructure(var3 ? фФ.field_244132_C : фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var8);
      诶Т.withLavaAndWaterLakes(var8);
      诶Т.withMonsterRoom(var8);
      诶Т.withLargeFern(var8);
      诶Т.withCommonOverworldBlocks(var8);
      诶Т.withOverworldOres(var8);
      诶Т.withDisks(var8);
      诶Т.withTaigaVegetation(var8);
      诶Т.withDefaultFlowers(var8);
      诶Т.withTaigaGrassVegetation(var8);
      诶Т.withNormalMushroomGeneration(var8);
      诶Т.withSugarCaneAndPumpkins(var8);
      诶Т.withLavaAndWaterSprings(var8);
      if (var2) {
         诶Т.withChanceBerries(var8);
      } else {
         诶Т.withSparseBerries(var8);
      }

      诶Т.withFrozenTopLayer(var8);
      return new 1У$И()
         .precipitation(var2 ? 1У$Й.SNOW : 1У$Й.RAIN)
         .category(1У$ы.TAIGA)
         .depth(var0)
         .scale(var1)
         .temperature(var7)
         .downfall(var2 ? 0.4F : 0.8F)
         .setEffects(
            new м1$И()
               .setWaterColor(var2 ? 4020182 : 4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var7))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var6.copy())
         .withGenerationSettings(var8.build())
         .build();
   }

   public static 1У makeRiverBiome(float var0, float var1, float var2, int var3, boolean var4) {
      д6$Л var5 = new д6$Л().withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.SQUID, 2, 1, 4)).withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.SALMON, 5, 1, 5));
      诶Т.withBatsAndHostiles(var5);
      var5.withSpawner(вЦ.MONSTER, new д6$ф(1Х.DROWNED, var4 ? 1 : 100, 1, 1));
      цО$西 var6 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      var6.withStructure(фФ.field_244136_b);
      var6.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var6);
      诶Т.withLavaAndWaterLakes(var6);
      诶Т.withMonsterRoom(var6);
      诶Т.withCommonOverworldBlocks(var6);
      诶Т.withOverworldOres(var6);
      诶Т.withDisks(var6);
      诶Т.withTreesInWater(var6);
      诶Т.withDefaultFlowers(var6);
      诶Т.withBadlandsGrass(var6);
      诶Т.withNormalMushroomGeneration(var6);
      诶Т.withSugarCaneAndPumpkins(var6);
      诶Т.withLavaAndWaterSprings(var6);
      if (!var4) {
         var6.withFeature(ДO.VEGETAL_DECORATION, 西С.SEAGRASS_RIVER);
      }

      诶Т.withFrozenTopLayer(var6);
      return new 1У$И()
         .precipitation(var4 ? 1У$Й.SNOW : 1У$Й.RAIN)
         .category(1У$ы.RIVER)
         .depth(var0)
         .scale(var1)
         .temperature(var2)
         .downfall(0.5F)
         .setEffects(
            new м1$И()
               .setWaterColor(var3)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var2))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var5.copy())
         .withGenerationSettings(var6.build())
         .build();
   }

   public static 1У makePlainsBiome(boolean var0) {
      д6$Л var1 = new д6$Л();
      诶Т.withSpawnsWithHorseAndDonkey(var1);
      if (!var0) {
         var1.isValidSpawnBiomeForPlayer();
      }

      цО$西 var2 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      if (!var0) {
         var2.withStructure(фФ.field_244154_t).withStructure(фФ.field_244135_a);
      }

      诶Т.withStrongholdAndMineshaft(var2);
      var2.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var2);
      诶Т.withLavaAndWaterLakes(var2);
      诶Т.withMonsterRoom(var2);
      诶Т.withNoiseTallGrass(var2);
      if (var0) {
         var2.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUNFLOWER);
      }

      诶Т.withCommonOverworldBlocks(var2);
      诶Т.withOverworldOres(var2);
      诶Т.withDisks(var2);
      诶Т.withPlainGrassVegetation(var2);
      if (var0) {
         var2.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_SUGAR_CANE);
      }

      诶Т.withNormalMushroomGeneration(var2);
      if (var0) {
         var2.withFeature(ДO.VEGETAL_DECORATION, 西С.PATCH_PUMPKIN);
      } else {
         诶Т.withSugarCaneAndPumpkins(var2);
      }

      诶Т.withLavaAndWaterSprings(var2);
      诶Т.withFrozenTopLayer(var2);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.PLAINS)
         .depth(0.125F)
         .scale(0.05F)
         .temperature(0.8F)
         .downfall(0.4F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.8F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var1.copy())
         .withGenerationSettings(var2.build())
         .build();
   }

   public static 1У makeFrozenOceanBiome(boolean var0) {
      д6$Л var1 = new д6$Л()
         .withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.SQUID, 1, 1, 4))
         .withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.SALMON, 15, 1, 5))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.POLAR_BEAR, 1, 1, 2));
      诶Т.withBatsAndHostiles(var1);
      var1.withSpawner(вЦ.MONSTER, new д6$ф(1Х.DROWNED, 5, 1, 1));
      float var2 = var0 ? 0.5F : 0.0F;
      цО$西 var3 = new цО$西().withSurfaceBuilder(чЧ.field_244175_g);
      var3.withStructure(фФ.field_244147_m);
      if (var0) {
         var3.withStructure(фФ.field_244146_l);
      }

      诶Т.withOceanStructures(var3);
      var3.withStructure(фФ.field_244133_D);
      诶Т.withOceanCavesAndCanyons(var3);
      诶Т.withLavaAndWaterLakes(var3);
      诶Т.withIcebergs(var3);
      诶Т.withMonsterRoom(var3);
      诶Т.withBlueIce(var3);
      诶Т.withCommonOverworldBlocks(var3);
      诶Т.withOverworldOres(var3);
      诶Т.withDisks(var3);
      诶Т.withTreesInWater(var3);
      诶Т.withDefaultFlowers(var3);
      诶Т.withBadlandsGrass(var3);
      诶Т.withNormalMushroomGeneration(var3);
      诶Т.withSugarCaneAndPumpkins(var3);
      诶Т.withLavaAndWaterSprings(var3);
      诶Т.withFrozenTopLayer(var3);
      return new 1У$И()
         .precipitation(var0 ? 1У$Й.RAIN : 1У$Й.SNOW)
         .category(1У$ы.OCEAN)
         .depth(var0 ? -1.8F : -1.0F)
         .scale(0.1F)
         .temperature(var2)
         .withTemperatureModifier(1У$Б.FROZEN)
         .downfall(0.5F)
         .setEffects(
            new м1$И()
               .setWaterColor(3750089)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var2))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var1.copy())
         .withGenerationSettings(var3.build())
         .build();
   }

   public static 1У makeWoodedBadlandsPlateauBiome(float var0, float var1) {
      return makeGenericBadlandsBiome(чЧ.field_244191_w, var0, var1, true, true);
   }

   public static 1У makeBirchForestBiome(float var0, float var1, boolean var2) {
      д6$Л var3 = new д6$Л();
      诶Т.withPassiveMobs(var3);
      诶Т.withBatsAndHostiles(var3);
      цО$西 var4 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      诶Т.withStrongholdAndMineshaft(var4);
      var4.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var4);
      诶Т.withLavaAndWaterLakes(var4);
      诶Т.withMonsterRoom(var4);
      诶Т.withAllForestFlowerGeneration(var4);
      诶Т.withCommonOverworldBlocks(var4);
      诶Т.withOverworldOres(var4);
      诶Т.withDisks(var4);
      if (var2) {
         诶Т.withTallBirches(var4);
      } else {
         诶Т.withBirchTrees(var4);
      }

      诶Т.withDefaultFlowers(var4);
      诶Т.withForestGrass(var4);
      诶Т.withNormalMushroomGeneration(var4);
      诶Т.withSugarCaneAndPumpkins(var4);
      诶Т.withLavaAndWaterSprings(var4);
      诶Т.withFrozenTopLayer(var4);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.FOREST)
         .depth(var0)
         .scale(var1)
         .temperature(0.6F)
         .downfall(0.6F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.6F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var3.copy())
         .withGenerationSettings(var4.build())
         .build();
   }

   public static 1У makeOceanBiome(boolean var0) {
      д6$Л var1 = new д6$Л();
      诶Т.withOceanMobs(var1, 1, 4, 10);
      var1.withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.DOLPHIN, 1, 1, 2));
      цО$西 var2 = getOceanGenerationSettingsBuilder(чЧ.field_244178_j, var0, false, true);
      var2.withFeature(ДO.VEGETAL_DECORATION, var0 ? 西С.SEAGRASS_DEEP : 西С.SEAGRASS_NORMAL);
      诶Т.withSimpleSeagrass(var2);
      诶Т.withColdKelp(var2);
      诶Т.withFrozenTopLayer(var2);
      return makeGenericOceanBiome(var1, 4159204, 329011, var0, var2);
   }

   public static 1У makeDarkForestBiome(float var0, float var1, boolean var2) {
      д6$Л var3 = new д6$Л();
      诶Т.withPassiveMobs(var3);
      诶Т.withBatsAndHostiles(var3);
      цО$西 var4 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      var4.withStructure(фФ.field_244138_d);
      诶Т.withStrongholdAndMineshaft(var4);
      var4.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var4);
      诶Т.withLavaAndWaterLakes(var4);
      诶Т.withMonsterRoom(var4);
      var4.withFeature(ДO.VEGETAL_DECORATION, var2 ? 西С.DARK_FOREST_VEGETATION_RED : 西С.DARK_FOREST_VEGETATION_BROWN);
      诶Т.withAllForestFlowerGeneration(var4);
      诶Т.withCommonOverworldBlocks(var4);
      诶Т.withOverworldOres(var4);
      诶Т.withDisks(var4);
      诶Т.withDefaultFlowers(var4);
      诶Т.withForestGrass(var4);
      诶Т.withNormalMushroomGeneration(var4);
      诶Т.withSugarCaneAndPumpkins(var4);
      诶Т.withLavaAndWaterSprings(var4);
      诶Т.withFrozenTopLayer(var4);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.FOREST)
         .depth(var0)
         .scale(var1)
         .temperature(0.7F)
         .downfall(0.8F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.7F))
               .withGrassColorModifier(м1$西.DARK_FOREST)
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var3.copy())
         .withGenerationSettings(var4.build())
         .build();
   }

   public static 1У makeWarmOceanBiome() {
      д6$Л var0 = new д6$Л().withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.PUFFERFISH, 15, 1, 3));
      诶Т.withWarmOceanMobs(var0, 10, 4);
      цО$西 var1 = getOceanGenerationSettingsBuilder(чЧ.field_244176_h, false, true, false)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.WARM_OCEAN_VEGETATION)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SEAGRASS_WARM)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SEA_PICKLE);
      诶Т.withFrozenTopLayer(var1);
      return makeGenericOceanBiome(var0, 4445678, 270131, false, var1);
   }

   public static 1У makeFlowerForestBiome() {
      д6$Л var0 = getStandardMobSpawnBuilder().withSpawner(вЦ.CREATURE, new д6$ф(1Х.RABBIT, 4, 2, 3));
      return makeGenericForestBiome(0.1F, 0.4F, true, var0);
   }

   public static 1У makeColdOceanBiome(boolean var0) {
      д6$Л var1 = new д6$Л();
      诶Т.withOceanMobs(var1, 3, 4, 15);
      var1.withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.SALMON, 15, 1, 5));
      boolean var2 = !var0;
      цО$西 var3 = getOceanGenerationSettingsBuilder(чЧ.field_244178_j, var0, false, var2);
      var3.withFeature(ДO.VEGETAL_DECORATION, var0 ? 西С.SEAGRASS_DEEP_COLD : 西С.SEAGRASS_COLD);
      诶Т.withSimpleSeagrass(var3);
      诶Т.withColdKelp(var3);
      诶Т.withFrozenTopLayer(var3);
      return makeGenericOceanBiome(var1, 4020182, 329011, var0, var3);
   }

   public static 1У makeGenericBeachBiome(float var0, float var1, float var2, float var3, int var4, boolean var5, boolean var6) {
      д6$Л var7 = new д6$Л();
      if (!var6 && !var5) {
         var7.withSpawner(вЦ.CREATURE, new д6$ф(1Х.TURTLE, 5, 2, 5));
      }

      诶Т.withBatsAndHostiles(var7);
      цО$西 var8 = new цО$西().withSurfaceBuilder(var6 ? чЧ.field_244188_t : чЧ.field_244172_d);
      if (var6) {
         诶Т.withStrongholdAndMineshaft(var8);
      } else {
         var8.withStructure(фФ.field_244136_b);
         var8.withStructure(фФ.field_244152_r);
         var8.withStructure(фФ.field_244143_i);
      }

      var8.withStructure(var6 ? фФ.field_244132_C : фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var8);
      诶Т.withLavaAndWaterLakes(var8);
      诶Т.withMonsterRoom(var8);
      诶Т.withCommonOverworldBlocks(var8);
      诶Т.withOverworldOres(var8);
      诶Т.withDisks(var8);
      诶Т.withDefaultFlowers(var8);
      诶Т.withBadlandsGrass(var8);
      诶Т.withNormalMushroomGeneration(var8);
      诶Т.withSugarCaneAndPumpkins(var8);
      诶Т.withLavaAndWaterSprings(var8);
      诶Т.withFrozenTopLayer(var8);
      return new 1У$И()
         .precipitation(var5 ? 1У$Й.SNOW : 1У$Й.RAIN)
         .category(var6 ? 1У$ы.NONE : 1У$ы.BEACH)
         .depth(var0)
         .scale(var1)
         .temperature(var2)
         .downfall(var3)
         .setEffects(
            new м1$И()
               .setWaterColor(var4)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(var2))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var7.copy())
         .withGenerationSettings(var8.build())
         .build();
   }

   public static 1У makeJungleBiome() {
      return makeGenericJungleBiome(0.1F, 0.2F, 40, 2, 3);
   }

   public static 1У makeCrimsonForestBiome() {
      д6 var0 = new д6$Л()
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.ZOMBIFIED_PIGLIN, 1, 2, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.HOGLIN, 9, 3, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.PIGLIN, 5, 3, 4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.STRIDER, 60, 1, 2))
         .copy();
      цО$西 var1 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244171_c)
         .withStructure(фФ.field_244134_E)
         .withCarver(Ъ5$西.AIR, Н西.field_243772_f)
         .withStructure(фФ.field_244149_o)
         .withStructure(фФ.field_244153_s)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA);
      诶Т.withNormalMushroomGeneration(var1);
      var1.withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_OPEN)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE_EXTRA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_MAGMA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_CLOSED)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.WEEPING_VINES)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.CRIMSON_FUNGI)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.CRIMSON_FOREST_VEGETATION);
      诶Т.withCommonNetherBlocks(var1);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NETHER)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(3343107)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setParticle(new А弟(ъН.CRIMSON_SPORE, 0.025F))
               .setAmbientSound(фы.AMBIENT_CRIMSON_FOREST_LOOP)
               .setMoodSound(new 衣Г(фы.AMBIENT_CRIMSON_FOREST_MOOD, 6000, 8, 2.0))
               .setAdditionsSound(new ъф(фы.AMBIENT_CRIMSON_FOREST_ADDITIONS, 0.0111))
               .setMusic(1ы.getDefaultBackgroundMusicSelector(фы.MUSIC_NETHER_CRIMSON_FOREST))
               .build()
         )
         .withMobSpawnSettings(var0)
         .withGenerationSettings(var1.build())
         .build();
   }

   public static 1У makeBadlandsBiome(float var0, float var1, boolean var2) {
      return makeGenericBadlandsBiome(чЧ.field_244169_a, var0, var1, var2, false);
   }

   private static 1У makeGenericBadlandsBiome(ф5 var0, float var1, float var2, boolean var3, boolean var4) {
      д6$Л var5 = new д6$Л();
      诶Т.withBatsAndHostiles(var5);
      цО$西 var6 = new цО$西().withSurfaceBuilder(var0);
      诶Т.withBadlandsStructures(var6);
      var6.withStructure(var3 ? фФ.field_244132_C : фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var6);
      诶Т.withLavaAndWaterLakes(var6);
      诶Т.withMonsterRoom(var6);
      诶Т.withCommonOverworldBlocks(var6);
      诶Т.withOverworldOres(var6);
      诶Т.withExtraGoldOre(var6);
      诶Т.withDisks(var6);
      if (var4) {
         诶Т.withBadlandsOakTrees(var6);
      }

      诶Т.withBadlandsGrassAndBush(var6);
      诶Т.withNormalMushroomGeneration(var6);
      诶Т.withBadlandsVegetation(var6);
      诶Т.withLavaAndWaterSprings(var6);
      诶Т.withFrozenTopLayer(var6);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.MESA)
         .depth(var1)
         .scale(var2)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .withFoliageColor(10387789)
               .withGrassColor(9470285)
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var5.copy())
         .withGenerationSettings(var6.build())
         .build();
   }

   private static 1У makeGenericForestBiome(float var0, float var1, boolean var2, д6$Л var3) {
      цО$西 var4 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      诶Т.withStrongholdAndMineshaft(var4);
      var4.withStructure(фФ.field_244159_y);
      诶Т.withCavesAndCanyons(var4);
      诶Т.withLavaAndWaterLakes(var4);
      诶Т.withMonsterRoom(var4);
      if (var2) {
         var4.withFeature(ДO.VEGETAL_DECORATION, 西С.FOREST_FLOWER_VEGETATION_COMMON);
      } else {
         诶Т.withAllForestFlowerGeneration(var4);
      }

      诶Т.withCommonOverworldBlocks(var4);
      诶Т.withOverworldOres(var4);
      诶Т.withDisks(var4);
      if (var2) {
         var4.withFeature(ДO.VEGETAL_DECORATION, 西С.FOREST_FLOWER_TREES);
         var4.withFeature(ДO.VEGETAL_DECORATION, 西С.FLOWER_FOREST);
         诶Т.withBadlandsGrass(var4);
      } else {
         诶Т.withForestBirchTrees(var4);
         诶Т.withDefaultFlowers(var4);
         诶Т.withForestGrass(var4);
      }

      诶Т.withNormalMushroomGeneration(var4);
      诶Т.withSugarCaneAndPumpkins(var4);
      诶Т.withLavaAndWaterSprings(var4);
      诶Т.withFrozenTopLayer(var4);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.FOREST)
         .depth(var0)
         .scale(var1)
         .temperature(0.7F)
         .downfall(0.8F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.7F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var3.copy())
         .withGenerationSettings(var4.build())
         .build();
   }

   public static 1У makeJungleEdgeBiome() {
      д6$Л var0 = new д6$Л();
      诶Т.withSpawnsWithExtraChickens(var0);
      return makeTropicalBiome(0.1F, 0.2F, 0.8F, false, true, false, var0);
   }

   public static 1У makeWarpedForestBiome() {
      д6 var0 = new д6$Л()
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.ENDERMAN, 1, 4, 4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.STRIDER, 60, 1, 2))
         .withSpawnCost(1Х.ENDERMAN, 1.0, 0.12)
         .copy();
      цО$西 var1 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244190_v)
         .withStructure(фФ.field_244149_o)
         .withStructure(фФ.field_244153_s)
         .withStructure(фФ.field_244134_E)
         .withCarver(Ъ5$西.AIR, Н西.field_243772_f)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA);
      诶Т.withNormalMushroomGeneration(var1);
      var1.withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_OPEN)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_SOUL_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE_EXTRA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_MAGMA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_CLOSED)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.WARPED_FUNGI)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.WARPED_FOREST_VEGETATION)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.NETHER_SPROUTS)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.TWISTING_VINES);
      诶Т.withCommonNetherBlocks(var1);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NETHER)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(1705242)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setParticle(new А弟(ъН.WARPED_SPORE, 0.01428F))
               .setAmbientSound(фы.AMBIENT_WARPED_FOREST_LOOP)
               .setMoodSound(new 衣Г(фы.AMBIENT_WARPED_FOREST_MOOD, 6000, 8, 2.0))
               .setAdditionsSound(new ъф(фы.AMBIENT_WARPED_FOREST_ADDITIONS, 0.0111))
               .setMusic(1ы.getDefaultBackgroundMusicSelector(фы.MUSIC_NETHER_WARPED_FOREST))
               .build()
         )
         .withMobSpawnSettings(var0)
         .withGenerationSettings(var1.build())
         .build();
   }

   public static 1У makeModifiedJungleEdgeBiome() {
      д6$Л var0 = new д6$Л();
      诶Т.withSpawnsWithExtraChickens(var0);
      return makeTropicalBiome(0.2F, 0.4F, 0.8F, false, true, true, var0);
   }

   private static 1У makeTropicalBiome(float var0, float var1, float var2, boolean var3, boolean var4, boolean var5, д6$Л var6) {
      цО$西 var7 = new цО$西().withSurfaceBuilder(чЧ.field_244178_j);
      if (!var4 && !var5) {
         var7.withStructure(фФ.field_244139_e);
      }

      诶Т.withStrongholdAndMineshaft(var7);
      var7.withStructure(фФ.field_244130_A);
      诶Т.withCavesAndCanyons(var7);
      诶Т.withLavaAndWaterLakes(var7);
      诶Т.withMonsterRoom(var7);
      诶Т.withCommonOverworldBlocks(var7);
      诶Т.withOverworldOres(var7);
      诶Т.withDisks(var7);
      if (var3) {
         诶Т.withBambooVegetation(var7);
      } else {
         if (!var4 && !var5) {
            诶Т.withLightBambooVegetation(var7);
         }

         if (var4) {
            诶Т.withJungleEdgeTrees(var7);
         } else {
            诶Т.withJungleTrees(var7);
         }
      }

      诶Т.withWarmFlowers(var7);
      诶Т.withJungleGrass(var7);
      诶Т.withNormalMushroomGeneration(var7);
      诶Т.withSugarCaneAndPumpkins(var7);
      诶Т.withLavaAndWaterSprings(var7);
      诶Т.withMelonPatchesAndVines(var7);
      诶Т.withFrozenTopLayer(var7);
      return new 1У$И()
         .precipitation(1У$Й.RAIN)
         .category(1У$ы.JUNGLE)
         .depth(var0)
         .scale(var1)
         .temperature(0.95F)
         .downfall(var2)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(0.95F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var6.copy())
         .withGenerationSettings(var7.build())
         .build();
   }

   public static 1У makeSavannaPlateauBiome() {
      д6$Л var0 = getSpawnsWithHorseAndDonkey();
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.LLAMA, 8, 4, 4));
      return makeGenericSavannaBiome(1.5F, 0.025F, 1.0F, true, false, var0);
   }

   public static 1У makeEndHighlandsBiome() {
      цО$西 var0 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244173_e)
         .withStructure(фФ.field_244151_q)
         .withFeature(ДO.SURFACE_STRUCTURES, 西С.END_GATEWAY)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.CHORUS_PLANT);
      return makeEndBiome(var0);
   }

   private static 1У makeGenericBambooBiome(float var0, float var1, int var2, int var3) {
      д6$Л var4 = new д6$Л();
      诶Т.withSpawnsWithExtraChickens(var4);
      var4.withSpawner(вЦ.CREATURE, new д6$ф(1Х.PARROT, var2, 1, var3))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.PANDA, 80, 1, 2))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.OCELOT, 2, 1, 1));
      return makeTropicalBiome(var0, var1, 0.9F, true, false, false, var4);
   }

   public static 1У makeBambooJungleBiome() {
      return makeGenericBambooBiome(0.1F, 0.2F, 40, 2);
   }

   private static 1У makeGenericJungleBiome(float var0, float var1, int var2, int var3, int var4) {
      д6$Л var5 = new д6$Л();
      诶Т.withSpawnsWithExtraChickens(var5);
      var5.withSpawner(вЦ.CREATURE, new д6$ф(1Х.PARROT, var2, 1, var3))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.OCELOT, 2, 1, var4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.PANDA, 1, 1, 2));
      var5.isValidSpawnBiomeForPlayer();
      return makeTropicalBiome(var0, var1, 0.9F, false, false, false, var5);
   }

   public static 1У makeEndMidlandsBiome() {
      цО$西 var0 = new цО$西().withSurfaceBuilder(чЧ.field_244173_e).withStructure(фФ.field_244151_q);
      return makeEndBiome(var0);
   }

   public static 1У makeDesertBiome(float var0, float var1, boolean var2, boolean var3, boolean var4) {
      д6$Л var5 = new д6$Л();
      诶Т.withDesertMobs(var5);
      цО$西 var6 = new цО$西().withSurfaceBuilder(чЧ.field_244172_d);
      if (var2) {
         var6.withStructure(фФ.field_244155_u);
         var6.withStructure(фФ.field_244135_a);
      }

      if (var3) {
         var6.withStructure(фФ.field_244140_f);
      }

      if (var4) {
         诶Т.withFossils(var6);
      }

      诶Т.withStrongholdAndMineshaft(var6);
      var6.withStructure(фФ.field_244160_z);
      诶Т.withCavesAndCanyons(var6);
      诶Т.withLavaLakes(var6);
      诶Т.withMonsterRoom(var6);
      诶Т.withCommonOverworldBlocks(var6);
      诶Т.withOverworldOres(var6);
      诶Т.withDisks(var6);
      诶Т.withDefaultFlowers(var6);
      诶Т.withBadlandsGrass(var6);
      诶Т.withDesertDeadBushes(var6);
      诶Т.withNormalMushroomGeneration(var6);
      诶Т.withDesertVegetation(var6);
      诶Т.withLavaAndWaterSprings(var6);
      诶Т.withDesertWells(var6);
      诶Т.withFrozenTopLayer(var6);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.DESERT)
         .depth(var0)
         .scale(var1)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(12638463)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setMoodSound(衣Г.DEFAULT_CAVE)
               .build()
         )
         .withMobSpawnSettings(var5.copy())
         .withGenerationSettings(var6.build())
         .build();
   }

   private static 1У makeEndBiome(цО$西 var0) {
      д6$Л var1 = new д6$Л();
      诶Т.withEndermen(var1);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.THEEND)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(0.5F)
         .downfall(0.5F)
         .setEffects(new м1$И().setWaterColor(4159204).setWaterFogColor(329011).setFogColor(10518688).withSkyColor(0).setMoodSound(衣Г.DEFAULT_CAVE).build())
         .withMobSpawnSettings(var1.copy())
         .withGenerationSettings(var0.build())
         .build();
   }

   public static 1У makeSmallEndIslandsBiome() {
      цО$西 var0 = new цО$西().withSurfaceBuilder(чЧ.field_244173_e).withFeature(ДO.RAW_GENERATION, 西С.END_ISLAND_DECORATED);
      return makeEndBiome(var0);
   }

   public static 1У makeNetherWastesBiome() {
      д6 var0 = new д6$Л()
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.GHAST, 50, 4, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.ZOMBIFIED_PIGLIN, 100, 4, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.MAGMA_CUBE, 2, 4, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.ENDERMAN, 1, 4, 4))
         .withSpawner(вЦ.MONSTER, new д6$ф(1Х.PIGLIN, 15, 4, 4))
         .withSpawner(вЦ.CREATURE, new д6$ф(1Х.STRIDER, 60, 1, 2))
         .copy();
      цО$西 var1 = new цО$西()
         .withSurfaceBuilder(чЧ.field_244183_o)
         .withStructure(фФ.field_244134_E)
         .withStructure(фФ.field_244149_o)
         .withStructure(фФ.field_244153_s)
         .withCarver(Ъ5$西.AIR, Н西.field_243772_f)
         .withFeature(ДO.VEGETAL_DECORATION, 西С.SPRING_LAVA);
      诶Т.withNormalMushroomGeneration(var1);
      var1.withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_OPEN)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.PATCH_SOUL_FIRE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE_EXTRA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.GLOWSTONE)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.BROWN_MUSHROOM_NETHER)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.RED_MUSHROOM_NETHER)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.ORE_MAGMA)
         .withFeature(ДO.UNDERGROUND_DECORATION, 西С.SPRING_CLOSED);
      诶Т.withCommonNetherBlocks(var1);
      return new 1У$И()
         .precipitation(1У$Й.NONE)
         .category(1У$ы.NETHER)
         .depth(0.1F)
         .scale(0.2F)
         .temperature(2.0F)
         .downfall(0.0F)
         .setEffects(
            new м1$И()
               .setWaterColor(4159204)
               .setWaterFogColor(329011)
               .setFogColor(3344392)
               .withSkyColor(getSkyColorWithTemperatureModifier(2.0F))
               .setAmbientSound(фы.AMBIENT_NETHER_WASTES_LOOP)
               .setMoodSound(new 衣Г(фы.AMBIENT_NETHER_WASTES_MOOD, 6000, 8, 2.0))
               .setAdditionsSound(new ъф(фы.AMBIENT_NETHER_WASTES_ADDITIONS, 0.0111))
               .setMusic(1ы.getDefaultBackgroundMusicSelector(фы.MUSIC_NETHER_NETHER_WASTES))
               .build()
         )
         .withMobSpawnSettings(var0)
         .withGenerationSettings(var1.build())
         .build();
   }

   public static 1У makeTheEndBiome() {
      цО$西 var0 = new цО$西().withSurfaceBuilder(чЧ.field_244173_e).withFeature(ДO.SURFACE_STRUCTURES, 西С.END_SPIKE);
      return makeEndBiome(var0);
   }

   public static 1У makeBambooJungleHillsBiome() {
      return makeGenericBambooBiome(0.45F, 0.3F, 10, 1);
   }

   private static д6$Л getSpawnsWithHorseAndDonkey() {
      д6$Л var0 = new д6$Л();
      诶Т.withPassiveMobs(var0);
      var0.withSpawner(вЦ.CREATURE, new д6$ф(1Х.HORSE, 1, 2, 6)).withSpawner(вЦ.CREATURE, new д6$ф(1Х.DONKEY, 1, 1, 1));
      诶Т.withBatsAndHostiles(var0);
      return var0;
   }

   public static 1У makeLukewarmOceanBiome(boolean var0) {
      д6$Л var1 = new д6$Л();
      if (var0) {
         诶Т.withOceanMobs(var1, 8, 4, 8);
      } else {
         诶Т.withOceanMobs(var1, 10, 2, 15);
      }

      var1.withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.PUFFERFISH, 5, 1, 3))
         .withSpawner(вЦ.WATER_AMBIENT, new д6$ф(1Х.TROPICAL_FISH, 25, 8, 8))
         .withSpawner(вЦ.WATER_CREATURE, new д6$ф(1Х.DOLPHIN, 2, 1, 2));
      цО$西 var2 = getOceanGenerationSettingsBuilder(чЧ.field_244185_q, var0, true, false);
      var2.withFeature(ДO.VEGETAL_DECORATION, var0 ? 西С.SEAGRASS_DEEP_WARM : 西С.SEAGRASS_WARM);
      if (var0) {
         诶Т.withSimpleSeagrass(var2);
      }

      诶Т.withWarmKelp(var2);
      诶Т.withFrozenTopLayer(var2);
      return makeGenericOceanBiome(var1, 4566514, 267827, var0, var2);
   }
}
