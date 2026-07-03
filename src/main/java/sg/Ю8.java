package sg;

import java.lang.constant.Constable;

public enum Ю8 implements Constable, Comparable, аы, ЭТ, ът, ри {
   Ю8[] $VALUES;
   Ю8 INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = riverFilter(var6);
      return var7 == riverFilter(var5) && var7 == riverFilter(var2) && var7 == riverFilter(var3) && var7 == riverFilter(var4) ? -1 : 7;
   }

   private static int riverFilter(int var0) {
      return var0 >= 2 ? 2 + (var0 & 1) : var0;
   }

   public static void Ша() {
      INSTANCE = new Ю8();
      $VALUES = $values();
   }
}
