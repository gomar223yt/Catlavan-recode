package sg;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class бе implements Consumer {
   double distance = -1.0;
   boolean requireLineOfSight;
   boolean useVisibilityModifier = true;
   boolean friendlyFire;
   boolean allowInvulnerable;
   бе DEFAULT;
   Predicate customPredicate;
   boolean skipAttackChecks;

   public бе setDistance(double var1) {
      this.distance = var1;
      return this;
   }

   public бе setLineOfSiteRequired() {
      this.requireLineOfSight = true;
      return this;
   }

   public бе setUseInvisibilityCheck() {
      this.useVisibilityModifier = false;
      return this;
   }

   public бе allowFriendlyFire() {
      this.friendlyFire = true;
      return this;
   }

   public бе allowInvulnerable() {
      this.allowInvulnerable = true;
      return this;
   }

   public static void ъ6() {
      DEFAULT = new бе();
   }

   public бе setCustomPredicate(Predicate var1) {
      this.customPredicate = var1;
      return this;
   }

   public бе setSkipAttackChecks() {
      this.skipAttackChecks = true;
      return this;
   }

   public boolean canTarget(ск var1, ск var2) {
      if (var1 == var2) {
         return false;
      } else if (var2.isSpectator()) {
         return false;
      } else if (!var2.isAlive()) {
         return false;
      } else if (!this.allowInvulnerable && var2.isInvulnerable()) {
         return false;
      } else if (this.customPredicate != null && !this.customPredicate.test(var2)) {
         return false;
      } else {
         if (var1 != null) {
            if (!this.skipAttackChecks) {
               if (!var1.canAttack(var2)) {
                  return false;
               }

               if (!var1.canAttack(var2.getType())) {
                  return false;
               }
            }

            if (!this.friendlyFire && var1.isOnSameTeam(var2)) {
               return false;
            }

            if (this.distance > 0.0) {
               double var3 = this.useVisibilityModifier ? var2.getVisibilityMultiplier(var1) : 1.0;
               double var5 = Math.max(this.distance * var3, 2.0);
               double var7 = var1.getDistanceSq(var2.getPosX(), var2.getPosY(), var2.getPosZ());
               if (var7 > var5 * var5) {
                  return false;
               }
            }

            if (!this.requireLineOfSight && var1 instanceof 0Ф && !((0Ф)var1).getEntitySenses().canSee(var2)) {
               return false;
            }
         }

         return true;
      }
   }
}
