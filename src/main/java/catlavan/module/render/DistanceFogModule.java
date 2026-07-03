package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.西ж;

public class DistanceFogModule extends Module implements McContextHolder {
   static FloatSliderSetting setting;
   static 西ж minecraft;
   String NAME_RU;
   float DEFAULT_START;
   float DEFAULT_END;
   float DEFAULT_DENSITY;
   String NAME_EN;

   public DistanceFogModule() {
      this.addSettings(new AbstractModuleSetting[]{setting});
   }

   @Override
   public void onEvent(Event var1) {
   }

   @Override
   public void onEnable() {
      super.onEnable();
      minecraft.gameSettings.ofFogType = 2;
   }

   public static void initSetting() {
      setting = new FloatSliderSetting(NAME_RU, DEFAULT_START, DEFAULT_END, 1.0F, DEFAULT_DENSITY, NAME_EN);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      minecraft.gameSettings.ofFogType = 0;
   }
}
