package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.жм;
import sg.оТ;
import sg.ф;
import sg.ъй;
import sg.西ж;

public class AutoXpBottleModule extends Module implements McContextHolder {
   static 西ж mc;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм
         && mc.player.getHeldItemMainhand().getItem() == оТ.EXPERIENCE_BOTTLE
         && !mc.player.isHandActive()
         && mc.gameSettings.keyBindUseItem.isKeyDown()) {
         mc.player.connection.sendPacket(new ъй(ф.MAIN_HAND));
      }
   }
}
