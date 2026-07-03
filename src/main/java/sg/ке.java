package sg;

import java.lang.constant.Constable;

public enum ке implements Constable, Comparable {
   static ке[] $VALUES = new ке[]{ке.INIT, ке.ADD, ке.REMOVE};
   ке INIT;
   ке ADD;
   ке REMOVE;

   public static void Гб() {
      INIT = new ке();
      ADD = new ке();
      REMOVE = new ке();
      $VALUES = $values();
   }
}
