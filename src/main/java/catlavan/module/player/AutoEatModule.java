package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.0Щ;
import sg.жм;
import sg.西ж;

public class AutoEatModule extends Module implements McContextHolder {
   static 西ж mc;
   boolean eating = false;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         mc.gameSettings.keyBindUseItem.setPressed(this.eating);
         if (mc.player.getFoodStats().getFoodLevel() <= 16) {
            if (mc.player.getHeldItemMainhand().getUseAction() == 0Щ.EAT || mc.player.getHeldItemOffhand().getUseAction() == 0Щ.EAT) {
               this.eating = true;
            }
         } else {
            this.eating = mc.player.getFoodStats().needFood();
         }
      }
   }
}
