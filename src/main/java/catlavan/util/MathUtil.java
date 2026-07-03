package catlavan.util;

import catlavan.render.RenderSystem;
import java.math.BigDecimal;
import java.math.RoundingMode;
import sg.Ды;
import sg.УХ;
import sg.ЪЮ;
import sg.пЪ;
import sg.цМ;
import sg.衣х;
import sg.西ж;

public class MathUtil implements McContextHolder {
   static 西ж mc;
   double SCALE_FACTOR_X;
   double SCALE_FACTOR_Y;
   float YAW_OFFSET;
   double GUI_SCALE_DIVISOR;
   double SPEED_TICKS_PER_SECOND;
   double ENTITY_HEIGHT_RATIO;
   double RAD_TO_DEG_YAW;
   double PI_YAW;
   double YAW_SUBTRACT;
   double RAD_TO_DEG_PITCH;
   double PI_PITCH;
   float PITCH_OFFSET;

   public static double getDeltaTime() {
      return 西ж.debugFPS > 0 ? 1.0 / (double)西ж.debugFPS : 1.0;
   }

   public static float method6779(float var0) {
      пЪ var1 = mc.getMainWindow();
      return (float)((double)var0 * var1.getGuiScaleFactor() / SCALE_FACTOR_X);
   }

   public static float centerOffset(float var0, float var1) {
      return var0 - var1 / 2.0F;
   }

   public static double scaleToScreen(double var0) {
      пЪ var2 = mc.getMainWindow();
      return var0 * var2.getGuiScaleFactor() / SCALE_FACTOR_Y;
   }

   public static float subtract(float var0, float var1) {
      return var0 - var1;
   }

   public static float method1659(float var0, float var1) {
      return (float)(Math.random() * (double)(var1 - var0) + (double)var0);
   }

   public static float lerp(float var0, float var1, float var2) {
      return (1.0F - УХ.clamp((float)(getDeltaTime() * (double)var2), 0.0F, 1.0F)) * var0 + УХ.clamp((float)(getDeltaTime() * (double)var2), 0.0F, 1.0F) * var1;
   }

   public static 衣х getAnglesFromEntity(ЪЮ var0) {
      Ды var1 = var0.getPositionVec().subtract(西ж.getInstance().player.getPositionVec());
      double var2 = Math.hypot(var1.x, var1.z);
      return new 衣х((float)Math.toDegrees(Math.atan2(var1.z, var1.x)) - YAW_OFFSET, (float)(-Math.toDegrees(Math.atan2(var1.y, var2))));
   }

   public static int scaleInt(int var0) {
      пЪ var1 = mc.getMainWindow();
      return (int)((double)var0 * var1.getGuiScaleFactor() / GUI_SCALE_DIVISOR);
   }

   public static BigDecimal roundToDecimal(float var0, int var1) {
      BigDecimal var2 = new BigDecimal(Float.toString(var0));
      return var2.setScale(var1, RoundingMode.HALF_UP);
   }

   public static Ды getInterpolatedPos(ЪЮ var0, float var1) {
      double var2 = Ды.lerp(var0.lastTickPosX, var0.getPosX(), (double)var1);
      double var4 = Ды.lerp(var0.lastTickPosY, var0.getPosY(), (double)var1);
      double var6 = Ды.lerp(var0.lastTickPosZ, var0.getPosZ(), (double)var1);
      return new Ды(var2, var4, var6);
   }

   public static void matrixScaleAround(float var0, float var1, float var2, float var3, float var4, Runnable var5) {
      RenderSystem.disableDepthMask();
      RenderSystem.translate3f(var0, var1, 0.0F);
      RenderSystem.scale3f(var2, var3, var4);
      RenderSystem.translate3f(-var0, -var1, 0.0F);
      var5.run();
      RenderSystem.disablePolygonOffset();
   }

   public static double lerp3(double var0, double var2, double var4) {
      return var2 + (var0 - var2) * var4;
   }

   public static 衣х getAnglesFromVec(Ды var0) {
      return getAnglesBetweenVecs(mc.player.getPositionVec().add(0.0, (double)mc.player.getEyeHeight(), 0.0), var0);
   }

   public static 衣х getAnglesFromBlockPos(цМ var0) {
      return getAnglesFromVecAbs(Ды.copyCentered(var0));
   }

   public static double getEntitySpeed(ЪЮ var0) {
      double var1 = var0.getPosX() - var0.prevPosX;
      double var3 = var0.getPosY() - var0.prevPosY;
      double var5 = var0.getPosZ() - var0.prevPosZ;
      double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
      return var7 * SPEED_TICKS_PER_SECOND;
   }

   public static 衣х getAnglesFromEntityAim(ЪЮ var0) {
      return getAnglesFromVec(
         var0.getPositionVec()
            .add(
               0.0,
               Math.max(
                  0.0,
                  Math.min(
                     mc.player.getPosY() - var0.getPosY() + (double)mc.player.getEyeHeight(),
                     (var0.getBoundingBox().maxY - var0.getBoundingBox().minY) * ENTITY_HEIGHT_RATIO
                  )
               ),
               0.0
            )
      );
   }

   public static float centerX(float var0, float var1) {
      return var0 - var1 / 2.0F;
   }

   public static 衣х getAnglesBetweenVecs(Ды var0, Ды var1) {
      Ды var2 = var1.subtract(var0);
      float var3 = УХ.sqrt((float)(var2.x * var2.x + var2.z * var2.z));
      float var4 = (float)(УХ.atan2(var2.z, var2.x) * RAD_TO_DEG_YAW / PI_YAW - YAW_SUBTRACT);
      float var5 = (float)(-(УХ.atan2(var2.y, (double)var3) * RAD_TO_DEG_PITCH / PI_PITCH));
      return new 衣х(var4, var5);
   }

   public static void matrixScaleAroundUniform(float var0, float var1, float var2, Runnable var3) {
      RenderSystem.disableDepthMask();
      RenderSystem.translate3f(var0, var1, 0.0F);
      RenderSystem.scale3f(var2, var2, 1.0F);
      RenderSystem.translate3f(-var0, -var1, 0.0F);
      var3.run();
      RenderSystem.disablePolygonOffset();
   }

   public static float clamp(float var0, float var1, float var2) {
      return Math.max(var0, Math.min(var1, var2));
   }

   public static 衣х getAnglesFromVecAbs(Ды var0) {
      Ды var1 = var0.subtract(西ж.getInstance().player.getPositionVec());
      double var2 = Math.hypot(var1.getX(), var1.getZ());
      return new 衣х((float)Math.toDegrees(Math.atan2(var1.getZ(), var1.getX())) - PITCH_OFFSET, (float)(-Math.toDegrees(Math.atan2(var1.getY(), var2))));
   }

   public static double roundToStep(double var0, double var2) {
      double var4 = (double)Math.round(var0 / var2) * var2;
      BigDecimal var6 = new BigDecimal(var4);
      var6 = var6.setScale(2, RoundingMode.HALF_UP);
      return var6.doubleValue();
   }
}
