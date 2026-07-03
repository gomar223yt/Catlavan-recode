package sg;

import it.unimi.dsi.fastutil.Hash.Strategy;
import java.lang.constant.Constable;

enum ЛЖ implements Constable, Comparable, Strategy {
   ЛЖ[] $VALUES;
   ЛЖ INSTANCE;

   public int hashCode(Object var1) {
      return System.identityHashCode(var1);
   }

   public boolean equals(Object var1, Object var2) {
      return var1 == var2;
   }

   public static void Е4() {
      INSTANCE = new ЛЖ();
      $VALUES = $values();
   }
}
