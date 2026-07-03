package sg;

import java.util.Random;
import java.util.function.Supplier;

public final class Iу implements Supplier {
   double xCoord;
   double yCoord;
   double zCoord;
   byte[] permutations;

   public double func_215456_a(double var1, double var3, double var5, double var7, double var9) {
      double var11 = var1 + this.xCoord;
      double var13 = var3 + this.yCoord;
      double var15 = var5 + this.zCoord;
      int var17 = УХ.floor(var11);
      int var18 = УХ.floor(var13);
      int var19 = УХ.floor(var15);
      double var20 = var11 - (double)var17;
      double var22 = var13 - (double)var18;
      double var24 = var15 - (double)var19;
      double var26 = УХ.perlinFade(var20);
      double var28 = УХ.perlinFade(var22);
      double var30 = УХ.perlinFade(var24);
      double var32;
      if (var7 != 0.0) {
         double var34 = Math.min(var9, var22);
         var32 = (double)УХ.floor(var34 / var7) * var7;
      } else {
         var32 = 0.0;
      }

      return this.func_215459_a(var17, var18, var19, var20, var22 - var32, var24, var26, var28, var30);
   }

   public Iу(Random var1) {
      this.xCoord = var1.nextDouble() * 256.0;
      this.yCoord = var1.nextDouble() * 256.0;
      this.zCoord = var1.nextDouble() * 256.0;
      this.permutations = new byte[256];

      for (int var2 = 0; var2 < 256; var2++) {
         this.permutations[var2] = (byte)var2;
      }

      for (int var5 = 0; var5 < 256; var5++) {
         int var3 = var1.nextInt(256 - var5);
         byte var4 = this.permutations[var5];
         this.permutations[var5] = this.permutations[var5 + var3];
         this.permutations[var5 + var3] = var4;
      }
   }

   public double func_215459_a(int var1, int var2, int var3, double var4, double var6, double var8, double var10, double var12, double var14) {
      int var16 = this.getPermutValue(var1) + var2;
      int var17 = this.getPermutValue(var16) + var3;
      int var18 = this.getPermutValue(var16 + 1) + var3;
      int var19 = this.getPermutValue(var1 + 1) + var2;
      int var20 = this.getPermutValue(var19) + var3;
      int var21 = this.getPermutValue(var19 + 1) + var3;
      double var22 = dotGrad(this.getPermutValue(var17), var4, var6, var8);
      double var24 = dotGrad(this.getPermutValue(var20), var4 - 1.0, var6, var8);
      double var26 = dotGrad(this.getPermutValue(var18), var4, var6 - 1.0, var8);
      double var28 = dotGrad(this.getPermutValue(var21), var4 - 1.0, var6 - 1.0, var8);
      double var30 = dotGrad(this.getPermutValue(var17 + 1), var4, var6, var8 - 1.0);
      double var32 = dotGrad(this.getPermutValue(var20 + 1), var4 - 1.0, var6, var8 - 1.0);
      double var34 = dotGrad(this.getPermutValue(var18 + 1), var4, var6 - 1.0, var8 - 1.0);
      double var36 = dotGrad(this.getPermutValue(var21 + 1), var4 - 1.0, var6 - 1.0, var8 - 1.0);
      return УХ.lerp3(var10, var12, var14, var22, var24, var26, var28, var30, var32, var34, var36);
   }

   private static double dotGrad(int var0, double var1, double var3, double var5) {
      int var7 = var0 & 15;
      return 1I.processGrad(1I.GRADS[var7], var1, var3, var5);
   }

   private int getPermutValue(int var1) {
      return this.permutations[var1 & 0xFF] & 0xFF;
   }
}
