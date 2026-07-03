package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class 西Н extends Ея implements Predicate {
   int targetChance;
   0Ф goalOwner;
   ск nearestTarget;
   Class targetClass;
   бе targetEntitySelector;

   @Override
   public boolean shouldExecute() {
      if (this.targetChance > 0 && this.goalOwner.getRNG().nextInt(this.targetChance) != 0) {
         return false;
      } else {
         this.findNearestTarget();
         return this.nearestTarget != null;
      }
   }

   public 西Н(0Ф var1, Class var2, int var3, boolean var4, boolean var5, Predicate var6) {
      super(var1, var4, var5);
      this.targetClass = var2;
      this.targetChance = var3;
      this.setMutexFlags(EnumSet.of(др$西.TARGET));
      this.targetEntitySelector = new бе().setDistance(this.getTargetDistance()).setCustomPredicate(var6);
   }

   protected void findNearestTarget() {
      if (this.targetClass != М3.class && this.targetClass != ГЕ.class) {
         this.nearestTarget = this.goalOwner
            .world
            .func_225318_b(
               this.targetClass,
               this.targetEntitySelector,
               this.goalOwner,
               this.goalOwner.getPosX(),
               this.goalOwner.getPosYEye(),
               this.goalOwner.getPosZ(),
               this.getTargetableArea(this.getTargetDistance())
            );
      } else {
         this.nearestTarget = this.goalOwner
            .world
            .getClosestPlayer(this.targetEntitySelector, this.goalOwner, this.goalOwner.getPosX(), this.goalOwner.getPosYEye(), this.goalOwner.getPosZ());
      }
   }

   @Override
   public void startExecuting() {
      this.goalOwner.setAttackTarget(this.nearestTarget);
      super.startExecuting();
   }

   protected эл getTargetableArea(double var1) {
      return this.goalOwner.getBoundingBox().grow(var1, 4.0, var1);
   }

   public 西Н(0Ф var1, Class var2, boolean var3, boolean var4) {
      this(var1, var2, 10, var3, var4, (Predicate)null);
   }

   public 西Н(0Ф var1, Class var2, boolean var3) {
      this(var1, var2, var3, false);
   }

   public void setNearestTarget(ск var1) {
      this.nearestTarget = var1;
   }
}
