package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.ЗК;
import sg.ЪЮ;
import sg.жм;
import sg.кЕ;
import sg.西ж;

public class AntiEffectsModule extends Module implements McContextHolder {
   String nameRu;
   String nameEn;
   String optionF5Name;
   String optionLagMachine;
   String optionRain;
   String optionFire;
   String optionCameraShake;
   String optionBadEffects;
   String optionViewInBlocks;
   String optionTotem;
   String optionEffects;
   String optionScoreboard;
   String optionF5Key;
   String optionLagMachineKey;
   String optionRainKey;
   String optionFireKey;
   String optionCameraShakeKey;
   String optionBadEffectsKey;
   String optionViewInBlocksKey;
   String optionTotemKey;
   String optionEffectsKey;
   String optionScoreboardKey;
   static MultiBoxSetting boolSettingsGroup;
   Timer timerHelper = new Timer();
   static 西ж mc;
   long rainCooldown;

   public static void initSettings() {
      boolSettingsGroup = new MultiBoxSetting(
         nameRu,
         nameEn,
         new BooleanSetting(optionF5Name, true, optionLagMachine),
         new BooleanSetting(optionRain, true, optionFire),
         new BooleanSetting(optionCameraShake, true, optionBadEffects),
         new BooleanSetting(optionViewInBlocks, false, optionTotem),
         new BooleanSetting(optionEffects, false, optionScoreboard),
         new BooleanSetting(optionF5Key, false, optionLagMachineKey),
         new BooleanSetting(optionRainKey, true, optionFireKey),
         new BooleanSetting(optionCameraShakeKey, false, optionBadEffectsKey),
         new BooleanSetting(optionViewInBlocksKey, true, optionTotemKey),
         new BooleanSetting(optionEffectsKey, true, optionScoreboardKey)
      );
   }

   public AntiEffectsModule() {
      this.addSettings(new AbstractModuleSetting[]{boolSettingsGroup});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (boolSettingsGroup.isCheckedByIndex(1)) {
            for (ЪЮ var3 : mc.world.getAllEntities()) {
               if (var3 instanceof ЗК) {
                  var3.remove();
               }
            }
         }

         if (mc.world.isRaining() && boolSettingsGroup.isCheckedByIndex(2) && this.timerHelper.hasElapsed(rainCooldown)) {
            mc.world.setRainStrength(0.0F);
            mc.world.setThunderStrength(0.0F);
            this.timerHelper.reset();
         }
      }

      if (var1 instanceof RenderEventData && boolSettingsGroup.isCheckedByIndex(5)) {
         if (mc.player.isPotionActive(кЕ.NAUSEA)) {
            mc.player.removeActivePotionEffect(кЕ.NAUSEA);
         }

         if (mc.player.isPotionActive(кЕ.BLINDNESS)) {
         }
      }
   }
}
