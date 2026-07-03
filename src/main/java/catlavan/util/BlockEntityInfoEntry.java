package catlavan.util;

import catlavan.lib.optifine.Config;
import sg.1У;
import sg.ев;
import sg.цМ;
import sg.щ9;

public class BlockEntityInfoEntry implements EntitySpawnInfoProvider {
   ев blockEntity;

   @Override
   public String getName() {
      return щ9.у(this.blockEntity);
   }

   public ев method3277() {
      return this.blockEntity;
   }

   @Override
   public цМ getSpawnPos() {
      return this.blockEntity.getPos();
   }

   @Override
   public int getMaxHealth() {
      return -1;
   }

   @Override
   public int getHealth() {
      return -1;
   }

   public void setBlockEntity(ев var1) {
      this.blockEntity = var1;
   }

   @Override
   public int getUuidIndex() {
      return Config.getChunkPositionHash(this.blockEntity.getPos(), 0);
   }

   @Override
   public 1У getSpawnBiome() {
      return this.blockEntity.getWorld().getBiome(this.blockEntity.getPos());
   }
}
