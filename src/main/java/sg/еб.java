package sg;

import java.lang.constant.Constable;

enum еб implements Constable, Comparable {
   еб[] $VALUES;
   еб SUCCESSFUL;
   еб CANCELLED;

   public static void иЗ() {
      SUCCESSFUL = new еб();
      CANCELLED = new еб();
      $VALUES = $values();
   }
}
