package sg;

import java.lang.constant.Constable;

public enum щш implements Constable, Comparable {
   щш[] $VALUES;
   щш INTERACT;
   щш ATTACK;
   щш INTERACT_AT;

   public static void ЪН() {
      INTERACT = new щш();
      ATTACK = new щш();
      INTERACT_AT = new щш();
      $VALUES = $values();
   }
}
