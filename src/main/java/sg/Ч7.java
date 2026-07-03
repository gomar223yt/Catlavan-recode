package sg;

import java.lang.constant.Constable;

public enum Ч7 implements Constable, Comparable, НO {
   static Ч7[] $VALUES = new Ч7[]{Ч7.LEFT, Ч7.RIGHT};
   static Ч7 LEFT = new Ч7();
   Ч7 RIGHT;

   @Override
   public String toString() {
      return this.getString();
   }

   @Override
   public String getString() {
      return this == LEFT ? "left" : "right";
   }

   public static void ьс2() {
      LEFT = new Ч7();
      RIGHT = new Ч7();
      $VALUES = $values();
   }
}
