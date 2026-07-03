package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;

public class CustomModelModule extends Module implements McContextHolder {
   static String settingLabelRu = "Модель";
   static String settingLabelEn = "Model";
   static String defaultModel = "Crazy Rabbit";
   static String modelOption0;
   static String modelOption1;
   static String modelOption2;
   static String modelOption3;
   static String modelOption4;
   static String modelOption5;
   static String modelOption6;
   static String modelOption7;
   static String modelOption8;
   static String modelOption9;
   ModeSetting modelSetting;
   static String friendsLabelRu = "Применять на друзей";
   static String friendsLabelEn = "Apply on friends";
   BooleanSetting applyOnFriendsSetting;

   public CustomModelModule() {
      this.modelSetting = new ModeSetting(
         settingLabelRu,
         settingLabelEn,
         defaultModel,
         modelOption0,
         modelOption1,
         modelOption2,
         modelOption3,
         modelOption4,
         modelOption5,
         modelOption6,
         modelOption7,
         modelOption8,
         modelOption9
      );
      this.applyOnFriendsSetting = new BooleanSetting(friendsLabelRu, true, friendsLabelEn);
      this.addSettings(new AbstractModuleSetting[]{this.modelSetting, this.applyOnFriendsSetting});
   }

   @Override
   public void onEvent(Event var1) {
   }
}
