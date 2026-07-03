package sg;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.function.Predicate;

public class ек extends Юо implements Predicate {
   float field_220520_b;
   Predicate targetPredicate;

   public ек(вЦ var1, float var2) {
      this(var1x -> var1.equals(var1x.getType().getClassification()), var2);
   }

   @Override
   protected boolean shouldExecute(Oм var1, ск var2) {
      return ((List)var2.getBrain().getMemory(кы.VISIBLE_MOBS).get()).stream().anyMatch(this.targetPredicate);
   }

   public ек(Predicate var1, float var2) {
      super(ImmutableMap.of(кы.LOOK_TARGET, ро.VALUE_ABSENT, кы.VISIBLE_MOBS, ро.VALUE_PRESENT));
      this.targetPredicate = var1;
      this.field_220520_b = var2 * var2;
   }

   public ек(1Х var1, float var2) {
      this(var1x -> var1.equals(var1x.getType()), var2);
   }

   @Override
   protected void startExecuting(Oм var1, ск var2, long var3) {
      ЭО var5 = var2.getBrain();
      var5.getMemory(кы.VISIBLE_MOBS)
         .ifPresent(
            var3x -> var3x.stream()
                  .filter(this.targetPredicate)
                  .filter(var2xx -> var2xx.getDistanceSq(var2) <= (double)this.field_220520_b)
                  .findFirst()
                  .ifPresent(var1xx -> var5.setMemory(кы.LOOK_TARGET, new 90(var1xx, true)))
         );
   }

   public ек(float var1) {
      this(var0 -> true, var1);
   }
}
