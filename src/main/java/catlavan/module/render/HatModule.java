package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class HatModule extends Module implements McContextHolder {
   String NAME_RU;
   String NAME_EN;
   String OPTION_ON_YOURSELF_RU;
   String OPTION_ON_YOURSELF_EN;
   String OPTION_FRIENDS_RU;
   String OPTION_FRIENDS_EN;
   String OPTION_PLAYERS_RU;
   String OPTION_PLAYERS_EN;
   static MultiBoxSetting toggleSetting;
   String OPTION_FRIEND_COLOR_RU;
   String OPTION_FRIEND_COLOR_EN;
   static BooleanSetting friendColorSetting;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
      }
   }

   public static void initSettings() {
      toggleSetting = new MultiBoxSetting(
         NAME_RU,
         NAME_EN,
         new BooleanSetting(OPTION_ON_YOURSELF_RU, true, OPTION_ON_YOURSELF_EN),
         new BooleanSetting(OPTION_FRIENDS_RU, true, OPTION_FRIENDS_EN),
         new BooleanSetting(OPTION_PLAYERS_RU, true, OPTION_PLAYERS_EN)
      );
      friendColorSetting = new BooleanSetting(OPTION_FRIEND_COLOR_RU, false, OPTION_FRIEND_COLOR_EN).setSupplier(() -> toggleSetting.isCheckedByIndex(1));
   }

   public HatModule() {
      this.addSettings(new AbstractModuleSetting[]{toggleSetting, friendColorSetting});
   }
}
