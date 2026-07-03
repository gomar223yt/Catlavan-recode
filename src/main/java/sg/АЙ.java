package sg;

import com.google.common.collect.ImmutableMap;

public class АЙ extends Юо {
   public static boolean hasBeenHurt(ск var0) {
      return var0.getBrain().hasMemory(кы.HURT_BY);
   }

   protected void updateTask(Oм var1, йИ var2, long var3) {
      if (var3 % 100L == 0L) {
         var2.func_242367_a(var1, var3, 3);
      }
   }

   public static boolean hostileNearby(ск var0) {
      return var0.getBrain().hasMemory(кы.NEAREST_HOSTILE);
   }

   protected boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return hasBeenHurt(var2) || hostileNearby(var2);
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      if (hasBeenHurt(var2) || hostileNearby(var2)) {
         ЭО var5 = var2.getBrain();
         if (!var5.hasActivity(必б.PANIC)) {
            var5.removeMemory(кы.PATH);
            var5.removeMemory(кы.WALK_TARGET);
            var5.removeMemory(кы.LOOK_TARGET);
            var5.removeMemory(кы.BREED_TARGET);
            var5.removeMemory(кы.INTERACTION_TARGET);
         }

         var5.switchTo(必б.PANIC);
      }
   }

   public АЙ() {
      super(ImmutableMap.of());
   }
}
