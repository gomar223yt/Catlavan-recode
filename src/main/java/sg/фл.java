package sg;

import java.lang.constant.Constable;

public enum фл implements Constable, Comparable, НO {
   static фл[] $VALUES = new фл[]{фл.FLOOR, фл.WALL, фл.CEILING};
   String name;
   фл FLOOR;
   фл WALL;
   фл CEILING;

   private фл(String var3) {
      this.name = var3;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void Ь_() {
      FLOOR = new фл("floor");
      WALL = new фл("wall");
      CEILING = new фл("ceiling");
      $VALUES = $values();
   }
}
