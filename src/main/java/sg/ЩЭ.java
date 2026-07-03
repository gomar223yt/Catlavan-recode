package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class ЩЭ extends Ъж {
   йщ WHITE_TERRACOTTA;
   йщ ORANGE_TERRACOTTA;
   йщ TERRACOTTA;

   public ЩЭ(Codec var1) {
      super(var1);
   }

   public static void Ья() {
      WHITE_TERRACOTTA = Рщ.WHITE_TERRACOTTA.getDefaultState();
      ORANGE_TERRACOTTA = Рщ.ORANGE_TERRACOTTA.getDefaultState();
      TERRACOTTA = Рщ.TERRACOTTA.getDefaultState();
   }

   @Override
   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      int var15 = var4 & 15;
      int var16 = var5 & 15;
      йщ var17 = WHITE_TERRACOTTA;
      西Т var18 = var3.getGenerationSettings().getSurfaceBuilderConfig();
      йщ var19 = var18.getUnder();
      йщ var20 = var18.getTop();
      йщ var21 = var19;
      int var22 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      boolean var23 = Math.cos(var7 / 3.0 * Math.PI) > 0.0;
      int var24 = -1;
      boolean var25 = false;
      int var26 = 0;
      цМ$Л var27 = new цМ$Л();

      for (int var28 = var6; var28 >= 0; var28--) {
         if (var26 < 15) {
            var27.setPos(var15, var28, var16);
            йщ var29 = var2.getBlockState(var27);
            if (var29.isAir()) {
               var24 = -1;
            } else if (var29.isIn(var9.getBlock())) {
               if (var24 == -1) {
                  var25 = false;
                  if (var22 <= 0) {
                     var17 = Рщ.AIR.getDefaultState();
                     var21 = var9;
                  } else if (var28 >= var11 - 4 && var28 <= var11 + 1) {
                     var17 = WHITE_TERRACOTTA;
                     var21 = var19;
                  }

                  if (var28 < var11 && (var17 == null || var17.isAir())) {
                     var17 = var10;
                  }

                  var24 = var22 + Math.max(0, var28 - var11);
                  if (var28 < var11 - 1) {
                     var2.setBlockState(var27, var21, false);
                     if (var21 == WHITE_TERRACOTTA) {
                        var2.setBlockState(var27, ORANGE_TERRACOTTA, false);
                     }
                  } else if (var28 > 86 + var22 * 2) {
                     if (var23) {
                        var2.setBlockState(var27, Рщ.COARSE_DIRT.getDefaultState(), false);
                     } else {
                        var2.setBlockState(var27, Рщ.GRASS_BLOCK.getDefaultState(), false);
                     }
                  } else if (var28 <= var11 + 3 + var22) {
                     var2.setBlockState(var27, var20, false);
                     var25 = true;
                  } else {
                     йщ var30;
                     if (var28 < 64 || var28 > 127) {
                        var30 = ORANGE_TERRACOTTA;
                     } else if (var23) {
                        var30 = TERRACOTTA;
                     } else {
                        var30 = this.func_215431_a(var4, var28, var5);
                     }

                     var2.setBlockState(var27, var30, false);
                  }
               } else if (var24 > 0) {
                  var24--;
                  if (var25) {
                     var2.setBlockState(var27, ORANGE_TERRACOTTA, false);
                  } else {
                     var2.setBlockState(var27, this.func_215431_a(var4, var28, var5), false);
                  }
               }

               var26++;
            }
         }
      }
   }
}
