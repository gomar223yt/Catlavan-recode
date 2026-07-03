package sg;

import java.lang.constant.Constable;

public enum ЭШ$西 implements Constable, Comparable {
   static ЭШ$西[] $VALUES;
   int id;
   static ЭШ$西[] VALUES = new ЭШ$西[]{ЭШ$西.ADDITION, ЭШ$西.MULTIPLY_BASE, ЭШ$西.MULTIPLY_TOTAL};
   ЭШ$西 ADDITION;
   ЭШ$西 MULTIPLY_BASE;
   ЭШ$西 MULTIPLY_TOTAL;

   private ЭШ$西(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }

   public static ЭШ$西 byId(int var0) {
      if (var0 >= 0 && var0 < VALUES.length) {
         return VALUES[var0];
      } else {
         throw new IllegalArgumentException("No operation with value " + var0);
      }
   }

   public static void аЖ() {
      ADDITION = new ЭШ$西(0);
      MULTIPLY_BASE = new ЭШ$西(1);
      MULTIPLY_TOTAL = new ЭШ$西(2);
      $VALUES = $values();
      VALUES = new ЭШ$西[]{ADDITION, MULTIPLY_BASE, MULTIPLY_TOTAL};
   }
}
