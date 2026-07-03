package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class AnimationsModule extends Module implements McContextHolder {
   MultiBoxSetting settingsGroup;
   static String labelAnimationsOn = "Анимации на";
   static String labelAnimationsOnEn = "Animations on";
   static String labelInventory;
   static String labelInventoryEn = "Inventory";
   static String labelTab;
   static String labelTabEn = "Tab";
   static String labelChat;
   static String labelChatEn = "Chat";
   static String labelCameraZoom;
   static String labelCameraZoomEn = "Camera zoom";
   static String labelRemoveBg = "Убирать фон инвентаря";
   static String labelRemoveBgEn = "Remove inventory background";
   BooleanSetting removeInventoryBgToggle;

   @Override
   public void onEvent(Event var1) {
   }

   public AnimationsModule() {
      this.settingsGroup = new MultiBoxSetting(
         labelAnimationsOn,
         labelAnimationsOnEn,
         new BooleanSetting(labelInventory, true, labelInventoryEn),
         new BooleanSetting(labelTab, true, labelTabEn),
         new BooleanSetting(labelChat, true, labelChatEn),
         new BooleanSetting(labelCameraZoom, true, labelCameraZoomEn)
      );
      this.removeInventoryBgToggle = new BooleanSetting(labelRemoveBg, false, labelRemoveBgEn);
      this.removeInventoryBgToggle.setSupplier(() -> this.settingsGroup.isCheckedByIndex(0));
      this.addSettings(new AbstractModuleSetting[]{this.settingsGroup, this.removeInventoryBgToggle});
   }
}
