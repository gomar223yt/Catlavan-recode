package sg;

import java.util.EnumSet;

public class ь8 extends др {
   Тм tameable;

   @Override
   public void startExecuting() {
      this.tameable.getNavigator().clearPath();
      this.tameable.setSleeping(true);
   }

   @Override
   public boolean shouldExecute() {
      if (!this.tameable.isTamed()) {
         return false;
      } else if (this.tameable.isInWaterOrBubbleColumn()) {
         return false;
      } else if (!this.tameable.isOnGround()) {
         return false;
      } else {
         ск var1 = this.tameable.getOwner();
         if (var1 == null) {
            return true;
         } else {
            return this.tameable.getDistanceSq(var1) < 144.0 && var1.getRevengeTarget() != null ? false : this.tameable.isSitting();
         }
      }
   }

   public ь8(Тм var1) {
      this.tameable = var1;
      this.setMutexFlags(EnumSet.of(др$西.JUMP, др$西.MOVE));
   }

   @Override
   public void resetTask() {
      this.tameable.setSleeping(false);
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.tameable.isSitting();
   }
}
