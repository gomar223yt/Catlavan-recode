package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.жм;
import sg.西ж;

public class AutoClickerModule extends Module implements McContextHolder {
   Timer clickTimer = new Timer();
   FloatSliderSetting delayMsSetting;
   static 西ж mc;
   static String SETTING_NAME = "Кликать раз в MS";
   static float SETTING_DEFAULT = 100.0F;
   static float SETTING_MIN = 50.0F;
   static float SETTING_MAX = 1000.0F;
   static float SETTING_STEP = 50.0F;
   static String SETTING_DISPLAY = "Click in MS";

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && this.clickTimer.hasElapsed((long)this.delayMsSetting.get().intValue()) && !mc.player.isHandActive()) {
         mc.clickMouse();
         this.clickTimer.reset();
      }
   }

   public AutoClickerModule() {
      this.delayMsSetting = new FloatSliderSetting(SETTING_NAME, SETTING_DEFAULT, SETTING_MIN, SETTING_MAX, SETTING_STEP, SETTING_DISPLAY);
      this.addSettings(new AbstractModuleSetting[]{this.delayMsSetting});
   }
}
