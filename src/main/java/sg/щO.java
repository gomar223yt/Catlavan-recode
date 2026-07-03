package sg;

import java.lang.constant.Constable;

public enum щO implements Constable, Comparable {
   static щO[] $VALUES = new щO[]{щO.ON_GROUND, щO.IN_WATER, щO.NO_RESTRICTIONS, щO.IN_LAVA};
   щO ON_GROUND;
   щO IN_WATER;
   щO NO_RESTRICTIONS;
   щO IN_LAVA;

   public static void ЬГ() {
      ON_GROUND = new щO();
      IN_WATER = new щO();
      NO_RESTRICTIONS = new щO();
      IN_LAVA = new щO();
      $VALUES = $values();
   }
}
