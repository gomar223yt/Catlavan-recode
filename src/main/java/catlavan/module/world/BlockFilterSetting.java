package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.3и;
import sg.7л;
import sg.Г必;
import sg.Лм;
import sg.О;
import sg.ОГ;
import sg.Шщ;
import sg.Ьт;
import sg.е;
import sg.йщ;
import sg.кк;
import sg.мт;
import sg.нЩ;
import sg.о7;
import sg.х3;
import sg.ц2;
import sg.э衣;
import sg.я8;
import sg.诶l;

public class BlockFilterSetting extends Module implements McContextHolder {
   static String LABEL_RU = "Блоки";
   static String LABEL_BLOCKS = "Blocks";
   static String KEY_RACKS;
   static String VAL_RACKS = "Racks";
   static String KEY_CHESTS;
   static String field_String = "Chests";
   static String field_String2;
   static String VAL_CHESTS = "Doors";
   static String KEY_DOORS;
   static String VAL_DOORS = "Buttons";
   static String KEY_BUTTONS;
   static String field_String3 = "Funnels";
   static String VAL_BUTTONS;
   static String field_String4 = "Dispensers";
   static String KEY_FUNNELS;
   static String field_String5 = "Note blocks";
   static String VAL_FUNNELS;
   static String KEY_DISPENSERS = "Workbenches";
   static String VAL_DISPENSERS;
   static String field_String6 = "Hatches";
   static String KEY_NOTE_BLOCKS;
   static String VAL_NOTE_BLOCKS = "Stoves";
   static String KEY_WORKBENCHES;
   static String VAL_WORKBENCHES = "Wickets";
   static String KEY_HATCHES;
   static String field_String7 = "Anvils";
   static String VAL_HATCHES;
   static String KEY_STOVES = "Levers";
   MultiBoxSetting blockGroupSetting;
   static String KEY_ONLY_WITH_AURA_RU = "Только с аурой";
   static String VAL_ONLY_WITH_AURA = "Only with aura";
   BooleanSetting onlyWithAuraSetting;

   public BlockFilterSetting() {
      this.blockGroupSetting = new MultiBoxSetting(
         LABEL_RU,
         LABEL_BLOCKS,
         new BooleanSetting(KEY_RACKS, true, VAL_RACKS),
         new BooleanSetting(KEY_CHESTS, true, field_String),
         new BooleanSetting(field_String2, true, VAL_CHESTS),
         new BooleanSetting(KEY_DOORS, true, VAL_DOORS),
         new BooleanSetting(KEY_BUTTONS, true, field_String3),
         new BooleanSetting(VAL_BUTTONS, true, field_String4),
         new BooleanSetting(KEY_FUNNELS, true, field_String5),
         new BooleanSetting(VAL_FUNNELS, true, KEY_DISPENSERS),
         new BooleanSetting(VAL_DISPENSERS, true, field_String6),
         new BooleanSetting(KEY_NOTE_BLOCKS, true, VAL_NOTE_BLOCKS),
         new BooleanSetting(KEY_WORKBENCHES, true, VAL_WORKBENCHES),
         new BooleanSetting(KEY_HATCHES, true, field_String7),
         new BooleanSetting(VAL_HATCHES, true, KEY_STOVES)
      );
      this.onlyWithAuraSetting = new BooleanSetting(KEY_ONLY_WITH_AURA_RU, false, VAL_ONLY_WITH_AURA);
      this.addSettings(new AbstractModuleSetting[]{this.blockGroupSetting, this.onlyWithAuraSetting});
   }

   @Override
   public void onEvent(Event var1) {
   }

   public boolean matchesBlockState(йщ var1) {
      if (var1 == null) {
         return false;
      } else {
         Лм var2 = var1.getBlock();
         if (this.blockGroupSetting.isCheckedByIndex(0) && var2 instanceof я8) {
            return true;
         } else if (!this.blockGroupSetting.isCheckedByIndex(1)
            || !(var2 instanceof мт) && !(var2 instanceof Шщ) && !(var2 instanceof 3и) && !(var2 instanceof о7)) {
            if (this.blockGroupSetting.isCheckedByIndex(2) && var2 instanceof Г必) {
               return true;
            } else if (this.blockGroupSetting.isCheckedByIndex(3) && var2 instanceof ц2) {
               return true;
            } else if (this.blockGroupSetting.isCheckedByIndex(4) && var2 instanceof Ьт) {
               return true;
            } else if (!this.blockGroupSetting.isCheckedByIndex(5) || !(var2 instanceof О) && !(var2 instanceof 7л)) {
               if (this.blockGroupSetting.isCheckedByIndex(6) && var2 instanceof х3) {
                  return true;
               } else if (this.blockGroupSetting.isCheckedByIndex(7) && var2 instanceof кк) {
                  return true;
               } else if (this.blockGroupSetting.isCheckedByIndex(8) && var2 instanceof 诶l) {
                  return true;
               } else if (this.blockGroupSetting.isCheckedByIndex(9) && var2 instanceof нЩ) {
                  return true;
               } else if (this.blockGroupSetting.isCheckedByIndex(10) && var2 instanceof ОГ) {
                  return true;
               } else {
                  return this.blockGroupSetting.isCheckedByIndex(11) && var2 instanceof э衣
                     ? true
                     : this.blockGroupSetting.isCheckedByIndex(12) && var2 instanceof е;
               }
            } else {
               return true;
            }
         } else {
            return true;
         }
      }
   }
}
