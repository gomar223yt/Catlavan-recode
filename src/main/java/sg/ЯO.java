package sg;

import java.lang.constant.Constable;

public enum ЯO implements Constable, Comparable, НO {
   static ЯO[] $VALUES = new ЯO[]{
      ЯO.NORTH_SOUTH,
      ЯO.EAST_WEST,
      ЯO.ASCENDING_EAST,
      ЯO.ASCENDING_WEST,
      ЯO.ASCENDING_NORTH,
      ЯO.ASCENDING_SOUTH,
      ЯO.SOUTH_EAST,
      ЯO.SOUTH_WEST,
      ЯO.NORTH_WEST,
      ЯO.NORTH_EAST
   };
   String name;
   static ЯO ASCENDING_NORTH = new ЯO(null);
   static ЯO ASCENDING_EAST = new ЯO(null);
   static ЯO ASCENDING_SOUTH = new ЯO(null);
   static ЯO ASCENDING_WEST = new ЯO(null);
   ЯO NORTH_SOUTH;
   ЯO EAST_WEST;
   ЯO SOUTH_EAST;
   ЯO SOUTH_WEST;
   ЯO NORTH_WEST;
   ЯO NORTH_EAST;

   private ЯO(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public boolean isAscending() {
      return this == ASCENDING_NORTH || this == ASCENDING_EAST || this == ASCENDING_SOUTH || this == ASCENDING_WEST;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void 衣衣() {
      NORTH_SOUTH = new ЯO("north_south");
      EAST_WEST = new ЯO("east_west");
      ASCENDING_EAST = new ЯO("ascending_east");
      ASCENDING_WEST = new ЯO("ascending_west");
      ASCENDING_NORTH = new ЯO("ascending_north");
      ASCENDING_SOUTH = new ЯO("ascending_south");
      SOUTH_EAST = new ЯO("south_east");
      SOUTH_WEST = new ЯO("south_west");
      NORTH_WEST = new ЯO("north_west");
      NORTH_EAST = new ЯO("north_east");
      $VALUES = $values();
   }
}
