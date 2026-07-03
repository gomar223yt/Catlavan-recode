package sg;

import com.mojang.authlib.GameProfile;
import java.util.function.Consumer;

public class _Я$Л implements Consumer {
   GameProfile[] players;
   int maxPlayers;
   int onlinePlayerCount;

   public void setPlayers(GameProfile[] var1) {
      this.players = var1;
   }

   public GameProfile[] getPlayers() {
      return this.players;
   }

   public int getMaxPlayers() {
      return this.maxPlayers;
   }

   public int getOnlinePlayerCount() {
      return this.onlinePlayerCount;
   }

   public _Я$Л(int var1, int var2) {
      this.maxPlayers = var1;
      this.onlinePlayerCount = var2;
   }
}
