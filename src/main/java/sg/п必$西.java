package sg;

import java.lang.constant.Constable;

public enum п必$西 implements Constable, Comparable {
   п必$西[] $VALUES;
   String name;
   п必$西 PROGRESS;
   п必$西 NOTCHED_6;
   п必$西 NOTCHED_10;
   п必$西 NOTCHED_12;
   п必$西 NOTCHED_20;

   private п必$西(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }

   public static п必$西 byName(String var0) {
      for (п必$西 var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return PROGRESS;
   }

   public static void нр() {
      PROGRESS = new п必$西("progress");
      NOTCHED_6 = new п必$西("notched_6");
      NOTCHED_10 = new п必$西("notched_10");
      NOTCHED_12 = new п必$西("notched_12");
      NOTCHED_20 = new п必$西("notched_20");
      $VALUES = $values();
   }
}
