package sg;

import java.lang.constant.Constable;

enum юГ implements Constable, Comparable {
   юГ[] $VALUES;
   int x;
   int y;
   юГ LOCKED;
   юГ LOCKED_HOVER;
   юГ LOCKED_DISABLED;
   юГ UNLOCKED;
   юГ UNLOCKED_HOVER;
   юГ UNLOCKED_DISABLED;

   private юГ(int var3, int var4) {
      this.x = var3;
      this.y = var4;
   }

   public int getX() {
      return this.x;
   }

   public int getY() {
      return this.y;
   }

   public static void Ч0() {
      LOCKED = new юГ(0, 146);
      LOCKED_HOVER = new юГ(0, 166);
      LOCKED_DISABLED = new юГ(0, 186);
      UNLOCKED = new юГ(20, 146);
      UNLOCKED_HOVER = new юГ(20, 166);
      UNLOCKED_DISABLED = new юГ(20, 186);
      $VALUES = $values();
   }
}
