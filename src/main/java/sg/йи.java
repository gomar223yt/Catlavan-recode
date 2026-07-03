package sg;

import com.google.common.base.MoreObjects;
import com.mojang.authlib.GameProfile;

public class йи implements Runnable {
   int ping;
   щЖ displayName;
   ТШ gamemode;
   GameProfile profile;

   public int getPing() {
      return this.ping;
   }

   public щЖ getDisplayName() {
      return this.displayName;
   }

   public ТШ getGameMode() {
      return this.gamemode;
   }

   public GameProfile getProfile() {
      return this.profile;
   }

   public йи(у西 var1, GameProfile var2, int var3, ТШ var4, щЖ var5) {
      this.profile = var2;
      this.ping = var3;
      this.gamemode = var4;
      this.displayName = var5;
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this)
         .add("latency", this.ping)
         .add("gameMode", this.gamemode)
         .add("profile", this.profile)
         .add("displayName", this.displayName == null ? null : щЖ$西.toJson(this.displayName))
         .toString();
   }
}
