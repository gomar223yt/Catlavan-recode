package sg;

import com.google.common.math.IntMath;
import it.unimi.dsi.fastutil.doubles.DoubleList;

public final class ыЙ implements 3н {
   int firstSize;
   int gcd;
   int secondSize;
   п0 field_212436_a;

   @Override
   public boolean forMergedIndexes(ЗХ var1) {
      int var2 = this.firstSize / this.gcd;
      int var3 = this.secondSize / this.gcd;

      for (int var4 = 0; var4 <= this.field_212436_a.size(); var4++) {
         if (!var1.merge(var4 / var3, var4 / var2, var4)) {
            return false;
         }
      }

      return true;
   }

   ыЙ(int var1, int var2) {
      this.field_212436_a = new п0((int)OЯ.lcm(var1, var2));
      this.firstSize = var1;
      this.secondSize = var2;
      this.gcd = IntMath.gcd(var1, var2);
   }

   @Override
   public DoubleList func_212435_a() {
      return this.field_212436_a;
   }
}
