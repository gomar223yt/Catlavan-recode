package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

public class Ъж extends Ю4 {
   long field_215433_b;
   йщ[] field_215432_a;
   ВЭ field_215435_c;
   ВЭ field_215437_d;
   ВЭ field_215439_e;
   йщ WHITE_TERRACOTTA;
   йщ ORANGE_TERRACOTTA;
   йщ TERRACOTTA;
   йщ YELLOW_TERRACOTTA;
   йщ BROWN_TERRACOTTA;
   йщ RED_TERRACOTTA;
   йщ LIGHT_GRAY_TERRACOTTA;

   @Override
   public void setSeed(long var1) {
      if (this.field_215433_b != var1 || this.field_215432_a == null) {
         this.func_215430_b(var1);
      }

      if (this.field_215433_b != var1 || this.field_215435_c == null || this.field_215437_d == null) {
         Ъ9 var3 = new Ъ9(var1);
         this.field_215435_c = new ВЭ(var3, IntStream.rangeClosed(-3, 0));
         this.field_215437_d = new ВЭ(var3, ImmutableList.of(0));
      }

      this.field_215433_b = var1;
   }

   protected йщ func_215431_a(int var1, int var2, int var3) {
      int var4 = (int)Math.round(this.field_215439_e.noiseAt((double)var1 / 512.0, (double)var3 / 512.0, false) * 2.0);
      return this.field_215432_a[(var2 + var4 + 64) % 64];
   }

   public static void РЯ() {
      WHITE_TERRACOTTA = Рщ.WHITE_TERRACOTTA.getDefaultState();
      ORANGE_TERRACOTTA = Рщ.ORANGE_TERRACOTTA.getDefaultState();
      TERRACOTTA = Рщ.TERRACOTTA.getDefaultState();
      YELLOW_TERRACOTTA = Рщ.YELLOW_TERRACOTTA.getDefaultState();
      BROWN_TERRACOTTA = Рщ.BROWN_TERRACOTTA.getDefaultState();
      RED_TERRACOTTA = Рщ.RED_TERRACOTTA.getDefaultState();
      LIGHT_GRAY_TERRACOTTA = Рщ.LIGHT_GRAY_TERRACOTTA.getDefaultState();
   }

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
                  if (var28 >= var11 - 1) {
                     if (var28 <= var11 + 3 + var22) {
                        var2.setBlockState(var27, var20, false);
                        var25 = true;
                     } else {
                        йщ var31;
                        if (var28 < 64 || var28 > 127) {
                           var31 = ORANGE_TERRACOTTA;
                        } else if (var23) {
                           var31 = TERRACOTTA;
                        } else {
                           var31 = this.func_215431_a(var4, var28, var5);
                        }

                        var2.setBlockState(var27, var31, false);
                     }
                  } else {
                     var2.setBlockState(var27, var21, false);
                     Лм var30 = var21.getBlock();
                     if (var30 == Рщ.WHITE_TERRACOTTA
                        || var30 == Рщ.ORANGE_TERRACOTTA
                        || var30 == Рщ.MAGENTA_TERRACOTTA
                        || var30 == Рщ.LIGHT_BLUE_TERRACOTTA
                        || var30 == Рщ.YELLOW_TERRACOTTA
                        || var30 == Рщ.LIME_TERRACOTTA
                        || var30 == Рщ.PINK_TERRACOTTA
                        || var30 == Рщ.GRAY_TERRACOTTA
                        || var30 == Рщ.LIGHT_GRAY_TERRACOTTA
                        || var30 == Рщ.CYAN_TERRACOTTA
                        || var30 == Рщ.PURPLE_TERRACOTTA
                        || var30 == Рщ.BLUE_TERRACOTTA
                        || var30 == Рщ.BROWN_TERRACOTTA
                        || var30 == Рщ.GREEN_TERRACOTTA
                        || var30 == Рщ.RED_TERRACOTTA
                        || var30 == Рщ.BLACK_TERRACOTTA) {
                        var2.setBlockState(var27, ORANGE_TERRACOTTA, false);
                     }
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

   protected void func_215430_b(long var1) {
      this.field_215432_a = new йщ[64];
      Arrays.fill(this.field_215432_a, TERRACOTTA);
      Ъ9 var3 = new Ъ9(var1);
      this.field_215439_e = new ВЭ(var3, ImmutableList.of(0));

      for (int var12 = 0; var12 < 64; var12++) {
         var12 += var3.nextInt(5) + 1;
         if (var12 < 64) {
            this.field_215432_a[var12] = ORANGE_TERRACOTTA;
         }
      }

      int var13 = var3.nextInt(4) + 2;

      for (int var5 = 0; var5 < var13; var5++) {
         int var6 = var3.nextInt(3) + 1;
         int var7 = var3.nextInt(64);

         for (int var8 = 0; var7 + var8 < 64 && var8 < var6; var8++) {
            this.field_215432_a[var7 + var8] = YELLOW_TERRACOTTA;
         }
      }

      int var14 = var3.nextInt(4) + 2;

      for (int var15 = 0; var15 < var14; var15++) {
         int var17 = var3.nextInt(3) + 2;
         int var20 = var3.nextInt(64);

         for (int var9 = 0; var20 + var9 < 64 && var9 < var17; var9++) {
            this.field_215432_a[var20 + var9] = BROWN_TERRACOTTA;
         }
      }

      int var16 = var3.nextInt(4) + 2;

      for (int var18 = 0; var18 < var16; var18++) {
         int var21 = var3.nextInt(3) + 1;
         int var23 = var3.nextInt(64);

         for (int var10 = 0; var23 + var10 < 64 && var10 < var21; var10++) {
            this.field_215432_a[var23 + var10] = RED_TERRACOTTA;
         }
      }

      int var19 = var3.nextInt(3) + 3;
      int var22 = 0;

      for (int var24 = 0; var24 < var19; var24++) {
         boolean var25 = true;
         var22 += var3.nextInt(16) + 4;

         for (int var11 = 0; var22 + var11 < 64 && var11 < 1; var11++) {
            this.field_215432_a[var22 + var11] = WHITE_TERRACOTTA;
            if (var22 + var11 > 1 && var3.nextBoolean()) {
               this.field_215432_a[var22 + var11 - 1] = LIGHT_GRAY_TERRACOTTA;
            }

            if (var22 + var11 < 63 && var3.nextBoolean()) {
               this.field_215432_a[var22 + var11 + 1] = LIGHT_GRAY_TERRACOTTA;
            }
         }
      }
   }

   public Ъж(Codec var1) {
      super(var1);
   }
}
