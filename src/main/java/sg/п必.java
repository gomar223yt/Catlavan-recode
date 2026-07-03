package sg;

import java.lang.constant.Constable;
import java.util.UUID;

public abstract class п必 implements Constable, Comparable {
   UUID uniqueId;
   п必$ф color;
   float percent;
   щЖ name;
   п必$西 overlay;
   boolean playEndBossMusic;
   boolean darkenSky;
   boolean createFog;

   public UUID getUniqueId() {
      return this.uniqueId;
   }

   public void setColor(п必$ф var1) {
      this.color = var1;
   }

   public float getPercent() {
      return this.percent;
   }

   public void setName(щЖ var1) {
      this.name = var1;
   }

   public п必$ф getColor() {
      return this.color;
   }

   public п必$西 getOverlay() {
      return this.overlay;
   }

   public п必 setPlayEndBossMusic(boolean var1) {
      this.playEndBossMusic = var1;
      return this;
   }

   public п必 setDarkenSky(boolean var1) {
      this.darkenSky = var1;
      return this;
   }

   public void setOverlay(п必$西 var1) {
      this.overlay = var1;
   }

   public boolean shouldPlayEndBossMusic() {
      return this.playEndBossMusic;
   }

   public п必 setCreateFog(boolean var1) {
      this.createFog = var1;
      return this;
   }

   public п必(UUID var1, щЖ var2, п必$ф var3, п必$西 var4) {
      this.uniqueId = var1;
      this.name = var2;
      this.color = var3;
      this.overlay = var4;
      this.percent = 1.0F;
   }

   public boolean shouldDarkenSky() {
      return this.darkenSky;
   }

   public щЖ getName() {
      return this.name;
   }

   public boolean shouldCreateFog() {
      return this.createFog;
   }

   public void setPercent(float var1) {
      this.percent = var1;
   }
}
