package sg;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface ыД {
   default М3 getClosestPlayer(бе var1, ск var2) {
      return (М3)this.getClosestEntity(this.getPlayers(), var1, var2, var2.getPosX(), var2.getPosY(), var2.getPosZ());
   }

   List getEntitiesWithinAABB(Class var1, эл var2, Predicate var3);

   List getPlayers();

   default М3 getClosestPlayer(double var1, double var3, double var5, double var7, Predicate var9) {
      double var10 = -1.0;
      М3 var12 = null;

      for (М3 var14 : this.getPlayers()) {
         if (var9 == null || var9.test(var14)) {
            double var15 = var14.getDistanceSq(var1, var3, var5);
            if ((var7 < 0.0 || var15 < var7 * var7) && (var10 == -1.0 || var15 < var10)) {
               var10 = var15;
               var12 = var14;
            }
         }
      }

      return var12;
   }

   default List getLoadedEntitiesWithinAABB(Class var1, эл var2) {
      return this.getLoadedEntitiesWithinAABB(var1, var2, 诶А.NOT_SPECTATING);
   }

   default Stream func_230318_c_(ЪЮ var1, эл var2, Predicate var3) {
      if (var2.getAverageEdgeLength() < 1.0E-7) {
         return Stream.empty();
      } else {
         эл var4 = var2.grow(1.0E-7);
         return this.getEntitiesInAABBexcluding(var1, var4, var3.and(var2x -> {
            if (var2x.getBoundingBox().intersects(var4)) {
               if (var1 == null) {
                  if (var2x.func_241845_aY()) {
                     return true;
                  }
               } else if (var1.canCollide(var2x)) {
                  return true;
               }
            }

            return false;
         })).stream().map(ЪЮ::getBoundingBox).map(OЯ::create);
      }
   }

   default List getLoadedEntitiesWithinAABB(Class var1, эл var2, Predicate var3) {
      return this.getEntitiesWithinAABB(var1, var2, var3);
   }

   default List getTargettableEntitiesWithinAABB(Class var1, бе var2, ск var3, эл var4) {
      List var5 = this.getEntitiesWithinAABB(var1, var4, (Predicate)null);
      ArrayList var6 = Lists.newArrayList();

      for (ск var8 : var5) {
         if (var2.canTarget(var3, var8)) {
            var6.add(var8);
         }
      }

      return var6;
   }

   default М3 getClosestPlayer(бе var1, double var2, double var4, double var6) {
      return (М3)this.getClosestEntity(this.getPlayers(), var1, (ск)null, var2, var4, var6);
   }

   default boolean checkNoEntityCollision(ЪЮ var1, 9Ы var2) {
      if (var2.isEmpty()) {
         return true;
      } else {
         for (ЪЮ var4 : this.getEntitiesWithinAABBExcludingEntity(var1, var2.getBoundingBox())) {
            if (!var4.removed
               && var4.preventEntitySpawning
               && (var1 == null || !var4.isRidingSameEntity(var1))
               && OЯ.compare(var2, OЯ.create(var4.getBoundingBox()), 弟3.AND)) {
               return false;
            }
         }

         return true;
      }
   }

   default boolean isPlayerWithin(double var1, double var3, double var5, double var7) {
      for (М3 var10 : this.getPlayers()) {
         if (诶А.NOT_SPECTATING.test(var10) && 诶А.IS_LIVING_ALIVE.test(var10)) {
            double var11 = var10.getDistanceSq(var1, var3, var5);
            if (var7 < 0.0 || var11 < var7 * var7) {
               return true;
            }
         }
      }

      return false;
   }

   default List getTargettablePlayersWithinAABB(бе var1, ск var2, эл var3) {
      ArrayList var4 = Lists.newArrayList();

      for (М3 var6 : this.getPlayers()) {
         if (var3.contains(var6.getPosX(), var6.getPosY(), var6.getPosZ()) && var1.canTarget(var2, var6)) {
            var4.add(var6);
         }
      }

      return var4;
   }

   default List getEntitiesWithinAABB(Class var1, эл var2) {
      return this.getEntitiesWithinAABB(var1, var2, 诶А.NOT_SPECTATING);
   }

   default М3 getClosestPlayer(ЪЮ var1, double var2) {
      return this.getClosestPlayer(var1.getPosX(), var1.getPosY(), var1.getPosZ(), var2, false);
   }

   default ск getClosestEntity(List var1, бе var2, ск var3, double var4, double var6, double var8) {
      double var10 = -1.0;
      ск var12 = null;

      for (ск var14 : var1) {
         if (var2.canTarget(var3, var14)) {
            double var15 = var14.getDistanceSq(var4, var6, var8);
            if (var10 == -1.0 || var15 < var10) {
               var10 = var15;
               var12 = var14;
            }
         }
      }

      return var12;
   }

   default List getEntitiesWithinAABBExcludingEntity(ЪЮ var1, эл var2) {
      return this.getEntitiesInAABBexcluding(var1, var2, 诶А.NOT_SPECTATING);
   }

   default ск getClosestEntityWithinAABB(Class var1, бе var2, ск var3, double var4, double var6, double var8, эл var10) {
      return this.getClosestEntity(this.getEntitiesWithinAABB(var1, var10, (Predicate)null), var2, var3, var4, var6, var8);
   }

   default ск func_225318_b(Class var1, бе var2, ск var3, double var4, double var6, double var8, эл var10) {
      return this.getClosestEntity(this.getLoadedEntitiesWithinAABB(var1, var10, (Predicate)null), var2, var3, var4, var6, var8);
   }

   default М3 getPlayerByUuid(UUID var1) {
      for (int var2 = 0; var2 < this.getPlayers().size(); var2++) {
         М3 var3 = (М3)this.getPlayers().get(var2);
         if (var1.equals(var3.getUniqueID())) {
            return var3;
         }
      }

      return null;
   }

   default М3 getClosestPlayer(бе var1, ск var2, double var3, double var5, double var7) {
      return (М3)this.getClosestEntity(this.getPlayers(), var1, var2, var3, var5, var7);
   }

   List getEntitiesInAABBexcluding(ЪЮ var1, эл var2, Predicate var3);

   default М3 getClosestPlayer(double var1, double var3, double var5, double var7, boolean var9) {
      Predicate var10 = var9 ? 诶А.CAN_AI_TARGET : 诶А.NOT_SPECTATING;
      return this.getClosestPlayer(var1, var3, var5, var7, var10);
   }
}
