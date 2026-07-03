package sg;

import java.lang.constant.Constable;

public enum _б implements Constable, Comparable {
   _б[] $VALUES;
   String name;
   йщ renderState;
   _б RED;
   _б BROWN;

   private _б(String var3, йщ var4) {
      this.name = var3;
      this.renderState = var4;
   }

   public йщ getRenderState() {
      return this.renderState;
   }

   private static _б getTypeByName(String var0) {
      for (_б var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return RED;
   }

   public static void шO() {
      RED = new _б("red", Рщ.RED_MUSHROOM.getDefaultState());
      BROWN = new _б("brown", Рщ.BROWN_MUSHROOM.getDefaultState());
      $VALUES = $values();
   }
}
