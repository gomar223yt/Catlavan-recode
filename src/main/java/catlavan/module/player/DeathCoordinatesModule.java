package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import sg.Щи;
import sg.жм;
import sg.ж诶;
import sg.西ж;

public class DeathCoordinatesModule extends Module implements McContextHolder {
   static 西ж mc;

   private void printDeathCoordinates(int var1, int var2, int var3) {
      String var4 = "" + ж诶.GRAY + var1 + var2 + var3 + ж诶.RESET;
      ChatMessageUtil.sendPrefixedMessage(var4);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && this.isPlayerDead()) {
         int var2 = mc.player.getPosition().getX();
         int var3 = mc.player.getPosition().getY();
         int var4 = mc.player.getPosition().getZ();
         if (mc.player.deathTime < 1) {
            this.printDeathCoordinates(var2, var3, var4);
         }
      }
   }

   private boolean isPlayerDead() {
      return mc.player.getHealth() < 1.0F && mc.currentScreen instanceof Щи;
   }

   static {
      ЮЮ = "Координаты смерти: \u0001X: \u0001 Y: \u0001 Z: \u0001\u0001";
   }
}
