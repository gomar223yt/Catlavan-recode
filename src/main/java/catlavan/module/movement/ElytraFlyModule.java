package catlavan.module.movement;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.ChatMessageUtil;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg._Ь;
import sg.Иь;
import sg.ММ;
import sg.ЭВ;
import sg.жм;
import sg.ж诶;
import sg.мЕ;
import sg.о4;
import sg.оТ;
import sg.ф9;
import sg.西ж;

public class ElytraFlyModule extends Module implements McContextHolder {
   ModeSetting modeSetting;
   static 西ж mc;
   int savedElytraSlot;
   Timer elytraSwapTimer;
   long DETECT_COOLDOWN_MS;
   FloatSliderSetting field_Lsgl;
   Timer fireworkTimer;
   Timer fireworkRepeatTimer = new Timer();
   FloatSliderSetting field_Lsgl2;
   static String MODE_LABEL_RU = "Режим";
   static String MODE_LABEL = "Mode";
   static String MODE_REALLY_WORLD = "ReallyWorld";
   static String TIMER_FLY_LABEL_RU;
   static String TIMER_FLY_LABEL;
   static String TIMER_FIREWORK_LABEL_RU;
   static String TIMER_FIREWORK_LABEL = "Таймер взлёта";
   static float TIMER_FLY_DEFAULT = 400.0F;
   static float TIMER_FLY_MAX = 2000.0F;
   static String TIMER_FLY_SETTING_LABEL = "Timer Flying";
   static String TIMER_FIREWORK_SETTING_LABEL_RU = "Таймер фейерверка";
   static float TIMER_FIREWORK_DEFAULT = 400.0F;
   static float TIMER_FIREWORK_MIN = 50.0F;
   static float TIMER_FIREWORK_MAX = 2000.0F;
   static String TIMER_FIREWORK_SETTING_LABEL = "Timer Firework";

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (mc.player == null || mc.world == null) {
            return;
         }

         if (this.savedElytraSlot != -1
            && ((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA
            && mc.player.inventory.getStackInSlot(this.savedElytraSlot).getItem() instanceof _Ь
            && elytraSwapTimer.hasElapsed(DETECT_COOLDOWN_MS)) {
            mc.playerController.windowClick(0, 6, this.savedElytraSlot, ММ.SWAP, mc.player);
            ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
            this.savedElytraSlot = -1;
            elytraSwapTimer.reset();
            this.toggle();
            return;
         }
      }

      if (var1 instanceof жм) {
         if (mc.player == null || mc.world == null) {
            return;
         }

         if (InventoryUtil.method228(оТ.FIREWORK_ROCKET) == -1) {
            return;
         }

         int var2 = 550;
         if (this.modeSetting.getIndex() == 0) {
            var2 = 0;
         }

         if (this.modeSetting.getIndex() == 2) {
            var2 = this.field_Lsgl.get().intValue();
         }

         for (int var3 = 0; var3 < 9; var3++) {
            if (mc.player.inventory.getStackInSlot(var3).getItem() == оТ.ELYTRA
               && !mc.player.isOnGround()
               && !mc.player.isInWater()
               && !mc.player.isElytraFlying()
               && fireworkTimer.hasElapsed((long)var2)) {
               elytraSwapTimer.reset();
               mc.playerController.windowClick(0, 6, var3, ММ.SWAP, mc.player);
               mc.player.startFallFlying();
               mc.player.connection.sendPacket(new Иь(mc.player, ЭВ.START_FALL_FLYING));
               mc.playerController.windowClick(0, 6, var3, ММ.SWAP, mc.player);
               this.savedElytraSlot = var3;
               fireworkTimer.reset();
               if (this.fireworkRepeatTimer.hasElapsed((long)this.field_Lsgl2.get().intValue())) {
                  InventoryUtil.useItem(оТ.FIREWORK_ROCKET, false, о4.USE_ITEM, null, null);
                  this.fireworkRepeatTimer.reset();
               }
            }
         }
      }
   }

   public ElytraFlyModule() {
      this.modeSetting = new ModeSetting(MODE_LABEL_RU, MODE_LABEL, MODE_REALLY_WORLD, TIMER_FLY_LABEL_RU, TIMER_FLY_LABEL, TIMER_FIREWORK_LABEL_RU);
      this.field_Lsgl = new FloatSliderSetting(TIMER_FIREWORK_LABEL, TIMER_FLY_DEFAULT, 0.0F, TIMER_FLY_MAX, 1.0F, TIMER_FLY_SETTING_LABEL)
         .withSupplier(() -> this.modeSetting.getIndex() == 2);
      this.field_Lsgl2 = new FloatSliderSetting(
         TIMER_FIREWORK_SETTING_LABEL_RU, TIMER_FIREWORK_DEFAULT, TIMER_FIREWORK_MIN, TIMER_FIREWORK_MAX, 1.0F, TIMER_FIREWORK_SETTING_LABEL
      );
      this.savedElytraSlot = -1;
      this.addSettings(new AbstractModuleSetting[]{this.modeSetting, this.field_Lsgl, this.field_Lsgl2});
   }

   public boolean hasItemInInventory(ф9 var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (mc.player.inventory.getStackInSlot(var2).getItem() == var1) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (this.savedElytraSlot != -1) {
         if (((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA
            && mc.player.inventory.getStackInSlot(this.savedElytraSlot).getItem() instanceof _Ь) {
            mc.playerController.windowClick(0, 6, this.savedElytraSlot, ММ.SWAP, mc.player);
         }

         this.savedElytraSlot = -1;
      }

      mc.gameSettings.keyBindSneak.setPressed(false);
   }

   public static void initTimers() {
      fireworkTimer = new Timer();
      elytraSwapTimer = new Timer();
   }

   static {
      ЩТ = "\u0001CatFly был задетекчен, отключаю и надеваю нагрудник";
   }
}
