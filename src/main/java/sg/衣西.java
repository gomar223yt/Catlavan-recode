package sg;

import java.util.EnumSet;

public class 衣西 extends др {
   0Ф leaper;
   ск leapTarget;
   float leapMotionY;

   @Override
   public boolean shouldContinueExecuting() {
      return !this.leaper.isOnGround();
   }

   @Override
   public void startExecuting() {
      Ды var1 = this.leaper.getMotion();
      Ды var2 = new Ды(this.leapTarget.getPosX() - this.leaper.getPosX(), 0.0, this.leapTarget.getPosZ() - this.leaper.getPosZ());
      if (var2.lengthSquared() > 1.0E-7) {
         var2 = var2.normalize().scale(0.4).add(var1.scale(0.2));
      }

      this.leaper.setMotion(var2.x, (double)this.leapMotionY, var2.z);
   }

   public 衣西(0Ф var1, float var2) {
      this.leaper = var1;
      this.leapMotionY = var2;
      this.setMutexFlags(EnumSet.of(др$西.JUMP, др$西.MOVE));
   }

   @Override
   public boolean shouldExecute() {
      if (this.leaper.isBeingRidden()) {
         return false;
      } else {
         this.leapTarget = this.leaper.getAttackTarget();
         if (this.leapTarget == null) {
            return false;
         } else {
            double var1 = this.leaper.getDistanceSq(this.leapTarget);
            if (var1 < 4.0 || var1 > 16.0) {
               return false;
            } else {
               return !this.leaper.isOnGround() ? false : this.leaper.getRNG().nextInt(5) == 0;
            }
         }
      }
   }
}
