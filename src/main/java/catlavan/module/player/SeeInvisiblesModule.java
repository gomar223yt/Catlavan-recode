package catlavan.module.player;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.жм;

public class SeeInvisiblesModule extends Module implements McContextHolder {
   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
      }
   }
}
