package sg;

import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleListIterator;

public class 53 implements 7Е {
   21 field_237209_b_;
   21 field_237210_c_;
   double field_237208_a_;

   public static 53 func_242930_a(Ъ9 var0, int var1, DoubleList var2) {
      return new 53(var0, var1, var2);
   }

   private _3/* $VF was: 53*/(Ъ9 var1, int var2, DoubleList var3) {
      this.field_237209_b_ = 21.func_242932_a(var1, var2, var3);
      this.field_237210_c_ = 21.func_242932_a(var1, var2, var3);
      int var4 = Integer.MAX_VALUE;
      int var5 = Integer.MIN_VALUE;
      DoubleListIterator var6 = var3.iterator();

      while (var6.hasNext()) {
         int var7 = var6.nextIndex();
         double var8 = var6.nextDouble();
         if (var8 != 0.0) {
            var4 = Math.min(var4, var7);
            var5 = Math.max(var5, var7);
         }
      }

      this.field_237208_a_ = 0.16666666666666666 / func_237212_a_(var5 - var4);
   }

   public double func_237211_a_(double var1, double var3, double var5) {
      double var7 = var1 * 1.0181268882175227;
      double var9 = var3 * 1.0181268882175227;
      double var11 = var5 * 1.0181268882175227;
      return (this.field_237209_b_.func_205563_a(var1, var3, var5) + this.field_237210_c_.func_205563_a(var7, var9, var11)) * this.field_237208_a_;
   }

   private static double func_237212_a_(int var0) {
      return 0.1 * (1.0 + 1.0 / (double)(var0 + 1));
   }
}
