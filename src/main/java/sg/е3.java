package sg;

import java.lang.constant.Constable;

public enum е3 implements Constable, Comparable {
   static е3[] $VALUES = new е3[]{е3.BASE, е3.EXT, е3.NONE};
   е3 BASE;
   е3 EXT;
   е3 NONE;

   public static void эЪ() {
      BASE = new е3();
      EXT = new е3();
      NONE = new е3();
      $VALUES = $values();
   }
}
