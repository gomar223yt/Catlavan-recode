package sg;

import java.lang.constant.Constable;

public enum 0В implements Constable, Comparable, аы, ът, ЭТ, бЩ {
   0В[] $VALUES;
   0В INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      return ХЛ.isShallowOcean(var6)
            && ХЛ.isShallowOcean(var5)
            && ХЛ.isShallowOcean(var2)
            && ХЛ.isShallowOcean(var4)
            && ХЛ.isShallowOcean(var3)
            && var1.random(100) == 0
         ? 14
         : var6;
   }

   public static void _Ы/* $VF was: 7Ы*/() {
      INSTANCE = new 0В();
      $VALUES = $values();
   }
}
