package sg;

import java.lang.constant.Constable;

public enum Жъ implements Constable, Comparable {
   static Жъ[] $VALUES = new Жъ[]{Жъ.RIDEABLE, Жъ.CHEST, Жъ.FURNACE, Жъ.TNT, Жъ.SPAWNER, Жъ.HOPPER, Жъ.COMMAND_BLOCK};
   Жъ RIDEABLE;
   Жъ CHEST;
   Жъ FURNACE;
   Жъ TNT;
   Жъ SPAWNER;
   Жъ HOPPER;
   Жъ COMMAND_BLOCK;

   public static void 弟8() {
      RIDEABLE = new Жъ();
      CHEST = new Жъ();
      FURNACE = new Жъ();
      TNT = new Жъ();
      SPAWNER = new Жъ();
      HOPPER = new Жъ();
      COMMAND_BLOCK = new Жъ();
      $VALUES = $values();
   }
}
