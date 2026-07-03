package sg;

import java.lang.constant.Constable;

public enum 5д implements Constable, Comparable, аы, ът, рт, ЪХ {
   5д[] $VALUES;
   5д INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2) {
      if (!ХЛ.isShallowOcean(var2) && var1.random(13) == 0) {
         var2 |= 1 + var1.random(15) << 8 & 3840;
      }

      return var2;
   }

   public static void ел() {
      INSTANCE = new 5д();
      $VALUES = $values();
   }
}
