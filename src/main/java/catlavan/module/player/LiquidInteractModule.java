package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.жм;
import sg.西ж;

public class LiquidInteractModule extends Module implements McContextHolder {
   static String SELECTION_MODE_RU = "Выбор режимов";
   static String SELECTION_MODE_EN = "Selection mode";
   static String OPTION_JUMPS_RU;
   static String OPTION_JUMPS_EN = "Jumps";
   static String OPTION_PLACE_RU;
   static String OPTION_PLACE_EN = "Place";
   MultiBoxSetting modeSelector;
   Timer jumpHelper;
   static 西ж minecraft;

   public LiquidInteractModule() {
      this.modeSelector = new MultiBoxSetting(
         SELECTION_MODE_RU,
         SELECTION_MODE_EN,
         new BooleanSetting(OPTION_JUMPS_RU, true, OPTION_JUMPS_EN),
         new BooleanSetting(OPTION_PLACE_RU, true, OPTION_PLACE_EN)
      );
      this.jumpHelper = new Timer();
      this.addSettings(new AbstractModuleSetting[]{this.modeSelector});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (this.modeSelector.isCheckedByIndex(0)) {
            minecraft.player.jumpTicks = 0;
         }

         if (this.modeSelector.isCheckedByIndex(1)) {
            minecraft.rightClickDelayTimer = 0;
         }
      }
   }
}
