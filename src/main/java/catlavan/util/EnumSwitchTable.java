package catlavan.util;

import java.lang.constant.Constable;
import sg.弟l;
import sg.弟l$ы;

// $VF: synthetic class
class EnumSwitchTable implements Constable, Comparable {
   int[] field_I;
   int[] DIRECTION_ORDINALS;

   public static void initSwitchTables() {
      field_I = new int[弟l$ы.values().length];
      field_I[弟l$ы.X.ordinal()] = 1;
      field_I[弟l$ы.Z.ordinal()] = 2;
      DIRECTION_ORDINALS = new int[弟l.values().length];
      DIRECTION_ORDINALS[弟l.DOWN.ordinal()] = 1;
      DIRECTION_ORDINALS[弟l.UP.ordinal()] = 2;
      DIRECTION_ORDINALS[弟l.EAST.ordinal()] = 3;
      DIRECTION_ORDINALS[弟l.WEST.ordinal()] = 4;
      DIRECTION_ORDINALS[弟l.NORTH.ordinal()] = 5;
      DIRECTION_ORDINALS[弟l.SOUTH.ordinal()] = 6;
   }
}
