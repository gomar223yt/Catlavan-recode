package sg;

import java.lang.constant.Constable;
import java.util.function.Predicate;

public enum М1$ф implements Constable, Comparable {
   М1$ф[] $VALUES;
   Predicate test;
   М1$ф HAS_SPACE;
   М1$ф IS_OCCUPIED;
   М1$ф ANY;

   private М1$ф(Predicate var3) {
      this.test = var3;
   }

   public Predicate getTest() {
      return this.test;
   }

   public static void Шд() {
      HAS_SPACE = new М1$ф(2ш::hasSpace);
      IS_OCCUPIED = new М1$ф(2ш::isOccupied);
      ANY = new М1$ф(var0 -> true);
      $VALUES = $values();
   }
}
