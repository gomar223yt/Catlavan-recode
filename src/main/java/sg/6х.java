package sg;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;

class 6х implements Comparator {
   private _х/* $VF was: 6х*/() {
   }

   public int compare(ЙЗ var1, ЙЗ var2) {
      а6 var3 = var1.getPlayerTeam();
      а6 var4 = var2.getPlayerTeam();
      return ComparisonChain.start()
         .compareTrueFirst(var1.getGameType() != ТШ.SPECTATOR, var2.getGameType() != ТШ.SPECTATOR)
         .compare(var3 != null ? var3.getName() : "", var4 != null ? var4.getName() : "")
         .compare(var1.getGameProfile().getName(), var2.getGameProfile().getName(), String::compareToIgnoreCase)
         .result();
   }
}
