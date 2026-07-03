package sg;

import com.mojang.serialization.Codec;
import java.util.BitSet;
import java.util.Random;
import java.util.function.Function;

public class Я必 extends ТЦ implements Function {
   float[] field_202536_i = new float[1024];

   @Override
   protected boolean func_222708_a(double var1, double var3, double var5, int var7) {
      return (var1 * var1 + var5 * var5) * (double)this.field_202536_i[var7 - 1] + var3 * var3 / 6.0 >= 1.0;
   }

   public Я必(Codec var1) {
      super(var1, 256);
   }

   private void func_227204_a_(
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
      float var23 = 1.0F;

      for (int var24 = 0; var24 < 256; var24++) {
         if (var24 == 0 || var22.nextInt(3) == 0) {
            var23 = 1.0F + var22.nextFloat() * var22.nextFloat();
         }

         this.field_202536_i[var24] = var23 * var23;
      }

      float var34 = 0.0F;
      float var25 = 0.0F;

      for (int var26 = var17; var26 < var18; var26++) {
         double var27 = 1.5 + (double)(УХ.sin((float)var26 * (float) Math.PI / (float)var18) * var14);
         double var29 = var27 * var19;
         var27 *= (double)var22.nextFloat() * 0.25 + 0.75;
         var29 *= (double)var22.nextFloat() * 0.25 + 0.75;
         float var31 = УХ.cos(var16);
         float var32 = УХ.sin(var16);
         var8 += (double)(УХ.cos(var15) * var31);
         var10 += (double)var32;
         var12 += (double)(УХ.sin(var15) * var31);
         var16 *= 0.7F;
         var16 += var25 * 0.05F;
         var15 += var34 * 0.05F;
         var25 *= 0.8F;
         var34 *= 0.5F;
         var25 += (var22.nextFloat() - var22.nextFloat()) * var22.nextFloat() * 2.0F;
         var34 += (var22.nextFloat() - var22.nextFloat()) * var22.nextFloat() * 4.0F;
         if (var22.nextInt(4) != 0) {
            if (!this.func_222702_a(var6, var7, var8, var12, var26, var18, var14)) {
               return;
            }

            this.func_227208_a_(var1, var2, var3, var5, var6, var7, var8, var10, var12, var27, var29, var21);
         }
      }
   }

   public boolean shouldCarve(Random var1, int var2, int var3, фО var4) {
      return var1.nextFloat() <= var4.probability;
   }

   public boolean carveRegion(чы var1, Function var2, Random var3, int var4, int var5, int var6, int var7, int var8, BitSet var9, фО var10) {
      int var11 = (this.func_222704_c() * 2 - 1) * 16;
      double var12 = (double)(var5 * 16 + var3.nextInt(16));
      double var14 = (double)(var3.nextInt(var3.nextInt(40) + 8) + 20);
      double var16 = (double)(var6 * 16 + var3.nextInt(16));
      float var18 = var3.nextFloat() * (float) (Math.PI * 2);
      float var19 = (var3.nextFloat() - 0.5F) * 2.0F / 8.0F;
      double var20 = 3.0;
      float var22 = (var3.nextFloat() * 2.0F + var3.nextFloat()) * 2.0F;
      int var23 = var11 - var3.nextInt(var11 / 4);
      boolean var24 = false;
      this.func_227204_a_(var1, var2, var3.nextLong(), var4, var7, var8, var12, var14, var16, var22, var18, var19, 0, var23, 3.0, var9);
      return true;
   }
}
