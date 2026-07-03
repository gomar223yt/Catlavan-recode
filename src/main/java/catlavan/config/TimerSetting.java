package catlavan.config;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class TimerSetting extends Module implements McContextHolder {
   String displayName;
   float minValue;
   float maxValue;
   String suffix;
   static FloatSliderSetting SETTING_INSTANCE;

   @Override
   public void onEvent(Event var1) {
   }

   public static void initSetting() {
      SETTING_INSTANCE = new FloatSliderSetting(displayName, minValue, 0.0F, maxValue, 1.0F, suffix);
   }

   public TimerSetting() {
      this.addSettings(new AbstractModuleSetting[]{SETTING_INSTANCE});
   }
}
