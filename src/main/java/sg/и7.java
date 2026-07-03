package sg;

import java.lang.constant.Constable;

public enum и7 implements Constable, Comparable, аы, ЭТ, ът, 50 {
   и7[] $VALUES;
   и7 INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2) {
      if (ХЛ.isShallowOcean(var2)) {
         return var2;
      } else {
         int var3 = var1.random(6);
         if (var3 == 0) {
            return 4;
         } else {
            return var3 == 1 ? 3 : 1;
         }
      }
   }

   public static void Ъ3() {
      INSTANCE = new и7();
      $VALUES = $values();
   }
}
