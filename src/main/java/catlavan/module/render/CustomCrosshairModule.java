package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.render.RenderUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import sg.Ун;
import sg.пЪ;
import sg.西ж;

public class CustomCrosshairModule extends Module implements McContextHolder {
   static 西ж mc;
   static BooleanSetting centerDotOption;
   static FloatSliderSetting thicknessOption;
   static FloatSliderSetting lengthOption;
   static FloatSliderSetting distanceOption;
   static float ATTACK_ZOOM_FACTOR = 8.0F;
   static BooleanSetting zoomOnAttackOption;
   String thicknessName;
   float thicknessDefault;
   float thicknessMax;
   float thicknessStep;
   String thicknessDisplayName;
   String lengthName;
   float lengthDefault;
   float lengthStep;
   String lengthDisplayName;
   String distanceName;
   float distanceDefault;
   float distanceStep;
   String distanceDisplayName;
   String zoomOnAttackName;
   String zoomOnAttackDisplayName;
   String centerDotName;
   String centerDotDisplayName;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is2D()) {
            if (mc.gameSettings.getPointOfView() != Ун.FIRST_PERSON) {
               return;
            }

            пЪ var3 = mc.getMainWindow();
            float var4 = (float)var3.scaledWidth() / 2.0F;
            float var5 = (float)var3.scaledHeight() / 2.0F;
            float var6 = 1.0F - mc.player.getCooledAttackStrength(0.0F);
            if (!centerDotOption.getValue()) {
               var6 = 0.0F;
            }

            float var7 = thicknessOption.get().floatValue();
            float var8 = lengthOption.get().floatValue();
            float var9 = distanceOption.get().floatValue() + ATTACK_ZOOM_FACTOR * var6;
            int var10 = new Color(255, 255, 255, 255).getRGB();
            if (zoomOnAttackOption.getValue()) {
               RenderUtil.drawCircle(var4, var5, 2.0F, var10);
            }

            RenderUtil.drawSimpleRoundedRect(var4 - var7 / 2.0F, var5 - var9 - var8, var7, var8, 0.0F, var10);
            RenderUtil.drawSimpleRoundedRect(var4 - var7 / 2.0F, var5 + var9, var7, var8, 0.0F, var10);
            RenderUtil.drawSimpleRoundedRect(var4 - var9 - var8, var5 - var7 / 2.0F, var8, var7, 0.0F, var10);
            RenderUtil.drawSimpleRoundedRect(var4 + var9, var5 - var7 / 2.0F, var8, var7, 0.0F, var10);
         }
      }
   }

   public static void initOptions() {
      thicknessOption = new FloatSliderSetting(thicknessName, 1.0F, thicknessDefault, thicknessMax, thicknessStep, thicknessDisplayName);
      lengthOption = new FloatSliderSetting(lengthName, 1.0F, 1.0F, lengthDefault, lengthStep, lengthDisplayName);
      distanceOption = new FloatSliderSetting(distanceName, 1.0F, 1.0F, distanceDefault, distanceStep, distanceDisplayName);
      centerDotOption = new BooleanSetting(zoomOnAttackName, false, zoomOnAttackDisplayName);
      zoomOnAttackOption = new BooleanSetting(centerDotName, false, centerDotDisplayName);
   }

   public CustomCrosshairModule() {
      this.addSettings(new AbstractModuleSetting[]{centerDotOption, thicknessOption, lengthOption, distanceOption, zoomOnAttackOption});
   }
}
