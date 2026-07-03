package catlavan.module.player;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BooleanRunnable;
import catlavan.util.McContextHolder;
import catlavan.util.SoundUtil;

public class SoundToggleEventHandler extends Module implements McContextHolder {
   static String enableSoundPath = "enable";
   static String disableSoundPath = "disable";
   static FloatSliderSetting volumeSetting;
   String soundName;
   float defaultVolume;
   float maxVolume;
   String volumeSettingLabel;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof BooleanRunnable) {
         BooleanRunnable var2 = (BooleanRunnable)var1;
         String var3 = enableSoundPath;
         String var4 = disableSoundPath;
         SoundUtil.playSoundFile(
            var2.getValue() ? Xe8.з9<"makeConcatWithConstants">(var3) : Xe8.зр<"makeConcatWithConstants">(var4), (float)volumeSetting.get().intValue()
         );
      }
   }

   public SoundToggleEventHandler() {
      this.addSettings(new AbstractModuleSetting[]{volumeSetting});
   }

   public static void initVolumeSetting() {
      volumeSetting = new FloatSliderSetting(soundName, defaultVolume, 1.0F, maxVolume, 1.0F, volumeSettingLabel);
   }

   static {
      诶2 = "catlavan/sounds/\u0001.wav";
      诶и = "catlavan/sounds/\u0001.wav";
   }
}
