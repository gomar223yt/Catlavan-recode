package sg;

import java.lang.constant.Constable;

enum Би implements Constable, Comparable {
   Би[] $VALUES;
   String name;
   Би NONE;
   Би IS_OUTLINE;
   Би AFFECTS_OUTLINE;

   private Би(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static void о6() {
      NONE = new Би("none");
      IS_OUTLINE = new Би("is_outline");
      AFFECTS_OUTLINE = new Би("affects_outline");
      $VALUES = $values();
   }
}
