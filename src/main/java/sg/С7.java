package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum С7 implements Constable, Comparable {
   С7[] $VALUES;
   int id;
   String resourceKey;
   С7[] VALUES;
   С7 OFF;
   С7 MIN;
   С7 MAX;

   private С7(int var3, String var4) {
      this.id = var3;
      this.resourceKey = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getResourceKey() {
      return this.resourceKey;
   }

   public static С7 getValue(int var0) {
      return VALUES[УХ.normalizeAngle(var0, VALUES.length)];
   }

   public static void ъъа() {
      OFF = new С7(0, "options.ao.off");
      MIN = new С7(1, "options.ao.min");
      MAX = new С7(2, "options.ao.max");
      $VALUES = $values();
      VALUES = Arrays.stream(values()).sorted(Comparator.comparingInt(С7::getId)).toArray(С7[]::new);
   }
}
