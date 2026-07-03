package sg;

import java.lang.constant.Constable;

enum ХТ implements Constable, Comparable {
   ХТ[] $VALUES;
   int vert0;
   int vert1;
   int vert2;
   int vert3;
   static ХТ[] VALUES = new ХТ[]{ХТ.DOWN, ХТ.UP, ХТ.NORTH, ХТ.SOUTH, ХТ.WEST, ХТ.EAST};
   ХТ DOWN;
   ХТ UP;
   ХТ NORTH;
   ХТ SOUTH;
   ХТ WEST;
   ХТ EAST;

   private ХТ(int var3, int var4, int var5, int var6) {
      this.vert0 = var3;
      this.vert1 = var4;
      this.vert2 = var5;
      this.vert3 = var6;
   }

   public static ХТ getVertexTranslations(弟l var0) {
      return VALUES[var0.getIndex()];
   }

   public static void ля() {
      DOWN = new ХТ(0, 1, 2, 3);
      UP = new ХТ(2, 3, 0, 1);
      NORTH = new ХТ(3, 0, 1, 2);
      SOUTH = new ХТ(0, 1, 2, 3);
      WEST = new ХТ(3, 0, 1, 2);
      EAST = new ХТ(1, 2, 3, 0);
      $VALUES = $values();
      VALUES = (ХТ[])诶У.make(new ХТ[6], var0 -> {
         var0[弟l.DOWN.getIndex()] = DOWN;
         var0[弟l.UP.getIndex()] = UP;
         var0[弟l.NORTH.getIndex()] = NORTH;
         var0[弟l.SOUTH.getIndex()] = SOUTH;
         var0[弟l.WEST.getIndex()] = WEST;
         var0[弟l.EAST.getIndex()] = EAST;
      });
   }
}
