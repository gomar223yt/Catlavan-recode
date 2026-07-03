package sg;

import java.lang.constant.Constable;

public enum уН implements Constable, Comparable {
   уН[] $VALUES;
   уН ADD;
   уН REMOVE;
   уН UPDATE_PCT;
   уН UPDATE_NAME;
   уН UPDATE_STYLE;
   уН UPDATE_PROPERTIES;

   public static void ППз() {
      ADD = new уН();
      REMOVE = new уН();
      UPDATE_PCT = new уН();
      UPDATE_NAME = new уН();
      UPDATE_STYLE = new уН();
      UPDATE_PROPERTIES = new уН();
      $VALUES = $values();
   }
}
