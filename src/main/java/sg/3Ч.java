package sg;

import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.function.Predicate;

public class 3Ч extends Юо implements Predicate {
   1Х targetType;
   Predicate field_220535_c;
   int field_220534_b;
   Predicate field_220536_d;

   private boolean isNearInteractableEntity(ск var1) {
      return this.targetType.equals(var1.getType()) && this.field_220535_c.test(var1);
   }

   public _Ч/* $VF was: 3Ч*/(1Х var1, int var2, Predicate var3, Predicate var4) {
      super(ImmutableMap.of(кы.LOOK_TARGET, ро.REGISTERED, кы.INTERACTION_TARGET, ро.VALUE_ABSENT, кы.VISIBLE_MOBS, ро.VALUE_PRESENT));
      this.targetType = var1;
      this.field_220534_b = var2 * var2;
      this.field_220535_c = var4;
      this.field_220536_d = var3;
   }

   @Override
   public boolean shouldExecute(Oм var1, ск var2) {
      return this.field_220536_d.test(var2) && this.getVisibleMobs(var2).stream().anyMatch(this::isNearInteractableEntity);
   }

   public _Ч/* $VF was: 3Ч*/(1Х var1, int var2) {
      this(var1, var2, var0 -> true, var0 -> true);
   }

   private List getVisibleMobs(ск var1) {
      return (List)var1.getBrain().getMemory(кы.VISIBLE_MOBS).get();
   }

   @Override
   public void startExecuting(Oм var1, ск var2, long var3) {
      super.startExecuting(var1, var2, var3);
      ЭО var5 = var2.getBrain();
      var5.getMemory(кы.VISIBLE_MOBS)
         .ifPresent(
            var3x -> var3x.stream()
                  .filter(var2xx -> var2xx.getDistanceSq(var2) <= (double)this.field_220534_b)
                  .filter(this::isNearInteractableEntity)
                  .findFirst()
                  .ifPresent(var1xx -> {
                     var5.setMemory(кы.INTERACTION_TARGET, var1xx);
                     var5.setMemory(кы.LOOK_TARGET, new 90(var1xx, true));
                  })
         );
   }
}
