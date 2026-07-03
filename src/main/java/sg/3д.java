package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class 3д extends нЧ implements МЖ {
   private int func_205176_a(int var1, int var2, int var3) {
      int var4 = var3;
      if (var1 > 0 && var2 - var1 <= 3) {
         var4 = var3 - (4 - (var2 - var1));
      }

      return var4;
   }

   private int func_205178_b(int var1, int var2, int var3) {
      float var4 = 1.0F;
      float var5 = (1.0F - (float)Math.pow((double)var1, 2.0) / ((float)var2 * 1.0F)) * (float)var3;
      return УХ.ceil(var5 / 2.0F);
   }

   private int func_205183_a(Random var1, int var2, int var3, int var4) {
      float var5 = 3.5F - var1.nextFloat();
      float var6 = (1.0F - (float)Math.pow((double)var2, 2.0) / ((float)var3 * var5)) * (float)var4;
      if (var3 > 15 + var1.nextInt(5)) {
         int var7 = var2 < 3 + var1.nextInt(6) ? var2 / 2 : var2;
         var6 = (1.0F - (float)var7 / ((float)var3 * var5 * 0.4F)) * (float)var4;
      }

      return УХ.ceil(var6 / 2.0F);
   }

   private void func_205181_a(
      西Б var1,
      Random var2,
      цМ var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      boolean var10,
      int var11,
      double var12,
      boolean var14,
      йщ var15
   ) {
      double var16 = var10
         ? this.func_205180_a(var5, var7, цМ.ZERO, var9, this.func_205176_a(var6, var4, var11), var12)
         : this.func_205177_a(var5, var7, цМ.ZERO, var8, var2);
      if (var16 < 0.0) {
         цМ var18 = var3.add(var5, var6, var7);
         double var19 = var10 ? -0.5 : (double)(-6 - var2.nextInt(3));
         if (var16 > var19 && var2.nextDouble() > 0.9) {
            return;
         }

         this.func_205175_a(var18, var1, var2, var4 - var6, var4, var10, var14, var15);
      }
   }

   private void func_205184_a(Random var1, 西Б var2, int var3, int var4, цМ var5, boolean var6, int var7, double var8, int var10) {
      int var11 = var1.nextBoolean() ? -1 : 1;
      int var12 = var1.nextBoolean() ? -1 : 1;
      int var13 = var1.nextInt(Math.max(var3 / 2 - 2, 1));
      if (var1.nextBoolean()) {
         var13 = var3 / 2 + 1 - var1.nextInt(Math.max(var3 - var3 / 2 - 1, 1));
      }

      int var14 = var1.nextInt(Math.max(var3 / 2 - 2, 1));
      if (var1.nextBoolean()) {
         var14 = var3 / 2 + 1 - var1.nextInt(Math.max(var3 - var3 / 2 - 1, 1));
      }

      if (var6) {
         var13 = var14 = var1.nextInt(Math.max(var7 - 5, 1));
      }

      цМ var15 = new цМ(var11 * var13, 0, var12 * var14);
      double var16 = var6 ? var8 + (Math.PI / 2) : var1.nextDouble() * 2.0 * Math.PI;

      for (int var18 = 0; var18 < var4 - 3; var18++) {
         int var19 = this.func_205183_a(var1, var18, var4, var3);
         this.func_205174_a(var19, var18, var5, var2, false, var16, var15, var7, var10);
      }

      for (int var20 = -1; var20 > -var4 + var1.nextInt(5); var20--) {
         int var21 = this.func_205187_b(var1, -var20, var4, var3);
         this.func_205174_a(var21, var20, var5, var2, true, var16, var15, var7, var10);
      }
   }

   private double func_205177_a(int var1, int var2, цМ var3, int var4, Random var5) {
      float var6 = 10.0F * УХ.clamp(var5.nextFloat(), 0.2F, 0.8F) / (float)var4;
      return (double)var6 + Math.pow((double)(var1 - var3.getX()), 2.0) + Math.pow((double)(var2 - var3.getZ()), 2.0) - Math.pow((double)var4, 2.0);
   }

   private boolean isAirBellow(O0 var1, цМ var2) {
      return var1.getBlockState(var2.down()).getMaterial() == щЩ.AIR;
   }

   private void func_205175_a(цМ var1, 西Б var2, Random var3, int var4, int var5, boolean var6, boolean var7, йщ var8) {
      йщ var9 = var2.getBlockState(var1);
      if (var9.getMaterial() == щЩ.AIR || var9.isIn(Рщ.SNOW_BLOCK) || var9.isIn(Рщ.ICE) || var9.isIn(Рщ.WATER)) {
         boolean var10 = !var6 || var3.nextDouble() > 0.05;
         int var11 = var6 ? 3 : 2;
         if (var7 && !var9.isIn(Рщ.WATER) && (double)var4 <= (double)var3.nextInt(Math.max(1, var5 / var11)) + (double)var5 * 0.6 && var10) {
            this.setBlockState(var2, var1, Рщ.SNOW_BLOCK.getDefaultState());
         } else {
            this.setBlockState(var2, var1, var8);
         }
      }
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, аO var5) {
      var4 = new цМ(var4.getX(), var2.func_230356_f_(), var4.getZ());
      boolean var6 = var3.nextDouble() > 0.7;
      йщ var7 = var5.state;
      double var8 = var3.nextDouble() * 2.0 * Math.PI;
      int var10 = 11 - var3.nextInt(5);
      int var11 = 3 + var3.nextInt(3);
      boolean var12 = var3.nextDouble() > 0.7;
      byte var13 = 11;
      int var14 = var12 ? var3.nextInt(6) + 6 : var3.nextInt(15) + 3;
      if (!var12 && var3.nextDouble() > 0.9) {
         var14 += var3.nextInt(19) + 7;
      }

      int var15 = Math.min(var14 + var3.nextInt(11), 18);
      int var16 = Math.min(var14 + var3.nextInt(7) - var3.nextInt(5), 11);
      int var17 = var12 ? var10 : 11;

      for (int var18 = -var17; var18 < var17; var18++) {
         for (int var19 = -var17; var19 < var17; var19++) {
            for (int var20 = 0; var20 < var14; var20++) {
               int var21 = var12 ? this.func_205178_b(var20, var14, var16) : this.func_205183_a(var3, var20, var14, var16);
               if (var12 || var18 < var21) {
                  this.func_205181_a(var1, var3, var4, var14, var18, var20, var19, var21, var17, var12, var11, var8, var6, var7);
               }
            }
         }
      }

      this.func_205186_a(var1, var4, var16, var14, var12, var10);

      for (int var24 = -var17; var24 < var17; var24++) {
         for (int var26 = -var17; var26 < var17; var26++) {
            for (int var27 = -1; var27 > -var15; var27--) {
               int var28 = var12 ? УХ.ceil((float)var17 * (1.0F - (float)Math.pow((double)var27, 2.0) / ((float)var15 * 8.0F))) : var17;
               int var22 = this.func_205187_b(var3, -var27, var15, var16);
               if (var24 < var22) {
                  this.func_205181_a(var1, var3, var4, var15, var24, var27, var26, var22, var28, var12, var11, var8, var6, var7);
               }
            }
         }
      }

      boolean var25 = var12 ? var3.nextDouble() > 0.1 : var3.nextDouble() > 0.7;
      if (var25) {
         this.func_205184_a(var3, var1, var16, var14, var4, var12, var10, var8, var11);
      }

      return true;
   }

   private void removeSnowLayer(西Б var1, цМ var2) {
      if (var1.getBlockState(var2.up()).isIn(Рщ.SNOW)) {
         this.setBlockState(var1, var2.up(), Рщ.AIR.getDefaultState());
      }
   }

   private double func_205180_a(int var1, int var2, цМ var3, int var4, int var5, double var6) {
      return Math.pow(((double)(var1 - var3.getX()) * Math.cos(var6) - (double)(var2 - var3.getZ()) * Math.sin(var6)) / (double)var4, 2.0)
         + Math.pow(((double)(var1 - var3.getX()) * Math.sin(var6) + (double)(var2 - var3.getZ()) * Math.cos(var6)) / (double)var5, 2.0)
         - 1.0;
   }

   private void func_205174_a(int var1, int var2, цМ var3, 西Б var4, boolean var5, double var6, цМ var8, int var9, int var10) {
      int var11 = var1 + 1 + var9 / 3;
      int var12 = Math.min(var1 - 3, 3) + var10 / 2 - 1;

      for (int var13 = -var11; var13 < var11; var13++) {
         for (int var14 = -var11; var14 < var11; var14++) {
            double var15 = this.func_205180_a(var13, var14, var8, var11, var12, var6);
            if (var15 < 0.0) {
               цМ var17 = var3.add(var13, var2, var14);
               Лм var18 = var4.getBlockState(var17).getBlock();
               if (this.isIce(var18) || var18 == Рщ.SNOW_BLOCK) {
                  if (var5) {
                     this.setBlockState(var4, var17, Рщ.WATER.getDefaultState());
                  } else {
                     this.setBlockState(var4, var17, Рщ.AIR.getDefaultState());
                     this.removeSnowLayer(var4, var17);
                  }
               }
            }
         }
      }
   }

   private int func_205187_b(Random var1, int var2, int var3, int var4) {
      float var5 = 1.0F + var1.nextFloat() / 2.0F;
      float var6 = (1.0F - (float)var2 / ((float)var3 * var5)) * (float)var4;
      return УХ.ceil(var6 / 2.0F);
   }

   private boolean isIce(Лм var1) {
      return var1 == Рщ.PACKED_ICE || var1 == Рщ.SNOW_BLOCK || var1 == Рщ.BLUE_ICE;
   }

   private void func_205186_a(西Б var1, цМ var2, int var3, int var4, boolean var5, int var6) {
      int var7 = var5 ? var6 : var3 / 2;

      for (int var8 = -var7; var8 <= var7; var8++) {
         for (int var9 = -var7; var9 <= var7; var9++) {
            for (int var10 = 0; var10 <= var4; var10++) {
               цМ var11 = var2.add(var8, var10, var9);
               Лм var12 = var1.getBlockState(var11).getBlock();
               if (this.isIce(var12) || var12 == Рщ.SNOW) {
                  if (this.isAirBellow(var1, var11)) {
                     this.setBlockState(var1, var11, Рщ.AIR.getDefaultState());
                     this.setBlockState(var1, var11.up(), Рщ.AIR.getDefaultState());
                  } else if (this.isIce(var12)) {
                     Лм[] var13 = new Лм[]{
                        var1.getBlockState(var11.west()).getBlock(),
                        var1.getBlockState(var11.east()).getBlock(),
                        var1.getBlockState(var11.north()).getBlock(),
                        var1.getBlockState(var11.south()).getBlock()
                     };
                     int var14 = 0;

                     for (Лм var18 : var13) {
                        if (!this.isIce(var18)) {
                           var14++;
                        }
                     }

                     if (var14 >= 3) {
                        this.setBlockState(var1, var11, Рщ.AIR.getDefaultState());
                     }
                  }
               }
            }
         }
      }
   }

   public _д/* $VF was: 3д*/(Codec var1) {
      super(var1);
   }
}
