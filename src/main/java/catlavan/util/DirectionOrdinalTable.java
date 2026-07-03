package catlavan.util;

import java.util.function.Consumer;
import sg.弟l;

// $VF: synthetic class
class DirectionOrdinalTable implements Consumer {
   int[] DIRECTION_ORDINAL_MAP;

   public static void initOrdinalMap() {
      DIRECTION_ORDINAL_MAP = new int[弟l.values().length];
      DIRECTION_ORDINAL_MAP[弟l.DOWN.ordinal()] = 1;
      DIRECTION_ORDINAL_MAP[弟l.UP.ordinal()] = 2;
      DIRECTION_ORDINAL_MAP[弟l.NORTH.ordinal()] = 3;
      DIRECTION_ORDINAL_MAP[弟l.SOUTH.ordinal()] = 4;
      DIRECTION_ORDINAL_MAP[弟l.WEST.ordinal()] = 5;
      DIRECTION_ORDINAL_MAP[弟l.EAST.ordinal()] = 6;
   }
}
