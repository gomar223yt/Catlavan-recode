package sg;

import catlavan.render.RenderLayerCache;
import catlavan.util.Reflector;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Oг implements Constable, Comparable {
   Queue uploadTasks;
   int countRenderTasks;
   PriorityQueue renderTasks = Queues.newPriorityQueue();
   РЛ delegatedTaskExecutor;
   Queue freeBuilders;
   int countFreeBuilders;
   List listPausedBuilders;
   Ды renderPosition;
   Logger LOGGER;
   Аж[] BLOCK_RENDER_LAYERS;
   boolean FORGE;
   boolean FORGE_CAN_RENDER_IN_LAYER_BS;
   boolean FORGE_CAN_RENDER_IN_LAYER_FS;
   boolean FORGE_SET_RENDER_LAYER;
   int countRenderBuilders;
   Executor executor;
   Вг world;
   Б弟 worldRenderer;
   фч fixedBuilder;

   public boolean runChunkUploads() {
      boolean var1;
      Runnable var2;
      for (var1 = false; (var2 = (Runnable)this.uploadTasks.poll()) != null; var1 = true) {
         var2.run();
      }

      return var1;
   }

   public boolean hasNoChunkUpdates() {
      return this.countRenderTasks == 0 && this.uploadTasks.isEmpty();
   }

   public Oг(Вг var1, Б弟 var2, Executor var3, boolean var4, фч var5) {
      this(var1, var2, var3, var4, var5, -1);
   }

   private CompletableFuture uploadChunkLayerRaw(ЖБ var1, Фь var2) {
      return var2.uploadLater(var1);
   }

   public void stopChunkUpdates() {
      this.clearChunkUpdates();
   }

   public boolean updateChunkNow(Х8 var1) {
      this.rebuildChunk(var1);
      return true;
   }

   private void clearChunkUpdates() {
      while (!this.renderTasks.isEmpty()) {
         бО var1 = (бО)this.renderTasks.poll();
         if (var1 != null) {
            var1.cancel();
         }
      }

      this.countRenderTasks = 0;
   }

   public void stopWorkerThreads() {
      this.clearChunkUpdates();
      this.delegatedTaskExecutor.close();
      this.freeBuilders.clear();
   }

   public String getDebugInfo() {
      return String.format("pC: %03d, pU: %02d, aB: %02d", this.countRenderTasks, this.uploadTasks.size(), this.countFreeBuilders);
   }

   public void resumeChunkUpdates() {
      this.freeBuilders.addAll(this.listPausedBuilders);
      this.listPausedBuilders.clear();
   }

   public Ды getRenderPosition() {
      return this.renderPosition;
   }

   public void rebuildChunk(Х8 var1) {
      var1.rebuildChunk();
   }

   public static void МА() {
      LOGGER = LogManager.getLogger();
      BLOCK_RENDER_LAYERS = Аж.getBlockRenderTypes().toArray(new Аж[0]);
      FORGE = Reflector.forgeHooksClass.isResolved();
      FORGE_CAN_RENDER_IN_LAYER_BS = Reflector.blockCanRenderInLayerBlockState.3ч();
      FORGE_CAN_RENDER_IN_LAYER_FS = Reflector.blockCanRenderInLayerBlockState.3ч();
      FORGE_SET_RENDER_LAYER = Reflector.forgeHooksClientOnGuiKeyPressedPost.3ч();
   }

   public void pauseChunkUpdates() {
      long var1 = System.currentTimeMillis();
      if (this.listPausedBuilders.size() <= 0) {
         while (this.listPausedBuilders.size() != this.countRenderBuilders) {
            this.runChunkUploads();
            фч var3 = (фч)this.freeBuilders.poll();
            if (var3 != null) {
               this.listPausedBuilders.add(var3);
            }

            if (System.currentTimeMillis() > var1 + 1000L) {
               break;
            }
         }
      }
   }

   public boolean updateTransparencyLater(Х8 var1) {
      return this.freeBuilders.isEmpty() ? false : var1.resortTransparency(RenderLayerCache.translucent, this);
   }

   private void runTask() {
      if (!this.freeBuilders.isEmpty()) {
         бО var1 = (бО)this.renderTasks.poll();
         if (var1 != null) {
            фч var2 = (фч)this.freeBuilders.poll();
            if (var2 == null) {
               this.renderTasks.add(var1);
               return;
            }

            this.countRenderTasks = this.renderTasks.size();
            this.countFreeBuilders = this.freeBuilders.size();
            CompletableFuture.runAsync(() -> {
            }, this.executor).thenCompose(var2x -> var1.execute(var2)).whenComplete((var2x, var3) -> {
               if (var3 != null) {
                  НЙ var4 = НЙ.makeCrashReport(var3, "Batching chunks");
                  西ж.getInstance().crashed(西ж.getInstance().addGraphicsAndWorldToCrashReport(var4));
               } else {
                  this.delegatedTaskExecutor.enqueue((Runnable)() -> {
                     if (var2x == еб.SUCCESSFUL) {
                        var2.resetBuilders();
                     } else {
                        var2.discardBuilders();
                     }

                     this.freeBuilders.add(var2);
                     this.countFreeBuilders = this.freeBuilders.size();
                     this.runTask();
                  });
               }
            });
         }
      }
   }

   public boolean updateChunkLater(Х8 var1) {
      if (this.freeBuilders.isEmpty()) {
         return false;
      } else {
         var1.rebuildChunkLater(this);
         return true;
      }
   }

   public void schedule(бО var1) {
      this.delegatedTaskExecutor.enqueue((Runnable)() -> {
         this.renderTasks.offer(var1);
         this.countRenderTasks = this.renderTasks.size();
         this.runTask();
      });
   }

   public Oг(Вг var1, Б弟 var2, Executor var3, boolean var4, фч var5, int var6) {
      this.uploadTasks = Queues.newConcurrentLinkedQueue();
      this.renderPosition = Ды.ZERO;
      this.listPausedBuilders = new ArrayList();
      this.world = var1;
      this.worldRenderer = var2;
      int var7 = Math.max(
         1, (int)((double)Runtime.getRuntime().maxMemory() * 0.3) / (Аж.getBlockRenderTypes().stream().mapToInt(Аж::getBufferSize).sum() * 4) - 1
      );
      int var8 = Runtime.getRuntime().availableProcessors();
      int var9 = var4 ? var8 : Math.min(var8, 4);
      int var10 = Math.max(1, Math.min(var9, var7));
      if (var6 > 0) {
         var10 = var6;
      }

      this.fixedBuilder = var5;
      ArrayList var11 = Lists.newArrayListWithExpectedSize(var10);

      for (int var12 = 0; var12 < var10; var12++) {
         var11.add(new фч());
      }

      this.freeBuilders = Queues.newConcurrentLinkedQueue(var11);
      this.countFreeBuilders = this.freeBuilders.size();
      this.countRenderBuilders = this.countFreeBuilders;
      this.executor = var3;
      this.delegatedTaskExecutor = РЛ.create(var3, "Chunk Renderer");
      this.delegatedTaskExecutor.enqueue(this::runTask);
   }

   public void setWorld(Вг var1) {
      this.world = var1;
   }

   public void setRenderPosition(Ды var1) {
      this.renderPosition = var1;
   }

   public CompletableFuture uploadChunkLayer(ЖБ var1, Фь var2) {
      return CompletableFuture.runAsync(() -> {
      }, this.uploadTasks::add).thenCompose(var3 -> this.uploadChunkLayerRaw(var1, var2));
   }

   static {
      renderChunksUpdated = 0;
   }
}
