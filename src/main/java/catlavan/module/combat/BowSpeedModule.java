package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.жм;
import sg.ф;
import sg.щ8;
import sg.ъй;
import sg.西ж;

public class BowSpeedModule extends Module implements McContextHolder {
   static 西ж mc;
   FloatSliderSetting speedSetting;
   static String settingNameRu = "Скорость";
   static float settingMin = 3.0F;
   static float settingStep = 0.05F;
   static String settingNameEn = "Speed";

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         жм var2 = (жм)var1;
         if (mc.player.inventory.getCurrentItem().getItem() instanceof щ8
            && mc.player.isHandActive()
            && (float)mc.player.getItemInUseMaxCount() > this.speedSetting.get().floatValue()) {
            mc.playerController.onStoppedUsingItem(mc.player);
            mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
         }
      }
   }

   public BowSpeedModule() {
      this.speedSetting = new FloatSliderSetting(settingNameRu, 2.0F, 2.0F, settingMin, settingStep, settingNameEn);
      this.addSettings(new AbstractModuleSetting[]{this.speedSetting});
   }
}
