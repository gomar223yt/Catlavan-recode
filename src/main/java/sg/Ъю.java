package sg;

import catlavan.lib.optifine.Config;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

public class Ъю implements Predicate {
   int countChunksY;
   int countChunksX;
   int countChunksZ;
   Х8[] renderChunks;
   Map mapVboRegions = new HashMap();
   Б弟 renderGlobal;
   Вг world;

   public Х8 getRenderChunk(цМ var1) {
      int var2 = var1.getX() >> 4;
      int var3 = var1.getY() >> 4;
      int var4 = var1.getZ() >> 4;
      if (var3 >= 0 && var3 < this.countChunksY) {
         var2 = УХ.normalizeAngle(var2, this.countChunksX);
         var4 = УХ.normalizeAngle(var4, this.countChunksZ);
         return this.renderChunks[this.getIndex(var2, var3, var4)];
      } else {
         return null;
      }
   }

   private void updateVboRegion(Х8 var1) {
      цМ var2 = var1.getPosition();
      int var3 = var2.getX() >> 8 << 8;
      int var4 = var2.getZ() >> 8 << 8;
      ъС var5 = new ъС(var3, var4);
      Аж[] var6 = Аж.CHUNK_RENDER_TYPES;
      Iх[] var7 = (Iх[])this.mapVboRegions.get(var5);
      if (var7 == null) {
         var7 = new Iх[var6.length];

         for (int var8 = 0; var8 < var6.length; var8++) {
            var7[var8] = new Iх(var6[var8]);
         }

         this.mapVboRegions.put(var5, var7);
      }

      for (int var11 = 0; var11 < var6.length; var11++) {
         Аж var9 = var6[var11];
         Iх var10 = var7[var11];
         if (var10 != null) {
            var1.getVertexBuffer(var9).setVboRegion(var10);
         }
      }
   }

   protected void createRenderChunks(Oг var1) {
      int var2 = this.countChunksX * this.countChunksY * this.countChunksZ;
      this.renderChunks = new Х8[var2];

      for (int var3 = 0; var3 < this.countChunksX; var3++) {
         for (int var4 = 0; var4 < this.countChunksY; var4++) {
            for (int var5 = 0; var5 < this.countChunksZ; var5++) {
               int var6 = this.getIndex(var3, var4, var5);
               Х8[] var10000 = this.renderChunks;
               Objects.requireNonNull(var1);
               var10000[var6] = new Х8(var1);
               this.renderChunks[var6].setPosition(var3 * 16, var4 * 16, var5 * 16);
               if (Config.isVsyncLoading() && Config.isRenderRegions()) {
                  this.updateVboRegion(this.renderChunks[var6]);
               }
            }
         }
      }

      for (int var9 = 0; var9 < this.renderChunks.length; var9++) {
         Х8 var10 = this.renderChunks[var9];

         for (int var11 = 0; var11 < 弟l.VALUES.length; var11++) {
            弟l var12 = 弟l.VALUES[var11];
            цМ var7 = var10.getBlockPosOffset16(var12);
            Х8 var8 = this.getRenderChunk(var7);
            var10.setRenderChunkNeighbour(var12, var8);
         }
      }
   }

   public Ъю(Oг var1, Вг var2, int var3, Б弟 var4) {
      this.renderGlobal = var4;
      this.world = var2;
      this.setCountChunksXYZ(var3);
      this.createRenderChunks(var1);
   }

   public void deleteGlResources() {
      for (Х8 var4 : this.renderChunks) {
         var4.deleteGlResources();
      }

      this.deleteVboRegions();
   }

   public void markForRerender(int var1, int var2, int var3, boolean var4) {
      int var5 = Math.floorMod(var1, this.countChunksX);
      int var6 = Math.floorMod(var2, this.countChunksY);
      int var7 = Math.floorMod(var3, this.countChunksZ);
      Х8 var8 = this.renderChunks[this.getIndex(var5, var6, var7)];
      var8.setNeedsUpdate(var4);
   }

   protected void setCountChunksXYZ(int var1) {
      int var2 = var1 * 2 + 1;
      this.countChunksX = var2;
      this.countChunksY = 16;
      this.countChunksZ = var2;
   }

   public void updateChunkPositions(double var1, double var3) {
      int var5 = УХ.floor(var1);
      int var6 = УХ.floor(var3);

      for (int var7 = 0; var7 < this.countChunksX; var7++) {
         int var8 = this.countChunksX * 16;
         int var9 = var5 - 8 - var8 / 2;
         int var10 = var9 + Math.floorMod(var7 * 16 - var9, var8);

         for (int var11 = 0; var11 < this.countChunksZ; var11++) {
            int var12 = this.countChunksZ * 16;
            int var13 = var6 - 8 - var12 / 2;
            int var14 = var13 + Math.floorMod(var11 * 16 - var13, var12);

            for (int var15 = 0; var15 < this.countChunksY; var15++) {
               int var16 = var15 * 16;
               Х8 var17 = this.renderChunks[this.getIndex(var7, var15, var11)];
               var17.setPosition(var10, var16, var14);
            }
         }
      }
   }

   public void deleteVboRegions() {
      for (ъС var2 : this.mapVboRegions.keySet()) {
         Iх[] var3 = (Iх[])this.mapVboRegions.get(var2);

         for (int var4 = 0; var4 < var3.length; var4++) {
            Iх var5 = var3[var4];
            if (var5 != null) {
               var5.ъе();
            }

            var3[var4] = null;
         }
      }

      this.mapVboRegions.clear();
   }

   private int getIndex(int var1, int var2, int var3) {
      return (var3 * this.countChunksY + var2) * this.countChunksX + var1;
   }
}
