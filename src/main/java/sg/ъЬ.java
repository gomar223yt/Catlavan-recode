package sg;

import java.lang.constant.Constable;

public enum ъЬ implements Constable, Comparable {
   ъЬ[] $VALUES;
   ъЬ FORWARDS;
   ъЬ BACKWARDS;

   public ъЬ ж() {
      return this == FORWARDS ? BACKWARDS : FORWARDS;
   }

   public static void 弟Б() {
      FORWARDS = new ъЬ();
      BACKWARDS = new ъЬ();
      $VALUES = $values();
   }
}
