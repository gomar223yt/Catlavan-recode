package catlavan.social;

import catlavan.util.McContextHolder;
import java.util.function.Predicate;
import sg.1х;
import sg.Ж必;
import sg.Иц;
import sg.ЙЗ;
import sg.ТШ;
import sg.щЖ;

class PlayerStatusPredicate implements Predicate {
   private void refreshStatus() {
      this.й = 1х.NONE;

      for (Иц var2 : McContextHolder.mc.world.getPlayers()) {
         if (var2.getNameClear().equals(this.ю必)) {
            this.й = 1х.NONE;
            return;
         }
      }

      for (ЙЗ var4 : McContextHolder.mc.getConnection().getPlayerInfoMap()) {
         if (var4.getGameProfile().getName().equals(this.ю必)) {
            if (var4.getGameType() == ТШ.SPECTATOR) {
               this.й = 1х.SPEC;
               return;
            }

            return;
         }
      }

      this.й = 1х.VANISHED;
   }

   public PlayerStatusPredicate(String var1, щЖ var2) {
      this.ю必 = var1;
      this.в = var2;
      this.й = new Ж必(200, 1.0);
      this.refreshStatus();
   }
}
