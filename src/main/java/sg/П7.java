package sg;

import java.lang.constant.Constable;

public enum П7 implements Constable, Comparable, Гщ {
   П7[] $VALUES;
   П7 INSTANCE;

   @Override
   public int apply(弟Ы var1, int var2, int var3) {
      Iу var4 = var1.getNoiseGenerator();
      double var5 = var4.func_215456_a((double)var2 / 8.0, (double)var3 / 8.0, 0.0, 0.0, 0.0);
      if (var5 > 0.4) {
         return 44;
      } else if (var5 > 0.2) {
         return 45;
      } else if (var5 < -0.4) {
         return 10;
      } else {
         return var5 < -0.2 ? 46 : 0;
      }
   }

   public static void ыЧ() {
      INSTANCE = new П7();
      $VALUES = $values();
   }
}
