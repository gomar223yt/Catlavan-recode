package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class оЪ extends др implements Predicate {
   Гл creature;
   double speed;
   float maxTargetDistance;
   ск targetEntity;
   double movePosX;
   double movePosY;
   double movePosZ;

   public оЪ(Гл var1, double var2, float var4) {
      this.creature = var1;
      this.speed = var2;
      this.maxTargetDistance = var4;
      this.setMutexFlags(EnumSet.of(др$西.MOVE));
   }

   @Override
   public boolean shouldExecute() {
      this.targetEntity = this.creature.getAttackTarget();
      if (this.targetEntity == null) {
         return false;
      } else if (this.targetEntity.getDistanceSq(this.creature) > (double)(this.maxTargetDistance * this.maxTargetDistance)) {
         return false;
      } else {
         Ды var1 = е7.findRandomTargetBlockTowards(this.creature, 16, 7, this.targetEntity.getPositionVec());
         if (var1 == null) {
            return false;
         } else {
            this.movePosX = var1.x;
            this.movePosY = var1.y;
            this.movePosZ = var1.z;
            return true;
         }
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      return !this.creature.getNavigator().noPath()
         && this.targetEntity.isAlive()
         && this.targetEntity.getDistanceSq(this.creature) < (double)(this.maxTargetDistance * this.maxTargetDistance);
   }

   @Override
   public void resetTask() {
      this.targetEntity = null;
   }

   @Override
   public void startExecuting() {
      this.creature.getNavigator().tryMoveToXYZ(this.movePosX, this.movePosY, this.movePosZ, this.speed);
   }
}
