package sg;

import java.lang.constant.Constable;

public enum Ся implements Constable, Comparable {
   Ся[] $VALUES;
   static Ся[] FACINGS = new Ся[]{Ся.DOWN, Ся.UP, Ся.NORTH, Ся.SOUTH, Ся.WEST, Ся.EAST};
   Шп[] vertexInfos;
   Ся DOWN;
   Ся UP;
   Ся NORTH;
   Ся SOUTH;
   Ся WEST;
   Ся EAST;

   public static Ся getFacing(弟l var0) {
      return FACINGS[var0.getIndex()];
   }

   private Ся(Шп... var3) {
      this.vertexInfos = var3;
   }

   public Шп getVertexInformation(int var1) {
      return this.vertexInfos[var1];
   }

   public static void _0/* $VF was: 80*/() {
      DOWN = new Ся(
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX)
      );
      UP = new Ся(
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX)
      );
      NORTH = new Ся(
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX)
      );
      SOUTH = new Ся(
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX)
      );
      WEST = new Ся(
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.WEST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX)
      );
      EAST = new Ся(
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.SOUTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.DOWN_INDEX, ГЮ.NORTH_INDEX),
         new Шп(ГЮ.EAST_INDEX, ГЮ.UP_INDEX, ГЮ.NORTH_INDEX)
      );
      $VALUES = $values();
      FACINGS = (Ся[])诶У.make(new Ся[6], var0 -> {
         var0[ГЮ.DOWN_INDEX] = DOWN;
         var0[ГЮ.UP_INDEX] = UP;
         var0[ГЮ.NORTH_INDEX] = NORTH;
         var0[ГЮ.SOUTH_INDEX] = SOUTH;
         var0[ГЮ.WEST_INDEX] = WEST;
         var0[ГЮ.EAST_INDEX] = EAST;
      });
   }
}
