package sg;

import java.lang.constant.Constable;

public enum ЬС implements Constable, Comparable {
   static ЬС[] $VALUES = new ЬС[]{ЬС.ADD_PLAYER, ЬС.UPDATE_GAME_MODE, ЬС.UPDATE_LATENCY, ЬС.UPDATE_DISPLAY_NAME, ЬС.REMOVE_PLAYER};
   ЬС ADD_PLAYER;
   ЬС UPDATE_GAME_MODE;
   ЬС UPDATE_LATENCY;
   ЬС UPDATE_DISPLAY_NAME;
   ЬС REMOVE_PLAYER;

   public static void ьЫ() {
      ADD_PLAYER = new ЬС();
      UPDATE_GAME_MODE = new ЬС();
      UPDATE_LATENCY = new ЬС();
      UPDATE_DISPLAY_NAME = new ЬС();
      REMOVE_PLAYER = new ЬС();
      $VALUES = $values();
   }
}
