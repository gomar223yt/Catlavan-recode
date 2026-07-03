package sg;

import java.util.Random;

public final class О6 implements ь5 {
   int n;
   float p;
   до BINOMIAL;

   public О6(int var1, float var2) {
      this.n = var1;
      this.p = var2;
   }

   @Override
   public до getType() {
      return BINOMIAL;
   }

   @Override
   public int generateInt(Random var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.n; var3++) {
         if (var1.nextFloat() < this.p) {
            var2++;
         }
      }

      return var2;
   }

   public static О6 of(int var0, float var1) {
      return new О6(var0, var1);
   }
}
