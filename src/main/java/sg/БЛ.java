package sg;

import java.lang.constant.Constable;

public enum БЛ implements Constable, Comparable {
   static БЛ[] $VALUES = new БЛ[]{БЛ.FRONT, БЛ.SIDE};
   String name;
   static БЛ SIDE = new БЛ(null);
   БЛ FRONT;

   private БЛ(String var3) {
      this.name = var3;
   }

   public static БЛ getLightFromName(String var0) {
      for (БЛ var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid gui light: " + var0);
   }

   public boolean isSideLit() {
      return this == SIDE;
   }

   public static void нР() {
      FRONT = new БЛ("front");
      SIDE = new БЛ("side");
      $VALUES = $values();
   }
}
