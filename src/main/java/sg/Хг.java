package sg;

import java.lang.constant.Constable;

public enum Хг implements Constable, Comparable {
   Хг[] $VALUES;
   ж诶 color;
   Хг COMMON;
   Хг UNCOMMON;
   Хг RARE;
   Хг EPIC;

   private Хг(ж诶 var3) {
      this.color = var3;
   }

   public static void ь2() {
      COMMON = new Хг(ж诶.WHITE);
      UNCOMMON = new Хг(ж诶.YELLOW);
      RARE = new Хг(ж诶.AQUA);
      EPIC = new Хг(ж诶.LIGHT_PURPLE);
      $VALUES = $values();
   }
}
