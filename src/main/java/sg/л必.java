package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Either;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class л必 extends ГI implements й弟, AutoCloseable {
   тЫ chunkManager;
   boolean spawnHostiles = true;
   boolean spawnPassives = true;
   long[] recentPositions = new long[4];
   РМ[] recentStatuses = new РМ[4];
   чы[] recentChunks = new чы[4];
   Oм world;
   л必$西 executor;
   Га generator;
   Thread mainThread;
   Еш savedData;
   ъ_ lightManager;
   ВБ ticketManager;
   static List field_217239_c;
   long lastGameTime;
   Т必$西 field_241097_p_;

   @Override
   public boolean canTick(цМ var1) {
      long var2 = ъС.asLong(var1.getX() >> 4, var1.getZ() >> 4);
      return this.isChunkLoaded(var2, Тц::getTickingFuture);
   }

   public int getLoadedChunkCount() {
      return this.chunkManager.getLoadedChunkCount();
   }

   @Override
   public boolean isChunkLoaded(ъС var1) {
      return this.isChunkLoaded(var1.asLong(), Тц::getEntityTickingFuture);
   }

   public л必(Oм var1, Б衣$西 var2, DataFixer var3, ЗД var4, Executor var5, Га var6, int var7, boolean var8, цЭ var9, Supplier var10) {
      this.world = var1;
      this.executor = new л必$西(this, var1);
      this.generator = var6;
      this.mainThread = Thread.currentThread();
      File var11 = var2.getDimensionFolder(var1.getDimensionKey());
      File var12 = new File(var11, "data");
      var12.mkdirs();
      this.savedData = new Еш(var12, var3);
      this.chunkManager = new тЫ(var1, var2, var3, var4, var5, this.executor, this, this.getChunkGenerator(), var9, var10, var7, var8);
      this.lightManager = this.chunkManager.getLightManager();
      this.ticketManager = this.chunkManager.getTicketManager();
      this.invalidateCaches();
   }

   public void untrack(ЪЮ var1) {
      this.chunkManager.untrack(var1);
   }

   public int func_225314_f() {
      return this.executor.getQueueSize();
   }

   public static void ВФ() {
      field_217239_c = РМ.getAll();
   }

   @Override
   public boolean isChunkLoaded(ЪЮ var1) {
      long var2 = ъС.asLong(УХ.floor(var1.getPosX()) >> 4, УХ.floor(var1.getPosZ()) >> 4);
      return this.isChunkLoaded(var2, Тц::getEntityTickingFuture);
   }

   private boolean func_217224_a(Тц var1, int var2) {
      return var1 == null || var1.getChunkLevel() > var2;
   }

   public void save(boolean var1) {
      this.func_217235_l();
      this.chunkManager.save(var1);
   }

   public boolean driveOneTask() {
      return this.executor.driveOne();
   }

   @Override
   public O0 getChunkForLight(int var1, int var2) {
      long var3 = ъС.asLong(var1, var2);
      Тц var5 = this.func_217213_a(var3);
      if (var5 == null) {
         return null;
      } else {
         int var6 = field_217239_c.size() - 1;

         while (true) {
            РМ var7 = (РМ)field_217239_c.get(var6);
            Optional var8 = var5.func_219301_a(var7).getNow(Тц.MISSING_CHUNK).left();
            if (var8.isPresent()) {
               return (O0)var8.get();
            }

            if (var7 == РМ.LIGHT.getParent()) {
               return null;
            }

            var6--;
         }
      }
   }

   @Override
   public чы getChunk(int var1, int var2, РМ var3, boolean var4) {
      if (Thread.currentThread() != this.mainThread) {
         return CompletableFuture.<чы>supplyAsync(() -> this.getChunk(var1, var2, var3, var4), this.executor).join();
      } else {
         Эъ var5 = this.world.getProfiler();
         var5.func_230035_c_("getChunk");
         long var6 = ъС.asLong(var1, var2);

         for (int var8 = 0; var8 < 4; var8++) {
            if (var6 == this.recentPositions[var8] && var3 == this.recentStatuses[var8]) {
               чы var9 = this.recentChunks[var8];
               if (var9 != null || !var4) {
                  return var9;
               }
            }
         }

         var5.func_230035_c_("getChunkCacheMiss");
         CompletableFuture var10 = this.func_217233_c(var1, var2, var3, var4);
         this.executor.driveUntil(var10::isDone);
         чы var11 = (чы)((Either)var10.join()).map(var0 -> var0, var1x -> {
            if (var4) {
               throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException("Chunk not there when requested: " + var1x));
            } else {
               return null;
            }
         });
         this.func_225315_a(var6, var11, var3);
         return var11;
      }
   }

   private boolean isChunkLoaded(long var1, Function var3) {
      Тц var4 = this.func_217213_a(var1);
      if (var4 == null) {
         return false;
      } else {
         Either var5 = ((CompletableFuture)var3.apply(var4)).getNow(Тц.UNLOADED_CHUNK);
         return var5.left().isPresent();
      }
   }

   private CompletableFuture func_217233_c(int var1, int var2, РМ var3, boolean var4) {
      ъС var5 = new ъС(var1, var2);
      long var6 = var5.asLong();
      int var8 = 33 + РМ.getDistance(var3);
      Тц var9 = this.func_217213_a(var6);
      if (var4) {
         this.ticketManager.registerWithLevel(бв.UNKNOWN, var5, var8, var5);
         if (this.func_217224_a(var9, var8)) {
            Эъ var10 = this.world.getProfiler();
            var10.startSection("chunkLoad");
            this.func_217235_l();
            var9 = this.func_217213_a(var6);
            var10.endSection();
            if (this.func_217224_a(var9, var8)) {
               throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException("No chunk holder after ticket has been added"));
            }
         }
      }

      return this.func_217224_a(var9, var8) ? Тц.MISSING_CHUNK_FUTURE : var9.func_219276_a(var3, this.chunkManager);
   }

   public Га getChunkGenerator() {
      return this.generator;
   }

   @Override
   public Пх getChunkNow(int var1, int var2) {
      if (Thread.currentThread() != this.mainThread) {
         return null;
      } else {
         this.world.getProfiler().func_230035_c_("getChunkNow");
         long var3 = ъС.asLong(var1, var2);

         for (int var5 = 0; var5 < 4; var5++) {
            if (var3 == this.recentPositions[var5] && this.recentStatuses[var5] == РМ.FULL) {
               чы var6 = this.recentChunks[var5];
               return var6 instanceof Пх ? (Пх)var6 : null;
            }
         }

         Тц var8 = this.func_217213_a(var3);
         if (var8 == null) {
            return null;
         } else {
            Either var9 = (Either)var8.func_225410_b(РМ.FULL).getNow((Either)null);
            if (var9 == null) {
               return null;
            } else {
               чы var7 = (чы)var9.left().orElse((чы)null);
               if (var7 != null) {
                  this.func_225315_a(var3, var7, РМ.FULL);
                  if (var7 instanceof Пх) {
                     return (Пх)var7;
                  }
               }

               return null;
            }
         }
      }
   }

   public void updatePlayerPosition(ГЕ var1) {
      this.chunkManager.updatePlayerPosition(var1);
   }

   @Override
   public String makeString() {
      return "ServerChunkCache: " + this.getLoadedChunkCount();
   }

   @Override
   public void forceChunk(ъС var1, boolean var2) {
      this.ticketManager.forceChunk(var1, var2);
   }

   public void tick(BooleanSupplier var1) {
      this.world.getProfiler().startSection("purge");
      this.ticketManager.tick();
      this.func_217235_l();
      this.world.getProfiler().endStartSection("chunks");
      this.tickChunks();
      this.world.getProfiler().endStartSection("unload");
      this.chunkManager.tick(var1);
      this.world.getProfiler().endSection();
      this.invalidateCaches();
   }

   private void tickChunks() {
      long var1 = this.world.getGameTime();
      long var3 = var1 - this.lastGameTime;
      this.lastGameTime = var1;
      Д0 var5 = this.world.getWorldInfo();
      boolean var6 = this.world.isDebug();
      boolean var7 = this.world.getGameRules().getBoolean(вЯ.DO_MOB_SPAWNING);
      if (!var6) {
         this.world.getProfiler().startSection("pollingChunks");
         int var8 = this.world.getGameRules().getInt(вЯ.RANDOM_TICK_SPEED);
         boolean var9 = var5.getGameTime() % 400L == 0L;
         this.world.getProfiler().startSection("naturalSpawnCount");
         int var10 = this.ticketManager.getSpawningChunksCount();
         Т必$西 var11 = Т必.func_234964_a_(var10, this.world.func_241136_z_(), this::func_241098_a_);
         this.field_241097_p_ = var11;
         this.world.getProfiler().endSection();
         ArrayList var12 = Lists.newArrayList(this.chunkManager.getLoadedChunksIterable());
         Collections.shuffle(var12);
         var12.forEach(var7x -> {
            Optional var8x = var7x.getTickingFuture().getNow(Тц.UNLOADED_CHUNK).left();
            if (var8x.isPresent()) {
               this.world.getProfiler().startSection("broadcast");
               var7x.sendChanges((Пх)var8x.get());
               this.world.getProfiler().endSection();
               Optional var9x = var7x.getEntityTickingFuture().getNow(Тц.UNLOADED_CHUNK).left();
               if (var9x.isPresent()) {
                  Пх var10x = (Пх)var9x.get();
                  ъС var11x = var7x.getPosition();
                  if (!this.chunkManager.isOutsideSpawningRadius(var11x)) {
                     var10x.setInhabitedTime(var10x.getInhabitedTime() + var3);
                     if (var7 && (this.spawnHostiles || this.spawnPassives) && this.world.getWorldBorder().contains(var10x.getPos())) {
                        Т必.func_234979_a_(this.world, var10x, var11, this.spawnPassives, this.spawnHostiles, var9);
                     }

                     this.world.tickEnvironment(var10x, var8);
                  }
               }
            }
         });
         this.world.getProfiler().startSection("customSpawners");
         if (var7) {
            this.world.func_241123_a_(this.spawnHostiles, this.spawnPassives);
         }

         this.world.getProfiler().endSection();
         this.world.getProfiler().endSection();
      }

      this.chunkManager.tickEntityTracker();
   }

   public void sendToTrackingAndSelf(ЪЮ var1, Вя var2) {
      this.chunkManager.sendToTrackingAndSelf(var1, var2);
   }

   public int getLoadedChunksCount() {
      return this.chunkManager.func_219174_c();
   }

   public void setViewDistance(int var1) {
      this.chunkManager.setViewDistance(var1);
   }

   @Override
   public void close() {
      this.save(true);
      this.lightManager.close();
      this.chunkManager.close();
   }

   private void func_241098_a_(long var1, Consumer var3) {
      Тц var4 = this.func_217213_a(var1);
      if (var4 != null) {
         var4.getBorderFuture().getNow(Тц.UNLOADED_CHUNK).left().ifPresent(var3);
      }
   }

   public void markBlockChanged(цМ var1) {
      int var2 = var1.getX() >> 4;
      int var3 = var1.getZ() >> 4;
      Тц var4 = this.func_217213_a(ъС.asLong(var2, var3));
      if (var4 != null) {
         var4.func_244386_a(var1);
      }
   }

   public void sendToAllTracking(ЪЮ var1, Вя var2) {
      this.chunkManager.sendToAllTracking(var1, var2);
   }

   @Override
   public void markLightChanged(ЮЦ var1, Гд var2) {
      this.executor.execute(() -> {
         Тц var3 = this.func_217213_a(var2.asChunkPos().asLong());
         if (var3 != null) {
            var3.markLightChanged(var1, var2.getSectionY());
         }
      });
   }

   @Override
   public boolean chunkExists(int var1, int var2) {
      Тц var3 = this.func_217213_a(new ъС(var1, var2).asLong());
      int var4 = 33 + РМ.getDistance(РМ.FULL);
      return !this.func_217224_a(var3, var4);
   }

   private void func_225315_a(long var1, чы var3, РМ var4) {
      for (int var5 = 3; var5 > 0; var5--) {
         this.recentPositions[var5] = this.recentPositions[var5 - 1];
         this.recentStatuses[var5] = this.recentStatuses[var5 - 1];
         this.recentChunks[var5] = this.recentChunks[var5 - 1];
      }

      this.recentPositions[0] = var1;
      this.recentStatuses[0] = var4;
      this.recentChunks[0] = var3;
   }

   public Еш getSavedData() {
      return this.savedData;
   }

   public М1 getPointOfInterestManager() {
      return this.chunkManager.getPointOfInterestManager();
   }

   private void invalidateCaches() {
      Arrays.fill(this.recentPositions, ъС.SENTINEL);
      Arrays.fill(this.recentStatuses, null);
      Arrays.fill(this.recentChunks, null);
   }

   public Вг getWorld() {
      return this.world;
   }

   @Override
   public void setAllowedSpawnTypes(boolean var1, boolean var2) {
      this.spawnHostiles = var1;
      this.spawnPassives = var2;
   }

   public void track(ЪЮ var1) {
      this.chunkManager.track(var1);
   }

   public Т必$西 func_241101_k_() {
      return this.field_241097_p_;
   }

   public void registerTicket(бв var1, ъС var2, int var3, Object var4) {
      this.ticketManager.register(var1, var2, var3, var4);
   }

   public ъ_ getLightManager() {
      return this.lightManager;
   }

   private boolean func_217235_l() {
      boolean var1 = this.ticketManager.processUpdates(this.chunkManager);
      boolean var2 = this.chunkManager.refreshOffThreadCache();
      if (!var1 && !var2) {
         return false;
      } else {
         this.invalidateCaches();
         return true;
      }
   }

   private Тц func_217213_a(long var1) {
      return this.chunkManager.func_219219_b(var1);
   }

   public CompletableFuture func_217232_b(int var1, int var2, РМ var3, boolean var4) {
      boolean var5 = Thread.currentThread() == this.mainThread;
      CompletableFuture var6;
      if (var5) {
         var6 = this.func_217233_c(var1, var2, var3, var4);
         this.executor.driveUntil(var6::isDone);
      } else {
         var6 = CompletableFuture.<CompletableFuture>supplyAsync(() -> this.func_217233_c(var1, var2, var3, var4), this.executor).thenCompose(var0 -> var0);
      }

      return var6;
   }

   public String getDebugInfo(ъС var1) {
      return this.chunkManager.getDebugInfo(var1);
   }

   public void releaseTicket(бв var1, ъС var2, int var3, Object var4) {
      this.ticketManager.release(var1, var2, var3, var4);
   }
}
