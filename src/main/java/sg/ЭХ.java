package sg;

import java.lang.constant.Constable;

public enum ЭХ implements Constable, Comparable {
   ЭХ[] $VALUES;
   ЭХ STATIC;
   ЭХ STREAMING;

   public static void хц() {
      STATIC = new ЭХ();
      STREAMING = new ЭХ();
      $VALUES = $values();
   }
}
