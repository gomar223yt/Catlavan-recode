package catlavan.lib.voicechat;

import catlavan.event.Event;
import de.maxhenkel.voicechat.api.Entity;
import sg.Ды;
import sg.эл;

public class VoiceChatEntityImpl extends Event implements Entity {
   boolean isClient;
   эл level;
   boolean isSneaking;
   Ды uuid;
   Ды entityId;
   Ды position;
   boolean isSpectator;
   boolean isGameMode;
   boolean isDead;

   public boolean isClient() {
      return this.isClient;
   }

   public эл getLevel() {
      return this.level;
   }

   public void setSneaking() {
      this.isSneaking = true;
   }

   public VoiceChatEntityImpl(Ды var1, Ды var2, Ды var3, boolean var4, boolean var5, boolean var6, эл var7) {
      this.uuid = var1;
      this.entityId = var2;
      this.position = var3;
      this.isSpectator = var4;
      this.isGameMode = var5;
      this.isClient = var6;
      this.level = var7;
   }

   public void setDead() {
      this.isDead = true;
   }

   public boolean isDead() {
      return this.isDead;
   }

   public Ды getEntityId() {
      return this.entityId;
   }

   public Ды getUuid() {
      return this.uuid;
   }

   public Ды getPosition() {
      return this.position;
   }

   public boolean isSneaking() {
      return this.isSneaking;
   }

   public boolean isGameMode() {
      return this.isGameMode;
   }

   public boolean isSpectator() {
      return this.isSpectator;
   }
}
