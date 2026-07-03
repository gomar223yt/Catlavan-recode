package sg;

import java.util.function.ToDoubleFunction;

public class 1в extends ЩИ implements ToDoubleFunction {
   public _в/* $VF was: 1в*/(float var1) {
      super(var1);
   }

   protected boolean shouldExecute(Oм var1, Гл var2) {
      2Е var3 = var1.findRaid(var2.getPosition());
      return var3 != null && var3.isVictory() && super.shouldExecute(var1, var2);
   }
}
