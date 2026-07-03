package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum lз implements Constable, Comparable {
   static lз[] $VALUES;
   int id;
   String key;
   lз[] BY_ID;
   lз OFF;
   lз FAST;
   lз FANCY;

   private lз(int var3, String var4) {
      this.id = var3;
      this.key = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getKey() {
      return this.key;
   }

   public static lз byId(int var0) {
      return BY_ID[УХ.normalizeAngle(var0, BY_ID.length)];
   }

   public static void _Р() {
      OFF = new lз(0, "options.off");
      FAST = new lз(1, "options.clouds.fast");
      FANCY = new lз(2, "options.clouds.fancy");
      $VALUES = $values();
      BY_ID = Arrays.stream(values()).sorted(Comparator.comparingInt(lз::getId)).toArray(lз[]::new);
   }
}
