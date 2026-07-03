package catlavan.util;

import catlavan.render.GlStateManager;
import catlavan.render.MatrixStack;
import sg.УХ;
import sg.西ж;

public class AnimationUtil implements McContextHolder {
   static 西ж minecraft;
   double scaleX;
   double scaleY;
   double originX;
   double originY;
   static double SCALE_X2 = 2.0;
   static double SCALE_Y2 = 2.0;
   static double ORIGIN_X2 = 2.0;
   static double ORIGIN_Y2 = 2.0;

   public static double lerpDouble(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * УХ.clamp(getDeltaTime() * var4, 0.0, 1.0);
   }

   public static double getDeltaTime() {
      return 西ж.debugFPS > 0 ? 1.0 / (double)西ж.debugFPS : 1.0;
   }

   public static float lerpFloat(float var0, float var1, float var2) {
      return (1.0F - УХ.clamp((float)(getDeltaTime() * (double)var2), 0.0F, 1.0F)) * var0 + УХ.clamp((float)(getDeltaTime() * (double)var2), 0.0F, 1.0F) * var1;
   }

   public static float lerpFloatAlt(float var0, float var1, float var2) {
      return (float)((double)var0 + (double)(var1 - var0) * УХ.clamp(getDeltaTime() * (double)var2, 0.0, 1.0));
   }

   public static void scaleAround(double var0, double var2, double var4) {
      GlStateManager.translated(var0, var2, 0.0);
      GlStateManager.scaled(var4, var4, var4);
      GlStateManager.translated(-var0, -var2, 0.0);
   }

   public static void scaleAroundOffset(double var0, double var2, float var4, float var5, double var6) {
      GlStateManager.translated((double)var4 + var0 / scaleX, (double)var5 + var2 / scaleY, 0.0);
      GlStateManager.scaled(var6, var6, var6);
      GlStateManager.translated(-((double)var4 + var0 / originX), -((double)var5 + var2 / originY), 0.0);
   }

   public static void scaleMatrixAroundOffset(MatrixStack var0, double var1, double var3, float var5, float var6, double var7) {
      var0.translate((double)var5 + var1 / SCALE_X2, (double)var6 + var3 / SCALE_Y2, 0.0);
      var0.scale((float)var7, (float)var7, (float)var7);
      var0.translate(-((double)var5 + var1 / ORIGIN_X2), -((double)var6 + var3 / ORIGIN_Y2), 0.0);
   }
}
