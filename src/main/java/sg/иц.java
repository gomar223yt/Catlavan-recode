package sg;

import java.lang.constant.Constable;

public enum иц implements Constable, Comparable {
   иц[] $VALUES;
   иц INSTANCE;

   public static void l4() {
      INSTANCE = new иц();
      $VALUES = $values();
   }
}
