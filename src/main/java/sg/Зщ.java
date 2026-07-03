package sg;

import java.util.EnumSet;
import java.util.function.Predicate;

public class Зщ extends Ея implements Predicate {
   boolean entityCallsForHelp;
   Class[] reinforcementTypes;
   0Ф goalOwner;
   Class[] excludedReinforcementTypes;
   ск target;
   int revengeTimerOld;
   int unseenMemoryTicks;
   бе field_220795_a;

   public Зщ setCallsForHelp(Class... var1) {
      this.entityCallsForHelp = true;
      this.reinforcementTypes = var1;
      return this;
   }

   protected void alertOthers() {
      double var1 = this.getTargetDistance();
      эл var3 = эл.fromVector(this.goalOwner.getPositionVec()).grow(var1, 10.0, var1);

      label56:
      for (0Ф var6 : this.goalOwner.world.getLoadedEntitiesWithinAABB(this.goalOwner.getClass(), var3)) {
         if (this.goalOwner != var6
            && var6.getAttackTarget() == null
            && (!(this.goalOwner instanceof Тм) || ((Тм)this.goalOwner).getOwner() == ((Тм)var6).getOwner())
            && !var6.isOnSameTeam(this.goalOwner.getRevengeTarget())) {
            if (this.reinforcementTypes != null) {
               boolean var7 = false;
               Class[] var8 = this.reinforcementTypes;
               int var9 = var8.length;
               int var10 = 0;

               while (true) {
                  if (var10 < var9) {
                     Class var11 = var8[var10];
                     if (var6.getClass() != var11) {
                        var10++;
                        continue;
                     }

                     var7 = true;
                  }

                  if (!var7) {
                     break;
                  }
                  continue label56;
               }
            }

            this.setAttackTarget(var6, this.goalOwner.getRevengeTarget());
         }
      }
   }

   public Зщ(Гл var1, Class... var2) {
      super(var1, true);
      this.excludedReinforcementTypes = var2;
      this.setMutexFlags(EnumSet.of(др$西.TARGET));
   }

   @Override
   public void startExecuting() {
      this.goalOwner.setAttackTarget(this.goalOwner.getRevengeTarget());
      this.target = this.goalOwner.getAttackTarget();
      this.revengeTimerOld = this.goalOwner.getRevengeTimer();
      this.unseenMemoryTicks = 300;
      if (this.entityCallsForHelp) {
         this.alertOthers();
      }

      super.startExecuting();
   }

   @Override
   public boolean shouldExecute() {
      int var1 = this.goalOwner.getRevengeTimer();
      ск var2 = this.goalOwner.getRevengeTarget();
      if (var1 != this.revengeTimerOld && var2 != null) {
         if (var2.getType() == 1Х.PLAYER && this.goalOwner.world.getGameRules().getBoolean(вЯ.UNIVERSAL_ANGER)) {
            return false;
         } else {
            for (Class var6 : this.excludedReinforcementTypes) {
               if (var6.isAssignableFrom(var2.getClass())) {
                  return false;
               }
            }

            return this.isSuitableTarget(var2, field_220795_a);
         }
      } else {
         return false;
      }
   }

   protected void setAttackTarget(0Ф var1, ск var2) {
      var1.setAttackTarget(var2);
   }

   public static void _т/* $VF was: 1т*/() {
      field_220795_a = new бе().setLineOfSiteRequired().setUseInvisibilityCheck();
   }
}
