package sg;

import java.lang.constant.Constable;

public enum 西Ж implements Constable, Comparable {
   西Ж[] $VALUES;
   int shape;
   西Ж DOWN;
   西Ж UP;
   西Ж NORTH;
   西Ж SOUTH;
   西Ж WEST;
   西Ж EAST;
   西Ж FLIP_DOWN;
   西Ж FLIP_UP;
   西Ж FLIP_NORTH;
   西Ж FLIP_SOUTH;
   西Ж FLIP_WEST;
   西Ж FLIP_EAST;

   private 西Ж(弟l var3, boolean var4) {
      this.shape = var3.getIndex() + (var4 ? 弟l.values().length : 0);
   }

   public static void шя() {
      DOWN = new 西Ж(弟l.DOWN, false);
      UP = new 西Ж(弟l.UP, false);
      NORTH = new 西Ж(弟l.NORTH, false);
      SOUTH = new 西Ж(弟l.SOUTH, false);
      WEST = new 西Ж(弟l.WEST, false);
      EAST = new 西Ж(弟l.EAST, false);
      FLIP_DOWN = new 西Ж(弟l.DOWN, true);
      FLIP_UP = new 西Ж(弟l.UP, true);
      FLIP_NORTH = new 西Ж(弟l.NORTH, true);
      FLIP_SOUTH = new 西Ж(弟l.SOUTH, true);
      FLIP_WEST = new 西Ж(弟l.WEST, true);
      FLIP_EAST = new 西Ж(弟l.EAST, true);
      $VALUES = $values();
   }
}
