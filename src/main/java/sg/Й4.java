package sg;

import java.lang.constant.Constable;

public enum Й4 implements Constable, Comparable, НO {
   static Й4[] $VALUES = new Й4[]{Й4.UP, Й4.SIDE, Й4.NONE};
   String name;
   Й4 NONE;
   Й4 UP;
   Й4 SIDE;

   private Й4(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.getString();
   }

   @Override
   public String getString() {
      return this.name;
   }

   public boolean func_235921_b_() {
      return this != NONE;
   }

   public static void Oу() {
      UP = new Й4("up");
      SIDE = new Й4("side");
      NONE = new Й4("none");
      $VALUES = $values();
   }
}
