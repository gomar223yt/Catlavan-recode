package sg;

import java.lang.constant.Constable;

public enum ЗЖ implements Constable, Comparable {
   ЗЖ[] $VALUES;
   ЗЖ START_DESTROY_BLOCK;
   ЗЖ STOP_DESTROY_BLOCK;

   public static void оЬ() {
      START_DESTROY_BLOCK = new ЗЖ();
      STOP_DESTROY_BLOCK = new ЗЖ();
      $VALUES = $values();
   }
}
