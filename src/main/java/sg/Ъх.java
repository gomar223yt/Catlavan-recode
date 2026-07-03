package sg;

import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;

public interface Ъх extends Function, it.unimi.dsi.fastutil.Function, IntUnaryOperator, Int2IntFunction {
   default float getAdvance(boolean var1) {
      return this.getAdvance() + (var1 ? this.getBoldOffset() : 0.0F);
   }

   default float getBoldOffset() {
      return 1.0F;
   }

   default float getShadowOffset() {
      return 1.0F;
   }

   float getAdvance();

   default float getBearingX() {
      return 0.0F;
   }
}
