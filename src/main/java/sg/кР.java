package sg;

import java.lang.constant.Constable;

public enum кР implements Constable, Comparable {
   кР[] $VALUES;
   кР NONE;
   кР LINEAR;

   public static void иШ() {
      NONE = new кР();
      LINEAR = new кР();
      $VALUES = $values();
   }
}
