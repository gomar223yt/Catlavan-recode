package sg;

import catlavan.lib.optifine.Config;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.concurrent.atomic.AtomicInteger;

public class йщ extends щя$И implements Comparable {
   int blockStateId;
   static AtomicInteger blockStateIdCounter;
   int metadata;
   Codec CODEC;
   щя$西 cache;
   int blockId = -1;
   до blockLocation;

   public int getBlockStateId() {
      if (this.blockStateId < 0) {
         this.blockStateId = blockStateIdCounter.incrementAndGet();
      }

      return this.blockStateId;
   }

   public int getMetadata() {
      if (this.metadata < 0) {
         this.metadata = ки.3(this);
         if (this.metadata < 0) {
            Config.warn("Metadata not found, block: " + this.getBlockLocation());
            this.metadata = 0;
         }
      }

      return this.metadata;
   }

   @Override
   protected йщ getSelf() {
      return this;
   }

   public static void еУ() {
      CODEC = func_235897_a_(2У.BLOCK, Лм::getDefaultState).stable();
      blockStateIdCounter = new AtomicInteger(0);
   }

   public boolean isCacheOpaqueCube() {
      return this.cache != null && this.cache.opaqueCube;
   }

   public йщ(Лм var1, ImmutableMap var2, MapCodec var3) {
      super(var1, var2, var3);
      this.metadata = -1;
      this.blockStateId = -1;
   }

   public boolean isCacheOpaqueCollisionShape() {
      return this.cache != null && this.cache.opaqueCollisionShape;
   }

   public до getBlockLocation() {
      if (this.blockLocation == null) {
         this.blockLocation = 2У.BLOCK.getKey(this.getBlock());
      }

      return this.blockLocation;
   }

   public int getBlockId() {
      if (this.blockId < 0) {
         this.blockId = 2У.BLOCK.getId(this.getBlock());
      }

      return this.blockId;
   }

   public int getLightValue(O0 var1, цМ var2) {
      return this.getLightValue();
   }
}
