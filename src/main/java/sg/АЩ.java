package sg;

import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class АЩ extends 2Г implements жА, Бй {
   цМ$Л scratchPos = new цМ$Л();
   й弟 chunkProvider;
   long[] recentPositions = new long[2];
   O0[] recentChunks = new O0[2];
   static 弟l[] DIRECTIONS;
   уЮ storage;
   boolean field_215629_e;
   ЮЦ type;

   @Override
   protected void setLevel(long var1, int var3) {
      this.storage.setLight(var1, Math.min(15, 15 - var3));
   }

   @Override
   protected void scheduleUpdate(long var1) {
      this.storage.processAllLevelUpdates();
      if (this.storage.hasSection(Гд.worldToSection(var1))) {
         super.scheduleUpdate(var1);
      }
   }

   public void func_215620_a(ъС var1, boolean var2) {
      long var3 = Гд.toSectionColumnPos(Гд.asLong(var1.x, 0, var1.z));
      this.storage.setColumnEnabled(var3, var2);
   }

   public void checkLight(цМ var1) {
      long var2 = var1.toLong();
      this.scheduleUpdate(var2);

      for (弟l var7 : DIRECTIONS) {
         this.scheduleUpdate(цМ.offset(var2, var7));
      }
   }

   @Override
   protected int getLevel(long var1) {
      return var1 == Long.MAX_VALUE ? 0 : 15 - this.storage.getLight(var1);
   }

   @Override
   public int getLightFor(цМ var1) {
      return this.storage.getLightOrDefault(var1.toLong());
   }

   protected int getLevelFromArray(1Ъ var1, long var2) {
      return 15 - var1.get(Гд.mask(цМ.unpackX(var2)), Гд.mask(цМ.unpackY(var2)), Гд.mask(цМ.unpackZ(var2)));
   }

   public void func_215623_a(цМ var1, int var2) {
   }

   @Override
   protected boolean isRoot(long var1) {
      return var1 == Long.MAX_VALUE;
   }

   @Override
   protected int computeLevel(long var1, long var3, int var5) {
      return 0;
   }

   protected йщ getBlockAndOpacity(long var1, MutableInt var3) {
      if (var1 == Long.MAX_VALUE) {
         if (var3 != null) {
            var3.setValue(0);
         }

         return Рщ.AIR.getDefaultState();
      } else {
         int var4 = Гд.toChunk(цМ.unpackX(var1));
         int var5 = Гд.toChunk(цМ.unpackZ(var1));
         O0 var6 = this.getChunkReader(var4, var5);
         if (var6 == null) {
            if (var3 != null) {
               var3.setValue(16);
            }

            return Рщ.BEDROCK.getDefaultState();
         } else {
            this.scratchPos.setPos(var1);
            йщ var7 = var6.getBlockState(this.scratchPos);
            boolean var8 = var7.isSolid() && var7.isTransparent();
            if (var3 != null) {
               var3.setValue(var7.getOpacity(this.chunkProvider.getWorld(), this.scratchPos));
            }

            return var8 ? var7 : Рщ.AIR.getDefaultState();
         }
      }
   }

   private O0 getChunkReader(int var1, int var2) {
      long var3 = ъС.asLong(var1, var2);

      for (int var5 = 0; var5 < 2; var5++) {
         if (var3 == this.recentPositions[var5]) {
            return this.recentChunks[var5];
         }
      }

      O0 var7 = this.chunkProvider.getChunkForLight(var1, var2);

      for (int var6 = 1; var6 > 0; var6--) {
         this.recentPositions[var6] = this.recentPositions[var6 - 1];
         this.recentChunks[var6] = this.recentChunks[var6 - 1];
      }

      this.recentPositions[0] = var3;
      this.recentChunks[0] = var7;
      return var7;
   }

   public static void вЯ() {
      DIRECTIONS = 弟l.values();
   }

   public void retainChunkData(ъС var1, boolean var2) {
      long var3 = Гд.toSectionColumnPos(Гд.asLong(var1.x, 0, var1.z));
      this.storage.retainChunkData(var3, var2);
   }

   public boolean func_215619_a() {
      return this.needsUpdate() || this.storage.needsUpdate() || this.storage.hasSectionsToUpdate();
   }

   public String getDebugString(long var1) {
      return this.storage.getLevel(var1) + "";
   }

   @Override
   protected int getEdgeLevel(long var1, long var3, int var5) {
      return 0;
   }

   @Override
   public void updateSectionStatus(Гд var1, boolean var2) {
      this.storage.updateSectionStatus(var1.asLong(), var2);
   }

   private void invalidateCaches() {
      Arrays.fill(this.recentPositions, ъС.SENTINEL);
      Arrays.fill(this.recentChunks, null);
   }

   public int tick(int var1, boolean var2, boolean var3) {
      if (!this.field_215629_e) {
         if (this.storage.needsUpdate()) {
            var1 = this.storage.processUpdates(var1);
            if (var1 == 0) {
               return var1;
            }
         }

         this.storage.updateSections(this, var2, var3);
      }

      this.field_215629_e = true;
      if (this.needsUpdate()) {
         var1 = this.processUpdates(var1);
         this.invalidateCaches();
         if (var1 == 0) {
            return var1;
         }
      }

      this.field_215629_e = false;
      this.storage.updateAndNotify();
      return var1;
   }

   protected void setData(long var1, 1Ъ var3, boolean var4) {
      this.storage.setData(var1, var3, var4);
   }

   protected 9Ы getVoxelShape(йщ var1, long var2, 弟l var4) {
      return var1.isSolid() ? var1.getFaceOcclusionShape(this.chunkProvider.getWorld(), this.scratchPos.setPos(var2), var4) : OЯ.empty();
   }

   public АЩ(й弟 var1, ЮЦ var2, уЮ var3) {
      super(16, 256, 8192);
      this.chunkProvider = var1;
      this.type = var2;
      this.storage = var3;
      this.invalidateCaches();
   }

   public static int func_215613_a(O0 var0, йщ var1, цМ var2, йщ var3, цМ var4, 弟l var5, int var6) {
      boolean var7 = var1.isSolid() && var1.isTransparent();
      boolean var8 = var3.isSolid() && var3.isTransparent();
      if (!var7 && !var8) {
         return var6;
      } else {
         9Ы var9 = var7 ? var1.getRenderShapeTrue(var0, var2) : OЯ.empty();
         9Ы var10 = var8 ? var3.getRenderShapeTrue(var0, var4) : OЯ.empty();
         return OЯ.doAdjacentCubeSidesFillSquare(var9, var10, var5) ? 16 : var6;
      }
   }

   @Override
   public 1Ъ getData(Гд var1) {
      return this.storage.getArray(var1.asLong());
   }
}
