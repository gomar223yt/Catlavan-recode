package sg;

import java.lang.constant.Constable;

public enum ьб implements Constable, Comparable, Гщ {
   ьб[] $VALUES;
   ьб INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3) {
      if (var2 == 0 && var3 == 0) {
         return 1;
      } else {
         return var1.random(10) == 0 ? 1 : 0;
      }
   }

   public static void мог() {
      INSTANCE = new ьб();
      $VALUES = $values();
   }
}
