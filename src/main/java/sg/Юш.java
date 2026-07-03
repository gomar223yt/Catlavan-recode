package sg;

import java.lang.constant.Constable;

public enum Юш implements Constable, Comparable, НO {
   static Юш[] $VALUES = new Юш[]{Юш.TOP, Юш.BOTTOM, Юш.DOUBLE};
   String name;
   Юш TOP;
   Юш BOTTOM;
   Юш DOUBLE;

   private Юш(String var3) {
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

   public static void Ы4() {
      TOP = new Юш("top");
      BOTTOM = new Юш("bottom");
      DOUBLE = new Юш("double");
      $VALUES = $values();
   }
}
