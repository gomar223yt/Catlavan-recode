package sg;

import java.lang.constant.Constable;

public enum ЭВ implements Constable, Comparable {
   static ЭВ[] $VALUES = new ЭВ[]{
      ЭВ.PRESS_SHIFT_KEY,
      ЭВ.RELEASE_SHIFT_KEY,
      ЭВ.STOP_SLEEPING,
      ЭВ.START_SPRINTING,
      ЭВ.STOP_SPRINTING,
      ЭВ.START_RIDING_JUMP,
      ЭВ.STOP_RIDING_JUMP,
      ЭВ.OPEN_INVENTORY,
      ЭВ.START_FALL_FLYING
   };
   ЭВ PRESS_SHIFT_KEY;
   ЭВ RELEASE_SHIFT_KEY;
   ЭВ STOP_SLEEPING;
   ЭВ START_SPRINTING;
   ЭВ STOP_SPRINTING;
   ЭВ START_RIDING_JUMP;
   ЭВ STOP_RIDING_JUMP;
   ЭВ OPEN_INVENTORY;
   ЭВ START_FALL_FLYING;

   public static void Ръ() {
      PRESS_SHIFT_KEY = new ЭВ();
      RELEASE_SHIFT_KEY = new ЭВ();
      STOP_SLEEPING = new ЭВ();
      START_SPRINTING = new ЭВ();
      STOP_SPRINTING = new ЭВ();
      START_RIDING_JUMP = new ЭВ();
      STOP_RIDING_JUMP = new ЭВ();
      OPEN_INVENTORY = new ЭВ();
      START_FALL_FLYING = new ЭВ();
      $VALUES = $values();
   }
}
