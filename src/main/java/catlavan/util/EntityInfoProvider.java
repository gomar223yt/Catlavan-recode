package catlavan.util;

import java.util.UUID;
import sg.1У;
import sg.ЪЮ;
import sg.ск;
import sg.цМ;

public class EntityInfoProvider implements EntitySpawnInfoProvider {
   ЪЮ entity;

   @Override
   public int getHealth() {
      if (!(this.entity instanceof ск)) {
         return 0;
      } else {
         ск var1 = (ск)this.entity;
         return (int)var1.getHealth();
      }
   }

   @Override
   public 1У getSpawnBiome() {
      return this.entity.getDataManager().spawnBiome;
   }

   @Override
   public int getUuidIndex() {
      UUID var1 = this.entity.getUniqueID();
      long var2 = var1.getLeastSignificantBits();
      return (int)(var2 & 2147483647L);
   }

   public ЪЮ getEntity() {
      return this.entity;
   }

   @Override
   public String getName() {
      return this.entity.hasCustomName() ? this.entity.getCustomName().getString() : null;
   }

   public void setEntity(ЪЮ var1) {
      this.entity = var1;
   }

   @Override
   public цМ getSpawnPos() {
      return this.entity.getDataManager().spawnPosition;
   }

   @Override
   public int getMaxHealth() {
      if (!(this.entity instanceof ск)) {
         return 0;
      } else {
         ск var1 = (ск)this.entity;
         return (int)var1.getMaxHealth();
      }
   }
}
