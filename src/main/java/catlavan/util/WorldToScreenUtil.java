package catlavan.util;

import sg.0с;
import sg.Ды;
import sg.М3;
import sg.УХ;
import sg.ЪЮ;
import sg.ъO;
import sg.衣х;
import sg.西ж;

public class WorldToScreenUtil implements McContextHolder {
   static 西ж mc;
   static double FOV_DIVISOR = 2.0;
   float bobFreqX;
   float bobOffsetX;
   float bobScaleX;
   float bobFreqZ;
   float bobScaleZ;
   float bobFreqY;
   float bobScaleY;
   float bobFreqY2;

   public static 衣х worldToScreen(double var0, double var2, double var4) {
      if (mc.getRenderManager().info == null) {
         return null;
      } else {
         Ды var6 = mc.getRenderManager().info.getProjectedView();
         ъO var7 = mc.getRenderManager().getCameraOrientation().copy();
         var7.conjugate();
         0с var8 = new 0с((float)(var6.x - var0), (float)(var6.y - var2), (float)(var6.z - var4));
         var8.transform(var7);
         if (mc.gameSettings.viewBobbing) {
            ЪЮ var9 = mc.getRenderViewEntity();
            if (var9 instanceof М3) {
               М3 var10 = (М3)var9;
            }
         }

         double var11 = mc.gameRenderer.getFOVModifier(mc.getRenderManager().info, mc.getRenderPartialTicks(), true);
         return projectToScreen(var8, var11);
      }
   }

   private static 衣х projectToScreen(0с var0, double var1) {
      float var3 = (float)mc.getMainWindow().getScaledHeight() / 2.0F;
      float var4 = var3 / (var0.getZ() * (float)Math.tan(Math.toRadians(var1 / FOV_DIVISOR)));
      return var0.getZ() < 0.0F
         ? new 衣х(
            -var0.getX() * var4 + (float)mc.getMainWindow().getScaledWidth() / 2.0F, (float)mc.getMainWindow().getScaledHeight() / 2.0F - var0.getY() * var4
         )
         : null;
   }

   private static void applyViewBobbing(М3 var0, 0с var1) {
      float var2 = var0.distanceWalkedModified;
      float var3 = var2 - var0.prevDistanceWalkedModified;
      float var4 = -(var2 + var3 * mc.getRenderPartialTicks());
      float var5 = УХ.lerp(mc.getRenderPartialTicks(), var0.prevCameraYaw, var0.cameraYaw);
      ъO var6 = new ъO(0с.XP, Math.abs(УХ.cos(var4 * bobFreqX - bobOffsetX) * var5) * bobScaleX, true);
      var6.conjugate();
      var1.transform(var6);
      ъO var7 = new ъO(0с.ZP, УХ.sin(var4 * bobFreqZ) * var5 * bobScaleZ, true);
      var7.conjugate();
      var1.transform(var7);
      0с var8 = new 0с(УХ.sin(var4 * bobFreqY) * var5 * bobScaleY, -Math.abs(УХ.cos(var4 * bobFreqY2) * var5), 0.0F);
      var8.setY(-var8.getY());
      var1.add(var8);
   }
}
