package sg;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.function.Supplier;

public class Тг extends Щы implements Supplier {
   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.HURT_BY, кы.HURT_BY_ENTITY);
   }

   @Override
   protected void update(Oм var1, ск var2) {
      ЭО var3 = var2.getBrain();
      ЪЭ var4 = var2.getLastDamageSource();
      if (var4 != null) {
         var3.setMemory(кы.HURT_BY, var2.getLastDamageSource());
         ЪЮ var5 = var4.getTrueSource();
         if (var5 instanceof ск) {
            var3.setMemory(кы.HURT_BY_ENTITY, (ск)var5);
         }
      } else {
         var3.removeMemory(кы.HURT_BY);
      }

      var3.getMemory(кы.HURT_BY_ENTITY).ifPresent(var2x -> {
         if (!var2x.isAlive() || var2x.world != var1) {
            var3.removeMemory(кы.HURT_BY_ENTITY);
         }
      });
   }
}
