package sg;

import java.lang.constant.Constable;

public enum дъ implements Constable, Comparable {
   дъ[] $VALUES;
   弟l[] corners;
   boolean doNonCubicWeight;
   西Ж[] vert0Weights;
   西Ж[] vert1Weights;
   西Ж[] vert2Weights;
   西Ж[] vert3Weights;
   static дъ[] VALUES = new дъ[]{дъ.DOWN, дъ.UP, дъ.NORTH, дъ.SOUTH, дъ.WEST, дъ.EAST};
   дъ DOWN;
   дъ UP;
   дъ NORTH;
   дъ SOUTH;
   дъ WEST;
   дъ EAST;

   private дъ(弟l[] var3, float var4, boolean var5, 西Ж[] var6, 西Ж[] var7, 西Ж[] var8, 西Ж[] var9) {
      this.corners = var3;
      this.doNonCubicWeight = var5;
      this.vert0Weights = var6;
      this.vert1Weights = var7;
      this.vert2Weights = var8;
      this.vert3Weights = var9;
   }

   public static дъ getNeighbourInfo(弟l var0) {
      return VALUES[var0.getIndex()];
   }

   public static void р2Т() {
      DOWN = new дъ(
         new 弟l[]{弟l.WEST, 弟l.EAST, 弟l.NORTH, 弟l.SOUTH},
         0.5F,
         true,
         new 西Ж[]{西Ж.FLIP_WEST, 西Ж.SOUTH, 西Ж.FLIP_WEST, 西Ж.FLIP_SOUTH, 西Ж.WEST, 西Ж.FLIP_SOUTH, 西Ж.WEST, 西Ж.SOUTH},
         new 西Ж[]{西Ж.FLIP_WEST, 西Ж.NORTH, 西Ж.FLIP_WEST, 西Ж.FLIP_NORTH, 西Ж.WEST, 西Ж.FLIP_NORTH, 西Ж.WEST, 西Ж.NORTH},
         new 西Ж[]{西Ж.FLIP_EAST, 西Ж.NORTH, 西Ж.FLIP_EAST, 西Ж.FLIP_NORTH, 西Ж.EAST, 西Ж.FLIP_NORTH, 西Ж.EAST, 西Ж.NORTH},
         new 西Ж[]{西Ж.FLIP_EAST, 西Ж.SOUTH, 西Ж.FLIP_EAST, 西Ж.FLIP_SOUTH, 西Ж.EAST, 西Ж.FLIP_SOUTH, 西Ж.EAST, 西Ж.SOUTH}
      );
      UP = new дъ(
         new 弟l[]{弟l.EAST, 弟l.WEST, 弟l.NORTH, 弟l.SOUTH},
         1.0F,
         true,
         new 西Ж[]{西Ж.EAST, 西Ж.SOUTH, 西Ж.EAST, 西Ж.FLIP_SOUTH, 西Ж.FLIP_EAST, 西Ж.FLIP_SOUTH, 西Ж.FLIP_EAST, 西Ж.SOUTH},
         new 西Ж[]{西Ж.EAST, 西Ж.NORTH, 西Ж.EAST, 西Ж.FLIP_NORTH, 西Ж.FLIP_EAST, 西Ж.FLIP_NORTH, 西Ж.FLIP_EAST, 西Ж.NORTH},
         new 西Ж[]{西Ж.WEST, 西Ж.NORTH, 西Ж.WEST, 西Ж.FLIP_NORTH, 西Ж.FLIP_WEST, 西Ж.FLIP_NORTH, 西Ж.FLIP_WEST, 西Ж.NORTH},
         new 西Ж[]{西Ж.WEST, 西Ж.SOUTH, 西Ж.WEST, 西Ж.FLIP_SOUTH, 西Ж.FLIP_WEST, 西Ж.FLIP_SOUTH, 西Ж.FLIP_WEST, 西Ж.SOUTH}
      );
      NORTH = new дъ(
         new 弟l[]{弟l.UP, 弟l.DOWN, 弟l.EAST, 弟l.WEST},
         0.8F,
         true,
         new 西Ж[]{西Ж.UP, 西Ж.FLIP_WEST, 西Ж.UP, 西Ж.WEST, 西Ж.FLIP_UP, 西Ж.WEST, 西Ж.FLIP_UP, 西Ж.FLIP_WEST},
         new 西Ж[]{西Ж.UP, 西Ж.FLIP_EAST, 西Ж.UP, 西Ж.EAST, 西Ж.FLIP_UP, 西Ж.EAST, 西Ж.FLIP_UP, 西Ж.FLIP_EAST},
         new 西Ж[]{西Ж.DOWN, 西Ж.FLIP_EAST, 西Ж.DOWN, 西Ж.EAST, 西Ж.FLIP_DOWN, 西Ж.EAST, 西Ж.FLIP_DOWN, 西Ж.FLIP_EAST},
         new 西Ж[]{西Ж.DOWN, 西Ж.FLIP_WEST, 西Ж.DOWN, 西Ж.WEST, 西Ж.FLIP_DOWN, 西Ж.WEST, 西Ж.FLIP_DOWN, 西Ж.FLIP_WEST}
      );
      SOUTH = new дъ(
         new 弟l[]{弟l.WEST, 弟l.EAST, 弟l.DOWN, 弟l.UP},
         0.8F,
         true,
         new 西Ж[]{西Ж.UP, 西Ж.FLIP_WEST, 西Ж.FLIP_UP, 西Ж.FLIP_WEST, 西Ж.FLIP_UP, 西Ж.WEST, 西Ж.UP, 西Ж.WEST},
         new 西Ж[]{西Ж.DOWN, 西Ж.FLIP_WEST, 西Ж.FLIP_DOWN, 西Ж.FLIP_WEST, 西Ж.FLIP_DOWN, 西Ж.WEST, 西Ж.DOWN, 西Ж.WEST},
         new 西Ж[]{西Ж.DOWN, 西Ж.FLIP_EAST, 西Ж.FLIP_DOWN, 西Ж.FLIP_EAST, 西Ж.FLIP_DOWN, 西Ж.EAST, 西Ж.DOWN, 西Ж.EAST},
         new 西Ж[]{西Ж.UP, 西Ж.FLIP_EAST, 西Ж.FLIP_UP, 西Ж.FLIP_EAST, 西Ж.FLIP_UP, 西Ж.EAST, 西Ж.UP, 西Ж.EAST}
      );
      WEST = new дъ(
         new 弟l[]{弟l.UP, 弟l.DOWN, 弟l.NORTH, 弟l.SOUTH},
         0.6F,
         true,
         new 西Ж[]{西Ж.UP, 西Ж.SOUTH, 西Ж.UP, 西Ж.FLIP_SOUTH, 西Ж.FLIP_UP, 西Ж.FLIP_SOUTH, 西Ж.FLIP_UP, 西Ж.SOUTH},
         new 西Ж[]{西Ж.UP, 西Ж.NORTH, 西Ж.UP, 西Ж.FLIP_NORTH, 西Ж.FLIP_UP, 西Ж.FLIP_NORTH, 西Ж.FLIP_UP, 西Ж.NORTH},
         new 西Ж[]{西Ж.DOWN, 西Ж.NORTH, 西Ж.DOWN, 西Ж.FLIP_NORTH, 西Ж.FLIP_DOWN, 西Ж.FLIP_NORTH, 西Ж.FLIP_DOWN, 西Ж.NORTH},
         new 西Ж[]{西Ж.DOWN, 西Ж.SOUTH, 西Ж.DOWN, 西Ж.FLIP_SOUTH, 西Ж.FLIP_DOWN, 西Ж.FLIP_SOUTH, 西Ж.FLIP_DOWN, 西Ж.SOUTH}
      );
      EAST = new дъ(
         new 弟l[]{弟l.DOWN, 弟l.UP, 弟l.NORTH, 弟l.SOUTH},
         0.6F,
         true,
         new 西Ж[]{西Ж.FLIP_DOWN, 西Ж.SOUTH, 西Ж.FLIP_DOWN, 西Ж.FLIP_SOUTH, 西Ж.DOWN, 西Ж.FLIP_SOUTH, 西Ж.DOWN, 西Ж.SOUTH},
         new 西Ж[]{西Ж.FLIP_DOWN, 西Ж.NORTH, 西Ж.FLIP_DOWN, 西Ж.FLIP_NORTH, 西Ж.DOWN, 西Ж.FLIP_NORTH, 西Ж.DOWN, 西Ж.NORTH},
         new 西Ж[]{西Ж.FLIP_UP, 西Ж.NORTH, 西Ж.FLIP_UP, 西Ж.FLIP_NORTH, 西Ж.UP, 西Ж.FLIP_NORTH, 西Ж.UP, 西Ж.NORTH},
         new 西Ж[]{西Ж.FLIP_UP, 西Ж.SOUTH, 西Ж.FLIP_UP, 西Ж.FLIP_SOUTH, 西Ж.UP, 西Ж.FLIP_SOUTH, 西Ж.UP, 西Ж.SOUTH}
      );
      $VALUES = $values();
      VALUES = (дъ[])诶У.make(new дъ[6], var0 -> {
         var0[弟l.DOWN.getIndex()] = DOWN;
         var0[弟l.UP.getIndex()] = UP;
         var0[弟l.NORTH.getIndex()] = NORTH;
         var0[弟l.SOUTH.getIndex()] = SOUTH;
         var0[弟l.WEST.getIndex()] = WEST;
         var0[弟l.EAST.getIndex()] = EAST;
      });
   }
}
