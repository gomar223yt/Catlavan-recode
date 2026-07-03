package sg;

import java.lang.constant.Constable;

public enum ф implements Constable, Comparable {
   static ф[] $VALUES = new ф[]{ф.MAIN_HAND, ф.OFF_HAND};
   ф MAIN_HAND;
   ф OFF_HAND;

   public static void ИЩД() {
      MAIN_HAND = new ф();
      OFF_HAND = new ф();
      $VALUES = $values();
   }
}
