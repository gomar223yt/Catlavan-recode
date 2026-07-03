package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.М3;
import sg.ЪЮ;
import sg.жм;
import sg.эл;
import sg.西ж;

public class HitboxExpandModule extends Module implements McContextHolder {
   static 西ж mc;
   FloatSliderSetting sizeSlider;
   static float EXPAND_MULTIPLIER = 2.5F;
   static String SETTING_NAME_RU = "Размер";
   static float DEFAULT_MIN = 0.15F;
   static float DEFAULT_VALUE = 0.15F;
   static float DEFAULT_STEP = 0.05F;
   static String SETTING_NAME_EN = "Size";

   private эл createExpandedBox(ЪЮ var1, float var2) {
      double var3 = var1.getPosX() - (double)var2;
      double var5 = var1.getBoundingBox().minY;
      double var7 = var1.getPosZ() - (double)var2;
      double var9 = var1.getPosX() + (double)var2;
      double var11 = var1.getBoundingBox().maxY;
      double var13 = var1.getPosZ() + (double)var2;
      return new эл(var3, var5, var7, var9, var11, var13);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (mc.player == null) {
            return;
         }

         float var2 = this.sizeSlider.get().floatValue() * EXPAND_MULTIPLIER;

         for (М3 var4 : mc.world.getPlayers()) {
            if (!this.shouldSkipPlayer(var4)) {
               var4.setBoundingBox(this.createExpandedBox(var4, var2));
            }
         }
      }
   }

   public HitboxExpandModule() {
      this.sizeSlider = new FloatSliderSetting(SETTING_NAME_RU, DEFAULT_MIN, DEFAULT_VALUE, 1.0F, DEFAULT_STEP, SETTING_NAME_EN);
      this.addSettings(new AbstractModuleSetting[]{this.sizeSlider});
   }

   private boolean shouldSkipPlayer(М3 var1) {
      return var1 == mc.player || !var1.isAlive();
   }
}
