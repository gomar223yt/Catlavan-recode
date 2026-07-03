package sg;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import java.util.function.Predicate;

public class ЙЗ implements Predicate {
   int displayHealth;
   GameProfile gameProfile;
   long renderVisibilityId;
   int responseTime;
   int lastHealth;
   Map playerTextures = Maps.newEnumMap(Type.class);
   long healthBlinkTime;
   щЖ displayName;
   long lastHealthTime;
   ТШ gameType;
   String skinType;
   boolean playerTexturesLoaded;

   public а6 getPlayerTeam() {
      return 西ж.getInstance().world.getScoreboard().getPlayersTeam(this.getGameProfile().getName());
   }

   public void setDisplayHealth(int var1) {
      this.displayHealth = var1;
   }

   public GameProfile getGameProfile() {
      return this.gameProfile;
   }

   public void setRenderVisibilityId(long var1) {
      this.renderVisibilityId = var1;
   }

   public void setResponseTime(int var1) {
      this.responseTime = var1;
   }

   public int getLastHealth() {
      return this.lastHealth;
   }

   public int getDisplayHealth() {
      return this.displayHealth;
   }

   public до getLocationElytra() {
      this.loadPlayerTextures();
      return (до)this.playerTextures.get(Type.ELYTRA);
   }

   public long getHealthBlinkTime() {
      return this.healthBlinkTime;
   }

   public щЖ getDisplayName() {
      return this.displayName;
   }

   public long getLastHealthTime() {
      return this.lastHealthTime;
   }

   public void setGameType(ТШ var1) {
      this.gameType = var1;
   }

   public String getSkinType() {
      return this.skinType == null ? ИА.getSkinType(this.gameProfile.getId()) : this.skinType;
   }

   public void setDisplayName(щЖ var1) {
      this.displayName = var1;
   }

   public void setLastHealthTime(long var1) {
      this.lastHealthTime = var1;
   }

   public ТШ getGameType() {
      return this.gameType;
   }

   public int getResponseTime() {
      return this.responseTime;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void loadPlayerTextures() {
      synchronized (this){} // $VF: monitorenter 
      if (!this.playerTexturesLoaded) {
         this.playerTexturesLoaded = true;
         西ж.getInstance().getSkinManager().loadProfileTextures(this.gameProfile, (var1, var2, var3) -> {
            this.playerTextures.put(var1, var2);
            if (var1 == Type.SKIN) {
               this.skinType = var3.getMetadata("model");
               if (this.skinType == null) {
                  this.skinType = "default";
               }
            }
         }, true);
      }

      // $VF: monitorexit
   }

   public boolean hasLocationSkin() {
      return this.getLocationSkin() != null;
   }

   public до getLocationCape() {
      this.loadPlayerTextures();
      return (до)this.playerTextures.get(Type.CAPE);
   }

   public до getLocationSkin() {
      this.loadPlayerTextures();
      return (до)MoreObjects.firstNonNull((до)this.playerTextures.get(Type.SKIN), ИА.getDefaultSkin(this.gameProfile.getId()));
   }

   public ЙЗ(йи var1) {
      this.gameProfile = var1.getProfile();
      this.gameType = var1.getGameMode();
      this.responseTime = var1.getPing();
      this.displayName = var1.getDisplayName();
   }

   public long getRenderVisibilityId() {
      return this.renderVisibilityId;
   }

   public void setHealthBlinkTime(long var1) {
      this.healthBlinkTime = var1;
   }

   public void setLastHealth(int var1) {
      this.lastHealth = var1;
   }
}
