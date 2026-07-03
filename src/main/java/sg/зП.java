package sg;

import java.lang.constant.Constable;

public enum зП implements Constable, Comparable, аы, ЭТ, ът, ри {
   зП[] $VALUES;
   зП INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var7 = var3 == var5;
      boolean var8 = var2 == var4;
      if (var7 == var8) {
         if (var7) {
            return var1.random(2) == 0 ? var5 : var2;
         } else {
            return var6;
         }
      } else {
         return var7 ? var5 : var2;
      }
   }

   public static void ЮМ() {
      INSTANCE = new зП();
      $VALUES = $values();
   }
}
