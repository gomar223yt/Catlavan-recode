package catlavan.module.movement;

import catlavan.config.SettingNode;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import sg.44;
import sg.Вя;
import sg.Ь4;
import sg.жм;
import sg.西ж;

public class ElytraFlightModule2 extends Module implements McContextHolder {
   int elytraTickCounter;
   static 西ж mc;

   private boolean isElytraActive() {
      return this.elytraTickCounter > 0 && mc.player.isElytraFlying();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof SettingNode) {
         SettingNode var2 = (SettingNode)var1;
         if (mc.player == null || var2.getParent() != mc.player) {
            return;
         }

         if (mc.player.isElytraFlying()) {
            this.elytraTickCounter = 8;
         }

         var2.setCancelled(true);
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var5 = (PacketEntry)var1;
         if (mc.player == null || mc.world == null) {
            this.elytraTickCounter = 0;
            return;
         }

         if (!var5.isReceive()) {
            return;
         }

         Вя var4 = var5.getPacket();
         if (var4 instanceof Ь4) {
            Ь4 var3 = (Ь4)var4;
            if (var3.getOpCode() == 33 && var3.getEntity(mc.world) == mc.player && mc.player.isElytraFlying()) {
               this.elytraTickCounter = 8;
               return;
            }
         }

         var4 = var5.getPacket();
         if (var4 instanceof 44) {
            44 var6 = (44)var4;
            if (var6.getEntityID() == mc.player.getEntityId() && this.isElytraActive()) {
               var5.setCancelled(true);
               this.elytraTickCounter = 0;
            }
         }
      }

      if (var1 instanceof жм) {
         if (mc.player == null || !mc.player.isElytraFlying()) {
            this.elytraTickCounter = 0;
            return;
         }

         if (this.elytraTickCounter > 0) {
            this.elytraTickCounter--;
         }
      }
   }

   @Override
   public void onDisable() {
      this.elytraTickCounter = 0;
      super.onDisable();
   }

   @Override
   public void onEnable() {
      this.elytraTickCounter = 0;
      super.onEnable();
   }
}
