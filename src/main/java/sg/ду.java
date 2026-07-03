package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class ду extends Юо implements Predicate {
   long field_220552_a;

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      if (var2.isPassenger()) {
         return false;
      } else {
         ЭО var3 = var2.getBrain();
         ъ5 var4 = (ъ5)var3.getMemory(кы.HOME).get();
         if (var1.getDimensionKey() != var4.getDimension()) {
            return false;
         } else {
            Optional var5 = var3.getMemory(кы.LAST_WOKEN);
            if (var5.isPresent()) {
               long var6 = var1.getGameTime() - (Long)var5.get();
               if (var6 > 0L && var6 < 100L) {
                  return false;
               }
            }

            йщ var8 = var1.getBlockState(var4.getPos());
            return var4.getPos().withinDistance(var2.getPositionVec(), 2.0) && var8.getBlock().isIn(Еи.BEDS) && !(Boolean)var8.get(КI.OCCUPIED);
         }
      }
   }

   @Override
   protected void resetTask(Oм var1, ск var2, long var3) {
      if (var2.isSleeping()) {
         var2.wakeUp();
         this.field_220552_a = var3 + 40L;
      }
   }

   @Override
   protected boolean isTimedOut(long var1) {
      return false;
   }

   @Override
   protected boolean shouldContinueExecuting(Oм var1, ск var2, long var3) {
      Optional var5 = var2.getBrain().getMemory(кы.HOME);
      if (!var5.isPresent()) {
         return false;
      } else {
         цМ var6 = ((ъ5)var5.get()).getPos();
         return var2.getBrain().hasActivity(必б.REST) && var2.getPosY() > (double)var6.getY() + 0.4 && var6.withinDistance(var2.getPositionVec(), 1.14);
      }
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      if (var3 > this.field_220552_a) {
         цФ.func_242294_a(var1, var2, (ЖР)null, (ЖР)null);
         var2.startSleeping(((ъ5)var2.getBrain().getMemory(кы.HOME).get()).getPos());
      }
   }

   public ду() {
      super(ImmutableMap.of(кы.HOME, ро.VALUE_PRESENT, кы.LAST_WOKEN, ро.REGISTERED));
   }
}
