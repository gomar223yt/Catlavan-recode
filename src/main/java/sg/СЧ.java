package sg;

import java.lang.constant.Constable;

public enum СЧ implements Constable, Comparable {
   СЧ[] $VALUES;
   СЧ FOG_SKY;
   СЧ FOG_TERRAIN;

   public static void IЩ() {
      FOG_SKY = new СЧ();
      FOG_TERRAIN = new СЧ();
      $VALUES = $values();
   }
}
