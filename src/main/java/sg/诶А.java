package sg;

import com.google.common.base.Predicates;
import java.util.function.Predicate;

public final class 诶А implements Predicate {
   static Predicate NOT_SPECTATING;
   Predicate IS_ALIVE;
   Predicate IS_LIVING_ALIVE;
   Predicate IS_STANDALONE;
   Predicate HAS_INVENTORY;
   Predicate CAN_AI_TARGET;
   Predicate CAN_HOSTILE_AI_TARGET;

   public static Predicate withinRange(double var0, double var2, double var4, double var6) {
      double var8 = var6 * var6;
      return var8x -> var8x != null && var8x.getDistanceSq(var0, var2, var4) <= var8;
   }

   public static Predicate pushableBy(ЪЮ var0) {
      ъА var1 = var0.getTeam();
      ъА$西 var2 = var1 == null ? ъА$西.ALWAYS : var1.getCollisionRule();
      return (Predicate)(var2 == ъА$西.NEVER
         ? Predicates.alwaysFalse()
         : NOT_SPECTATING.and(
            var3 -> {
               if (!var3.canBePushed()) {
                  return false;
               } else if (!var0.world.isRemote || var3 instanceof М3 && ((М3)var3).isUser()) {
                  ъА var4 = var3.getTeam();
                  ъА$西 var5 = var4 == null ? ъА$西.ALWAYS : var4.getCollisionRule();
                  if (var5 == ъА$西.NEVER) {
                     return false;
                  } else {
                     boolean var6 = var1 != null && var1.isSameTeam(var4);
                     return (var2 == ъА$西.PUSH_OWN_TEAM || var5 == ъА$西.PUSH_OWN_TEAM) && var6
                        ? false
                        : var2 != ъА$西.PUSH_OTHER_TEAMS && var5 != ъА$西.PUSH_OTHER_TEAMS || var6;
                  }
               } else {
                  return false;
               }
            }
         ));
   }

   public static void ГК() {
      IS_ALIVE = ЪЮ::isAlive;
      IS_LIVING_ALIVE = ск::isAlive;
      IS_STANDALONE = var0 -> var0.isAlive() && !var0.isBeingRidden() && !var0.isPassenger();
      HAS_INVENTORY = var0 -> var0 instanceof ЬЕ && var0.isAlive();
      CAN_AI_TARGET = var0 -> !(var0 instanceof М3) || !var0.isSpectator() && !((М3)var0).isCreative();
      CAN_HOSTILE_AI_TARGET = var0 -> !(var0 instanceof М3) || !var0.isSpectator() && !((М3)var0).isCreative() && var0.world.getDifficulty() != яl.PEACEFUL;
      NOT_SPECTATING = var0 -> !var0.isSpectator();
   }

   public static Predicate notRiding(ЪЮ var0) {
      return var1 -> {
         while (var1.isPassenger()) {
            var1 = var1.getRidingEntity();
            if (var1 == var0) {
               return false;
            }
         }

         return true;
      };
   }
}
