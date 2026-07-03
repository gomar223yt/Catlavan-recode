package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class йЪ extends Чщ implements ют$西 {
   long seed;
   1У theEndBiome;
   1I generator;
   1У endHighlandsBiome;
   1У endMidlandsBiome;
   1У smallEndIslandsBiome;
   1У endBarrensBiome;
   2У lookupRegistry;
   static Codec CODEC;

   public static float getRandomNoise(1I var0, int var1, int var2) {
      int var3 = var1 / 2;
      int var4 = var2 / 2;
      int var5 = var1 % 2;
      int var6 = var2 % 2;
      float var7 = 100.0F - УХ.sqrt((float)(var1 * var1 + var2 * var2)) * 8.0F;
      var7 = УХ.clamp(var7, -100.0F, 80.0F);

      for (int var8 = -12; var8 <= 12; var8++) {
         for (int var9 = -12; var9 <= 12; var9++) {
            long var10 = (long)(var3 + var8);
            long var12 = (long)(var4 + var9);
            if (var10 * var10 + var12 * var12 > 4096L && var0.getValue((double)var10, (double)var12) < -0.9F) {
               float var14 = (УХ.abs((float)var10) * 3439.0F + УХ.abs((float)var12) * 147.0F) % 13.0F + 9.0F;
               float var15 = (float)(var5 - var8 * 2);
               float var16 = (float)(var6 - var9 * 2);
               float var17 = 100.0F - УХ.sqrt(var15 * var15 + var16 * var16) * var14;
               var17 = УХ.clamp(var17, -100.0F, 80.0F);
               var7 = Math.max(var7, var17);
            }
         }
      }

      return var7;
   }

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      int var4 = var1 >> 2;
      int var5 = var3 >> 2;
      if ((long)var4 * (long)var4 + (long)var5 * (long)var5 <= 4096L) {
         return this.theEndBiome;
      } else {
         float var6 = getRandomNoise(this.generator, var4 * 2 + 1, var5 * 2 + 1);
         if (var6 > 40.0F) {
            return this.endHighlandsBiome;
         } else if (var6 >= 0.0F) {
            return this.endMidlandsBiome;
         } else {
            return var6 < -20.0F ? this.smallEndIslandsBiome : this.endBarrensBiome;
         }
      }
   }

   private йЪ(2У var1, long var2, 1У var4, 1У var5, 1У var6, 1У var7, 1У var8) {
      super(ImmutableList.of(var4, var5, var6, var7, var8));
      this.lookupRegistry = var1;
      this.seed = var2;
      this.theEndBiome = var4;
      this.endHighlandsBiome = var5;
      this.endMidlandsBiome = var6;
      this.smallEndIslandsBiome = var7;
      this.endBarrensBiome = var8;
      Ъ9 var9 = new Ъ9(var2);
      var9.skip(17292);
      this.generator = new 1I(var9);
   }

   @Override
   protected Codec getBiomeProviderCodec() {
      return CODEC;
   }

   public йЪ(2У var1, long var2) {
      this(
         var1,
         var2,
         (1У)var1.getOrThrow(Бк.THE_END),
         (1У)var1.getOrThrow(Бк.END_HIGHLANDS),
         (1У)var1.getOrThrow(Бк.END_MIDLANDS),
         (1У)var1.getOrThrow(Бк.SMALL_END_ISLANDS),
         (1У)var1.getOrThrow(Бк.END_BARRENS)
      );
   }

   public static void 必Г() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ьЗ.getLookUpCodec(2У.BIOME_KEY).forGetter(var0x -> var0x.lookupRegistry), Codec.LONG.fieldOf("seed").stable().forGetter(var0x -> var0x.seed)
               )
               .apply(var0, var0.stable(йЪ::new))
      );
   }

   public boolean areProvidersEqual(long var1) {
      return this.seed == var1;
   }

   @Override
   public Чщ getBiomeProvider(long var1) {
      return new йЪ(this.lookupRegistry, var1, this.theEndBiome, this.endHighlandsBiome, this.endMidlandsBiome, this.smallEndIslandsBiome, this.endBarrensBiome);
   }
}
