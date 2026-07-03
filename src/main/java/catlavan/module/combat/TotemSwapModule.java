package catlavan.module.combat;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BlockPositionUtil;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.Ас;
import sg.ММ;
import sg.Рщ;
import sg.УМ;
import sg.ЧЪ;
import sg.ЪЮ;
import sg.въ;
import sg.жм;
import sg.кЕ;
import sg.мЕ;
import sg.оТ;
import sg.рэ;
import sg.西ж;

public class TotemSwapModule extends Module implements McContextHolder {
   static MultiBoxSetting triggerModeOption;
   BooleanSetting safeEnabled;
   static 西ж healthSlider;
   static FloatSliderSetting tntDistSlider;
   static float MAX_FALL_DIST = 5.0F;
   static String HEALTH_LABEL_RU = "Здоровье";
   static float DEFAULT_HEALTH_MIN = 3.5F;
   static float DEFAULT_HEALTH_STEP = 3.0F;
   static float DEFAULT_HEALTH_MAX = 20.0F;
   static float DEFAULT_HEALTH_TICK = 0.005F;
   static String HEALTH_LABEL_EN = "Health";
   FloatSliderSetting safeHealthSlider = new FloatSliderSetting(
      HEALTH_LABEL_RU, DEFAULT_HEALTH_MIN, DEFAULT_HEALTH_STEP, DEFAULT_HEALTH_MAX, DEFAULT_HEALTH_TICK, HEALTH_LABEL_EN
   );
   static String SWAP_BACK_LABEL_RU = "Свапать обратно";
   static String SWAP_BACK_LABEL_EN = "Swap back";
   BooleanSetting swapBackEnabled = new BooleanSetting(SWAP_BACK_LABEL_RU, true, SWAP_BACK_LABEL_EN);
   static String SAFE_LABEL_RU = "Безопасность";
   static String SAFE_LABEL_EN = "Save";
   BooleanSetting crystalEnabled = new BooleanSetting(SAFE_LABEL_RU, true, SAFE_LABEL_EN).setSupplier(this.swapBackEnabled::getValue);
   static String SAFE_HEALTH_LABEL_RU = "Безопасный уровень здоровья";
   static float DEFAULT_SAFE_HEALTH_MIN = 10.0F;
   static float DEFAULT_SAFE_HEALTH_STEP = 3.0F;
   static float DEFAULT_SAFE_HEALTH_MAX = 20.0F;
   static float DEFAULT_SAFE_HEALTH_TICK = 0.005F;
   static String SAFE_HEALTH_LABEL_EN = "Save health";
   FloatSliderSetting crystalDistSlider = new FloatSliderSetting(
         SAFE_HEALTH_LABEL_RU, DEFAULT_SAFE_HEALTH_MIN, DEFAULT_SAFE_HEALTH_STEP, DEFAULT_SAFE_HEALTH_MAX, DEFAULT_SAFE_HEALTH_TICK, SAFE_HEALTH_LABEL_EN
      )
      .withSupplier(() -> this.swapBackEnabled.getValue() && this.crystalEnabled.getValue());
   static String NO_TAKE_BALL_LABEL_RU = "Не брать если шар";
   static String NO_TAKE_BALL_LABEL_EN = "Dont take if ball";
   static String CRYSTAL_DIST_LABEL_RU = "Расстояние до кристалла";
   static float DEFAULT_CRYSTAL_DIST_MIN = 6.0F;
   static float DEFAULT_CRYSTAL_DIST_MAX = 8.0F;
   static String CRYSTAL_DIST_LABEL_EN = "Distance before crystal";
   FloatSliderSetting obsidianDistSlider;
   static String OBSIDIAN_DIST_LABEL_RU = "Расстояние до обсидиана";
   static float DEFAULT_OBSIDIAN_DIST_MIN = 6.0F;
   static float DEFAULT_OBSIDIAN_DIST_MAX = 8.0F;
   static String OBSIDIAN_DIST_LABEL_EN = "Distance before obsidian";
   FloatSliderSetting fallDistSlider;
   static String FALL_DIST_LABEL_RU = "Расстояние падения";
   static float DEFAULT_FALL_DIST_MIN = 20.0F;
   static float DEFAULT_FALL_DIST_STEP = 3.0F;
   static float DEFAULT_FALL_DIST_MAX = 50.0F;
   static float DEFAULT_FALL_DIST_TICK = 0.005F;
   static String FALL_DIST_LABEL_EN = "Distance fall";
   FloatSliderSetting elytraHealthSlider;
   static String ELYTRA_HEALTH_LABEL_RU = "Здоровье на элитрах";
   static float DEFAULT_ELYTRA_HEALTH_MIN = 6.0F;
   static float DEFAULT_ELYTRA_HEALTH_MAX = 20.0F;
   static float DEFAULT_ELYTRA_HEALTH_TICK = 0.005F;
   static String ELYTRA_HEALTH_LABEL_EN = "Health in Elytra";
   FloatSliderSetting lowHpSlider;
   static String NO_TAKE_LOW_HP_LABEL_RU = "Не брать шар если мало хп";
   static String NO_TAKE_LOW_HP_LABEL_EN = "Take with ball if low HP";
   BooleanSetting takeBallLowHpEnabled;
   static String LOW_HP_TAKE_LABEL_RU = "При низком уровне HP:";
   static float DEFAULT_LOW_HP_MIN = 3.5F;
   static float DEFAULT_LOW_HP_STEP = 3.0F;
   static float DEFAULT_LOW_HP_MAX = 20.0F;
   static float DEFAULT_LOW_HP_TICK = 0.005F;
   static String LOW_HP_LABEL_EN = "Take if HP low:";
   FloatSliderSetting lowHpTakeSlider;
   static String SAVE_ENCHANTED_LABEL_RU = "Сохранять зачар. тотемы";
   static String SAVE_ENCHANTED_LABEL_EN = "Save enchanted totems";
   BooleanSetting saveEnchantedEnabled;
   static String BYPASS_GRIM_LABEL_RU = "Обходить Grim";
   static String BYPASS_GRIM_LABEL_EN = "Bypass GrimAC";
   BooleanSetting bypassGrimEnabled;
   мЕ stackBeforeSwap;
   Timer triggerModeSelector;
   boolean isSwapping;
   String TRIGGER_LABEL_RU;
   String TRIGGER_LABEL_EN;
   String ABSORPTION_OPTION;
   String CRYSTALS_OPTION;
   String OBSIDIAN_OPTION;
   String FALL_OPTION;
   String HP_ON_ELYTRA_OPTION;
   String TNT_OPTION;
   String TNT_DIST_LABEL_RU;
   String TNT_DIST_LABEL_EN;
   String HP_ELYTRA_LABEL_RU;
   String HP_ELYTRA_LABEL_EN;
   String CRYSTALS_LABEL_RU;
   String CRYSTALS_LABEL_EN;
   String OBSIDIAN_LABEL;
   float DEFAULT_TNT_DIST_MIN;
   float DEFAULT_TNT_DIST_STEP;
   float DEFAULT_TNT_DIST_MAX;
   String TNT_DIST_BEFORE_LABEL_EN;

   private boolean method4665() {
      if (!triggerModeOption.isCheckedByIndex(5)) {
         return false;
      } else {
         for (ЪЮ var2 : healthSlider.world.getAllEntities()) {
            if (var2 instanceof рэ && healthSlider.player.getDistance(var2) < tntDistSlider.get().floatValue()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean shouldSwapTotem() {
      return healthSlider.player.fallDistance > MAX_FALL_DIST
         ? false
         : this.safeEnabled.getValue() && healthSlider.player.getHeldItemOffhand().getItem() instanceof въ;
   }

   public TotemSwapModule() {
      this.safeEnabled = new BooleanSetting(NO_TAKE_BALL_LABEL_RU, false, NO_TAKE_BALL_LABEL_EN);
      this.obsidianDistSlider = new FloatSliderSetting(
            CRYSTAL_DIST_LABEL_RU, DEFAULT_CRYSTAL_DIST_MIN, 1.0F, DEFAULT_CRYSTAL_DIST_MAX, 1.0F, CRYSTAL_DIST_LABEL_EN
         )
         .withSupplier(() -> triggerModeOption.isCheckedByIndex(1));
      this.fallDistSlider = new FloatSliderSetting(
            OBSIDIAN_DIST_LABEL_RU, DEFAULT_OBSIDIAN_DIST_MIN, 1.0F, DEFAULT_OBSIDIAN_DIST_MAX, 1.0F, OBSIDIAN_DIST_LABEL_EN
         )
         .withSupplier(() -> triggerModeOption.isCheckedByIndex(2));
      this.elytraHealthSlider = new FloatSliderSetting(
            FALL_DIST_LABEL_RU, DEFAULT_FALL_DIST_MIN, DEFAULT_FALL_DIST_STEP, DEFAULT_FALL_DIST_MAX, DEFAULT_FALL_DIST_TICK, FALL_DIST_LABEL_EN
         )
         .withSupplier(() -> triggerModeOption.isCheckedByIndex(3));
      this.lowHpSlider = new FloatSliderSetting(
            ELYTRA_HEALTH_LABEL_RU, DEFAULT_ELYTRA_HEALTH_MIN, 1.0F, DEFAULT_ELYTRA_HEALTH_MAX, DEFAULT_ELYTRA_HEALTH_TICK, ELYTRA_HEALTH_LABEL_EN
         )
         .withSupplier(() -> triggerModeOption.isCheckedByIndex(4));
      this.takeBallLowHpEnabled = new BooleanSetting(NO_TAKE_LOW_HP_LABEL_RU, false, NO_TAKE_LOW_HP_LABEL_EN).setSupplier(() -> this.safeEnabled.getValue());
      this.lowHpTakeSlider = new FloatSliderSetting(
            LOW_HP_TAKE_LABEL_RU, DEFAULT_LOW_HP_MIN, DEFAULT_LOW_HP_STEP, DEFAULT_LOW_HP_MAX, DEFAULT_LOW_HP_TICK, LOW_HP_LABEL_EN
         )
         .withSupplier(() -> this.takeBallLowHpEnabled.getValue() && this.safeEnabled.getValue());
      this.saveEnchantedEnabled = new BooleanSetting(SAVE_ENCHANTED_LABEL_RU, false, SAVE_ENCHANTED_LABEL_EN);
      this.bypassGrimEnabled = new BooleanSetting(BYPASS_GRIM_LABEL_RU, true, BYPASS_GRIM_LABEL_EN);
      this.stackBeforeSwap = null;
      this.triggerModeSelector = new Timer();
      this.isSwapping = false;
      this.addSettings(
         new AbstractModuleSetting[]{
            triggerModeOption,
            this.safeHealthSlider,
            this.obsidianDistSlider,
            this.lowHpSlider,
            this.elytraHealthSlider,
            this.swapBackEnabled,
            this.crystalEnabled,
            this.crystalDistSlider,
            this.safeEnabled,
            this.takeBallLowHpEnabled,
            this.lowHpTakeSlider,
            this.saveEnchantedEnabled,
            tntDistSlider
         }
      );
   }

   private boolean hasElytraEquipped() {
      return !triggerModeOption.isCheckedByIndex(2) ? false : BlockPositionUtil.findNearestBlock(this.fallDistSlider.get().floatValue(), Рщ.OBSIDIAN) != null;
   }

   public boolean isCrystalNearby() {
      float var1 = triggerModeOption.isCheckedByIndex(0) && healthSlider.player.isPotionActive(кЕ.ABSORPTION)
         ? healthSlider.player.getAbsorptionAmount()
         : 0.0F;
      if (healthSlider.player.getHealth() + var1 <= this.safeHealthSlider.get().floatValue()) {
         return true;
      } else {
         if (!this.shouldSwapTotem()
            || healthSlider.player.getHealth() + var1 < this.lowHpTakeSlider.get().floatValue() && this.takeBallLowHpEnabled.getValue()) {
            if (this.isTntNearby()) {
               return true;
            }

            if (this.hasElytraEquipped()) {
               return true;
            }
         }

         if (this.shouldTriggerObsidian()) {
            return true;
         } else {
            return this.method4665() ? true : this.isFallingFar();
         }
      }
   }

   private boolean shouldTriggerObsidian() {
      return !triggerModeOption.isCheckedByIndex(4)
         ? false
         : ((мЕ)healthSlider.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA
            && healthSlider.player.getHealth() <= this.lowHpSlider.get().floatValue();
   }

   private boolean shouldSwapBack() {
      if (!this.swapBackEnabled.getValue()) {
         return false;
      } else if (!this.crystalEnabled.getValue()) {
         return true;
      } else {
         float var1 = triggerModeOption.isCheckedByIndex(0) && healthSlider.player.isPotionActive(кЕ.ABSORPTION)
            ? healthSlider.player.getAbsorptionAmount()
            : 0.0F;
         float var2 = healthSlider.player.getHealth() + var1;
         return var2 >= this.crystalDistSlider.get().floatValue();
      }
   }

   private boolean isTntNearby() {
      if (!triggerModeOption.isCheckedByIndex(1)) {
         return false;
      } else {
         for (ЪЮ var2 : healthSlider.world.getAllEntities()) {
            if (var2 instanceof УМ && healthSlider.player.getDistance(var2) <= this.obsidianDistSlider.get().floatValue()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean isFallingFar() {
      return !triggerModeOption.isCheckedByIndex(3) ? false : healthSlider.player.fallDistance > this.elytraHealthSlider.get().floatValue();
   }

   @Override
   protected void onEnable() {
      super.onEnable();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
   }

   public void swapSlot(int var1, int var2) {
      healthSlider.playerController.windowClick(0, var1, 40, ММ.SWAP, healthSlider.player);
      if (this.bypassGrimEnabled.getValue()) {
         healthSlider.player.connection.sendPacket(new Ас(0));
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         int var2 = InventoryUtil.method228(оТ.TOTEM_OF_UNDYING);
         boolean var3 = !(healthSlider.player.getHeldItemOffhand().getItem() instanceof ЧЪ);
         boolean var4 = healthSlider.player.getHeldItemOffhand().getItem() == оТ.TOTEM_OF_UNDYING
            || healthSlider.player.getHeldItemMainhand().getItem() == оТ.TOTEM_OF_UNDYING;
         boolean var5 = false;
         if (this.saveEnchantedEnabled.getValue() && var2 >= 0) {
            for (int var7 = 0; var7 < 36; var7++) {
               if (healthSlider.player.inventory.getStackInSlot(var7).getItem() == оТ.TOTEM_OF_UNDYING
                  && !healthSlider.player.inventory.getStackInSlot(var7).isEnchanted()) {
                  int var8 = var7;
                  if (var7 < 9 && var7 != -1) {
                     var8 = var7 + 36;
                  }

                  var2 = var8;
                  var5 = true;
                  break;
               }
            }
         }

         if (this.isCrystalNearby()) {
            if (var2 >= 0 && !var4
               || var5 && var2 >= 0 && healthSlider.player.inventory.getStackInSlot(40).isEnchanted() && this.saveEnchantedEnabled.getValue()) {
               if (var3 && this.stackBeforeSwap == null) {
                  this.stackBeforeSwap = healthSlider.player.inventory.getStackInSlot(40);
               }

               this.swapSlot(var2, 40);
            }
         } else if (this.stackBeforeSwap != null && this.shouldSwapBack()) {
            int var6 = -1;

            for (int var9 = 0; var9 < 36; var9++) {
               if (healthSlider.player.inventory.getStackInSlot(var9).getItem() == this.stackBeforeSwap.getItem()) {
                  int var10 = var9;
                  if (var9 < 9 && var9 != -1) {
                     var10 = var9 + 36;
                  }

                  var6 = var10;
                  break;
               }
            }

            if (var6 != -1 && healthSlider.player.inventory.getStackInSlot(40) != this.stackBeforeSwap && this.stackBeforeSwap != null) {
               this.swapSlot(var6, 40);
               this.stackBeforeSwap = null;
            }
         }
      }
   }

   public static void initStaticOptions() {
      triggerModeOption = new MultiBoxSetting(
         TRIGGER_LABEL_RU,
         TRIGGER_LABEL_EN,
         new BooleanSetting(ABSORPTION_OPTION, true, CRYSTALS_OPTION),
         new BooleanSetting(OBSIDIAN_OPTION, true, FALL_OPTION),
         new BooleanSetting(HP_ON_ELYTRA_OPTION, false, TNT_OPTION),
         new BooleanSetting(TNT_DIST_LABEL_RU, true, TNT_DIST_LABEL_EN),
         new BooleanSetting(HP_ELYTRA_LABEL_RU, true, HP_ELYTRA_LABEL_EN),
         new BooleanSetting(CRYSTALS_LABEL_RU, false, CRYSTALS_LABEL_EN)
      );
      tntDistSlider = new FloatSliderSetting(OBSIDIAN_LABEL, DEFAULT_TNT_DIST_MIN, DEFAULT_TNT_DIST_STEP, DEFAULT_TNT_DIST_MAX, 1.0F, TNT_DIST_BEFORE_LABEL_EN)
         .withSupplier(() -> triggerModeOption.isCheckedByIndex(5));
   }
}
