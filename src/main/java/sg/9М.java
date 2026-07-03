package sg;

import java.util.EnumSet;
import java.util.function.Function;

public class 9М extends др implements Function {
   У6 horseHost;
   double speed;
   double targetX;
   double targetY;
   double targetZ;

   @Override
   public void tick() {
      if (!this.horseHost.isTame() && this.horseHost.getRNG().nextInt(50) == 0) {
         ЪЮ var1 = (ЪЮ)this.horseHost.getPassengers().get(0);
         if (var1 == null) {
            return;
         }

         if (var1 instanceof М3) {
            int var2 = this.horseHost.getTemper();
            int var3 = this.horseHost.getMaxTemper();
            if (var3 > 0 && this.horseHost.getRNG().nextInt(var3) < var2) {
               this.horseHost.setTamedBy((М3)var1);
               return;
            }

            this.horseHost.increaseTemper(5);
         }

         this.horseHost.removePassengers();
         this.horseHost.makeMad();
         this.horseHost.world.setEntityState(this.horseHost, (byte)6);
      }
   }

   public _М/* $VF was: 9М*/(У6 var1, double var2) {
      this.horseHost = var1;
      this.speed = var2;
      this.setMutexFlags(EnumSet.of(др$西.MOVE));
   }

   @Override
   public void startExecuting() {
      this.horseHost.getNavigator().tryMoveToXYZ(this.targetX, this.targetY, this.targetZ, this.speed);
   }

   @Override
   public boolean shouldExecute() {
      if (!this.horseHost.isTame() && this.horseHost.isBeingRidden()) {
         Ды var1 = е7.findRandomTarget(this.horseHost, 5, 4);
         if (var1 == null) {
            return false;
         } else {
            this.targetX = var1.x;
            this.targetY = var1.y;
            this.targetZ = var1.z;
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      return !this.horseHost.isTame() && !this.horseHost.getNavigator().noPath() && this.horseHost.isBeingRidden();
   }
}
