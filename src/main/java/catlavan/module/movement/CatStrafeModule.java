package catlavan.module.movement;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.ChatMessageUtil;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.MovementUtil;
import catlavan.util.SmoothValueAnimation;
import catlavan.util.Timer;
import sg._Ь;
import sg.Иь;
import sg.ММ;
import sg.ЪЮ;
import sg.ЭВ;
import sg.ЯХ;
import sg.жм;
import sg.мЕ;
import sg.о4;
import sg.оТ;
import sg.па;
import sg.西ж;

public class CatStrafeModule extends Module implements McContextHolder {
   int elytraSlot;
   static 西ж mc;
   static float PITCH_LIMIT = 50.0F;
   boolean pitchExceeded;
   static BooleanSetting field_Lsg;
   static BooleanSetting fireworksFromHotbarOption;
   Timer equipCooldown;
   long swapCooldownTime;
   String msgDetected;
   Timer fireworkCooldown = new Timer();
   float entityDetectRange;
   float boostSpeed;
   String fireworksOptionName;
   String fireworksOptionEnName;
   String activateOnMoveOptionName;
   String activateOnMoveEnName;
   static String speedOptionName = "Скорость";
   static float speedDefault = 0.3F;
   static float speedMin = 0.65F;
   static float speedMax = 1.0E-4F;
   static String speedEnName = "Speed";
   FloatSliderSetting modeOption;
   static String modeOptionName = "Обходить анти-чит";
   static String modeEnName = "Mode";
   static String reallyWorldOptionName = "ReallyWorld";
   static String reallyWorldEnName;
   ModeSetting antiCheatDetector;
   boolean active;

   @Override
   public void onDisable() {
      super.onDisable();
      if (this.elytraSlot != -1) {
         if (((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA
            && mc.player.inventory.getStackInSlot(this.elytraSlot).getItem() instanceof _Ь) {
            mc.playerController.windowClick(0, 6, this.elytraSlot, ММ.SWAP, mc.player);
         }

         this.elytraSlot = -1;
      }

      mc.gameSettings.keyBindSneak.setPressed(false);
   }

   @Override
   public void onEvent(Event var1) {
      float var2 = PITCH_LIMIT;
      if (var1 instanceof SmoothValueAnimation) {
         SmoothValueAnimation var3 = (SmoothValueAnimation)var1;
         this.pitchExceeded = false;
         if (var3.getStartValue() < -var2) {
            this.pitchExceeded = true;
         }

         if (var3.getStartValue() > var2) {
            this.pitchExceeded = true;
         }
      }

      if (var1 instanceof жм) {
         if (field_Lsg.getValue() && !InventoryUtil.isItemInHotbar(оТ.FIREWORK_ROCKET)) {
            return;
         }

         if (fireworksFromHotbarOption.getValue() && !mc.gameSettings.keyBindForward.isKeyDown()) {
            return;
         }

         if (this.elytraSlot != -1
            && ((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() == оТ.ELYTRA
            && mc.player.inventory.getStackInSlot(this.elytraSlot).getItem() instanceof _Ь
            && this.equipCooldown.hasElapsed(swapCooldownTime)) {
            mc.playerController.windowClick(0, 6, this.elytraSlot, ММ.SWAP, mc.player);
            ChatMessageUtil.sendPrefixedMessage(msgDetected);
            this.elytraSlot = -1;
            this.equipCooldown.reset();
            this.toggle();
            return;
         }

         mc.gameSettings.keyBindLeft.setPressed(false);
         mc.gameSettings.keyBindRight.setPressed(false);
         mc.gameSettings.keyBindBack.setPressed(false);
         if (this.pitchExceeded) {
            if (mc.player.rotationPitch > var2) {
               mc.player.rotationPitch = var2;
            }

            if (mc.player.rotationPitch < -var2) {
               mc.player.rotationPitch = -var2;
            }

            return;
         }

         short var9 = 600;

         for (int var4 = 0; var4 < 9; var4++) {
            if (mc.player.inventory.getStackInSlot(var4).getItem() == оТ.ELYTRA
               && !mc.player.isOnGround()
               && mc.player.fallDistance == 0.0F
               && !mc.player.isInWater()
               && !mc.player.isInLava()
               && this.fireworkCooldown.hasElapsed((long)var9)) {
               this.equipCooldown.reset();
               mc.playerController.windowClick(0, 6, var4, ММ.SWAP, mc.player);
               mc.player.connection.sendPacket(new Иь(mc.player, ЭВ.START_FALL_FLYING));
               boolean var5 = true;
               if (!this.pitchExceeded) {
                  for (ЪЮ var7 : mc.world.getAllEntities()) {
                     if (var7 instanceof па && mc.player.getDistance(var7) < entityDetectRange && var7.ticksExisted < 20) {
                        float var8 = boostSpeed;
                        MovementUtil.setMotionByYaw((double)var8);
                        var5 = false;
                        break;
                     }
                  }
               }

               if (var5) {
                  mc.player.startFallFlying();
               }

               mc.playerController.windowClick(0, 6, var4, ММ.SWAP, mc.player);
               if (this.fireworkCooldown.hasElapsed((long)var9)) {
                  InventoryUtil.useItem(оТ.FIREWORK_ROCKET, false, о4.USE_ITEM, null, null);
               }

               this.fireworkCooldown.reset();
            }
         }
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var10 = (PacketEntry)var1;
         if (var10.getPacket() instanceof ЯХ && ((ЯХ)var10.getPacket()).getEntityId() == mc.player.getEntityId() && !mc.player.isElytraFlying()) {
            var10.setCancelled(true);
         }
      }
   }

   @Override
   protected void onEnable() {
      super.onEnable();
   }

   public static void initStatic() {
      field_Lsg = new BooleanSetting(fireworksOptionName, true, fireworksOptionEnName);
      fireworksFromHotbarOption = new BooleanSetting(activateOnMoveOptionName, true, activateOnMoveEnName);
   }

   public CatStrafeModule() {
      this.equipCooldown = new Timer();
      this.elytraSlot = -1;
      this.modeOption = new FloatSliderSetting(speedOptionName, speedDefault, 0.0F, speedMin, speedMax, speedEnName);
      this.antiCheatDetector = new ModeSetting(modeOptionName, modeEnName, reallyWorldOptionName, reallyWorldEnName);
      this.active = false;
      this.addSettings(new AbstractModuleSetting[]{this.antiCheatDetector, field_Lsg, fireworksFromHotbarOption});
   }
}
