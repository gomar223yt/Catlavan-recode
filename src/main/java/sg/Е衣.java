package sg;

import java.lang.constant.Constable;

public enum Е衣 implements Constable, Comparable, НO {
   static Е衣[] $VALUES = new Е衣[]{Е衣.DEFAULT, Е衣.STICKY};
   String name;
   Е衣 DEFAULT;
   Е衣 STICKY;

   private Е衣(String var3) {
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

   public static void ЭЕ() {
      DEFAULT = new Е衣("normal");
      STICKY = new Е衣("sticky");
      $VALUES = $values();
   }
}
