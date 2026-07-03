package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class лР extends Ъж {
   ВЭ field_215435_c;
   ВЭ field_215437_d;
   йщ WHITE_TERRACOTTA;
   йщ TERRACOTTA;
   йщ ORANGE_TERRACOTTA;

   @Override
   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      double var15 = 0.0;
      double var17 = Math.min(Math.abs(var7), this.field_215435_c.noiseAt((double)var4 * 0.25, (double)var5 * 0.25, false) * 15.0);
      if (var17 > 0.0) {
         double var19 = 0.001953125;
         double var21 = Math.abs(this.field_215437_d.noiseAt((double)var4 * 0.001953125, (double)var5 * 0.001953125, false));
         var15 = var17 * var17 * 2.5;
         double var23 = Math.ceil(var21 * 50.0) + 14.0;
         if (var15 > var23) {
            var15 = var23;
         }

         var15 += 64.0;
      }

      int var35 = var4 & 15;
      int var20 = var5 & 15;
      йщ var36 = WHITE_TERRACOTTA;
      西Т var22 = var3.getGenerationSettings().getSurfaceBuilderConfig();
      йщ var37 = var22.getUnder();
      йщ var24 = var22.getTop();
      йщ var25 = var37;
      int var26 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      boolean var27 = Math.cos(var7 / 3.0 * Math.PI) > 0.0;
      int var28 = -1;
      boolean var29 = false;
      цМ$Л var30 = new цМ$Л();

      for (int var31 = Math.max(var6, (int)var15 + 1); var31 >= 0; var31--) {
         var30.setPos(var35, var31, var20);
         if (var2.getBlockState(var30).isAir() && var31 < (int)var15) {
            var2.setBlockState(var30, var9, false);
         }

         йщ var32 = var2.getBlockState(var30);
         if (var32.isAir()) {
            var28 = -1;
         } else if (var32.isIn(var9.getBlock())) {
            if (var28 == -1) {
               var29 = false;
               if (var26 <= 0) {
                  var36 = Рщ.AIR.getDefaultState();
                  var25 = var9;
               } else if (var31 >= var11 - 4 && var31 <= var11 + 1) {
                  var36 = WHITE_TERRACOTTA;
                  var25 = var37;
               }

               if (var31 < var11 && (var36 == null || var36.isAir())) {
                  var36 = var10;
               }

               var28 = var26 + Math.max(0, var31 - var11);
               if (var31 >= var11 - 1) {
                  if (var31 <= var11 + 3 + var26) {
                     var2.setBlockState(var30, var24, false);
                     var29 = true;
                  } else {
                     йщ var33;
                     if (var31 < 64 || var31 > 127) {
                        var33 = ORANGE_TERRACOTTA;
                     } else if (var27) {
                        var33 = TERRACOTTA;
                     } else {
                        var33 = this.func_215431_a(var4, var31, var5);
                     }

                     var2.setBlockState(var30, var33, false);
                  }
               } else {
                  var2.setBlockState(var30, var25, false);
                  Лм var38 = var25.getBlock();
                  if (var38 == Рщ.WHITE_TERRACOTTA
                     || var38 == Рщ.ORANGE_TERRACOTTA
                     || var38 == Рщ.MAGENTA_TERRACOTTA
                     || var38 == Рщ.LIGHT_BLUE_TERRACOTTA
                     || var38 == Рщ.YELLOW_TERRACOTTA
                     || var38 == Рщ.LIME_TERRACOTTA
                     || var38 == Рщ.PINK_TERRACOTTA
                     || var38 == Рщ.GRAY_TERRACOTTA
                     || var38 == Рщ.LIGHT_GRAY_TERRACOTTA
                     || var38 == Рщ.CYAN_TERRACOTTA
                     || var38 == Рщ.PURPLE_TERRACOTTA
                     || var38 == Рщ.BLUE_TERRACOTTA
                     || var38 == Рщ.BROWN_TERRACOTTA
                     || var38 == Рщ.GREEN_TERRACOTTA
                     || var38 == Рщ.RED_TERRACOTTA
                     || var38 == Рщ.BLACK_TERRACOTTA) {
                     var2.setBlockState(var30, ORANGE_TERRACOTTA, false);
                  }
               }
            } else if (var28 > 0) {
               var28--;
               if (var29) {
                  var2.setBlockState(var30, ORANGE_TERRACOTTA, false);
               } else {
                  var2.setBlockState(var30, this.func_215431_a(var4, var31, var5), false);
               }
            }
         }
      }
   }

   public static void дй() {
      WHITE_TERRACOTTA = Рщ.WHITE_TERRACOTTA.getDefaultState();
      ORANGE_TERRACOTTA = Рщ.ORANGE_TERRACOTTA.getDefaultState();
      TERRACOTTA = Рщ.TERRACOTTA.getDefaultState();
   }

   public лР(Codec var1) {
      super(var1);
   }
}
