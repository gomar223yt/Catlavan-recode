package sg;

import java.lang.constant.Constable;

public enum МФ implements Constable, Comparable, аы, ът, рт, ЪХ {
   МФ[] $VALUES;
   МФ INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2) {
      return ХЛ.isShallowOcean(var2) ? var2 : var1.random(299999) + 2;
   }

   public static void 诶л() {
      INSTANCE = new МФ();
      $VALUES = $values();
   }
}
