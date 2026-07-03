package catlavan.module.combat;

import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Rotation;
import catlavan.util.RotationHelper;
import java.util.concurrent.ThreadLocalRandom;
import sg.Ды;
import sg.УХ;
import sg.ЪЮ;
import sg.ск;
import sg.эл;
import sg.西ж;

public final class AimRotationUtil implements McContextHolder {
   String utilClassName;
   static 西ж mc;
   static double CLAMP_MIN_Y = 0.15;
   static double CLOSE_RANGE_THRESHOLD_SQ = 1.0E-6;
   static double YAW_OFFSET = 90.0;
   static float RANDOM_SPREAD = 3.0F;
   static double OSCILLATION_PERIOD = 60.0;
   float SPREAD_MIN_1;
   float SPREAD_MAX_1;
   float SPREAD_MIN_2;
   float SPREAD_MAX_2;
   static float VISIBLE_SPREAD_MIN_1 = 155.0F;
   static float VISIBLE_SPREAD_MAX_1 = 180.0F;
   static float VISIBLE_SPREAD_MIN_2 = 155.0F;
   static float VISIBLE_SPREAD_MAX_2 = 180.0F;

   public static float method4507(ск var0) {
      Ды var1 = getDirectionToEntity(var0);
      return (float)(-Math.toDegrees(Math.atan2(var1.y, Math.hypot(var1.x, var1.z))));
   }

   private AimRotationUtil() {
      throw new UnsupportedOperationException(utilClassName);
   }

   private static Ды getDirectionToEntity(ск var0) {
      Ды var1 = mc.player.getEyePosition(mc.getRenderPartialTicks());
      double var2 = УХ.clamp(mc.player.getPosYEye() - var0.getPosY(), CLAMP_MIN_Y, (double)var0.getEyeHeight());
      Ды var4 = var0.getPositionVec().add(0.0, var2, 0.0);
      Ды var5 = var4.subtract(var1);
      if (var5.lengthSquared() < CLOSE_RANGE_THRESHOLD_SQ) {
         Ды var6 = clampToBoundingBox(var1, var0);
         var5 = var6.subtract(var1);
      }

      return var5;
   }

   public static Ды clampToAABB(Ды var0, эл var1) {
      double var2 = УХ.clamp(var0.getX(), var1.minX, var1.maxX);
      double var4 = УХ.clamp(var0.getY(), var1.minY, var1.maxY);
      double var6 = УХ.clamp(var0.getZ(), var1.minZ, var1.maxZ);
      return new Ды(var2, var4, var6);
   }

   public static Ды getDirectionToAABB(ЪЮ var0) {
      Ды var1 = mc.player.getEyePosition(mc.getRenderPartialTicks());
      Ды var2 = clampToBoundingBox(var1, var0);
      return var2.subtract(var1);
   }

   public static Ды clampToBoundingBox(Ды var0, ЪЮ var1) {
      return clampToAABB(var0, var1.getBoundingBox());
   }

   public static float getYawToEntity(ск var0) {
      Ды var1 = getDirectionToEntity(var0);
      return (float)УХ.wrapDegrees(Math.toDegrees(Math.atan2(var1.z, var1.x)) - YAW_OFFSET);
   }

   public static void aimAtEntity(ск var0) {
      if (var0 != null) {
         float var1 = getYawToEntity(var0);
         float var2 = method4507(var0);
         float var3 = MathUtil.method1659(0.0F, RANDOM_SPREAD);
         float var4 = MathUtil.method1659(0.0F, 2.0F);
         float var5 = MathUtil.method1659(-var3, var3);
         float var6 = MathUtil.method1659(-var4, var4);
         boolean var7 = !mc.player.canEntityBeSeen(var0) && !mc.player.isElytraFlying();
         float var8 = (float)Math.ceil((double)ThreadLocalRandom.current().nextInt(-17, 6) * Math.cos((double)System.currentTimeMillis() / OSCILLATION_PERIOD));
         if (var7) {
            RotationHelper.aimAtSimple(
               new Rotation(var1 + var8, var2), MathUtil.method1659(SPREAD_MIN_1, SPREAD_MAX_1), MathUtil.method1659(SPREAD_MIN_2, SPREAD_MAX_2), 1, 6
            );
         } else {
            RotationHelper.aimAtSimple(
               new Rotation(var1 + var5, var2 + var6),
               MathUtil.method1659(VISIBLE_SPREAD_MIN_1, VISIBLE_SPREAD_MAX_1),
               MathUtil.method1659(VISIBLE_SPREAD_MIN_2, VISIBLE_SPREAD_MAX_2),
               1,
               6
            );
         }
      }
   }
}
