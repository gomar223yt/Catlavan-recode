package sg;

import java.util.function.ToDoubleFunction;

public class Чц extends _Ш implements ToDoubleFunction {
   public Чц(float var1) {
      super(var1);
   }

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      2Е var3 = var1.findRaid(var2.getPosition());
      return var3 != null && var3.isVictory() && super.shouldExecute(var1, var2);
   }
}
