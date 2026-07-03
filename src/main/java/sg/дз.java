package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;

public class дз extends Ю4 implements Function {
   йщ CAVE_AIR;
   йщ GRAVEL;
   йщ SOUL_SAND;
   long field_205552_a;
   21 field_205553_b;

   public static void 西т() {
      CAVE_AIR = Рщ.CAVE_AIR.getDefaultState();
      GRAVEL = Рщ.GRAVEL.getDefaultState();
      SOUL_SAND = Рщ.SOUL_SAND.getDefaultState();
   }

   public дз(Codec var1) {
      super(var1);
   }

   @Override
   public void setSeed(long var1) {
      if (this.field_205552_a != var1 || this.field_205553_b == null) {
         this.field_205553_b = new 21(new Ъ9(var1), IntStream.rangeClosed(-3, 0));
      }

      this.field_205552_a = var1;
   }

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      int var15 = var11;
      int var16 = var4 & 15;
      int var17 = var5 & 15;
      double var18 = 0.03125;
      boolean var20 = this.field_205553_b.func_205563_a((double)var4 * 0.03125, (double)var5 * 0.03125, 0.0) * 75.0 + var1.nextDouble() > 0.0;
      boolean var21 = this.field_205553_b.func_205563_a((double)var4 * 0.03125, 109.0, (double)var5 * 0.03125) * 75.0 + var1.nextDouble() > 0.0;
      int var22 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      цМ$Л var23 = new цМ$Л();
      int var24 = -1;
      йщ var25 = var14.getTop();
      йщ var26 = var14.getUnder();

      for (int var27 = 127; var27 >= 0; var27--) {
         var23.setPos(var16, var27, var17);
         йщ var28 = var2.getBlockState(var23);
         if (var28.isAir()) {
            var24 = -1;
         } else if (var28.isIn(var9.getBlock())) {
            if (var24 == -1) {
               boolean var29 = false;
               if (var22 <= 0) {
                  var29 = true;
                  var26 = var14.getUnder();
               } else if (var27 >= var15 - 4 && var27 <= var15 + 1) {
                  var25 = var14.getTop();
                  var26 = var14.getUnder();
                  if (var21) {
                     var25 = GRAVEL;
                     var26 = var14.getUnder();
                  }

                  if (var20) {
                     var25 = SOUL_SAND;
                     var26 = SOUL_SAND;
                  }
               }

               if (var27 < var15 && var29) {
                  var25 = var10;
               }

               var24 = var22;
               if (var27 >= var15 - 1) {
                  var2.setBlockState(var23, var25, false);
               } else {
                  var2.setBlockState(var23, var26, false);
               }
            } else if (var24 > 0) {
               var24--;
               var2.setBlockState(var23, var26, false);
            }
         }
      }
   }
}
