package sg;

import java.util.Comparator;
import java.util.function.Consumer;

public class Пе implements Consumer {
   ЯЕ scoreboard;
   зI objective;
   String scorePlayerName;
   boolean locked;
   boolean forceUpdate;
   Comparator SCORE_COMPARATOR;
   int scorePoints;

   public Пе(ЯЕ var1, зI var2, String var3) {
      this.scoreboard = var1;
      this.objective = var2;
      this.scorePlayerName = var3;
      this.locked = true;
      this.forceUpdate = true;
   }

   public ЯЕ getScoreScoreboard() {
      return this.scoreboard;
   }

   public static void ЫO() {
      SCORE_COMPARATOR = (var0, var1) -> {
         if (var0.getScorePoints() > var1.getScorePoints()) {
            return 1;
         } else {
            return var0.getScorePoints() < var1.getScorePoints() ? -1 : var1.getPlayerName().compareToIgnoreCase(var0.getPlayerName());
         }
      };
   }

   public boolean isLocked() {
      return this.locked;
   }

   public int getScorePoints() {
      return this.scorePoints;
   }

   public String getPlayerName() {
      return this.scorePlayerName;
   }

   public void increaseScore(int var1) {
      if (this.objective.getCriteria().isReadOnly()) {
         throw new IllegalStateException("Cannot modify read-only score");
      } else {
         this.setScorePoints(this.getScorePoints() + var1);
      }
   }

   public зI getObjective() {
      return this.objective;
   }

   public void reset() {
      this.setScorePoints(0);
   }

   public void setScorePoints(int var1) {
      int var2 = this.scorePoints;
      this.scorePoints = var1;
      if (var2 != var1 || this.forceUpdate) {
         this.forceUpdate = false;
         this.getScoreScoreboard().onScoreChanged(this);
      }
   }

   public void setLocked(boolean var1) {
      this.locked = var1;
   }

   public void incrementScore() {
      this.increaseScore(1);
   }
}
