package sg;

import java.lang.constant.Constable;

public enum АК implements Constable, Comparable {
   АК[] $VALUES;
   ж诶 color;
   АК BENEFICIAL;
   АК HARMFUL;
   АК NEUTRAL;

   private АК(ж诶 var3) {
      this.color = var3;
   }

   public ж诶 getColor() {
      return this.color;
   }

   public static void тЫ() {
      BENEFICIAL = new АК(ж诶.BLUE);
      HARMFUL = new АК(ж诶.RED);
      NEUTRAL = new АК(ж诶.BLUE);
      $VALUES = $values();
   }
}
