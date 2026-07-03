package catlavan.module;

import java.util.function.Predicate;
import sg.Ю9;

// $VF: synthetic class
class ModuleCategoryOrdinalMapper implements Predicate {
   int[] CATEGORY_ORDINALS;

   public static void initOrdinals() {
      CATEGORY_ORDINALS = new int[Ю9.values().length];
      CATEGORY_ORDINALS[Ю9.Combat.ordinal()] = 1;
      CATEGORY_ORDINALS[Ю9.Movement.ordinal()] = 2;
      CATEGORY_ORDINALS[Ю9.Visuals.ordinal()] = 3;
      CATEGORY_ORDINALS[Ю9.Player.ordinal()] = 4;
      CATEGORY_ORDINALS[Ю9.Misc.ordinal()] = 5;
   }
}
