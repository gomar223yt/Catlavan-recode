package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.Щи;
import sg.жм;
import sg.西ж;

public class AutoRespawnHandler extends Module implements McContextHolder {
   static 西ж mc;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм && mc.currentScreen instanceof Щи && mc.player.deathTime > 2) {
         mc.player.respawnPlayer();
         mc.displayGuiScreen(null);
      }
   }
}
