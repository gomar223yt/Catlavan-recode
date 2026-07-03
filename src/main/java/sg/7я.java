package sg;

import java.lang.constant.Constable;

public enum 7я implements Constable, Comparable {
   7я[] $VALUES;
   int priority;
   7я EXTREMELY_HIGH;
   7я EXTREMELY_LOW;
   7я VERY_HIGH;
   7я HIGH;
   7я NORMAL;
   7я LOW;
   7я VERY_LOW;

   private _я/* $VF was: 7я*/(int var3) {
      this.priority = var3;
   }

   public static 7я getPriority(int var0) {
      for (7я var4 : values()) {
         if (var4.priority == var0) {
            return var4;
         }
      }

      return var0 < EXTREMELY_HIGH.priority ? EXTREMELY_HIGH : EXTREMELY_LOW;
   }

   public int getPriority() {
      return this.priority;
   }

   public static void _К/* $VF was: 5К*/() {
      EXTREMELY_HIGH = new 7я(-3);
      VERY_HIGH = new 7я(-2);
      HIGH = new 7я(-1);
      NORMAL = new 7я(0);
      LOW = new 7я(1);
      VERY_LOW = new 7я(2);
      EXTREMELY_LOW = new 7я(3);
      $VALUES = $values();
   }
}
