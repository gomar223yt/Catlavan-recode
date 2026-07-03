package sg;

import java.util.Optional;
import java.util.function.Predicate;

public final class Хя implements Predicate {
   public static final void rotateTowardsMovement(ЪЮ var0, float var1) {
      Ды var2 = var0.getMotion();
      if (var2.lengthSquared() != 0.0) {
         float var3 = УХ.sqrt(ЪЮ.horizontalMag(var2));
         var0.rotationYaw = (float)(УХ.atan2(var2.z, var2.x) * 180.0F / (float)Math.PI) + 90.0F;
         var0.rotationPitch = (float)(УХ.atan2((double)var3, var2.y) * 180.0F / (float)Math.PI) - 90.0F;

         while (var0.rotationPitch - var0.prevRotationPitch < -180.0F) {
            var0.prevRotationPitch -= 360.0F;
         }

         while (var0.rotationPitch - var0.prevRotationPitch >= 180.0F) {
            var0.prevRotationPitch += 360.0F;
         }

         while (var0.rotationYaw - var0.prevRotationYaw < -180.0F) {
            var0.prevRotationYaw -= 360.0F;
         }

         while (var0.rotationYaw - var0.prevRotationYaw >= 180.0F) {
            var0.prevRotationYaw += 360.0F;
         }

         var0.rotationPitch = УХ.lerp(var1, var0.prevRotationPitch, var0.rotationPitch);
         var0.rotationYaw = УХ.lerp(var1, var0.prevRotationYaw, var0.rotationYaw);
      }
   }

   public static фУ func_234618_a_(ЪЮ var0, Predicate var1) {
      Ды var2 = var0.getMotion();
      Вг var3 = var0.world;
      Ды var4 = var0.getPositionVec();
      Ды var5 = var4.add(var2);
      Object var6 = var3.rayTraceBlocks(new жФ(var4, var5, Тк.COLLIDER, Л.NONE, var0));
      if (((фУ)var6).getType() != ч7.MISS) {
         var5 = ((фУ)var6).getHitVec();
      }

      пк var7 = rayTraceEntities(var3, var0, var4, var5, var0.getBoundingBox().expand(var0.getMotion()).grow(1.0), var1);
      if (var7 != null) {
         var6 = var7;
      }

      return (фУ)var6;
   }

   public static пк rayTraceEntities(Вг var0, ЪЮ var1, Ды var2, Ды var3, эл var4, Predicate var5) {
      double var6 = Double.MAX_VALUE;
      ЪЮ var8 = null;

      for (ЪЮ var10 : var0.getEntitiesInAABBexcluding(var1, var4, var5)) {
         эл var11 = var10.getBoundingBox().grow(0.3F);
         Optional var12 = var11.rayTrace(var2, var3);
         if (var12.isPresent()) {
            double var13 = var2.squareDistanceTo((Ды)var12.get());
            if (var13 < var6) {
               var8 = var10;
               var6 = var13;
            }
         }
      }

      return var8 == null ? null : new пк(var8);
   }

   public static ф getHandWith(ск var0, ф9 var1) {
      return var0.getHeldItemMainhand().getItem() == var1 ? ф.MAIN_HAND : ф.OFF_HAND;
   }

   public static жг fireArrow(ск var0, мЕ var1, float var2) {
      бЗ var3 = (бЗ)(var1.getItem() instanceof бЗ ? var1.getItem() : оТ.ARROW);
      жг var4 = var3.createArrow(var0.world, var1, var0);
      var4.setEnchantmentEffectsFromEntity(var0, var2);
      if (var1.getItem() == оТ.TIPPED_ARROW && var4 instanceof ЮБ) {
         ((ЮБ)var4).setPotionEffect(var1);
      }

      return var4;
   }

   public static пк rayTraceEntities(ЪЮ var0, Ды var1, Ды var2, эл var3, Predicate var4, double var5) {
      Вг var7 = var0.world;
      double var8 = var5;
      ЪЮ var10 = null;
      Ды var11 = null;

      for (ЪЮ var13 : var7.getEntitiesInAABBexcluding(var0, var3, var4)) {
         эл var14 = var13.getBoundingBox().grow((double)var13.getCollisionBorderSize());
         Optional var15 = var14.rayTrace(var1, var2);
         if (var14.contains(var1)) {
            if (var8 >= 0.0) {
               var10 = var13;
               var11 = var15.orElse(var1);
               var8 = 0.0;
            }
         } else if (var15.isPresent()) {
            Ды var16 = (Ды)var15.get();
            double var17 = var1.squareDistanceTo(var16);
            if (var17 < var8 || var8 == 0.0) {
               if (var13.getLowestRidingEntity() == var0.getLowestRidingEntity()) {
                  if (var8 == 0.0) {
                     var10 = var13;
                     var11 = var16;
                  }
               } else {
                  var10 = var13;
                  var11 = var16;
                  var8 = var17;
               }
            }
         }
      }

      return var10 == null ? null : new пк(var10, var11);
   }
}
