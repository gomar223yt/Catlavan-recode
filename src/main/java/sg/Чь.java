package sg;

import java.lang.constant.Constable;

public enum Чь implements Constable, Comparable {
   static Чь[] $VALUES = new Чь[]{Чь.EVERYTHING, Чь.MOBS};
   Чь EVERYTHING;
   Чь MOBS;

   public static void п7() {
      EVERYTHING = new Чь();
      MOBS = new Чь();
      $VALUES = $values();
   }
}
