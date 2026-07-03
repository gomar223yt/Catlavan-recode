package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Predicate;

public class 衣Ю extends Юо implements Predicate {
   float speed;

   protected void updateTask(Oм var1, йИ var2, long var3) {
      Ьи.setTargetPosition(var2, ((ъ5)var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE).get()).getPos(), this.speed, 1);
   }

   protected void resetTask(Oм var1, йИ var2, long var3) {
      Optional var5 = var2.getBrain().getMemory(кы.POTENTIAL_JOB_SITE);
      var5.ifPresent(var1x -> {
         цМ var2x = var1x.getPos();
         Oм var3x = var1.getServer().getWorld(var1x.getDimension());
         if (var3x != null) {
            М1 var4 = var3x.getPointOfInterestManager();
            if (var4.exists(var2x, var0x -> true)) {
               var4.release(var2x);
            }

            Э9.func_218801_c(var1, var2x);
         }
      });
      var2.getBrain().removeMemory(кы.POTENTIAL_JOB_SITE);
   }

   protected boolean shouldExecute(Oм var1, йИ var2) {
      return var2.getBrain().getTemporaryActivity().map(var0 -> var0 == 必б.IDLE || var0 == 必б.WORK || var0 == 必б.PLAY).orElse(true);
   }

   public 衣Ю(float var1) {
      super(ImmutableMap.of(кы.POTENTIAL_JOB_SITE, ро.VALUE_PRESENT), 1200);
      this.speed = var1;
   }

   protected boolean shouldContinueExecuting(Oм var1, йИ var2, long var3) {
      return var2.getBrain().hasMemory(кы.POTENTIAL_JOB_SITE);
   }
}
