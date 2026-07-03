package sg;

import java.util.function.BiPredicate;
import java.util.function.Function;

public class жЮ implements а2 {
   public static а2 func_226924_a_(ЮЮ var0, Function var1, Function var2, ОП var3, йщ var4, 西Б var5, цМ var6, BiPredicate var7) {
      ев var8 = var0.getIfExists(var5, var6);
      if (var8 == null) {
         return 9З::func_225537_b_;
      } else if (var7.test(var5, var6)) {
         return 9З::func_225537_b_;
      } else {
         ую var9 = (ую)var1.apply(var4);
         boolean var10 = var9 == ую.SINGLE;
         boolean var11 = var9 == ую.FIRST;
         if (var10) {
            return new 衣ч(var8);
         } else {
            цМ var12 = var6.offset((弟l)var2.apply(var4));
            йщ var13 = var5.getBlockState(var12);
            if (var13.isIn(var4.getBlock())) {
               ую var14 = (ую)var1.apply(var13);
               if (var14 != ую.SINGLE && var9 != var14 && var13.get(var3) == var4.get(var3)) {
                  if (var7.test(var5, var12)) {
                     return 9З::func_225537_b_;
                  }

                  ев var15 = var0.getIfExists(var5, var12);
                  if (var15 != null) {
                     ев var16 = var11 ? var8 : var15;
                     ев var17 = var11 ? var15 : var8;
                     return new лй(var16, var17);
                  }
               }
            }

            return new 衣ч(var8);
         }
      }
   }
}
