package sg;

import java.lang.constant.Constable;

public enum 1й implements Constable, Comparable, 0Ц {
   1й[] $VALUES;
   1й INSTANCE;

   @Override
   public 1У getBiome(long var1, int var3, int var4, int var5, ют$西 var6) {
      return var6.getNoiseBiome(var3 >> 2, var4 >> 2, var5 >> 2);
   }

   public static void Дг() {
      INSTANCE = new 1й();
      $VALUES = $values();
   }
}
