package sg;

import java.lang.constant.Constable;

public interface Гщ extends Constable, Comparable {
   default ПO apply(мп var1) {
      return () -> var1.makeArea((var2, var3) -> {
            var1.setPosition((long)var2, (long)var3);
            return this.apply(var1, var2, var3);
         });
   }

   int apply(弟Ы var1, int var2, int var3);
}
