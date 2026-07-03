package sg;

import java.util.Random;
import java.util.function.Function;

public class 1I implements Function {
   static double F2 = 0.3660254037844386;
   static double G2 = 0.21132486540518713;
   static int[][] GRADS;
   double SQRT_3;
   int[] p = new int[512];
   double xo;
   double yo;
   double zo;

   public double func_227464_a_(double var1, double var3, double var5) {
      double var7 = 0.3333333333333333;
      double var9 = (var1 + var3 + var5) * 0.3333333333333333;
      int var11 = УХ.floor(var1 + var9);
      int var12 = УХ.floor(var3 + var9);
      int var13 = УХ.floor(var5 + var9);
      double var14 = 0.16666666666666666;
      double var16 = (double)(var11 + var12 + var13) * 0.16666666666666666;
      double var18 = (double)var11 - var16;
      double var20 = (double)var12 - var16;
      double var22 = (double)var13 - var16;
      double var24 = var1 - var18;
      double var26 = var3 - var20;
      double var28 = var5 - var22;
      byte var30;
      byte var31;
      byte var32;
      byte var33;
      byte var34;
      byte var35;
      if (var24 >= var26) {
         if (var26 >= var28) {
            var30 = 1;
            var31 = 0;
            var32 = 0;
            var33 = 1;
            var34 = 1;
            var35 = 0;
         } else if (var24 >= var28) {
            var30 = 1;
            var31 = 0;
            var32 = 0;
            var33 = 1;
            var34 = 0;
            var35 = 1;
         } else {
            var30 = 0;
            var31 = 0;
            var32 = 1;
            var33 = 1;
            var34 = 0;
            var35 = 1;
         }
      } else if (var26 < var28) {
         var30 = 0;
         var31 = 0;
         var32 = 1;
         var33 = 0;
         var34 = 1;
         var35 = 1;
      } else if (var24 < var28) {
         var30 = 0;
         var31 = 1;
         var32 = 0;
         var33 = 0;
         var34 = 1;
         var35 = 1;
      } else {
         var30 = 0;
         var31 = 1;
         var32 = 0;
         var33 = 1;
         var34 = 1;
         var35 = 0;
      }

      double var36 = var24 - (double)var30 + 0.16666666666666666;
      double var38 = var26 - (double)var31 + 0.16666666666666666;
      double var40 = var28 - (double)var32 + 0.16666666666666666;
      double var42 = var24 - (double)var33 + 0.3333333333333333;
      double var44 = var26 - (double)var34 + 0.3333333333333333;
      double var46 = var28 - (double)var35 + 0.3333333333333333;
      double var48 = var24 - 1.0 + 0.5;
      double var50 = var26 - 1.0 + 0.5;
      double var52 = var28 - 1.0 + 0.5;
      int var54 = var11 & 0xFF;
      int var55 = var12 & 0xFF;
      int var56 = var13 & 0xFF;
      int var57 = this.getPermutValue(var54 + this.getPermutValue(var55 + this.getPermutValue(var56))) % 12;
      int var58 = this.getPermutValue(var54 + var30 + this.getPermutValue(var55 + var31 + this.getPermutValue(var56 + var32))) % 12;
      int var59 = this.getPermutValue(var54 + var33 + this.getPermutValue(var55 + var34 + this.getPermutValue(var56 + var35))) % 12;
      int var60 = this.getPermutValue(var54 + 1 + this.getPermutValue(var55 + 1 + this.getPermutValue(var56 + 1))) % 12;
      double var61 = this.getContrib(var57, var24, var26, var28, 0.6);
      double var63 = this.getContrib(var58, var36, var38, var40, 0.6);
      double var65 = this.getContrib(var59, var42, var44, var46, 0.6);
      double var67 = this.getContrib(var60, var48, var50, var52, 0.6);
      return 32.0 * (var61 + var63 + var65 + var67);
   }

   public double getValue(double var1, double var3) {
      double var5 = (var1 + var3) * F2;
      int var7 = УХ.floor(var1 + var5);
      int var8 = УХ.floor(var3 + var5);
      double var9 = (double)(var7 + var8) * G2;
      double var11 = (double)var7 - var9;
      double var13 = (double)var8 - var9;
      double var15 = var1 - var11;
      double var17 = var3 - var13;
      byte var19;
      byte var20;
      if (var15 > var17) {
         var19 = 1;
         var20 = 0;
      } else {
         var19 = 0;
         var20 = 1;
      }

      double var21 = var15 - (double)var19 + G2;
      double var23 = var17 - (double)var20 + G2;
      double var25 = var15 - 1.0 + 2.0 * G2;
      double var27 = var17 - 1.0 + 2.0 * G2;
      int var29 = var7 & 0xFF;
      int var30 = var8 & 0xFF;
      int var31 = this.getPermutValue(var29 + this.getPermutValue(var30)) % 12;
      int var32 = this.getPermutValue(var29 + var19 + this.getPermutValue(var30 + var20)) % 12;
      int var33 = this.getPermutValue(var29 + 1 + this.getPermutValue(var30 + 1)) % 12;
      double var34 = this.getContrib(var31, var15, var17, 0.0, 0.5);
      double var36 = this.getContrib(var32, var21, var23, 0.0, 0.5);
      double var38 = this.getContrib(var33, var25, var27, 0.0, 0.5);
      return 70.0 * (var34 + var36 + var38);
   }

   public static void ДШ() {
      GRADS = new int[][]{
         {1, 1, 0},
         {-1, 1, 0},
         {1, -1, 0},
         {-1, -1, 0},
         {1, 0, 1},
         {-1, 0, 1},
         {1, 0, -1},
         {-1, 0, -1},
         {0, 1, 1},
         {0, -1, 1},
         {0, 1, -1},
         {0, -1, -1},
         {1, 1, 0},
         {0, -1, 1},
         {-1, 1, 0},
         {0, -1, -1}
      };
      SQRT_3 = Math.sqrt(3.0);
      F2 = 0.5 * (SQRT_3 - 1.0);
      G2 = (3.0 - SQRT_3) / 6.0;
   }

   private double getContrib(int var1, double var2, double var4, double var6, double var8) {
      double var10 = var8 - var2 * var2 - var4 * var4 - var6 * var6;
      double var12;
      if (var10 < 0.0) {
         var12 = 0.0;
      } else {
         var10 *= var10;
         var12 = var10 * var10 * processGrad(GRADS[var1], var2, var4, var6);
      }

      return var12;
   }

   protected static double processGrad(int[] var0, double var1, double var3, double var5) {
      return (double)var0[0] * var1 + (double)var0[1] * var3 + (double)var0[2] * var5;
   }

   public _I/* $VF was: 1I*/(Random var1) {
      this.xo = var1.nextDouble() * 256.0;
      this.yo = var1.nextDouble() * 256.0;
      this.zo = var1.nextDouble() * 256.0;
      int var2 = 0;

      while (var2 < 256) {
         this.p[var2] = var2++;
      }

      for (int var5 = 0; var5 < 256; var5++) {
         int var3 = var1.nextInt(256 - var5);
         int var4 = this.p[var5];
         this.p[var5] = this.p[var3 + var5];
         this.p[var3 + var5] = var4;
      }
   }

   private int getPermutValue(int var1) {
      return this.p[var1 & 0xFF];
   }
}
