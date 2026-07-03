package sg;

import java.lang.constant.Constable;

public interface 5Н extends Constable, Comparable, аы {
   default ПO apply(мп var1, ПO var2, ПO var3) {
      return () -> {
         9ч var4 = var2.make();
         9ч var5 = var3.make();
         return var1.makeArea((var4x, var5x) -> {
            var1.setPosition((long)var4x, (long)var5x);
            return this.apply(var1, var4, var5, var4x, var5x);
         }, var4, var5);
      };
   }

   int apply(弟Ы var1, 9ч var2, 9ч var3, int var4, int var5);
}
