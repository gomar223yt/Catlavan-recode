package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class ЖЛ extends др implements Predicate {
   ЪЮ closestEntity;
   0Ф entity;
   float maxDistance;
   int lookTime;
   Class watchedClass;
   float chance;
   бе field_220716_e;

   @Override
   public boolean shouldContinueExecuting() {
      if (!this.closestEntity.isAlive()) {
         return false;
      } else {
         return this.entity.getDistanceSq(this.closestEntity) > (double)(this.maxDistance * this.maxDistance) ? false : this.lookTime > 0;
      }
   }

   @Override
   public void tick() {
      this.entity.getLookController().setLookPosition(this.closestEntity.getPosX(), this.closestEntity.getPosYEye(), this.closestEntity.getPosZ());
      this.lookTime--;
   }

   @Override
   public void resetTask() {
      this.closestEntity = null;
   }

   public ЖЛ(0Ф var1, Class var2, float var3, float var4) {
      this.entity = var1;
      this.watchedClass = var2;
      this.maxDistance = var3;
      this.chance = var4;
      this.setMutexFlags(EnumSet.of(др$西.LOOK));
      if (var2 == М3.class) {
         this.field_220716_e = new бе()
            .setDistance((double)var3)
            .allowFriendlyFire()
            .allowInvulnerable()
            .setSkipAttackChecks()
            .setCustomPredicate(var1x -> 诶А.notRiding(var1).test(var1x));
      } else {
         this.field_220716_e = new бе().setDistance((double)var3).allowFriendlyFire().allowInvulnerable().setSkipAttackChecks();
      }
   }

   @Override
   public void startExecuting() {
      this.lookTime = 40 + this.entity.getRNG().nextInt(40);
   }

   @Override
   public boolean shouldExecute() {
      if (this.entity.getRNG().nextFloat() >= this.chance) {
         return false;
      } else {
         if (this.entity.getAttackTarget() != null) {
            this.closestEntity = this.entity.getAttackTarget();
         }

         if (this.watchedClass == М3.class) {
            this.closestEntity = this.entity
               .world
               .getClosestPlayer(this.field_220716_e, this.entity, this.entity.getPosX(), this.entity.getPosYEye(), this.entity.getPosZ());
         } else {
            this.closestEntity = this.entity
               .world
               .func_225318_b(
                  this.watchedClass,
                  this.field_220716_e,
                  this.entity,
                  this.entity.getPosX(),
                  this.entity.getPosYEye(),
                  this.entity.getPosZ(),
                  this.entity.getBoundingBox().grow((double)this.maxDistance, 3.0, (double)this.maxDistance)
               );
         }

         return this.closestEntity != null;
      }
   }

   public ЖЛ(0Ф var1, Class var2, float var3) {
      this(var1, var2, var3, 0.02F);
   }
}
