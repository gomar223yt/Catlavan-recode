package catlavan.util;

import catlavan.render.RenderSystem;
import org.joml.Vector2f;
import sg.бп;
import sg.西ж;

public final class GuiScaleUtil implements McContextHolder {
   static 西ж mc;
   double defaultScaleX;
   double defaultScaleY;
   float zLevelPos;
   String utilityClassError;
   double defaultScaleDivisor;
   static double zNear = 1000.0;
   static double zFar = 3000.0;
   static float zLevelNeg = -2000.0F;

   public static Vector2f scaleToGui(float var0, float var1) {
      return new Vector2f(
         (float)((double)var0 * mc.getMainWindow().getGuiScaleFactor() / defaultScaleX),
         (float)((double)var1 * mc.getMainWindow().getGuiScaleFactor() / defaultScaleY)
      );
   }

   public static void setupProjection() {
      RenderSystem.translate3f(0.0F, 0.0F, zLevelPos);
      RenderSystem.bindFramebuffer(5889);
      RenderSystem.enableDepthTest();
      RenderSystem.bindFramebuffer(5888);
      RenderSystem.enableDepthTest();
   }

   private GuiScaleUtil() {
      throw new UnsupportedOperationException(utilityClassError);
   }

   public static float scaleCoord(float var0, float var1) {
      return (float)((double)var0 * mc.getMainWindow().getGuiScaleFactor() / (double)var1);
   }

   public static float scaleX(float var0) {
      return (float)((double)var0 * mc.getMainWindow().getGuiScaleFactor() / defaultScaleDivisor);
   }

   public static void setGuiScale(float var0) {
      applyGuiScale(var0);
   }

   public static void applyGuiScale(float var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      mc.getMainWindow().setGuiScale((double)var0);
      RenderSystem.depthFunc(256, 西ж.IS_RUNNING_ON_MAC);
      RenderSystem.bindFramebuffer(5889);
      RenderSystem.enableDepthTest();
      RenderSystem.viewport(0.0, (double)mc.getMainWindow().getScaledWidth(), (double)mc.getMainWindow().getScaledHeight(), 0.0, zNear, zFar);
      RenderSystem.bindFramebuffer(5888);
      RenderSystem.enableDepthTest();
      RenderSystem.translate3f(0.0F, 0.0F, zLevelNeg);
      бп.setupGui3DDiffuseLighting();
   }

   public static void restoreDefaultGuiScale() {
      int var0 = mc.getMainWindow().calcGuiScale(mc.gameSettings.guiScale, mc.getForceUnicodeFont());
      applyGuiScale((float)var0);
   }

   public static void setScale2() {
      applyGuiScale(2.0F);
   }

   public static Vector2f scaleToGuiWithDivisor(float var0, float var1, float var2) {
      return new Vector2f(
         (float)((double)var0 * mc.getMainWindow().getGuiScaleFactor() / (double)var2),
         (float)((double)var1 * mc.getMainWindow().getGuiScaleFactor() / (double)var2)
      );
   }

   public static void restoreGuiScale() {
      restoreDefaultGuiScale();
   }

   static {
      еЗ = 0;
   }
}
