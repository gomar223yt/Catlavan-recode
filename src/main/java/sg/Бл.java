package sg;

import java.util.function.Predicate;

public class Бл extends 西Н implements Predicate {
   Тм tameable;
   бе targetEntitySelector;
   0Ф goalOwner;
   ск nearestTarget;

   public Бл(Тм var1, Class var2, boolean var3, Predicate var4) {
      super(var1, var2, 10, var3, false, var4);
      this.tameable = var1;
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.targetEntitySelector != null ? this.targetEntitySelector.canTarget(this.goalOwner, this.nearestTarget) : super.shouldContinueExecuting();
   }

   @Override
   public boolean shouldExecute() {
      return !this.tameable.isTamed() && super.shouldExecute();
   }
}
