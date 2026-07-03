package sg;

import java.lang.constant.Constable;

public enum чм implements Constable, Comparable, аы, ЭТ, ът, ри {
   чм[] $VALUES;
   чм INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      return ХЛ.isShallowOcean(var6)
            && ХЛ.isShallowOcean(var2)
            && ХЛ.isShallowOcean(var3)
            && ХЛ.isShallowOcean(var5)
            && ХЛ.isShallowOcean(var4)
            && var1.random(2) == 0
         ? 1
         : var6;
   }

   public static void Щш() {
      INSTANCE = new чм();
      $VALUES = $values();
   }
}
