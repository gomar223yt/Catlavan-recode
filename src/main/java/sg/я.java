package sg;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class я extends ыу implements Supplier {
   private static boolean func_242914_a(йщ var0) {
      return var0.isAir() || var0.isIn(Рщ.WATER) || var0.isIn(Рщ.LAVA);
   }

   public Stream func_241857_a(9Б var1, Random var2, аэ var3, цМ var4) {
      ArrayList var5 = Lists.newArrayList();
      int var6 = 0;

      boolean var7;
      do {
         var7 = false;

         for (int var8 = 0; var8 < var3.func_242799_a().func_242259_a(var2); var8++) {
            int var9 = var2.nextInt(16) + var4.getX();
            int var10 = var2.nextInt(16) + var4.getZ();
            int var11 = var1.func_242893_a(必Ч$西.MOTION_BLOCKING, var9, var10);
            int var12 = func_242915_a(var1, var9, var11, var10, var6);
            if (var12 != Integer.MAX_VALUE) {
               var5.add(new цМ(var9, var12, var10));
               var7 = true;
            }
         }

         var6++;
      } while (var7);

      return var5.stream();
   }

   public я(Codec var1) {
      super(var1);
   }

   private static int func_242915_a(9Б var0, int var1, int var2, int var3, int var4) {
      цМ$Л var5 = new цМ$Л(var1, var2, var3);
      int var6 = 0;
      йщ var7 = var0.func_242894_a(var5);

      for (int var8 = var2; var8 >= 1; var8--) {
         var5.setY(var8 - 1);
         йщ var9 = var0.func_242894_a(var5);
         if (!func_242914_a(var9) && func_242914_a(var7) && !var9.isIn(Рщ.BEDROCK)) {
            if (var6 == var4) {
               return var5.getY() + 1;
            }

            var6++;
         }

         var7 = var9;
      }

      return Integer.MAX_VALUE;
   }
}
