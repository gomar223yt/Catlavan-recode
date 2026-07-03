package sg;

import java.lang.constant.Constable;

public enum нц implements Constable, Comparable, НO {
   static нц[] $VALUES = new нц[]{нц.STRAIGHT, нц.INNER_LEFT, нц.INNER_RIGHT, нц.OUTER_LEFT, нц.OUTER_RIGHT};
   String name;
   нц STRAIGHT;
   нц INNER_LEFT;
   нц INNER_RIGHT;
   нц OUTER_LEFT;
   нц OUTER_RIGHT;

   private нц(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void тЦ() {
      STRAIGHT = new нц("straight");
      INNER_LEFT = new нц("inner_left");
      INNER_RIGHT = new нц("inner_right");
      OUTER_LEFT = new нц("outer_left");
      OUTER_RIGHT = new нц("outer_right");
      $VALUES = $values();
   }
}
