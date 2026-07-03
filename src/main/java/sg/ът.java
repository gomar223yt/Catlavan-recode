package sg;

import java.lang.constant.Constable;

public interface ът extends Constable, Comparable, аы {
   default ПO apply(мп var1, ПO var2) {
      return () -> {
         9ч var3 = var2.make();
         return var1.makeArea((var3x, var4) -> {
            var1.setPosition((long)var3x, (long)var4);
            return this.apply(var1, var3, var3x, var4);
         }, var3);
      };
   }

   int apply(мп var1, 9ч var2, int var3, int var4);
}
