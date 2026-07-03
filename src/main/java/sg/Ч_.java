package sg;

import java.lang.constant.Constable;

public enum Ч_ implements Constable, Comparable, НO {
   static Ч_[] $VALUES = new Ч_[]{Ч_.UPPER, Ч_.LOWER};
   static Ч_ UPPER = new Ч_();
   Ч_ LOWER;

   @Override
   public String toString() {
      return this.getString();
   }

   @Override
   public String getString() {
      return this == UPPER ? "upper" : "lower";
   }

   public static void Г6() {
      UPPER = new Ч_();
      LOWER = new Ч_();
      $VALUES = $values();
   }
}
