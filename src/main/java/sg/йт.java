package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public enum йт implements Constable, Comparable {
   static йт[] $VALUES;
   int index;
   String name;
   boolean field_221112_k;
   йт NORMAL;
   йт[] field_221109_h;
   йт LAZY;
   йт WORRIED;
   йт PLAYFUL;
   йт AGGRESSIVE;
   йт WEAK;
   йт BROWN;

   private йт(int var3, String var4, boolean var5) {
      this.index = var3;
      this.name = var4;
      this.field_221112_k = var5;
   }

   public int getIndex() {
      return this.index;
   }

   public String getName() {
      return this.name;
   }

   public boolean func_221107_c() {
      return this.field_221112_k;
   }

   private static йт func_221101_b(йт var0, йт var1) {
      if (var0.func_221107_c()) {
         return var0 == var1 ? var0 : NORMAL;
      } else {
         return var0;
      }
   }

   public static йт byIndex(int var0) {
      if (var0 < 0 || var0 >= field_221109_h.length) {
         var0 = 0;
      }

      return field_221109_h[var0];
   }

   public static йт byName(String var0) {
      for (йт var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return NORMAL;
   }

   public static йт getRandomType(Random var0) {
      int var1 = var0.nextInt(16);
      if (var1 == 0) {
         return LAZY;
      } else if (var1 == 1) {
         return WORRIED;
      } else if (var1 == 2) {
         return PLAYFUL;
      } else if (var1 == 4) {
         return AGGRESSIVE;
      } else if (var1 < 9) {
         return WEAK;
      } else {
         return var1 < 11 ? BROWN : NORMAL;
      }
   }

   public static void вТ() {
      NORMAL = new йт(0, "normal", false);
      LAZY = new йт(1, "lazy", false);
      WORRIED = new йт(2, "worried", false);
      PLAYFUL = new йт(3, "playful", false);
      BROWN = new йт(4, "brown", true);
      WEAK = new йт(5, "weak", true);
      AGGRESSIVE = new йт(6, "aggressive", false);
      $VALUES = $values();
      field_221109_h = Arrays.stream(values()).sorted(Comparator.comparingInt(йт::getIndex)).toArray(йт[]::new);
   }
}
