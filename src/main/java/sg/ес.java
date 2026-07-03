package sg;

import java.lang.constant.Constable;

public enum ес implements Constable, Comparable {
   static ес[] $VALUES = new ес[]{ес.BASE, ес.ARB, ес.EXT};
   ес BASE;
   ес ARB;
   ес EXT;

   public static void _l/* $VF was: 2l*/() {
      BASE = new ес();
      ARB = new ес();
      EXT = new ес();
      $VALUES = $values();
   }
}
