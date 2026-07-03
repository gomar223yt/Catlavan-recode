package sg;

import java.lang.constant.Constable;

public enum хж implements Constable, Comparable {
   static хж[] $VALUES = new хж[]{хж.SEQUENCE, хж.AUTO, хж.REDSTONE};
   хж SEQUENCE;
   хж AUTO;
   хж REDSTONE;

   public static void _Ю/* $VF was: 4Ю*/() {
      SEQUENCE = new хж();
      AUTO = new хж();
      REDSTONE = new хж();
      $VALUES = $values();
   }
}
