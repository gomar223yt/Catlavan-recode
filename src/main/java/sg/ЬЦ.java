package sg;

import com.google.common.collect.Sets;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Set;

public enum ЬЦ implements Constable, Comparable {
   static ЬЦ[] $VALUES = new ЬЦ[]{ЬЦ.NORTH, ЬЦ.NORTH_EAST, ЬЦ.EAST, ЬЦ.SOUTH_EAST, ЬЦ.SOUTH, ЬЦ.SOUTH_WEST, ЬЦ.WEST, ЬЦ.NORTH_WEST};
   Set directions;
   ЬЦ NORTH;
   ЬЦ NORTH_EAST;
   ЬЦ EAST;
   ЬЦ SOUTH_EAST;
   ЬЦ SOUTH;
   ЬЦ SOUTH_WEST;
   ЬЦ WEST;
   ЬЦ NORTH_WEST;
   int NW_DIR_MASK;
   int W_DIR_MASK;
   int SW_DIR_MASK;
   int S_DIR_MASK;
   int SE_DIR_MASK;
   int E_DIR_MASK;
   int NE_DIR_MASK;
   int N_DIR_MASK;

   private ЬЦ(弟l... var3) {
      this.directions = Sets.immutableEnumSet(Arrays.asList(var3));
   }

   public Set getDirections() {
      return this.directions;
   }

   public static void _х/* $VF was: 2х*/() {
      NORTH = new ЬЦ(弟l.NORTH);
      NORTH_EAST = new ЬЦ(弟l.NORTH, 弟l.EAST);
      EAST = new ЬЦ(弟l.EAST);
      SOUTH_EAST = new ЬЦ(弟l.SOUTH, 弟l.EAST);
      SOUTH = new ЬЦ(弟l.SOUTH);
      SOUTH_WEST = new ЬЦ(弟l.SOUTH, 弟l.WEST);
      WEST = new ЬЦ(弟l.WEST);
      NORTH_WEST = new ЬЦ(弟l.NORTH, 弟l.WEST);
      $VALUES = $values();
      NW_DIR_MASK = 1 << NORTH_WEST.ordinal();
      W_DIR_MASK = 1 << WEST.ordinal();
      SW_DIR_MASK = 1 << SOUTH_WEST.ordinal();
      S_DIR_MASK = 1 << SOUTH.ordinal();
      SE_DIR_MASK = 1 << SOUTH_EAST.ordinal();
      E_DIR_MASK = 1 << EAST.ordinal();
      NE_DIR_MASK = 1 << NORTH_EAST.ordinal();
      N_DIR_MASK = 1 << NORTH.ordinal();
   }
}
