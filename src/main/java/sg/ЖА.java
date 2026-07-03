package sg;

public interface ЖА {
   default boolean ride(0Ф var1, н8 var2, Ды var3) {
      if (!var1.isAlive()) {
         return false;
      } else {
         ЪЮ var4 = var1.getPassengers().isEmpty() ? null : (ЪЮ)var1.getPassengers().get(0);
         if (var1.isBeingRidden() && var1.canBeSteered() && var4 instanceof М3) {
            var1.rotationYaw = var4.rotationYaw;
            var1.prevRotationYaw = var1.rotationYaw;
            var1.rotationPitch = var4.rotationPitch * 0.5F;
            var1.setRotation(var1.rotationYaw, var1.rotationPitch);
            var1.renderYawOffset = var1.rotationYaw;
            var1.rotationYawHead = var1.rotationYaw;
            var1.stepHeight = 1.0F;
            var1.jumpMovementFactor = var1.getAIMoveSpeed() * 0.1F;
            if (var2.saddledRaw && var2.field_233611_b_++ > var2.boostTimeRaw) {
               var2.saddledRaw = false;
            }

            if (var1.canPassengerSteer()) {
               float var5 = this.getMountedSpeed();
               if (var2.saddledRaw) {
                  var5 += var5 * 1.15F * УХ.sin((float)var2.field_233611_b_ / (float)var2.boostTimeRaw * (float) Math.PI);
               }

               var1.setAIMoveSpeed(var5);
               this.travelTowards(new Ды(0.0, 0.0, 1.0));
               var1.newPosRotationIncrements = 0;
            } else {
               var1.func_233629_a_(var1, false);
               var1.setMotion(Ды.ZERO);
            }

            return true;
         } else {
            var1.stepHeight = 0.5F;
            var1.jumpMovementFactor = 0.02F;
            this.travelTowards(var3);
            return false;
         }
      }
   }

   float getMountedSpeed();

   void travelTowards(Ды var1);

   boolean boost();
}
