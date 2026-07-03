package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.жм;

public class EatModule extends Module implements McContextHolder {
   static ModeSetting modeOption;
   static BooleanSetting withInventoryOption;
   static BooleanSetting bypassResetEatOption;
   static BooleanSetting withHotbarOption;
   static BooleanSetting withInvIfNotRunOption;
   static BooleanSetting customizeUnderRwOption;
   String bypassModeName;
   String bypassModeKey;
   String reallyWorldModeName;
   String customizeUnderRwName;
   String customizeUnderRwKey;
   String withInvName;
   String withInvKey;
   String withHotbarName;
   String withHotbarKey;
   String bypassResetEatName;
   String bypassResetEatKey;
   String withInvIfNotRunName;
   String withInvIfNotRunKey;
   String optionName3;
   String optionKey3;
   String optionName4;
   String optionKey4;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
      }
   }

   public EatModule() {
      this.addSettings(
         new AbstractModuleSetting[]{modeOption, withInventoryOption, bypassResetEatOption, withHotbarOption, withInvIfNotRunOption, customizeUnderRwOption}
      );
   }

   public static void init() {
      modeOption = new ModeSetting(bypassModeName, bypassModeKey, reallyWorldModeName, customizeUnderRwName, customizeUnderRwKey, withInvName, withInvKey);
      customizeUnderRwOption = new BooleanSetting(withHotbarName, true, withHotbarKey).setSupplier(() -> modeOption.getIndex() == 0);
      withInventoryOption = new BooleanSetting(bypassResetEatName, true, bypassResetEatKey)
         .setSupplier(() -> modeOption.getIndex() == 0 && !customizeUnderRwOption.getValue());
      withHotbarOption = new BooleanSetting(withInvIfNotRunName, true, withInvIfNotRunKey)
         .setSupplier(() -> modeOption.getIndex() == 0 && !customizeUnderRwOption.getValue());
      withInvIfNotRunOption = new BooleanSetting(optionName3, true, optionKey3)
         .setSupplier(() -> modeOption.getIndex() == 0 && !customizeUnderRwOption.getValue());
      bypassResetEatOption = new BooleanSetting(optionName4, false, optionKey4)
         .setSupplier(() -> modeOption.getIndex() == 0 && !customizeUnderRwOption.getValue());
   }

   @Override
   protected void onEnable() {
      this.setEnabled(false);
      super.onEnable();
   }
}
