package catlavan.network;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.Въ;
import sg.тЪ;
import sg.яТ;
import sg.西ж;

public class ResourcePackAcceptHandler extends Module implements McContextHolder {
   西ж minecraft;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.getPacket() instanceof тЪ) {
            minecraft.player.connection.sendPacket(new яТ(Въ.ACCEPTED));
            minecraft.player.connection.sendPacket(new яТ(Въ.SUCCESSFULLY_LOADED));
            if (minecraft.currentScreen != null) {
               minecraft.player.closeScreen();
            }

            var1.setCancelled(true);
         }
      }
   }
}
