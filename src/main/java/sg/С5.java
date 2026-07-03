package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Comparator;

public enum С5 implements Constable, Comparable {
   static С5[] $VALUES;
   int id;
   static С5[] VALUES = new С5[]{С5.NONE, С5.WHITE, С5.WHITE_FIELD, С5.WHITE_DOTS, С5.BLACK_DOTS};
   С5 NONE;
   С5 WHITE;
   С5 WHITE_FIELD;
   С5 WHITE_DOTS;
   С5 BLACK_DOTS;

   private С5(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }

   public static С5 func_234248_a_(int var0) {
      return VALUES[var0 % VALUES.length];
   }

   public static void М2() {
      NONE = new С5(0);
      WHITE = new С5(1);
      WHITE_FIELD = new С5(2);
      WHITE_DOTS = new С5(3);
      BLACK_DOTS = new С5(4);
      $VALUES = $values();
      VALUES = Arrays.stream(values()).sorted(Comparator.comparingInt(С5::getId)).toArray(С5[]::new);
   }
}
