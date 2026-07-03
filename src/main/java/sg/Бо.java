package sg;

import java.lang.constant.Constable;

public enum Бо implements Constable, Comparable {
   static Бо[] $VALUES = new Бо[]{Бо.LAND, Бо.WATER, Бо.AIR};
   Бо LAND;
   Бо WATER;
   Бо AIR;

   public static void Щl() {
      LAND = new Бо();
      WATER = new Бо();
      AIR = new Бо();
      $VALUES = $values();
   }
}
