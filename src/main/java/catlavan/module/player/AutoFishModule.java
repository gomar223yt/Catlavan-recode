package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import sg.Вя;
import sg.ЕБ;
import sg.жм;
import sg.ф;
import sg.ъй;
import sg.西ж;

public class AutoFishModule extends Module implements McContextHolder {
   Timer swingTimer = new Timer();
   boolean splashDetected = false;
   boolean pendingSwing = false;
   static 西ж mc;
   static String SPLASH_SOUND_NAME = "entity.fishing_bobber.splash";

   @Override
   protected void onDisable() {
      super.onDisable();
      this.swingTimer.reset();
      this.splashDetected = false;
      this.pendingSwing = false;
   }

   @Override
   public void onEvent(Event var1) {
      if (mc.player != null && mc.world != null) {
         if (var1 instanceof PacketEntry) {
            PacketEntry var2 = (PacketEntry)var1;
            Вя var4 = var2.getPacket();
            if (var4 instanceof ЕБ) {
               ЕБ var3 = (ЕБ)var4;
               if (var3.getSound().getName().getPath().equals(SPLASH_SOUND_NAME)) {
                  this.splashDetected = true;
                  this.swingTimer.reset();
               }
            }
         }

         if (var1 instanceof жм) {
            жм var5 = (жм)var1;
            if (this.splashDetected) {
               mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
               this.splashDetected = false;
               this.pendingSwing = true;
            }

            if (this.pendingSwing) {
               mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
               this.pendingSwing = false;
            }
         }
      }
   }
}
