package sg;

import java.lang.constant.Constable;

enum эЖ implements Constable, Comparable {
   эЖ[] $VALUES;
   эЖ SIEGE_CAN_ACTIVATE;
   эЖ SIEGE_TONIGHT;
   эЖ SIEGE_DONE;

   public static void Жрй() {
      SIEGE_CAN_ACTIVATE = new эЖ();
      SIEGE_TONIGHT = new эЖ();
      SIEGE_DONE = new эЖ();
      $VALUES = $values();
   }
}
