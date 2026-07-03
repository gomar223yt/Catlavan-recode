package sg;

import java.lang.constant.Constable;

public enum п必$ф implements Constable, Comparable {
   п必$ф[] $VALUES;
   String name;
   ж诶 formatting;
   п必$ф WHITE;
   п必$ф PINK;
   п必$ф BLUE;
   п必$ф RED;
   п必$ф GREEN;
   п必$ф YELLOW;
   п必$ф PURPLE;

   private п必$ф(String var3, ж诶 var4) {
      this.name = var3;
      this.formatting = var4;
   }

   public ж诶 getFormatting() {
      return this.formatting;
   }

   public String getName() {
      return this.name;
   }

   public static п必$ф byName(String var0) {
      for (п必$ф var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return WHITE;
   }

   public static void _Я/* $VF was: 7Я*/() {
      PINK = new п必$ф("pink", ж诶.RED);
      BLUE = new п必$ф("blue", ж诶.BLUE);
      RED = new п必$ф("red", ж诶.DARK_RED);
      GREEN = new п必$ф("green", ж诶.GREEN);
      YELLOW = new п必$ф("yellow", ж诶.YELLOW);
      PURPLE = new п必$ф("purple", ж诶.DARK_BLUE);
      WHITE = new п必$ф("white", ж诶.WHITE);
      $VALUES = $values();
   }
}
