package sg;

import java.lang.constant.Constable;
import java.util.function.Predicate;

public enum Л implements Constable, Comparable {
   Л[] $VALUES;
   Predicate fluidTest;
   Л NONE;
   Л SOURCE_ONLY;
   Л ANY;

   private Л(Predicate var3) {
      this.fluidTest = var3;
   }

   public boolean test(Сй var1) {
      return this.fluidTest.test(var1);
   }

   public static void щф() {
      NONE = new Л(var0 -> false);
      SOURCE_ONLY = new Л(Сй::isSource);
      ANY = new Л(var0 -> !var0.isEmpty());
      $VALUES = $values();
   }
}
