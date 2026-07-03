package sg;

import java.lang.constant.Constable;

public enum ЛЕ implements Constable, Comparable, 0Ц {
   ЛЕ[] $VALUES;
   ЛЕ INSTANCE;

   @Override
   public 1У getBiome(long var1, int var3, int var4, int var5, ют$西 var6) {
      return 8ч.INSTANCE.getBiome(var1, var3, 0, var5, var6);
   }

   public static void РИт() {
      INSTANCE = new ЛЕ();
      $VALUES = $values();
   }
}
