package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class Д4 extends Чщ implements ют$西 {
   boolean legacyBiomes;
   2У lookupRegistry;
   ьИ genBiomes;
   static List biomes;
   long seed;
   boolean largeBiomes;
   Codec CODEC;

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      return this.genBiomes.func_242936_a(this.lookupRegistry, var1, var3);
   }

   public Д4(long var1, boolean var3, boolean var4, 2У var5) {
      super(biomes.stream().map(var1x -> () -> (1У)var5.getOrThrow(var1x)));
      this.seed = var1;
      this.legacyBiomes = var3;
      this.largeBiomes = var4;
      this.lookupRegistry = var5;
      this.genBiomes = ХЛ.func_237215_a_(var1, var3, var4 ? 6 : 4, 4);
   }

   @Override
   protected Codec getBiomeProviderCodec() {
      return CODEC;
   }

   @Override
   public Чщ getBiomeProvider(long var1) {
      return new Д4(var1, this.legacyBiomes, this.largeBiomes, this.lookupRegistry);
   }

   public static void Сл() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.LONG.fieldOf("seed").stable().forGetter(var0x -> var0x.seed),
                  Codec.BOOL.optionalFieldOf("legacy_biome_init_layer", false, Lifecycle.stable()).forGetter(var0x -> var0x.legacyBiomes),
                  Codec.BOOL.fieldOf("large_biomes").orElse(false).stable().forGetter(var0x -> var0x.largeBiomes),
                  ьЗ.getLookUpCodec(2У.BIOME_KEY).forGetter(var0x -> var0x.lookupRegistry)
               )
               .apply(var0, var0.stable(Д4::new))
      );
      biomes = ImmutableList.of(
         Бк.OCEAN,
         Бк.PLAINS,
         Бк.DESERT,
         Бк.MOUNTAINS,
         Бк.FOREST,
         Бк.TAIGA,
         Бк.SWAMP,
         Бк.RIVER,
         Бк.FROZEN_OCEAN,
         Бк.FROZEN_RIVER,
         Бк.SNOWY_TUNDRA,
         Бк.SNOWY_MOUNTAINS,
         new мд[]{
            Бк.MUSHROOM_FIELDS,
            Бк.MUSHROOM_FIELD_SHORE,
            Бк.BEACH,
            Бк.DESERT_HILLS,
            Бк.WOODED_HILLS,
            Бк.TAIGA_HILLS,
            Бк.MOUNTAIN_EDGE,
            Бк.JUNGLE,
            Бк.JUNGLE_HILLS,
            Бк.JUNGLE_EDGE,
            Бк.DEEP_OCEAN,
            Бк.STONE_SHORE,
            Бк.SNOWY_BEACH,
            Бк.BIRCH_FOREST,
            Бк.BIRCH_FOREST_HILLS,
            Бк.DARK_FOREST,
            Бк.SNOWY_TAIGA,
            Бк.SNOWY_TAIGA_HILLS,
            Бк.GIANT_TREE_TAIGA,
            Бк.GIANT_TREE_TAIGA_HILLS,
            Бк.WOODED_MOUNTAINS,
            Бк.SAVANNA,
            Бк.SAVANNA_PLATEAU,
            Бк.BADLANDS,
            Бк.WOODED_BADLANDS_PLATEAU,
            Бк.BADLANDS_PLATEAU,
            Бк.WARM_OCEAN,
            Бк.LUKEWARM_OCEAN,
            Бк.COLD_OCEAN,
            Бк.DEEP_WARM_OCEAN,
            Бк.DEEP_LUKEWARM_OCEAN,
            Бк.DEEP_COLD_OCEAN,
            Бк.DEEP_FROZEN_OCEAN,
            Бк.SUNFLOWER_PLAINS,
            Бк.DESERT_LAKES,
            Бк.GRAVELLY_MOUNTAINS,
            Бк.FLOWER_FOREST,
            Бк.TAIGA_MOUNTAINS,
            Бк.SWAMP_HILLS,
            Бк.ICE_SPIKES,
            Бк.MODIFIED_JUNGLE,
            Бк.MODIFIED_JUNGLE_EDGE,
            Бк.TALL_BIRCH_FOREST,
            Бк.TALL_BIRCH_HILLS,
            Бк.DARK_FOREST_HILLS,
            Бк.SNOWY_TAIGA_MOUNTAINS,
            Бк.GIANT_SPRUCE_TAIGA,
            Бк.GIANT_SPRUCE_TAIGA_HILLS,
            Бк.MODIFIED_GRAVELLY_MOUNTAINS,
            Бк.SHATTERED_SAVANNA,
            Бк.SHATTERED_SAVANNA_PLATEAU,
            Бк.ERODED_BADLANDS,
            Бк.MODIFIED_WOODED_BADLANDS_PLATEAU,
            Бк.MODIFIED_BADLANDS_PLATEAU
         }
      );
   }
}
