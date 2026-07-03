package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum дэ implements Constable, Comparable {
   дэ[] $VALUES;
   int id;
   String resourceKey;
   дэ[] field_221255_d;
   дэ FULL;
   дэ SYSTEM;
   дэ HIDDEN;

   private дэ(int var3, String var4) {
      this.id = var3;
      this.resourceKey = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getResourceKey() {
      return this.resourceKey;
   }

   public static дэ getValue(int var0) {
      return field_221255_d[УХ.normalizeAngle(var0, field_221255_d.length)];
   }

   public static void фъ() {
      FULL = new дэ(0, "options.chat.visibility.full");
      SYSTEM = new дэ(1, "options.chat.visibility.system");
      HIDDEN = new дэ(2, "options.chat.visibility.hidden");
      $VALUES = $values();
      field_221255_d = Arrays.stream(values()).sorted(Comparator.comparingInt(дэ::getId)).toArray(дэ[]::new);
   }
}
