package sg;

import java.util.function.ToDoubleFunction;

public class уМ extends Зн implements ToDoubleFunction {
   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      2Е var3 = var1.findRaid(var2.getPosition());
      return super.shouldExecute(var1, var2) && var3 != null && var3.isActive() && !var3.isVictory() && !var3.isLoss();
   }

   public уМ(int var1, float var2) {
      super(var1, var2, 1);
   }
}
