package sg;

import com.google.common.collect.ImmutableMap;
import java.util.function.Predicate;

public class 8Р extends Юо implements Predicate {
   float speed;

   public _Р/* $VF was: 8Р*/(float var1) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.REGISTERED, кы.LOOK_TARGET, ро.REGISTERED), Integer.MAX_VALUE);
      this.speed = var1;
   }

   protected boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return this.shouldExecute(var1, var2);
   }

   protected void updateTask(Oм var1, йИ var2, long var3) {
      this.walkAndLookCustomer(var2);
   }

   @Override
   protected boolean isTimedOut(long var1) {
      return false;
   }

   protected void startExecuting(Oм var1, йИ var2, long var3) {
      this.walkAndLookCustomer(var2);
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      М3 var3 = var2.getCustomer();
      return var2.isAlive() && var3 != null && !var2.isInWater() && !var2.velocityChanged && var2.getDistanceSq(var3) <= 16.0 && var3.openContainer != null;
   }

   protected void resetTask(Oм var1, йИ var2, long var3) {
      ЭО var5 = var2.getBrain();
      var5.removeMemory(кы.WALK_TARGET);
      var5.removeMemory(кы.LOOK_TARGET);
   }

   private void walkAndLookCustomer(йИ var1) {
      ЭО var2 = var1.getBrain();
      var2.setMemory(кы.WALK_TARGET, new lИ(new 90(var1.getCustomer(), false), this.speed, 2));
      var2.setMemory(кы.LOOK_TARGET, new 90(var1.getCustomer(), true));
   }
}
