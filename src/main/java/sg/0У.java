package sg;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class 0У extends др implements Predicate {
   Е_ targetMate;
   int spawnBabyDelay;
   Е_ animal;
   double moveSpeed;
   Вг world;
   бе field_220689_d;
   Class mateClass;

   @Override
   public boolean shouldContinueExecuting() {
      return this.targetMate.isAlive() && this.targetMate.isInLove() && this.spawnBabyDelay < 60;
   }

   @Override
   public void tick() {
      this.animal.getLookController().setLookPositionWithEntity(this.targetMate, 10.0F, (float)this.animal.getVerticalFaceSpeed());
      this.animal.getNavigator().tryMoveToEntityLiving(this.targetMate, this.moveSpeed);
      this.spawnBabyDelay++;
      if (this.spawnBabyDelay >= 60 && this.animal.getDistanceSq(this.targetMate) < 9.0) {
         this.spawnBaby();
      }
   }

   protected void spawnBaby() {
      this.animal.func_234177_a_((Oм)this.world, this.targetMate);
   }

   public static void эи() {
      field_220689_d = new бе().setDistance(8.0).allowInvulnerable().allowFriendlyFire().setLineOfSiteRequired();
   }

   public _У/* $VF was: 0У*/(Е_ var1, double var2, Class var4) {
      this.animal = var1;
      this.world = var1.world;
      this.mateClass = var4;
      this.moveSpeed = var2;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
   }

   private Е_ getNearbyMate() {
      List var1 = this.world.getTargettableEntitiesWithinAABB(this.mateClass, field_220689_d, this.animal, this.animal.getBoundingBox().grow(8.0));
      double var2 = Double.MAX_VALUE;
      Е_ var4 = null;

      for (Е_ var6 : var1) {
         if (this.animal.canMateWith(var6) && this.animal.getDistanceSq(var6) < var2) {
            var4 = var6;
            var2 = this.animal.getDistanceSq(var6);
         }
      }

      return var4;
   }

   @Override
   public void resetTask() {
      this.targetMate = null;
      this.spawnBabyDelay = 0;
   }

   public _У/* $VF was: 0У*/(Е_ var1, double var2) {
      this(var1, var2, var1.getClass());
   }

   @Override
   public boolean shouldExecute() {
      if (!this.animal.isInLove()) {
         return false;
      } else {
         this.targetMate = this.getNearbyMate();
         return this.targetMate != null;
      }
   }
}
