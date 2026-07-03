package sg;

import java.lang.constant.Constable;

public enum Ь7 implements Constable, Comparable, НO {
   static Ь7[] $VALUES = new Ь7[]{Ь7.NONE, Ь7.LOW, Ь7.TALL};
   String heightName;
   Ь7 NONE;
   Ь7 LOW;
   Ь7 TALL;

   private Ь7(String var3) {
      this.heightName = var3;
   }

   @Override
   public String toString() {
      return this.getString();
   }

   @Override
   public String getString() {
      return this.heightName;
   }

   public static void ыж() {
      NONE = new Ь7("none");
      LOW = new Ь7("low");
      TALL = new Ь7("tall");
      $VALUES = $values();
   }
}
