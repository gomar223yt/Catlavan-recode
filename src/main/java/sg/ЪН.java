package sg;

import java.lang.constant.Constable;

public enum ЪН implements Constable, Comparable {
   ЪН[] $VALUES;
   ЪН INVISIBLE;
   ЪН ENTITYBLOCK_ANIMATED;
   ЪН MODEL;

   public static void ФС() {
      INVISIBLE = new ЪН();
      ENTITYBLOCK_ANIMATED = new ЪН();
      MODEL = new ЪН();
      $VALUES = $values();
   }
}
