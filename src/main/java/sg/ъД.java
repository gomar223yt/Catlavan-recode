package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;

public class ъД extends Юо implements Function {
   public ъД() {
      super(ImmutableMap.of());
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      boolean var5 = АЙ.hasBeenHurt(var2) || АЙ.hostileNearby(var2) || isAttackerWithinDistance(var2);
      if (!var5) {
         var2.getBrain().removeMemory(кы.HURT_BY);
         var2.getBrain().removeMemory(кы.HURT_BY_ENTITY);
         var2.getBrain().updateActivity(var1.getDayTime(), var1.getGameTime());
      }
   }

   private static boolean isAttackerWithinDistance(йИ var0) {
      return var0.getBrain().getMemory(кы.HURT_BY_ENTITY).filter(var1 -> var1.getDistanceSq(var0) <= 36.0).isPresent();
   }
}
