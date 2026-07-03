package sg;

import java.lang.constant.Constable;

public enum Б9 implements Constable, Comparable {
   static Б9[] $VALUES = new Б9[]{Б9.NORMAL, Б9.DESTROY, Б9.BLOCK, Б9.IGNORE, Б9.PUSH_ONLY};
   Б9 NORMAL;
   Б9 DESTROY;
   Б9 BLOCK;
   Б9 IGNORE;
   Б9 PUSH_ONLY;

   public static void Ч衣() {
      NORMAL = new Б9();
      DESTROY = new Б9();
      BLOCK = new Б9();
      IGNORE = new Б9();
      PUSH_ONLY = new Б9();
      $VALUES = $values();
   }
}
