package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import sg.жм;
import sg.нП;
import sg.西ж;

public class TimeChangerModule extends Module implements McContextHolder {
   static BooleanSetting selectModeOption;
   String timeName;
   String timeDisplayName;
   String selectModeName;
   String selectModeDisplayName;
   String optionNight;
   String optionMorning;
   String optionDay;
   String optionEvening;
   String optionNightTime;
   static ModeSetting selectModeEnum;
   static 西ж mc;
   long TIME_NIGHT;
   long TIME_NOON;
   long TIME_DUSK;
   FloatSliderSetting field_Lsgl;
   static String timeLabel = "Время";
   static float timeSliderMin = 23000.0F;
   static float timeSliderMax = 25000.0F;
   static String timeLabelDisplay = "Time";

   public static void initOptions() {
      selectModeOption = new BooleanSetting(timeName, false, timeDisplayName);
      selectModeEnum = new ModeSetting(selectModeName, selectModeDisplayName, optionNight, optionMorning, optionDay, optionEvening, optionNightTime)
         .setVisibility(() -> selectModeOption.getValue());
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (((PacketEntry)var1).isReceive() && var2.getPacket() instanceof нП) {
            var2.setCancelled(true);
         }
      }

      if (var1 instanceof жм) {
         if (selectModeOption.getValue()) {
            if (selectModeEnum.getIndex() == 0) {
               mc.world.setDayTime(TIME_NIGHT);
            }

            if (selectModeEnum.getIndex() == 1) {
               mc.world.setDayTime(0L);
            }

            if (selectModeEnum.getIndex() == 2) {
               mc.world.setDayTime(TIME_NOON);
            }

            if (selectModeEnum.getIndex() == 3) {
               mc.world.setDayTime(TIME_DUSK);
            }
         } else {
            mc.world.setDayTime(this.field_Lsgl.get().longValue());
         }
      }
   }

   public TimeChangerModule() {
      this.field_Lsgl = new FloatSliderSetting(timeLabel, timeSliderMin, 0.0F, timeSliderMax, 1.0F, timeLabelDisplay)
         .withSupplier(() -> !selectModeOption.getValue());
      this.addSettings(new AbstractModuleSetting[]{this.field_Lsgl, selectModeOption, selectModeEnum});
   }
}
