package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.ChunkRenderTypeMap;
import catlavan.render.RenderLayerCache;
import catlavan.render.WorldRegionCache;
import catlavan.util.ComparableChecker;
import catlavan.util.CustomBlockLayersManager;
import catlavan.util.Reflector;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

public class Х8 implements 衣с {
   boolean needsUpdate;
   boolean needsImmediateUpdate;
   цМ$Л position;
   Х8[] renderChunkNeighboursValid;
   Х8[] renderChunkNeighbours;
   boolean renderChunkNeighboursUpated;
   boolean playerUpdate;
   ChunkRenderTypeMap vertexBuffers;
   Oг this$0;
   boolean renderRegions;
   int regionX;
   int regionZ;
   int regionDX;
   int regionDY;
   int regionDZ;
   эл boundingBox;
   цМ$Л[] mapEnumFacing;
   boolean renderChunksOffset16Updated;
   Пх chunk;
   щм boundingBoxParent;
   AtomicReference compiledChunk;
   boolean fixBlockLayer;
   boolean isMipmaps;
   Set globalTileEntities;
   int frameIndex;
   Х8[] renderChunksOfset16;
   ЮА renderInfo;
   й5 lastRebuildTask;
   лф lastResortTransparencyTask;

   public boolean needsImmediateUpdate() {
      return this.needsUpdate && this.needsImmediateUpdate;
   }

   public Пх getChunk() {
      return this.getChunk(this.position);
   }

   private void updateRenderChunkNeighboursValid() {
      int var1 = this.getPosition().getX();
      int var2 = this.getPosition().getZ();
      int var3 = 弟l.NORTH.ordinal();
      int var4 = 弟l.SOUTH.ordinal();
      int var5 = 弟l.WEST.ordinal();
      int var6 = 弟l.EAST.ordinal();
      this.renderChunkNeighboursValid[var3] = this.renderChunkNeighbours[var3].getPosition().getZ() == var2 - 16 ? this.renderChunkNeighbours[var3] : null;
      this.renderChunkNeighboursValid[var4] = this.renderChunkNeighbours[var4].getPosition().getZ() == var2 + 16 ? this.renderChunkNeighbours[var4] : null;
      this.renderChunkNeighboursValid[var5] = this.renderChunkNeighbours[var5].getPosition().getX() == var1 - 16 ? this.renderChunkNeighbours[var5] : null;
      this.renderChunkNeighboursValid[var6] = this.renderChunkNeighbours[var6].getPosition().getX() == var1 + 16 ? this.renderChunkNeighbours[var6] : null;
      this.renderChunkNeighboursUpated = true;
   }

   public цМ getPosition() {
      return this.position;
   }

   public void clearNeedsUpdate() {
      this.needsUpdate = false;
      this.needsImmediateUpdate = false;
      this.playerUpdate = false;
   }

   public void deleteGlResources() {
      this.stopCompileTask();
      this.vertexBuffers.getAll().forEach(Фь::close);
   }

   public boolean isChunkRegionEmpty() {
      return this.isChunkRegionEmpty(this.position);
   }

   private boolean isChunkLoaded(цМ var1) {
      return this.this$0.world.getChunk(var1.getX() >> 4, var1.getZ() >> 4, РМ.FULL, false) != null;
   }

   public void setPosition(int var1, int var2, int var3) {
      if (var1 != this.position.getX() || var2 != this.position.getY() || var3 != this.position.getZ()) {
         this.stopCompileTask();
         this.position.setPos(var1, var2, var3);
         if (this.renderRegions) {
            byte var4 = 8;
            this.regionX = var1 >> var4 << var4;
            this.regionZ = var3 >> var4 << var4;
            this.regionDX = var1 - this.regionX;
            this.regionDY = var2;
            this.regionDZ = var3 - this.regionZ;
         }

         this.boundingBox = new эл((double)var1, (double)var2, (double)var3, (double)(var1 + 16), (double)(var2 + 16), (double)(var3 + 16));

         for (弟l var7 : 弟l.VALUES) {
            this.mapEnumFacing[var7.ordinal()].setPos(this.position).move(var7, 16);
         }

         this.renderChunksOffset16Updated = false;
         this.renderChunkNeighboursUpated = false;

         for (int var9 = 0; var9 < this.renderChunkNeighbours.length; var9++) {
            Х8 var10 = this.renderChunkNeighbours[var9];
            if (var10 != null) {
               var10.renderChunkNeighboursUpated = false;
            }
         }

         this.chunk = null;
         this.boundingBoxParent = null;
      }
   }

   public щм getBoundingBoxParent() {
      if (this.boundingBoxParent == null) {
         цМ var1 = this.getPosition();
         int var2 = var1.getX();
         int var3 = var1.getY();
         int var4 = var1.getZ();
         byte var5 = 5;
         int var6 = var2 >> var5 << var5;
         int var7 = var3 >> var5 << var5;
         int var8 = var4 >> var5 << var5;
         if (var6 != var2 || var7 != var3 || var8 != var4) {
            щм var9 = this.this$0.worldRenderer.getRenderChunk(new цМ(var6, var7, var8)).getBoundingBoxParent();
            if (var9 != null && var9.minX == (double)var6 && var9.minY == (double)var7 && var9.minZ == (double)var8) {
               this.boundingBoxParent = var9;
            }
         }

         if (this.boundingBoxParent == null) {
            int var10 = 1 << var5;
            this.boundingBoxParent = new щм((double)var6, (double)var7, (double)var8, (double)(var6 + var10), (double)(var7 + var10), (double)(var8 + var10));
         }
      }

      return this.boundingBoxParent;
   }

   private boolean isWorldPlayerUpdate() {
      if (this.this$0.world instanceof Э诶) {
         Э诶 var1 = (Э诶)this.this$0.world;
         return var1.isPlayerUpdate();
      } else {
         return false;
      }
   }

   private void stopCompileTask() {
      this.stopTasks();
      this.compiledChunk.set(фп.DUMMY);
      this.needsUpdate = true;
   }

   public boolean shouldStayLoaded() {
      byte var1 = 24;
      return !(this.getDistanceSq() > 576.0)
         ? true
         : this.isChunkLoaded(this.mapEnumFacing[弟l.WEST.ordinal()])
            && this.isChunkLoaded(this.mapEnumFacing[弟l.NORTH.ordinal()])
            && this.isChunkLoaded(this.mapEnumFacing[弟l.EAST.ordinal()])
            && this.isChunkLoaded(this.mapEnumFacing[弟l.SOUTH.ordinal()]);
   }

   public void rebuildChunk() {
      бО var1 = this.makeCompileTaskChunk();
      var1.execute(this.this$0.fixedBuilder);
   }

   public boolean isPlayerUpdate() {
      return this.playerUpdate;
   }

   private Пх getChunk(цМ var1) {
      Пх var2 = this.chunk;
      if (var2 != null && ComparableChecker.isEnabled(var2)) {
         return var2;
      } else {
         var2 = this.this$0.world.getChunkAt(var1);
         this.chunk = var2;
         return var2;
      }
   }

   private boolean isChunkRegionEmpty(цМ var1) {
      int var2 = var1.getY();
      int var3 = var2 + 15;
      return this.getChunk(var1).isEmptyBetween(var2, var3);
   }

   public void rebuildChunkLater(Oг var1) {
      бО var2 = this.makeCompileTaskChunk();
      var1.schedule(var2);
   }

   private Аж fixBlockLayer(O0 var1, йщ var2, цМ var3, Аж var4) {
      if (CustomBlockLayersManager.isActive()) {
         Аж var5 = CustomBlockLayersManager.getLayerForBlock(var1, var2, var3);
         if (var5 != null) {
            return var5;
         }
      }

      if (!this.fixBlockLayer) {
         return var4;
      } else {
         if (this.isMipmaps) {
            if (var4 == RenderLayerCache.cutout) {
               Лм var6 = var2.getBlock();
               if (var6 instanceof уФ) {
                  return var4;
               }

               if (var6 instanceof ыл) {
                  return var4;
               }

               return RenderLayerCache.cutoutMipped;
            }
         } else if (var4 == RenderLayerCache.cutoutMipped) {
            return RenderLayerCache.cutout;
         }

         return var4;
      }
   }

   public цМ getBlockPosOffset16(弟l var1) {
      return this.mapEnumFacing[var1.ordinal()];
   }

   public Х8 getRenderChunkNeighbour(弟l var1) {
      if (!this.renderChunkNeighboursUpated) {
         this.updateRenderChunkNeighboursValid();
      }

      return this.renderChunkNeighboursValid[var1.ordinal()];
   }

   public Х8(Oг var1) {
      this.this$0 = var1;
      super();
      this.compiledChunk = new AtomicReference<>(фп.DUMMY);
      this.globalTileEntities = Sets.newHashSet();
      this.vertexBuffers = new ChunkRenderTypeMap(var0 -> new Фь(лМ.BLOCK));
      this.frameIndex = -1;
      this.needsUpdate = true;
      this.position = new цМ$Л(-1, -1, -1);
      this.mapEnumFacing = (цМ$Л[])诶У.make(new цМ$Л[6], var0 -> {
         for (int var1x = 0; var1x < var0.length; var1x++) {
            var0[var1x] = new цМ$Л();
         }
      });
      this.isMipmaps = Config.isMipmaps();
      this.fixBlockLayer = !Reflector.betterFoliageClientClass.isResolved();
      this.playerUpdate = false;
      this.renderRegions = Config.isRenderRegions();
      this.renderChunksOfset16 = new Х8[6];
      this.renderChunksOffset16Updated = false;
      this.renderChunkNeighbours = new Х8[弟l.VALUES.length];
      this.renderChunkNeighboursValid = new Х8[弟l.VALUES.length];
      this.renderChunkNeighboursUpated = false;
      this.renderInfo = new ЮА(this, (弟l)null, 0);
   }

   @Override
   public String toString() {
      return "pos: " + this.getPosition() + ", frameIndex: " + this.frameIndex;
   }

   private void beginLayer(ЖБ var1) {
      var1.begin(7, лМ.BLOCK);
   }

   public boolean needsUpdate() {
      return this.needsUpdate;
   }

   private void updateGlobalTileEntities(Set var1) {
      HashSet var2 = Sets.newHashSet(var1);
      HashSet var3 = Sets.newHashSet(this.globalTileEntities);
      var2.removeAll(this.globalTileEntities);
      var3.removeAll(var1);
      this.globalTileEntities.clear();
      this.globalTileEntities.addAll(var1);
      this.this$0.worldRenderer.updateTileEntities(var3, var2);
   }

   public ЮА getRenderInfo() {
      return this.renderInfo;
   }

   private void postRenderOverlays(фч var1, фп var2) {
      this.postRenderOverlay(RenderLayerCache.cutout, var1, var2);
      this.postRenderOverlay(RenderLayerCache.cutoutMipped, var1, var2);
      this.postRenderOverlay(RenderLayerCache.translucent, var1, var2);
   }

   protected void stopTasks() {
      if (this.lastRebuildTask != null) {
         this.lastRebuildTask.cancel();
         this.lastRebuildTask = null;
      }

      if (this.lastResortTransparencyTask != null) {
         this.lastResortTransparencyTask.cancel();
         this.lastResortTransparencyTask = null;
      }
   }

   public boolean setFrameIndex(int var1) {
      if (this.frameIndex == var1) {
         return false;
      } else {
         this.frameIndex = var1;
         return true;
      }
   }

   public boolean resortTransparency(Аж var1, Oг var2) {
      фп var3 = this.getCompiledChunk();
      if (this.lastResortTransparencyTask != null) {
         this.lastResortTransparencyTask.cancel();
      }

      if (!var3.layersStarted.contains(var1)) {
         return false;
      } else {
         if (Oг.FORGE) {
            this.lastResortTransparencyTask = new лф(this, new ъС(this.getPosition()), this.getDistanceSq(), var3);
         } else {
            this.lastResortTransparencyTask = new лф(this, this.getDistanceSq(), var3);
         }

         var2.schedule(this.lastResortTransparencyTask);
         return true;
      }
   }

   public бО makeCompileTaskChunk() {
      this.stopTasks();
      цМ var1 = this.position.toImmutable();
      boolean var2 = true;
      Object var3 = null;
      if (Oг.FORGE) {
         this.lastRebuildTask = new й5(this, new ъС(this.getPosition()), this.getDistanceSq(), (ЬЗ)var3);
      } else {
         this.lastRebuildTask = new й5(this, this.getDistanceSq(), (ЬЗ)var3);
      }

      return this.lastRebuildTask;
   }

   public boolean isBoundingBoxInFrustum(дж var1, int var2) {
      return this.getBoundingBoxParent().И(var1, var2) ? true : var1.isBoundingBoxInFrustum(this.boundingBox);
   }

   private WorldRegionCache makeChunkCacheOF(цМ var1) {
      цМ var2 = var1.add(-1, -1, -1);
      цМ var3 = var1.add(16, 16, 16);
      ЬЗ var4 = this.createRegionRenderCache(this.this$0.world, var2, var3, 1);
      return new WorldRegionCache(var4, var2, var3, 1);
   }

   public void setRenderChunkNeighbour(弟l var1, Х8 var2) {
      this.renderChunkNeighbours[var1.ordinal()] = var2;
      this.renderChunkNeighboursValid[var1.ordinal()] = var2;
   }

   public фп getCompiledChunk() {
      return (фп)this.compiledChunk.get();
   }

   @Override
   public ЬЗ createRegionRenderCache(Вг var1, цМ var2, цМ var3, int var4) {
      return ЬЗ.generateCache(var1, var2, var3, var4, false);
   }

   public Фь getVertexBuffer(Аж var1) {
      return (Фь)this.vertexBuffers.get(var1);
   }

   private Аж[] getBlockRenderLayers(йщ var1, Аж[] var2) {
      if (Oг.FORGE_CAN_RENDER_IN_LAYER_BS) {
         return Oг.BLOCK_RENDER_LAYERS;
      } else {
         var2[0] = 2е.getChunkRenderType(var1);
         return var2;
      }
   }

   protected double getDistanceSq() {
      П诶 var1 = 西ж.getInstance().gameRenderer.getActiveRenderInfo();
      double var2 = this.boundingBox.minX + 8.0 - var1.getProjectedView().x;
      double var4 = this.boundingBox.minY + 8.0 - var1.getProjectedView().y;
      double var6 = this.boundingBox.minZ + 8.0 - var1.getProjectedView().z;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public Х8 getRenderChunkOffset16(Ъю var1, 弟l var2) {
      if (!this.renderChunksOffset16Updated) {
         for (int var3 = 0; var3 < 弟l.VALUES.length; var3++) {
            弟l var4 = 弟l.VALUES[var3];
            цМ var5 = this.getBlockPosOffset16(var4);
            this.renderChunksOfset16[var3] = var1.getRenderChunk(var5);
         }

         this.renderChunksOffset16Updated = true;
      }

      return this.renderChunksOfset16[var2.ordinal()];
   }

   public void setNeedsUpdate(boolean var1) {
      boolean var2 = this.needsUpdate;
      this.needsUpdate = true;
      this.needsImmediateUpdate = var1 | (var2 && this.needsImmediateUpdate);
      if (this.isWorldPlayerUpdate()) {
         this.playerUpdate = true;
      }
   }

   private void postRenderOverlay(Аж var1, фч var2, фп var3) {
      ЖБ var4 = var2.getBuilder(var1);
      if (var4.isDrawing()) {
         var3.setLayerStarted(var1);
         if (var4.getVertexCount() > 0) {
            var3.setLayerUsed(var1);
         }
      }
   }

   private Аж[] getFluidRenderLayers(Сй var1, Аж[] var2) {
      if (Oг.FORGE_CAN_RENDER_IN_LAYER_FS) {
         return Oг.BLOCK_RENDER_LAYERS;
      } else {
         var2[0] = 2е.getRenderType(var1);
         return var2;
      }
   }
}
