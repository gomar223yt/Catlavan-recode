package sg;

import com.google.common.collect.ImmutableMap;

public class тН extends Юо {
   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      return !var2.getBrain().hasActivity(必б.REST) && var2.isSleeping();
   }

   public тН() {
      super(ImmutableMap.of());
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      var2.wakeUp();
   }
}
