package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public abstract class Чщ implements ют$西 {
   Map hasStructureCache = Maps.newHashMap();
   Set topBlocksCache = Sets.newHashSet();
   List biomes;
   Codec CODEC;

   protected Чщ(List var1) {
      this.biomes = var1;
   }

   public abstract Чщ getBiomeProvider(long var1);

   public List getBiomes() {
      return this.biomes;
   }

   public boolean hasStructure(Гь var1) {
      return this.hasStructureCache.computeIfAbsent(var1, var1x -> this.biomes.stream().anyMatch(var1xx -> var1xx.getGenerationSettings().hasStructure(var1x)));
   }

   protected Чщ(Stream var1) {
      this(var1.map(Supplier::get).collect(ImmutableList.toImmutableList()));
   }

   public цМ findBiomePosition(int var1, int var2, int var3, int var4, Predicate var5, Random var6) {
      return this.findBiomePosition(var1, var2, var3, var4, 1, var5, var6, false);
   }

   public Set getBiomes(int var1, int var2, int var3, int var4) {
      int var5 = var1 - var4 >> 2;
      int var6 = var2 - var4 >> 2;
      int var7 = var3 - var4 >> 2;
      int var8 = var1 + var4 >> 2;
      int var9 = var2 + var4 >> 2;
      int var10 = var3 + var4 >> 2;
      int var11 = var8 - var5 + 1;
      int var12 = var9 - var6 + 1;
      int var13 = var10 - var7 + 1;
      HashSet var14 = Sets.newHashSet();

      for (int var15 = 0; var15 < var13; var15++) {
         for (int var16 = 0; var16 < var11; var16++) {
            for (int var17 = 0; var17 < var12; var17++) {
               int var18 = var5 + var16;
               int var19 = var6 + var17;
               int var20 = var7 + var15;
               var14.add(this.getNoiseBiome(var18, var19, var20));
            }
         }
      }

      return var14;
   }

   public Set getSurfaceBlocks() {
      if (this.topBlocksCache.isEmpty()) {
         for (1У var2 : this.biomes) {
            this.topBlocksCache.add(var2.getGenerationSettings().getSurfaceBuilderConfig().getTop());
         }
      }

      return this.topBlocksCache;
   }

   public static void штЙ() {
      CODEC = 2У.BIOME_PROVIDER_CODEC.dispatchStable(Чщ::getBiomeProviderCodec, Function.identity());
      2У.register(2У.BIOME_PROVIDER_CODEC, "fixed", оЗ.field_235260_e_);
      2У.register(2У.BIOME_PROVIDER_CODEC, "multi_noise", ВЛ.CODEC);
      2У.register(2У.BIOME_PROVIDER_CODEC, "checkerboard", КЖ.CODEC);
      2У.register(2У.BIOME_PROVIDER_CODEC, "vanilla_layered", Д4.CODEC);
      2У.register(2У.BIOME_PROVIDER_CODEC, "the_end", йЪ.CODEC);
   }

   public цМ findBiomePosition(int var1, int var2, int var3, int var4, int var5, Predicate var6, Random var7, boolean var8) {
      int var9 = var1 >> 2;
      int var10 = var3 >> 2;
      int var11 = var4 >> 2;
      int var12 = var2 >> 2;
      цМ var13 = null;
      int var14 = 0;
      int var15 = var8 ? 0 : var11;
      int var16 = var15;

      while (var16 <= var11) {
         for (int var17 = -var16; var17 <= var16; var17 += var5) {
            boolean var18 = Math.abs(var17) == var16;

            for (int var19 = -var16; var19 <= var16; var19 += var5) {
               if (var8) {
                  boolean var20 = Math.abs(var19) == var16;
                  if (!var20 && !var18) {
                     continue;
                  }
               }

               int var22 = var9 + var19;
               int var21 = var10 + var17;
               if (var6.test(this.getNoiseBiome(var22, var12, var21))) {
                  if (var13 == null || var7.nextInt(var14 + 1) == 0) {
                     var13 = new цМ(var22 << 2, var2, var21 << 2);
                     if (var8) {
                        return var13;
                     }
                  }

                  var14++;
               }
            }
         }

         var16 += var5;
      }

      return var13;
   }

   protected abstract Codec getBiomeProviderCodec();
}
