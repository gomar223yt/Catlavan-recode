package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

class Ии extends др implements Predicate {
   05 slime;
   int growTieredTimer;

   @Override
   public boolean shouldExecute() {
      ск var1 = this.slime.getAttackTarget();
      if (var1 == null) {
         return false;
      } else if (!var1.isAlive()) {
         return false;
      } else {
         return var1 instanceof М3 && ((М3)var1).abilities.disableDamage ? false : this.slime.getMoveHelper() instanceof ЦЫ;
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      ск var1 = this.slime.getAttackTarget();
      if (var1 == null) {
         return false;
      } else if (!var1.isAlive()) {
         return false;
      } else {
         return var1 instanceof М3 && ((М3)var1).abilities.disableDamage ? false : --this.growTieredTimer > 0;
      }
   }

   @Override
   public void tick() {
      this.slime.faceEntity(this.slime.getAttackTarget(), 10.0F, 10.0F);
      ((ЦЫ)this.slime.getMoveHelper()).setDirection(this.slime.rotationYaw, this.slime.canDamagePlayer());
   }

   @Override
   public void startExecuting() {
      this.growTieredTimer = 300;
      super.startExecuting();
   }

   public Ии(05 var1) {
      this.slime = var1;
      this.setMutexFlags(EnumSet.of(др$西.LOOK));
   }
}
