package sg;

import java.lang.constant.Constable;

public enum ч7 implements Constable, Comparable {
   static ч7[] $VALUES = new ч7[]{ч7.MISS, ч7.BLOCK, ч7.ENTITY};
   ч7 MISS;
   ч7 BLOCK;
   ч7 ENTITY;

   public static void НЫ() {
      MISS = new ч7();
      BLOCK = new ч7();
      ENTITY = new ч7();
      $VALUES = $values();
   }
}
