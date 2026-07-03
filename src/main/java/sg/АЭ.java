package sg;

import java.lang.constant.Constable;

public enum АЭ implements Constable, Comparable {
   static АЭ[] $VALUES = new АЭ[]{АЭ.CRAFTING, АЭ.FURNACE, АЭ.BLAST_FURNACE, АЭ.SMOKER};
   АЭ CRAFTING;
   АЭ FURNACE;
   АЭ BLAST_FURNACE;
   АЭ SMOKER;

   public static void lР() {
      CRAFTING = new АЭ();
      FURNACE = new АЭ();
      BLAST_FURNACE = new АЭ();
      SMOKER = new АЭ();
      $VALUES = $values();
   }
}
