package sg;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Ьи implements Function {
   public static void spawnItemNearEntity(ск var0, мЕ var1, Ды var2) {
      double var3 = var0.getPosYEye() - 0.3F;
      нр var5 = new нр(var0.world, var0.getPosX(), var3, var0.getPosZ(), var1);
      float var6 = 0.3F;
      Ды var7 = var2.subtract(var0.getPositionVec());
      var7 = var7.normalize().scale(0.3F);
      var5.setMotion(var7);
      var5.setDefaultPickupDelay();
      var0.world.addEntity(var5);
   }

   public static Гд getClosestVillageSection(Oм var0, Гд var1, int var2) {
      int var3 = var0.sectionsToVillage(var1);
      return Гд.getAllInBox(var1, var2)
         .filter(var2x -> var0.sectionsToVillage(var2x) < var3)
         .min(Comparator.comparingInt(var0::sectionsToVillage))
         .orElse(var1);
   }

   public static Optional getTargetFromMemory(ск var0, кы var1) {
      Optional var2 = var0.getBrain().getMemory(var1);
      return var2.map(var1x -> (ск)((Oм)var0.world).getEntityByUuid(var1x));
   }

   public static void setTargetPosition(ск var0, цМ var1, float var2, int var3) {
      lИ var4 = new lИ(new Вл(var1), var2, var3);
      var0.getBrain().setMemory(кы.LOOK_TARGET, new Вл(var1));
      var0.getBrain().setMemory(кы.WALK_TARGET, var4);
   }

   private static void lookAtEachOther(ск var0, ск var1) {
      lookAt(var0, var1);
      lookAt(var1, var0);
   }

   public static void lookApproachEachOther(ск var0, ск var1, float var2) {
      lookAtEachOther(var0, var1);
      approachEachOther(var0, var1, var2);
   }

   public static boolean isTargetWithinDistance(ск var0, ск var1, double var2) {
      Optional var4 = var0.getBrain().getMemory(кы.ATTACK_TARGET);
      if (!var4.isPresent()) {
         return false;
      } else {
         double var5 = var0.getDistanceSq(((ск)var4.get()).getPositionVec());
         double var7 = var0.getDistanceSq(var1.getPositionVec());
         return var7 > var5 + var2 * var2;
      }
   }

   public static boolean canFireAtTarget(0Ф var0, ск var1, int var2) {
      ф9 var3 = var0.getHeldItemMainhand().getItem();
      if (var3 instanceof Ъф && var0.func_230280_a_((Ъф)var3)) {
         int var4 = ((Ъф)var3).func_230305_d_() - var2;
         return var0.isEntityInRange(var1, (double)var4);
      } else {
         return canAttackTarget(var0, var1);
      }
   }

   public static boolean canSee(ЭО var0, ск var1) {
      return var0.getMemory(кы.VISIBLE_MOBS).filter(var1x -> var1x.contains(var1)).isPresent();
   }

   private static boolean canSeeEntity(ЭО var0, кы var1, Predicate var2) {
      return var0.getMemory(var1).filter(var2).filter(ск::isAlive).filter(var1x -> canSee(var0, var1x)).isPresent();
   }

   public static ск getNearestEntity(ск var0, Optional var1, ск var2) {
      return !var1.isPresent() ? var2 : getNearestEntity(var0, (ск)var1.get(), var2);
   }

   public static void lookAt(ск var0, ск var1) {
      var0.getBrain().setMemory(кы.LOOK_TARGET, new 90(var1, true));
   }

   public static boolean isMobVisible(ск var0, ск var1) {
      ЭО var2 = var0.getBrain();
      return !var2.hasMemory(кы.VISIBLE_MOBS) ? false : ((List)var2.getMemory(кы.VISIBLE_MOBS).get()).contains(var1);
   }

   public static ск getNearestEntity(ск var0, ск var1, ск var2) {
      Ды var3 = var1.getPositionVec();
      Ды var4 = var2.getPositionVec();
      return var0.getDistanceSq(var3) < var0.getDistanceSq(var4) ? var1 : var2;
   }

   public static boolean isCorrectVisibleType(ЭО var0, кы var1, 1Х var2) {
      return canSeeEntity(var0, var1, var1x -> var1x.getType() == var2);
   }

   public static Stream getNearbyVillagers(йИ var0, Predicate var1) {
      return var0.getBrain()
         .getMemory(кы.MOBS)
         .map(var2 -> var2.stream().filter(var1xx -> var1xx instanceof йИ && var1xx != var0).map(var0xx -> (йИ)var0xx).filter(ск::isAlive).filter(var1))
         .orElseGet(Stream::empty);
   }

   public static boolean canAttackTarget(ск var0, ск var1) {
      double var2 = var0.getDistanceSq(var1.getPosX(), var1.getPosY(), var1.getPosZ());
      double var4 = (double)(var0.getWidth() * 2.0F * var0.getWidth() * 2.0F + var1.getWidth());
      return var2 <= var4;
   }

   public static void setTargetEntity(ск var0, ЪЮ var1, float var2, int var3) {
      lИ var4 = new lИ(new 90(var1, false), var2, var3);
      var0.getBrain().setMemory(кы.LOOK_TARGET, new 90(var1, true));
      var0.getBrain().setMemory(кы.WALK_TARGET, var4);
   }

   private static void approachEachOther(ск var0, ск var1, float var2) {
      byte var3 = 2;
      setTargetEntity(var0, var1, var2, 2);
      setTargetEntity(var1, var0, var2, 2);
   }
}
