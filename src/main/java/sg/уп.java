package sg;

import java.lang.constant.Constable;

public enum уп implements Constable, Comparable {
   уп[] $VALUES;
   уп NONE;
   уп NORMAL;
   уп END;

   public static void ЮЙ() {
      NONE = new уп();
      NORMAL = new уп();
      END = new уп();
      $VALUES = $values();
   }
}
