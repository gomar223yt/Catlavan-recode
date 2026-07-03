package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import catlavan.util.SoundUtil;
import sg.М3;
import sg.ЪЮ;
import sg.жм;
import sg.必西;
import sg.西ж;

public class AutoLeaveModule extends Module implements McContextHolder {
   static MultiBoxSetting conditionsSetting;
   西ж mc;
   static FloatSliderSetting distanceSetting;
   static FloatSliderSetting healthSetting;
   static BooleanSetting disableOnTriggerSetting;
   static String WARN_NO_PVP = "auto leave не ливает в PVP режиме (от модераторов тоже)";
   String LEAVE_COMMAND;
   String CATEGORY_LABEL_RU;
   String CATEGORY_LABEL;
   String COND_PLAYERS_LABEL;
   String COND_HEALTH_LABEL;
   String COND_STAFFS_LABEL;
   String DISTANCE_LABEL_RU;
   String DISTANCE_DEFAULT_MAX;
   String DISTANCE_DEFAULT_STEP;
   String DISTANCE_LABEL;
   float distanceDefaultValue;
   float distanceMaxValue;
   float distanceStepValue;
   String HEALTH_LABEL_RU;
   String HEALTH_LABEL;
   float healthDefaultValue;
   float healthMaxValue;
   float healthStepValue;
   String HEALTH_THRESHOLD_LABEL;
   String DISABLE_ON_TRIGGER_LABEL_RU;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && !SoundUtil.isPvpActive()) {
         if (conditionsSetting.isCheckedByIndex(0)) {
            for (ЪЮ var3 : mc.world.getAllEntities()) {
               if (var3 instanceof М3
                  && mc.player != var3
                  && !BiConsumerImpl.й.contains(var3.getName().getString())
                  && mc.player.getDistance(var3) < distanceSetting.get().floatValue()) {
                  this.triggerLeave();
                  break;
               }
            }
         }

         if (conditionsSetting.isCheckedByIndex(1) && healthSetting.get().floatValue() > mc.player.getHealth()) {
            this.triggerLeave();
         }

         if (conditionsSetting.isCheckedByIndex(2) && !必西.Н.isEmpty()) {
            this.triggerLeave();
         }
      }
   }

   public AutoLeaveModule() {
      this.addSettings(new AbstractModuleSetting[]{conditionsSetting, distanceSetting, healthSetting, disableOnTriggerSetting});
   }

   @Override
   public void onEnable() {
      super.onEnable();
      ChatMessageUtil.sendPrefixedMessage(WARN_NO_PVP);
   }

   public void triggerLeave() {
      if (disableOnTriggerSetting.getValue()) {
         this.toggle();
      }

      mc.player.sendChatMessage(LEAVE_COMMAND);
   }

   public static void initSettings() {
      conditionsSetting = new MultiBoxSetting(
         CATEGORY_LABEL_RU,
         CATEGORY_LABEL,
         new BooleanSetting(COND_PLAYERS_LABEL, true, COND_HEALTH_LABEL),
         new BooleanSetting(COND_STAFFS_LABEL, true, DISTANCE_LABEL_RU),
         new BooleanSetting(DISTANCE_DEFAULT_MAX, true, DISTANCE_DEFAULT_STEP)
      );
      distanceSetting = new FloatSliderSetting(DISTANCE_LABEL, distanceDefaultValue, 0.0F, distanceMaxValue, distanceStepValue, HEALTH_LABEL_RU)
         .withSupplier(() -> conditionsSetting.isCheckedByIndex(0));
      healthSetting = new FloatSliderSetting(HEALTH_LABEL, healthDefaultValue, 1.0F, healthMaxValue, healthStepValue, HEALTH_THRESHOLD_LABEL)
         .withSupplier(() -> conditionsSetting.isCheckedByIndex(1));
      disableOnTriggerSetting = new BooleanSetting(DISABLE_ON_TRIGGER_LABEL_RU, true, "");
   }
}
