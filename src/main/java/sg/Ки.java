package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class Ки extends др implements Predicate {
   Гл entity;
   ск avoidTarget;
   double nearSpeed;
   double farSpeed;
   Class classToAvoid;
   бе builtTargetSelector;
   float avoidDistance;
   诶М navigation;
   жИ path;
   Predicate avoidTargetSelector;
   Predicate field_203784_k;

   public Ки(Гл var1, Class var2, float var3, double var4, double var6) {
      this(var1, var2, var0 -> true, var3, var4, var6, 诶А.CAN_AI_TARGET::test);
   }

   @Override
   public void tick() {
      if (this.entity.getDistanceSq(this.avoidTarget) < 49.0) {
         this.entity.getNavigator().setSpeed(this.nearSpeed);
      } else {
         this.entity.getNavigator().setSpeed(this.farSpeed);
      }
   }

   @Override
   public boolean shouldExecute() {
      this.avoidTarget = this.entity
         .world
         .func_225318_b(
            this.classToAvoid,
            this.builtTargetSelector,
            this.entity,
            this.entity.getPosX(),
            this.entity.getPosY(),
            this.entity.getPosZ(),
            this.entity.getBoundingBox().grow((double)this.avoidDistance, 3.0, (double)this.avoidDistance)
         );
      if (this.avoidTarget == null) {
         return false;
      } else {
         Ды var1 = е7.findRandomTargetBlockAwayFrom(this.entity, 16, 7, this.avoidTarget.getPositionVec());
         if (var1 == null) {
            return false;
         } else if (this.avoidTarget.getDistanceSq(var1.x, var1.y, var1.z) < this.avoidTarget.getDistanceSq(this.entity)) {
            return false;
         } else {
            this.path = this.navigation.getPathToPos(var1.x, var1.y, var1.z, 0);
            return this.path != null;
         }
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      return !this.navigation.noPath();
   }

   @Override
   public void startExecuting() {
      this.navigation.setPath(this.path, this.farSpeed);
   }

   public Ки(Гл var1, Class var2, Predicate var3, float var4, double var5, double var7, Predicate var9) {
      this.entity = var1;
      this.classToAvoid = var2;
      this.avoidTargetSelector = var3;
      this.avoidDistance = var4;
      this.farSpeed = var5;
      this.nearSpeed = var7;
      this.field_203784_k = var9;
      this.navigation = var1.getNavigator();
      this.setMutexFlags(EnumSet.of(др$西.MOVE));
      this.builtTargetSelector = new бе().setDistance((double)var4).setCustomPredicate(var9.and(var3));
   }

   public Ки(Гл var1, Class var2, float var3, double var4, double var6, Predicate var8) {
      this(var1, var2, var0 -> true, var3, var4, var6, var8);
   }

   @Override
   public void resetTask() {
      this.avoidTarget = null;
   }
}
