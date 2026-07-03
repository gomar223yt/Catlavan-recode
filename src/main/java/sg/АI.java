package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.IntStream;

public class АI extends Ю4 {
   йщ PACKED_ICE;
   йщ SNOW_BLOCK;
   йщ AIR;
   йщ GRAVEL;
   йщ ICE;
   ВЭ field_205199_h;
   ВЭ field_205200_i;
   long seed;

   public static void юТ() {
      PACKED_ICE = Рщ.PACKED_ICE.getDefaultState();
      SNOW_BLOCK = Рщ.SNOW_BLOCK.getDefaultState();
      AIR = Рщ.AIR.getDefaultState();
      GRAVEL = Рщ.GRAVEL.getDefaultState();
      ICE = Рщ.ICE.getDefaultState();
   }

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      double var15 = 0.0;
      double var17 = 0.0;
      цМ$Л var19 = new цМ$Л();
      float var20 = var3.getTemperature(var19.setPos(var4, 63, var5));
      double var21 = Math.min(Math.abs(var7), this.field_205199_h.noiseAt((double)var4 * 0.1, (double)var5 * 0.1, false) * 15.0);
      if (var21 > 1.8) {
         double var23 = 0.09765625;
         double var25 = Math.abs(this.field_205200_i.noiseAt((double)var4 * 0.09765625, (double)var5 * 0.09765625, false));
         var15 = var21 * var21 * 1.2;
         double var27 = Math.ceil(var25 * 40.0) + 14.0;
         if (var15 > var27) {
            var15 = var27;
         }

         if (var20 > 0.1F) {
            var15 -= 2.0;
         }

         if (var15 > 2.0) {
            var17 = (double)var11 - var15 - 7.0;
            var15 += (double)var11;
         } else {
            var15 = 0.0;
         }
      }

      int var38 = var4 & 15;
      int var24 = var5 & 15;
      西Т var39 = var3.getGenerationSettings().getSurfaceBuilderConfig();
      йщ var26 = var39.getUnder();
      йщ var40 = var39.getTop();
      йщ var28 = var26;
      йщ var29 = var40;
      int var30 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      int var31 = -1;
      int var32 = 0;
      int var33 = 2 + var1.nextInt(4);
      int var34 = var11 + 18 + var1.nextInt(10);

      for (int var35 = Math.max(var6, (int)var15 + 1); var35 >= 0; var35--) {
         var19.setPos(var38, var35, var24);
         if (var2.getBlockState(var19).isAir() && var35 < (int)var15 && var1.nextDouble() > 0.01) {
            var2.setBlockState(var19, PACKED_ICE, false);
         } else if (var2.getBlockState(var19).getMaterial() == щЩ.WATER && var35 > (int)var17 && var35 < var11 && var17 != 0.0 && var1.nextDouble() > 0.15) {
            var2.setBlockState(var19, PACKED_ICE, false);
         }

         йщ var36 = var2.getBlockState(var19);
         if (var36.isAir()) {
            var31 = -1;
         } else if (!var36.isIn(var9.getBlock())) {
            if (var36.isIn(Рщ.PACKED_ICE) && var32 <= var33 && var35 > var34) {
               var2.setBlockState(var19, SNOW_BLOCK, false);
               var32++;
            }
         } else if (var31 == -1) {
            if (var30 <= 0) {
               var29 = AIR;
               var28 = var9;
            } else if (var35 >= var11 - 4 && var35 <= var11 + 1) {
               var29 = var40;
               var28 = var26;
            }

            if (var35 < var11 && (var29 == null || var29.isAir())) {
               if (var3.getTemperature(var19.setPos(var4, var35, var5)) < 0.15F) {
                  var29 = ICE;
               } else {
                  var29 = var10;
               }
            }

            var31 = var30;
            if (var35 >= var11 - 1) {
               var2.setBlockState(var19, var29, false);
            } else if (var35 < var11 - 7 - var30) {
               var29 = AIR;
               var28 = var9;
               var2.setBlockState(var19, GRAVEL, false);
            } else {
               var2.setBlockState(var19, var28, false);
            }
         } else if (var31 > 0) {
            var31--;
            var2.setBlockState(var19, var28, false);
            if (var31 == 0 && var28.isIn(Рщ.SAND) && var30 > 1) {
               var31 = var1.nextInt(4) + Math.max(0, var35 - 63);
               var28 = var28.isIn(Рщ.RED_SAND) ? Рщ.RED_SANDSTONE.getDefaultState() : Рщ.SANDSTONE.getDefaultState();
            }
         }
      }
   }

   @Override
   public void setSeed(long var1) {
      if (this.seed != var1 || this.field_205199_h == null || this.field_205200_i == null) {
         Ъ9 var3 = new Ъ9(var1);
         this.field_205199_h = new ВЭ(var3, IntStream.rangeClosed(-3, 0));
         this.field_205200_i = new ВЭ(var3, ImmutableList.of(0));
      }

      this.seed = var1;
   }

   public АI(Codec var1) {
      super(var1);
   }
}
