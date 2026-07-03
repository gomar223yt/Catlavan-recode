package sg;

import java.lang.constant.Constable;

public enum Мш implements Constable, Comparable {
   Мш[] $VALUES;
   Мш SEND;
   Мш RECEIVE;

   public static void _С() {
      SEND = new Мш();
      RECEIVE = new Мш();
      $VALUES = $values();
   }
}
