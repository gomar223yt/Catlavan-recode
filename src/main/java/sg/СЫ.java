package sg;

import java.lang.constant.Constable;

public enum СЫ implements Constable, Comparable, НO {
   static СЫ[] $VALUES = new СЫ[]{СЫ.COMPARE, СЫ.SUBTRACT};
   String name;
   СЫ COMPARE;
   СЫ SUBTRACT;

   private СЫ(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void Яв() {
      COMPARE = new СЫ("compare");
      SUBTRACT = new СЫ("subtract");
      $VALUES = $values();
   }
}
