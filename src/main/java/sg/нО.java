package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;

public class нО extends Ю4 implements Function {
   long field_237177_a_;
   21 field_237179_c_;
   йщ field_237178_b_;

   @Override
   public void setSeed(long var1) {
      if (this.field_237177_a_ != var1 || this.field_237179_c_ == null) {
         this.field_237179_c_ = new 21(new Ъ9(var1), ImmutableList.of(0));
      }

      this.field_237177_a_ = var1;
   }

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      int var15 = var11;
      int var16 = var4 & 15;
      int var17 = var5 & 15;
      double var18 = this.field_237179_c_.func_205563_a((double)var4 * 0.1, (double)var11, (double)var5 * 0.1);
      boolean var20 = var18 > 0.15 + var1.nextDouble() * 0.35;
      double var21 = this.field_237179_c_.func_205563_a((double)var4 * 0.1, 109.0, (double)var5 * 0.1);
      boolean var23 = var21 > 0.25 + var1.nextDouble() * 0.9;
      int var24 = (int)(var7 / 3.0 + 3.0 + var1.nextDouble() * 0.25);
      цМ$Л var25 = new цМ$Л();
      int var26 = -1;
      йщ var27 = var14.getUnder();

      for (int var28 = 127; var28 >= 0; var28--) {
         var25.setPos(var16, var28, var17);
         йщ var29 = var14.getTop();
         йщ var30 = var2.getBlockState(var25);
         if (var30.isAir()) {
            var26 = -1;
         } else if (var30.isIn(var9.getBlock())) {
            if (var26 == -1) {
               boolean var31 = false;
               if (var24 <= 0) {
                  var31 = true;
                  var27 = var14.getUnder();
               }

               if (var20) {
                  var29 = var14.getUnder();
               } else if (var23) {
                  var29 = var14.getUnderWaterMaterial();
               }

               if (var28 < var15 && var31) {
                  var29 = var10;
               }

               var26 = var24;
               if (var28 >= var15 - 1) {
                  var2.setBlockState(var25, var29, false);
               } else {
                  var2.setBlockState(var25, var27, false);
               }
            } else if (var26 > 0) {
               var26--;
               var2.setBlockState(var25, var27, false);
            }
         }
      }
   }

   public нО(Codec var1) {
      super(var1);
   }

   public static void уж() {
      field_237178_b_ = Рщ.CAVE_AIR.getDefaultState();
   }
}
