package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.Мщ;
import sg.Пъ;
import sg.УХ;
import sg.Фт;
import sg.Чх;
import sg.ЪЮ;
import sg.ЯО;
import sg.въ;
import sg.жм;
import sg.мЕ;
import sg.нр;
import sg.оТ;
import sg.西ж;

public class ItemSnapModule extends Module implements McContextHolder {
   String AURA_HUNTER_NAME;
   String AURA_STRENGTH_NAME;
   String AURA_TELEPORT_NAME;
   String AURA_RUNNER_NAME;
   String AURA_PROTECTION_FALL_NAME;
   String AURA_PROTECTION_CRYSTALS_NAME;
   西ж mc;
   static String BALL_DISPLAY_NAME = "Шар";
   static String SKULL_ITEM_TAG = "Skull";
   BooleanSetting skullOption = new BooleanSetting(BALL_DISPLAY_NAME, true, SKULL_ITEM_TAG);
   static String ELYTRA_DISPLAY_NAME = "Элитра";
   static String ELYTRA_ITEM_TAG = "Elytra";
   BooleanSetting elytraOption = new BooleanSetting(ELYTRA_DISPLAY_NAME, true, ELYTRA_ITEM_TAG);
   static String SHARD_DISPLAY_NAME = "Осколок";
   static String SHARD_ITEM_TAG = "Shard";
   BooleanSetting shardOption = new BooleanSetting(SHARD_DISPLAY_NAME, true, SHARD_ITEM_TAG);
   static String SHARPNESS_DISPLAY_NAME = "Острота VI";
   static String SHARPNESS_ITEM_TAG = "Sharpness VI";
   BooleanSetting sharpnessOption = new BooleanSetting(SHARPNESS_DISPLAY_NAME, false, SHARPNESS_ITEM_TAG);
   static String ANTI_FLIGHT_DISPLAY_NAME = "Анти полет";
   static String ANTI_FLIGHT_ITEM_TAG = "Anti flight";
   BooleanSetting antiFightOption = new BooleanSetting(ANTI_FLIGHT_DISPLAY_NAME, false, ANTI_FLIGHT_ITEM_TAG);
   static String AURA_DISPLAY_NAME = "Аура";
   static String AURA_ITEM_TAG = "Aura";
   BooleanSetting auraOption = new BooleanSetting(AURA_DISPLAY_NAME, true, AURA_ITEM_TAG);
   String shardFilterName;
   String antiFightFilterName;
   double YAW_TO_DEG;
   double YAW_OFFSET;
   double PITCH_TO_DEG;

   private boolean isAuraItem(мЕ var1, String var2) {
      return var1.getItem() == оТ.SUNFLOWER && var2.contains(AURA_HUNTER_NAME)
         || var1.getItem() == оТ.CLAY_BALL && var2.contains(AURA_STRENGTH_NAME)
         || var1.getItem() == оТ.POPPED_CHORUS_FRUIT && var2.contains(AURA_TELEPORT_NAME)
         || var1.getItem() == оТ.GOLD_NUGGET && var2.contains(AURA_RUNNER_NAME)
         || var1.getItem() == оТ.WHITE_DYE && var2.contains(AURA_PROTECTION_FALL_NAME)
         || var1.getItem() == оТ.GHAST_TEAR && var2.contains(AURA_PROTECTION_CRYSTALS_NAME);
   }

   private void snapRotationTo(ЪЮ var1) {
      float[] var2 = this.calcAngles(var1);
      mc.player.rotationYaw = var2[0];
      mc.player.rotationPitch = var2[1];
   }

   public ItemSnapModule() {
      this.addSettings(
         new AbstractModuleSetting[]{this.skullOption, this.elytraOption, this.shardOption, this.sharpnessOption, this.antiFightOption, this.auraOption}
      );
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && mc.player != null && mc.world != null) {
         for (ЪЮ var3 : mc.world.getAllEntities()) {
            if (var3 instanceof нр) {
               нр var4 = (нр)var3;
               мЕ var5 = var4.getItem();
               String var6 = var5.getDisplayName().getString();
               if (this.skullOption.getValue() && var5.getItem() instanceof въ) {
                  this.snapRotationTo(var3);
               } else if (this.elytraOption.getValue() && var5.getItem() instanceof Фт) {
                  this.snapRotationTo(var3);
               } else if (this.shardOption.getValue() && var5.getItem() == оТ.GHAST_TEAR && var6.contains(shardFilterName)) {
                  this.snapRotationTo(var3);
               } else if (this.sharpnessOption.getValue()
                  && (var5.getItem() instanceof Мщ || var5.getItem() instanceof Чх)
                  && ЯО.getEnchantmentLevel(Пъ.SHARPNESS, var5) >= 6) {
                  this.snapRotationTo(var3);
               } else if (this.antiFightOption.getValue() && var5.getItem() == оТ.FIREWORK_STAR && var6.contains(antiFightFilterName)) {
                  this.snapRotationTo(var3);
               } else if (this.auraOption.getValue() && this.isAuraItem(var5, var6)) {
                  this.snapRotationTo(var3);
               }
            }
         }
      }
   }

   private float[] calcAngles(ЪЮ var1) {
      double var2 = var1.getPosX() - mc.player.getPosX();
      double var4 = var1.getPosY() - mc.player.getPosY() - 1.0;
      double var6 = var1.getPosZ() - mc.player.getPosZ();
      double var8 = (double)УХ.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(УХ.atan2(var6, var2) * YAW_TO_DEG - YAW_OFFSET);
      float var11 = (float)(-УХ.atan2(var4, var8) * PITCH_TO_DEG);
      return new float[]{var10, var11};
   }
}
