package sg;

import java.lang.constant.Constable;

public enum аП implements Constable, Comparable, НO {
   static аП[] $VALUES = new аП[]{аП.FLOOR, аП.CEILING, аП.SINGLE_WALL, аП.DOUBLE_WALL};
   String name;
   аП FLOOR;
   аП CEILING;
   аП SINGLE_WALL;
   аП DOUBLE_WALL;

   private аП(String var3) {
      this.name = var3;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void цЫ() {
      FLOOR = new аП("floor");
      CEILING = new аП("ceiling");
      SINGLE_WALL = new аП("single_wall");
      DOUBLE_WALL = new аП("double_wall");
      $VALUES = $values();
   }
}
