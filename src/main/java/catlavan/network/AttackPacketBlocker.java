package catlavan.network;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import sg.1с;
import sg.Вя;
import sg.И诶;
import sg.ЪЮ;
import sg.щш;
import sg.西ж;

public class AttackPacketBlocker extends Module implements McContextHolder {
   static 西ж minecraft;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         Вя var4 = var2.getPacket();
         if (var4 instanceof 1с) {
            1с var3 = (1с)var4;
            ЪЮ var5 = var3.getEntityFromWorld(minecraft.world);
            if (var5 instanceof И诶 && BiConsumerImpl.й.contains(var5.getName().getString()) && var3.getAction() == щш.ATTACK) {
               var1.setCancelled(true);
            }
         }
      }
   }
}
