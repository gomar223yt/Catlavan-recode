package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class Бф extends др implements Predicate {
   0Ф entity;
   ск target;
   int attackCountdown;
   O0 world;

   @Override
   public void tick() {
      this.entity.getLookController().setLookPositionWithEntity(this.target, 30.0F, 30.0F);
      double var1 = (double)(this.entity.getWidth() * 2.0F * this.entity.getWidth() * 2.0F);
      double var3 = this.entity.getDistanceSq(this.target.getPosX(), this.target.getPosY(), this.target.getPosZ());
      double var5 = 0.8;
      if (var3 > var1 && var3 < 16.0) {
         var5 = 1.33;
      } else if (var3 < 225.0) {
         var5 = 0.6;
      }

      this.entity.getNavigator().tryMoveToEntityLiving(this.target, var5);
      this.attackCountdown = Math.max(this.attackCountdown - 1, 0);
      if (!(var3 > var1) && this.attackCountdown <= 0) {
         this.attackCountdown = 20;
         this.entity.attackEntityAsMob(this.target);
      }
   }

   @Override
   public boolean shouldExecute() {
      ск var1 = this.entity.getAttackTarget();
      if (var1 == null) {
         return false;
      } else {
         this.target = var1;
         return true;
      }
   }

   @Override
   public boolean shouldContinueExecuting() {
      if (!this.target.isAlive()) {
         return false;
      } else {
         return this.entity.getDistanceSq(this.target) > 225.0 ? false : !this.entity.getNavigator().noPath() || this.shouldExecute();
      }
   }

   @Override
   public void resetTask() {
      this.target = null;
      this.entity.getNavigator().clearPath();
   }

   public Бф(0Ф var1) {
      this.entity = var1;
      this.world = var1.world;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
   }
}
