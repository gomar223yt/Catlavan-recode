package sg;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class Ш9 extends Ея implements Predicate {
   бе distancePredicate = new бе().setDistance(64.0);
   ПП irongolem;
   ск villageAgressorTarget;

   public Ш9(ПП var1) {
      super(var1, false, true);
      this.irongolem = var1;
      this.setMutexFlags(EnumSet.of(др$西.TARGET));
   }

   @Override
   public void startExecuting() {
      this.irongolem.setAttackTarget(this.villageAgressorTarget);
      super.startExecuting();
   }

   @Override
   public boolean shouldExecute() {
      эл var1 = this.irongolem.getBoundingBox().grow(10.0, 8.0, 10.0);
      List var2 = this.irongolem.world.getTargettableEntitiesWithinAABB(йИ.class, this.distancePredicate, this.irongolem, var1);
      List var3 = this.irongolem.world.getTargettablePlayersWithinAABB(this.distancePredicate, this.irongolem, var1);

      for (ск var5 : var2) {
         йИ var6 = (йИ)var5;

         for (М3 var8 : var3) {
            int var9 = var6.getPlayerReputation(var8);
            if (var9 <= -100) {
               this.villageAgressorTarget = var8;
            }
         }
      }

      return this.villageAgressorTarget == null
         ? false
         : !(this.villageAgressorTarget instanceof М3) || !this.villageAgressorTarget.isSpectator() && !((М3)this.villageAgressorTarget).isCreative();
   }
}
