package sg;

import java.lang.constant.Constable;

public enum 衣й implements Constable, Comparable {
   static 衣й[] $VALUES = new 衣й[]{衣й.STANDING, 衣й.FALL_FLYING, 衣й.SLEEPING, 衣й.SWIMMING, 衣й.SPIN_ATTACK, 衣й.CROUCHING, 衣й.DYING};
   衣й STANDING;
   衣й FALL_FLYING;
   衣й SLEEPING;
   衣й SWIMMING;
   衣й SPIN_ATTACK;
   衣й CROUCHING;
   衣й DYING;

   public static void юЖ() {
      STANDING = new 衣й();
      FALL_FLYING = new 衣й();
      SLEEPING = new 衣й();
      SWIMMING = new 衣й();
      SPIN_ATTACK = new 衣й();
      CROUCHING = new 衣й();
      DYING = new 衣й();
      $VALUES = $values();
   }
}
