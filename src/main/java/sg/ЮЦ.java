package sg;

import java.lang.constant.Constable;

public enum ЮЦ implements Constable, Comparable {
   ЮЦ[] $VALUES;
   int defaultLightValue;
   ЮЦ SKY;
   ЮЦ BLOCK;

   private ЮЦ(int var3) {
      this.defaultLightValue = var3;
   }

   public static void ввэ() {
      SKY = new ЮЦ(15);
      BLOCK = new ЮЦ(0);
      $VALUES = $values();
   }
}
