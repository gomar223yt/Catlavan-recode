package sg;

import java.lang.constant.Constable;

public enum НЯ implements Constable, Comparable, НO {
   static НЯ[] $VALUES;
   String name;
   int opposite;
   НЯ[] VALUES;
   НЯ SINGLE;
   НЯ LEFT;
   НЯ RIGHT;

   private НЯ(String var3, int var4) {
      this.name = var3;
      this.opposite = var4;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public НЯ opposite() {
      return VALUES[this.opposite];
   }

   public static void МШ() {
      SINGLE = new НЯ("single", 0);
      LEFT = new НЯ("left", 2);
      RIGHT = new НЯ("right", 1);
      $VALUES = $values();
      VALUES = values();
   }
}
