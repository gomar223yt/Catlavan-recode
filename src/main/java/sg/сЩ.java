package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum сЩ implements Constable, Comparable {
   static сЩ[] $VALUES;
   int id;
   static сЩ[] VALUES = new сЩ[]{сЩ.WHITE, сЩ.CREAMY, сЩ.CHESTNUT, сЩ.BROWN, сЩ.BLACK, сЩ.GRAY, сЩ.DARKBROWN};
   сЩ WHITE;
   сЩ CREAMY;
   сЩ CHESTNUT;
   сЩ BROWN;
   сЩ BLACK;
   сЩ GRAY;
   сЩ DARKBROWN;

   private сЩ(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }

   public static сЩ func_234254_a_(int var0) {
      return VALUES[var0 % VALUES.length];
   }

   public static void э1() {
      WHITE = new сЩ(0);
      CREAMY = new сЩ(1);
      CHESTNUT = new сЩ(2);
      BROWN = new сЩ(3);
      BLACK = new сЩ(4);
      GRAY = new сЩ(5);
      DARKBROWN = new сЩ(6);
      $VALUES = $values();
      VALUES = Arrays.stream(values()).sorted(Comparator.comparingInt(сЩ::getId)).toArray(сЩ[]::new);
   }
}
