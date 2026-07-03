package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.lib.voicechat.VoiceChatEntityImpl;
import catlavan.module.Module;
import catlavan.module.combat.AimAssistUtil;
import catlavan.module.combat.KillAuraModule;
import catlavan.util.BiConsumerImpl;
import catlavan.util.InventoryUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg._Ь;
import sg.жм;
import sg.м2;
import sg.мЕ;
import sg.оТ;
import sg.ск;
import sg.西ж;

public class AutoElytraModule extends Module implements McContextHolder {
   boolean stopForward;
   static BooleanSetting onlyFriendsSetting;
   мЕ savedChestItem = null;
   static 西ж mc;
   static FloatSliderSetting distanceSetting;
   Timer field_Lsg;
   String distanceNameRu;
   float distanceDefault;
   float distanceMin;
   float distanceMax;
   float distanceStep;
   String distanceNameEn;
   String autoElytraToggleName;

   @Override
   public void onDisable() {
      this.stopForward = false;
      if (onlyFriendsSetting.getValue()
         && this.savedChestItem != null
         && !(((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() instanceof _Ь)
         && InventoryUtil.method228(this.savedChestItem.getItem()) != -1
         && this.savedChestItem.getItem() instanceof _Ь) {
         InventoryUtil.equipItem(this.savedChestItem.getItem());
      }

      super.onDisable();
   }

   public boolean method2280(KillAuraModule var1) {
      ск var2 = KillAuraModule.getCurrentTarget();
      return var2 == null
         ? false
         : mc.player.isElytraFlying() && !AimAssistUtil.useElytraAim && var2.getDistanceEyePos(mc.player) < (double)((Float)distanceSetting.get()).floatValue();
   }

   public AutoElytraModule() {
      this.addSettings(new AbstractModuleSetting[]{distanceSetting, onlyFriendsSetting});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         if (onlyFriendsSetting.getValue() && ((мЕ)mc.player.inventory.armorInventory.get(2)).getItem() != оТ.ELYTRA) {
            мЕ var2 = mc.player.getItemStackFromSlot(м2.CHEST);
            this.savedChestItem = var2.copy();
            InventoryUtil.equipItem(оТ.ELYTRA);
         }

         if (!mc.player.isElytraFlying()) {
            this.stopForward = false;
            return;
         }

         KillAuraModule var3 = BiConsumerImpl.й.module0;
         if (this.method2280(var3)) {
            mc.gameSettings.keyBindForward.setPressed(false);
            this.stopForward = true;
         } else {
            mc.gameSettings.keyBindForward.setPressed(true);
            this.stopForward = false;
         }
      }

      if (var1 instanceof VoiceChatEntityImpl) {
         VoiceChatEntityImpl var4 = (VoiceChatEntityImpl)var1;
         if (this.stopForward) {
            var4.position.x = 0.0;
            var4.position.y = 0.0;
            var4.position.z = 0.0;
         }
      }
   }

   public static void initSettings() {
      field_Lsg = new Timer();
      distanceSetting = new FloatSliderSetting(distanceNameRu, distanceDefault, distanceMin, distanceMax, distanceStep, distanceNameEn);
      onlyFriendsSetting = new BooleanSetting(autoElytraToggleName, true, "");
   }
}
