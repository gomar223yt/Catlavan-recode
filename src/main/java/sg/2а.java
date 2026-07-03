package sg;

import java.util.function.IntUnaryOperator;

public class 2а implements IntUnaryOperator {
   IntUnaryOperator field_215854_c;
   Integer field_215852_a;
   Integer field_215853_b;

   public static 2а func_215851_b(int var0) {
      return new 2а((Integer)null, var0);
   }

   public static 2а func_215848_a(int var0) {
      return new 2а(var0, (Integer)null);
   }

   @Override
   public int applyAsInt(int var1) {
      return this.field_215854_c.applyAsInt(var1);
   }

   public static 2а func_215843_a(int var0, int var1) {
      return new 2а(var0, var1);
   }

   private _а/* $VF was: 2а*/(Integer var1, Integer var2) {
      this.field_215852_a = var1;
      this.field_215853_b = var2;
      if (var1 == null) {
         if (var2 == null) {
            this.field_215854_c = var0 -> var0;
         } else {
            int var3 = var2;
            this.field_215854_c = var1x -> Math.min(var3, var1x);
         }
      } else {
         int var5 = var1;
         if (var2 == null) {
            this.field_215854_c = var1x -> Math.max(var5, var1x);
         } else {
            int var4 = var2;
            this.field_215854_c = var2x -> УХ.clamp(var2x, var5, var4);
         }
      }
   }
}
