package sg;

import com.mojang.bridge.Bridge;
import com.mojang.bridge.game.GameSession;
import com.mojang.bridge.game.GameVersion;
import com.mojang.bridge.game.Language;
import com.mojang.bridge.game.PerformanceMetrics;
import com.mojang.bridge.game.RunningGame;
import com.mojang.bridge.launcher.Launcher;
import com.mojang.bridge.launcher.SessionEventListener;

public class эб implements RunningGame {
   SessionEventListener sessionListener = SessionEventListener.NONE;
   西ж gameInstance;
   Launcher launcher;

   public эб(西ж var1) {
      this.gameInstance = var1;
      this.launcher = Bridge.getLauncher();
      if (this.launcher != null) {
         this.launcher.registerGame(this);
      }
   }

   public Language getSelectedLanguage() {
      return this.gameInstance.getLanguageManager().getCurrentLanguage();
   }

   public void startGameSession() {
      this.sessionListener.onStartGameSession(this.getCurrentSession());
   }

   public void leaveGameSession() {
      this.sessionListener.onLeaveGameSession(this.getCurrentSession());
   }

   public void setSessionEventListener(SessionEventListener var1) {
      this.sessionListener = var1;
   }

   public GameVersion getVersion() {
      return Тщ.getVersion();
   }

   public GameSession getCurrentSession() {
      Э诶 var1 = this.gameInstance.world;
      return var1 == null ? null : new аЯ(var1, this.gameInstance.player, this.gameInstance.player.connection);
   }

   public PerformanceMetrics getPerformanceMetrics() {
      КА var1 = this.gameInstance.getFrameTimer();
      long var2 = 2147483647L;
      long var4 = -2147483648L;
      long var6 = 0L;

      for (long var11 : var1.getFrames()) {
         var2 = Math.min(var2, var11);
         var4 = Math.max(var4, var11);
         var6 += var11;
      }

      return new ы0((int)var2, (int)var4, (int)(var6 / (long)var1.getFrames().length), var1.getFrames().length);
   }
}
