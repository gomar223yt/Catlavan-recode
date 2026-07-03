package sg;

import java.lang.constant.Constable;

public enum б6 implements Constable, Comparable, НO {
   static б6[] $VALUES = new б6[]{б6.NONE, б6.SMALL, б6.LARGE};
   String name;
   б6 NONE;
   б6 SMALL;
   б6 LARGE;

   private б6(String var3) {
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

   public static void ыС() {
      NONE = new б6("none");
      SMALL = new б6("small");
      LARGE = new б6("large");
      $VALUES = $values();
   }
}
