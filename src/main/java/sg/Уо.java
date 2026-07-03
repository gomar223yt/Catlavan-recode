package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class Уо extends др implements Predicate {
   ПП ironGolem;
   int lookTime;
   йИ villager;
   бе field_220738_a;

   public Уо(ПП var1) {
      this.ironGolem = var1;
      this.setMutexFlags(EnumSet.of(др$西.MOVE, др$西.LOOK));
   }

   @Override
   public boolean shouldContinueExecuting() {
      return this.lookTime > 0;
   }

   @Override
   public void tick() {
      this.ironGolem.getLookController().setLookPositionWithEntity(this.villager, 30.0F, 30.0F);
      this.lookTime--;
   }

   @Override
   public boolean shouldExecute() {
      if (!this.ironGolem.world.isDaytime()) {
         return false;
      } else if (this.ironGolem.getRNG().nextInt(8000) != 0) {
         return false;
      } else {
         this.villager = (йИ)this.ironGolem
            .world
            .getClosestEntityWithinAABB(
               йИ.class,
               field_220738_a,
               this.ironGolem,
               this.ironGolem.getPosX(),
               this.ironGolem.getPosY(),
               this.ironGolem.getPosZ(),
               this.ironGolem.getBoundingBox().grow(6.0, 2.0, 6.0)
            );
         return this.villager != null;
      }
   }

   public static void Уэ() {
      field_220738_a = new бе().setDistance(6.0).allowFriendlyFire().allowInvulnerable();
   }

   @Override
   public void resetTask() {
      this.ironGolem.setHoldingRose(false);
      this.villager = null;
   }

   @Override
   public void startExecuting() {
      this.lookTime = 400;
      this.ironGolem.setHoldingRose(true);
   }
}
