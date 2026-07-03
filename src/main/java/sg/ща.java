package sg;

import java.util.function.Function;

public class ща implements еЦ {
   Function tickListProvider;

   @Override
   public boolean isTickPending(цМ var1, Object var2) {
      return false;
   }

   public ща(Function var1) {
      this.tickListProvider = var1;
   }

   @Override
   public boolean isTickScheduled(цМ var1, Object var2) {
      return ((еЦ)this.tickListProvider.apply(var1)).isTickScheduled(var1, var2);
   }

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3, 7я var4) {
      ((еЦ)this.tickListProvider.apply(var1)).scheduleTick(var1, var2, var3, var4);
   }
}
