package sg;

import it.unimi.dsi.fastutil.Hash.Strategy;
import java.lang.constant.Constable;
import java.util.Objects;

enum я7 implements Constable, Comparable, Strategy {
   я7[] $VALUES;
   я7 INSTANCE;

   public int hashCode(Эд var1) {
      return var1 == null ? 0 : var1.hashCode;
   }

   public boolean equals(Эд var1, Эд var2) {
      if (var1 == var2) {
         return true;
      } else {
         return var1 != null && var2 != null ? Objects.equals(var1.renderState, var2.renderState) : false;
      }
   }

   public static void ЙШу() {
      INSTANCE = new я7();
      $VALUES = $values();
   }
}
