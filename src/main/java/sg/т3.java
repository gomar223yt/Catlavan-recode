package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;

public class т3 extends Юо implements Function {
   public т3() {
      super(ImmutableMap.of());
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      var2.getBrain().updateActivity(var1.getDayTime(), var1.getGameTime());
   }
}
