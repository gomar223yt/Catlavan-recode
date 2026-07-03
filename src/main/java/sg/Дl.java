package sg;

import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.function.Function;

public class Дl extends ТЦ implements МЖ {
   public Дl(Codec var1, int var2) {
      super(var1, var2);
   }

   protected int func_230361_b_(Random var1) {
      return var1.nextInt(var1.nextInt(120) + 8);
   }

   @Override
   protected boolean func_222708_a(double var1, double var3, double var5, int var7) {
      return var3 <= -0.7 || var1 * var1 + var3 * var3 + var5 * var5 >= 1.0;
   }

   protected void func_227206_a_(
      чы var1,
      Function var2,
      long var3,
      int var5,
      int var6,
      int var7,
      double var8,
      double var10,
      double var12,
      float var14,
      float var15,
      float var16,
      int var17,
      int var18,
      double var19,
      BitSet var21
   ) {
      Random var22 = new Random(var3);
      int var23 = var22.nextInt(var18 / 2) + var18 / 4;
      boolean var24 = var22.nextInt(6) == 0;
      float var25 = 0.0F;
      float var26 = 0.0F;

      for (int var27 = var17; var27 < var18; var27++) {
         double var28 = 1.5 + (double)(УХ.sin((float) Math.PI * (float)var27 / (float)var18) * var14);
         double var30 = var28 * var19;
         float var32 = УХ.cos(var16);
         var8 += (double)(УХ.cos(var15) * var32);
         var10 += (double)УХ.sin(var16);
         var12 += (double)(УХ.sin(var15) * var32);
         var16 *= var24 ? 0.92F : 0.7F;
         var16 += var26 * 0.1F;
         var15 += var25 * 0.1F;
         var26 *= 0.9F;
         var25 *= 0.75F;
         var26 += (var22.nextFloat() - var22.nextFloat()) * var22.nextFloat() * 2.0F;
         var25 += (var22.nextFloat() - var22.nextFloat()) * var22.nextFloat() * 4.0F;
         if (var27 == var23 && var14 > 1.0F) {
            this.func_227206_a_(
               var1,
               var2,
               var22.nextLong(),
               var5,
               var6,
               var7,
               var8,
               var10,
               var12,
               var22.nextFloat() * 0.5F + 0.5F,
               var15 - (float) (Math.PI / 2),
               var16 / 3.0F,
               var27,
               var18,
               1.0,
               var21
            );
            this.func_227206_a_(
               var1,
               var2,
               var22.nextLong(),
               var5,
               var6,
               var7,
               var8,
               var10,
               var12,
               var22.nextFloat() * 0.5F + 0.5F,
               var15 + (float) (Math.PI / 2),
               var16 / 3.0F,
               var27,
               var18,
               1.0,
               var21
            );
            return;
         }

         if (var22.nextInt(4) != 0) {
            if (!this.func_222702_a(var6, var7, var8, var12, var27, var18, var14)) {
               return;
            }

            this.func_227208_a_(var1, var2, var3, var5, var6, var7, var8, var10, var12, var28, var30, var21);
         }
      }
   }

   protected float func_230359_a_(Random var1) {
      float var2 = var1.nextFloat() * 2.0F + var1.nextFloat();
      if (var1.nextInt(10) == 0) {
         var2 *= var1.nextFloat() * var1.nextFloat() * 3.0F + 1.0F;
      }

      return var2;
   }

   protected int func_230357_a_() {
      return 15;
   }

   protected double func_230360_b_() {
      return 1.0;
   }

   public boolean shouldCarve(Random var1, int var2, int var3, фО var4) {
      return var1.nextFloat() <= var4.probability;
   }

   public boolean carveRegion(чы var1, Function var2, Random var3, int var4, int var5, int var6, int var7, int var8, BitSet var9, фО var10) {
      int var11 = (this.func_222704_c() * 2 - 1) * 16;
      int var12 = var3.nextInt(var3.nextInt(var3.nextInt(this.func_230357_a_()) + 1) + 1);

      for (int var13 = 0; var13 < var12; var13++) {
         double var14 = (double)(var5 * 16 + var3.nextInt(16));
         double var16 = (double)this.func_230361_b_(var3);
         double var18 = (double)(var6 * 16 + var3.nextInt(16));
         int var20 = 1;
         if (var3.nextInt(4) == 0) {
            double var21 = 0.5;
            float var23 = 1.0F + var3.nextFloat() * 6.0F;
            this.func_227205_a_(var1, var2, var3.nextLong(), var4, var7, var8, var14, var16, var18, var23, 0.5, var9);
            var20 += var3.nextInt(4);
         }

         for (int var27 = 0; var27 < var20; var27++) {
            float var22 = var3.nextFloat() * (float) (Math.PI * 2);
            float var28 = (var3.nextFloat() - 0.5F) / 4.0F;
            float var24 = this.func_230359_a_(var3);
            int var25 = var11 - var3.nextInt(var11 / 4);
            boolean var26 = false;
            this.func_227206_a_(var1, var2, var3.nextLong(), var4, var7, var8, var14, var16, var18, var24, var22, var28, 0, var25, this.func_230360_b_(), var9);
         }
      }

      return true;
   }

   protected void func_227205_a_(
      чы var1, Function var2, long var3, int var5, int var6, int var7, double var8, double var10, double var12, float var14, double var15, BitSet var17
   ) {
      double var18 = 1.5 + (double)(УХ.sin((float) (Math.PI / 2)) * var14);
      double var20 = var18 * var15;
      this.func_227208_a_(var1, var2, var3, var5, var6, var7, var8 + 1.0, var10, var12, var18, var20, var17);
   }
}
