package catlavan.event;

import catlavan.module.Module;
import catlavan.util.McContextHolder;
import sg.М3;
import sg.Пе;
import sg.ЯЕ;
import sg.зI;
import sg.西ж;

public class ScoreboardHealthListener extends Module implements McContextHolder {
   static 西ж client;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         ЯЕ var2 = client.world.getScoreboard();
         зI var3 = var2.getObjectiveInDisplaySlot(2);
         if (var3 != null) {
            for (М3 var5 : client.world.getPlayers()) {
               if (var5 != client.player) {
                  Пе var6 = var2.getOrCreateScore(var5.getScoreboardName(), var3);
                  if (var6.getScorePoints() > 0) {
                     var5.setHealth((float)var6.getScorePoints());
                     var5.setAbsorptionAmount(0.0F);
                  }
               }
            }
         }
      }
   }
}
