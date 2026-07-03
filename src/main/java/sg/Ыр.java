package sg;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class Ыр extends Юо implements Predicate {
   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      var5.getMemory(кы.VISIBLE_MOBS)
         .ifPresent(
            var2x -> var2x.stream()
                  .filter(var0x -> 1Х.VILLAGER.equals(var0x.getType()))
                  .filter(var1xx -> var1xx.getDistanceSq(var2) <= 32.0)
                  .findFirst()
                  .ifPresent(var1xx -> {
                     var5.setMemory(кы.INTERACTION_TARGET, var1xx);
                     var5.setMemory(кы.LOOK_TARGET, new 90(var1xx, true));
                     var5.setMemory(кы.WALK_TARGET, new lИ(new 90(var1xx, false), 0.3F, 1));
                  })
         );
   }

   public Ыр() {
      super(
         ImmutableMap.of(
            кы.WALK_TARGET,
            ро.REGISTERED,
            кы.LOOK_TARGET,
            ро.REGISTERED,
            кы.MEETING_POINT,
            ро.VALUE_PRESENT,
            кы.VISIBLE_MOBS,
            ро.VALUE_PRESENT,
            кы.INTERACTION_TARGET,
            ро.VALUE_ABSENT
         )
      );
   }

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      ЭО var3 = var2.getBrain();
      Optional var4 = var3.getMemory(кы.MEETING_POINT);
      return var1.getRandom().nextInt(100) == 0
         && var4.isPresent()
         && var1.getDimensionKey() == ((ъ5)var4.get()).getDimension()
         && ((ъ5)var4.get()).getPos().withinDistance(var2.getPositionVec(), 4.0)
         && ((List)var3.getMemory(кы.VISIBLE_MOBS).get()).stream().anyMatch(var0 -> 1Х.VILLAGER.equals(var0.getType()));
   }
}
