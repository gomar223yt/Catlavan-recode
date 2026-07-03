package sg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 4К implements ют$西 {
   static int HORIZONTAL_MASK = 3;
   static int VERTICAL_MASK = 63;
   1У[] biomes;
   static int WIDTH_BITS = 2;
   static int BIOMES_SIZE = 1024;
   йй biomeRegistry;
   Logger LOGGER;
   int HEIGHT_BITS;

   @Override
   public 1У getNoiseBiome(int var1, int var2, int var3) {
      int var4 = var1 & HORIZONTAL_MASK;
      int var5 = УХ.clamp(var2, 0, VERTICAL_MASK);
      int var6 = var3 & HORIZONTAL_MASK;
      return this.biomes[var5 << WIDTH_BITS + WIDTH_BITS | var6 << WIDTH_BITS | var4];
   }

   private _К/* $VF was: 4К*/(йй var1) {
      this(var1, new 1У[BIOMES_SIZE]);
   }

   public int[] getBiomeIds() {
      int[] var1 = new int[this.biomes.length];

      for (int var2 = 0; var2 < this.biomes.length; var2++) {
         var1[var2] = this.biomeRegistry.getId(this.biomes[var2]);
      }

      return var1;
   }

   public _К/* $VF was: 4К*/(йй var1, ъС var2, Чщ var3, int[] var4) {
      this(var1);
      int var5 = var2.getXStart() >> 2;
      int var6 = var2.getZStart() >> 2;
      if (var4 != null) {
         for (int var7 = 0; var7 < var4.length; var7++) {
            this.biomes[var7] = (1У)var1.getByValue(var4[var7]);
            if (this.biomes[var7] == null) {
               int var8 = var7 & HORIZONTAL_MASK;
               int var9 = var7 >> WIDTH_BITS + WIDTH_BITS & VERTICAL_MASK;
               int var10 = var7 >> WIDTH_BITS & HORIZONTAL_MASK;
               this.biomes[var7] = var3.getNoiseBiome(var5 + var8, var9, var6 + var10);
            }
         }
      } else {
         for (int var11 = 0; var11 < this.biomes.length; var11++) {
            int var12 = var11 & HORIZONTAL_MASK;
            int var13 = var11 >> WIDTH_BITS + WIDTH_BITS & VERTICAL_MASK;
            int var14 = var11 >> WIDTH_BITS & HORIZONTAL_MASK;
            this.biomes[var11] = var3.getNoiseBiome(var5 + var12, var13, var6 + var14);
         }
      }
   }

   public _К/* $VF was: 4К*/(йй var1, int[] var2) {
      this(var1);

      for (int var3 = 0; var3 < this.biomes.length; var3++) {
         int var4 = var2[var3];
         1У var5 = (1У)var1.getByValue(var4);
         if (var5 == null) {
            LOGGER.warn("Received invalid biome id: " + var4);
            this.biomes[var3] = (1У)var1.getByValue(0);
         } else {
            this.biomes[var3] = var5;
         }
      }
   }

   public static void Фу() {
      LOGGER = LogManager.getLogger();
      WIDTH_BITS = (int)Math.round(Math.log(16.0) / Math.log(2.0)) - 2;
      HEIGHT_BITS = (int)Math.round(Math.log(256.0) / Math.log(2.0)) - 2;
      BIOMES_SIZE = 1 << WIDTH_BITS + WIDTH_BITS + HEIGHT_BITS;
      HORIZONTAL_MASK = (1 << WIDTH_BITS) - 1;
      VERTICAL_MASK = (1 << HEIGHT_BITS) - 1;
   }

   public _К/* $VF was: 4К*/(йй var1, 1У[] var2) {
      this.biomeRegistry = var1;
      this.biomes = var2;
   }

   public _К/* $VF was: 4К*/(йй var1, ъС var2, Чщ var3) {
      this(var1);
      int var4 = var2.getXStart() >> 2;
      int var5 = var2.getZStart() >> 2;

      for (int var6 = 0; var6 < this.biomes.length; var6++) {
         int var7 = var6 & HORIZONTAL_MASK;
         int var8 = var6 >> WIDTH_BITS + WIDTH_BITS & VERTICAL_MASK;
         int var9 = var6 >> WIDTH_BITS & HORIZONTAL_MASK;
         this.biomes[var6] = var3.getNoiseBiome(var4 + var7, var8, var5 + var9);
      }
   }
}
