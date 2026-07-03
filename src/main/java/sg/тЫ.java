package sg;

import catlavan.util.Reflector;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ByteMap;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.File;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class тЫ extends ЕЖ implements AutoCloseable, Тц$西 {
   Int2ObjectMap entities;
   Long2ObjectLinkedOpenHashMap loadedChunks = new Long2ObjectLinkedOpenHashMap();
   Long2ObjectLinkedOpenHashMap immutableLoadedChunks = this.loadedChunks.clone();
   Long2ObjectLinkedOpenHashMap chunksToUnload = new Long2ObjectLinkedOpenHashMap();
   LongSet loadedPositions = new LongOpenHashSet();
   LongSet unloadableChunks = new LongOpenHashSet();
   AtomicInteger field_219268_v = new AtomicInteger();
   必е playerGenerationTracker = new 必е();
   Long2ByteMap field_241087_z_;
   Queue saveTasks;
   ЗД templateManager;
   File dimensionDirectory;
   Oм world;
   Га generator;
   щГ mainThread;
   цЭ field_219266_t;
   6К field_219263_q;
   Г9 field_219264_r;
   Г9 field_219265_s;
   ъ_ lightManager;
   тЫ$西 ticketManager;
   Supplier field_219259_m;
   М1 pointOfInterestManager;
   Logger LOGGER;
   static int MAX_LOADED_LEVEL = 44;
   int viewDistance;
   boolean immutableLoadedChunksDirty;

   public String getDebugInfo(ъС var1) {
      Тц var2 = this.func_219219_b(var1.asLong());
      if (var2 == null) {
         return "null";
      } else {
         String var3 = var2.getChunkLevel() + "\n";
         РМ var4 = var2.func_219285_d();
         чы var5 = var2.func_219287_e();
         if (var4 != null) {
            var3 = var3 + "St: §" + var4.ordinal() + var4 + "§r\n";
         }

         if (var5 != null) {
            var3 = var3 + "Ch: §" + var5.getStatus().ordinal() + var5.getStatus() + "§r\n";
         }

         Тц$И var6 = var2.func_219300_g();
         var3 = var3 + "§" + var6.ordinal() + var6;
         return var3 + "§r";
      }
   }

   protected void sendToTrackingAndSelf(ЪЮ var1, Вя var2) {
      тЫ$ж var3 = (тЫ$ж)this.entities.get(var1.getEntityId());
      if (var3 != null) {
         var3.sendToTrackingAndSelf(var2);
      }
   }

   protected Тц func_219220_a(long var1) {
      return (Тц)this.loadedChunks.get(var1);
   }

   public тЫ(Oм var1, Б衣$西 var2, DataFixer var3, ЗД var4, Executor var5, щГ var6, й弟 var7, Га var8, цЭ var9, Supplier var10, int var11, boolean var12) {
      super(new File(var2.getDimensionFolder(var1.getDimensionKey()), "region"), var3, var12);
      this.entities = new Int2ObjectOpenHashMap();
      this.field_241087_z_ = new Long2ByteOpenHashMap();
      this.saveTasks = Queues.newConcurrentLinkedQueue();
      this.templateManager = var4;
      this.dimensionDirectory = var2.getDimensionFolder(var1.getDimensionKey());
      this.world = var1;
      this.generator = var8;
      this.mainThread = var6;
      РЛ var13 = РЛ.create(var5, "worldgen");
      Г9 var14 = Г9.inline("main", var6::enqueue);
      this.field_219266_t = var9;
      РЛ var15 = РЛ.create(var5, "light");
      this.field_219263_q = new 6К(ImmutableList.of(var13, var14, var15), var5, Integer.MAX_VALUE);
      this.field_219264_r = this.field_219263_q.func_219087_a(var13, false);
      this.field_219265_s = this.field_219263_q.func_219087_a(var14, false);
      this.lightManager = new ъ_(var7, this, this.world.getDimensionType().hasSkyLight(), var15, this.field_219263_q.func_219087_a(var15, false));
      this.ticketManager = new тЫ$西(this, var5, var6);
      this.field_219259_m = var10;
      this.pointOfInterestManager = new М1(new File(this.dimensionDirectory, "poi"), var3, var12);
      this.setViewDistance(var11);
   }

   protected void func_219209_c(ъС var1) {
      this.mainThread
         .enqueue(
            诶У.namedRunnable(
               () -> this.ticketManager.releaseWithLevel(бв.LIGHT, var1, 33 + РМ.getDistance(РМ.FEATURES), var1), () -> "release light ticket " + var1
            )
         );
   }

   protected void track(ЪЮ var1) {
      boolean var2 = var1 instanceof _е;
      if (Reflector.partEntityClass.isResolved()) {
         var2 = Reflector.partEntityClass.isInstance(var1);
      }

      if (!var2) {
         1Х var3 = var1.getType();
         int var4 = var3.func_233602_m_() * 16;
         int var5 = var3.getUpdateFrequency();
         if (this.entities.containsKey(var1.getEntityId())) {
            throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException("Entity is already tracked!"));
         }

         тЫ$ж var6 = new тЫ$ж(this, var1, var4, var5, var3.shouldSendVelocityUpdates());
         this.entities.put(var1.getEntityId(), var6);
         var6.updateTrackingState(this.world.getPlayers());
         if (var1 instanceof ГЕ) {
            ГЕ var7 = (ГЕ)var1;
            this.setPlayerTracking(var7, true);
            ObjectIterator var8 = this.entities.values().iterator();

            while (var8.hasNext()) {
               тЫ$ж var9 = (тЫ$ж)var8.next();
               if (var9.entity != var7) {
                  var9.updateTrackingState(var7);
               }
            }
         }
      }
   }

   boolean isOutsideSpawningRadius(ъС var1) {
      long var2 = var1.asLong();
      return !this.ticketManager.isOutsideSpawningRadius(var2)
         ? true
         : this.playerGenerationTracker.getGeneratingPlayers(var2).noneMatch(var1x -> !var1x.isSpectator() && getDistanceSquaredToChunk(var1, var1x) < 16384.0);
   }

   public static void _7/* $VF was: 47*/() {
      LOGGER = LogManager.getLogger();
      MAX_LOADED_LEVEL = 33 + РМ.maxDistance();
   }

   void setPlayerTracking(ГЕ var1, boolean var2) {
      boolean var3 = this.cannotGenerateChunks(var1);
      boolean var4 = this.playerGenerationTracker.cannotGenerateChunks(var1);
      int var5 = УХ.floor(var1.getPosX()) >> 4;
      int var6 = УХ.floor(var1.getPosZ()) >> 4;
      if (var2) {
         this.playerGenerationTracker.addPlayer(ъС.asLong(var5, var6), var1, var3);
         this.func_223489_c(var1);
         if (!var3) {
            this.ticketManager.updatePlayerPosition(Гд.from(var1), var1);
         }
      } else {
         Гд var7 = var1.getManagedSectionPos();
         this.playerGenerationTracker.removePlayer(var7.asChunkPos().asLong(), var1);
         if (!var4) {
            this.ticketManager.removePlayer(var7, var1);
         }
      }

      for (int var10 = var5 - this.viewDistance; var10 <= var5 + this.viewDistance; var10++) {
         for (int var8 = var6 - this.viewDistance; var8 <= var6 + this.viewDistance; var8++) {
            ъС var9 = new ъС(var10, var8);
            this.setChunkLoadedAtClient(var1, var9, new Вя[2], !var2, var2);
         }
      }
   }

   private boolean cannotGenerateChunks(ГЕ var1) {
      return var1.isSpectator() && !this.world.getGameRules().getBoolean(вЯ.SPECTATORS_GENERATE_CHUNKS);
   }

   public int func_219174_c() {
      return this.field_219268_v.get();
   }

   public CompletableFuture func_222973_a(Пх var1) {
      return this.mainThread.runAsync(() -> var1.saveScheduledTicks(this.world));
   }

   protected void save(boolean var1) {
      if (var1) {
         List var2 = this.immutableLoadedChunks.values().stream().filter(Тц::isAccessible).peek(Тц::updateAccessible).collect(Collectors.toList());
         MutableBoolean var3 = new MutableBoolean();

         do {
            var3.setFalse();
            var2.stream().map(var1x -> {
               CompletableFuture var2x;
               do {
                  var2x = var1x.func_219302_f();
                  this.mainThread.driveUntil(var2x::isDone);
               } while (var2x != var1x.func_219302_f());

               return (чы)var2x.join();
            }).filter(var0 -> var0 instanceof нС || var0 instanceof Пх).filter(this::chunkSave).forEach(var1x -> var3.setTrue());
         } while (var3.isTrue());

         this.scheduleUnloads(() -> true);
         this.func_227079_i_();
         LOGGER.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", this.dimensionDirectory.getName());
      } else {
         this.immutableLoadedChunks.values().stream().filter(Тц::isAccessible).forEach(var1x -> {
            чы var2x = (чы)var1x.func_219302_f().getNow((чы)null);
            if (var2x instanceof нС || var2x instanceof Пх) {
               this.chunkSave(var2x);
               var1x.updateAccessible();
            }
         });
      }
   }

   protected ъ_ getLightManager() {
      return this.lightManager;
   }

   protected IntSupplier func_219191_c(long var1) {
      return () -> {
         Тц var3 = this.func_219219_b(var1);
         return var3 == null ? _弟.MAX_LOADED_LEVELS - 1 : Math.min(var3.func_219281_j(), _弟.MAX_LOADED_LEVELS - 1);
      };
   }

   private РМ func_219205_a(РМ var1, int var2) {
      РМ var3;
      if (var2 == 0) {
         var3 = var1.getParent();
      } else {
         var3 = РМ.getStatus(РМ.getDistance(var1) + var2);
      }

      return var3;
   }

   private boolean func_241090_h_(ъС var1) {
      byte var2 = this.field_241087_z_.get(var1.asLong());
      if (var2 != 0) {
         return var2 == 1;
      } else {
         ЛЛ var3 = this.loadChunkData(var1);
         if (var3 == null) {
            this.func_241089_g_(var1);
            return false;
         } else {
            РМ$Л var4 = Ещ.getChunkStatus(var3);
            return this.func_241088_a_(var1, var4) == 1;
         }
      }
   }

   protected void tickEntityTracker() {
      ArrayList var1 = Lists.newArrayList();
      List var2 = this.world.getPlayers();
      ObjectIterator var3 = this.entities.values().iterator();

      while (var3.hasNext()) {
         тЫ$ж var4 = (тЫ$ж)var3.next();
         Гд var5 = var4.pos;
         Гд var6 = Гд.from(var4.entity);
         if (!Objects.equals(var5, var6)) {
            var4.updateTrackingState(var2);
            ЪЮ var7 = var4.entity;
            if (var7 instanceof ГЕ) {
               var1.add((ГЕ)var7);
            }

            var4.pos = var6;
         }

         var4.entry.tick();
      }

      if (!var1.isEmpty()) {
         var3 = this.entities.values().iterator();

         while (var3.hasNext()) {
            тЫ$ж var9 = (тЫ$ж)var3.next();
            var9.updateTrackingState(var1);
         }
      }
   }

   void func_225406_a(Writer var1) {
      9Г var2 = 9Г.func_225428_a()
         .func_225423_a("x")
         .func_225423_a("z")
         .func_225423_a("level")
         .func_225423_a("in_memory")
         .func_225423_a("status")
         .func_225423_a("full_status")
         .func_225423_a("accessible_ready")
         .func_225423_a("ticking_ready")
         .func_225423_a("entity_ticking_ready")
         .func_225423_a("ticket")
         .func_225423_a("spawning")
         .func_225423_a("entity_count")
         .func_225423_a("block_entity_count")
         .func_225422_a(var1);
      ObjectBidirectionalIterator var3 = this.immutableLoadedChunks.long2ObjectEntrySet().iterator();

      while (var3.hasNext()) {
         Entry var4 = (Entry)var3.next();
         ъС var5 = new ъС(var4.getLongKey());
         Тц var6 = (Тц)var4.getValue();
         Optional var7 = Optional.ofNullable(var6.func_219287_e());
         Optional var8 = var7.flatMap(var0 -> var0 instanceof Пх ? Optional.of((чы)var0) : Optional.empty());
         var2.func_225426_a(
            new Object[]{
               var5.x,
               var5.z,
               var6.getChunkLevel(),
               var7.isPresent(),
               var7.map(чы::getStatus).orElse((РМ)null),
               var8.map(Пх::getLocationType).orElse((Тц$И)null),
               func_225402_a(var6.getBorderFuture()),
               func_225402_a(var6.getTickingFuture()),
               func_225402_a(var6.getEntityTickingFuture()),
               this.ticketManager.func_225413_c(var4.getLongKey()),
               !this.isOutsideSpawningRadius(var5),
               var8.<Integer>map(var0 -> Stream.of(var0.getEntityLists()).mapToInt(19::size).sum()).orElse(0),
               var8.<Integer>map(var0 -> var0.getTileEntityMap().size()).orElse(0)
            }
         );
      }
   }

   protected void sendToAllTracking(ЪЮ var1, Вя var2) {
      тЫ$ж var3 = (тЫ$ж)this.entities.get(var1.getEntityId());
      if (var3 != null) {
         var3.sendToAllTracking(var2);
      }
   }

   protected void tick(BooleanSupplier var1) {
      Эъ var2 = this.world.getProfiler();
      var2.startSection("poi");
      this.pointOfInterestManager.tick(var1);
      var2.endStartSection("chunk_unload");
      if (!this.world.isSaveDisabled()) {
         this.scheduleUnloads(var1);
      }

      var2.endSection();
   }

   public CompletableFuture func_219179_a(Тц var1) {
      ъС var2 = var1.getPosition();
      CompletableFuture var3 = this.func_219236_a(var2, 1, var0 -> РМ.FULL);
      CompletableFuture var4 = var3.thenApplyAsync(var0 -> var0.flatMap(var0x -> {
            Пх var1x = (Пх)var0x.get(var0x.size() / 2);
            var1x.postProcess();
            return Either.left(var1x);
         }), var2x -> this.field_219265_s.enqueue(6К.func_219081_a(var1, var2x)));
      var4.thenAcceptAsync(var2x -> var2x.mapLeft(var2xx -> {
            this.field_219268_v.getAndIncrement();
            Вя[] var3x = new Вя[2];
            this.getTrackingPlayers(var2, false).forEach(var3xx -> this.sendChunkData(var3xx, var3x, var2xx));
            return Either.left(var2xx);
         }), var2x -> this.field_219265_s.enqueue(6К.func_219081_a(var1, var2x)));
      return var4;
   }

   private CompletableFuture func_219200_b(Тц var1) {
      CompletableFuture var2 = var1.func_219301_a(РМ.FULL.getParent());
      return var2.thenApplyAsync(var2x -> {
         РМ var3 = Тц.getChunkStatusFromLevel(var1.getChunkLevel());
         return !var3.isAtLeast(РМ.FULL) ? Тц.MISSING_CHUNK : var2x.mapLeft(var2xx -> {
            ъС var3x = var1.getPosition();
            Пх var4;
            if (var2xx instanceof нС) {
               var4 = ((нС)var2xx).getChunk();
            } else {
               var4 = new Пх(this.world, (ьI)var2xx);
               var1.func_219294_a(new нС(var4));
            }

            var4.setLocationType(() -> Тц.getLocationTypeFromLevel(var1.getChunkLevel()));
            var4.postLoad();
            if (this.loadedPositions.add(var3x.asLong())) {
               var4.setLoaded(true);
               this.world.addTileEntities(var4.getTileEntityMap().values());
               ArrayList var5 = null;
               19[] var6 = var4.getEntityLists();
               int var7 = var6.length;

               for (int var8 = 0; var8 < var7; var8++) {
                  for (ЪЮ var10 : var6[var8]) {
                     if (!(var10 instanceof М3) && !this.world.addEntityIfNotDuplicate(var10)) {
                        if (var5 == null) {
                           var5 = Lists.newArrayList(new ЪЮ[]{var10});
                        } else {
                           var5.add(var10);
                        }
                     }
                  }
               }

               if (var5 != null) {
                  var5.forEach(var4::removeEntity);
               }

               if (Reflector.chunkEventLoadCtor.exists()) {
                  Reflector.newInstanceBoolean(Reflector.chunkEventLoadCtor, var4);
               }
            }

            return var4;
         });
      }, var2x -> this.field_219265_s.enqueue(6К.func_219069_a(var2x, var1.getPosition().asLong(), var1::getChunkLevel)));
   }

   public int getLoadedChunkCount() {
      return this.immutableLoadedChunks.size();
   }

   private CompletableFuture func_219236_a(ъС var1, int var2, IntFunction var3) {
      ArrayList var4 = Lists.newArrayList();
      int var5 = var1.x;
      int var6 = var1.z;

      for (int var7 = -var2; var7 <= var2; var7++) {
         for (int var8 = -var2; var8 <= var2; var8++) {
            int var9 = Math.max(Math.abs(var8), Math.abs(var7));
            ъС var10 = new ъС(var5 + var8, var6 + var7);
            long var11 = var10.asLong();
            Тц var13 = this.func_219220_a(var11);
            if (var13 == null) {
               return CompletableFuture.completedFuture(Either.right(new sg.тЫ.ф(this, var10)));
            }

            РМ var14 = (РМ)var3.apply(var9);
            CompletableFuture var15 = var13.func_219276_a(var14, this);
            var4.add(var15);
         }
      }

      CompletableFuture var16 = 诶У.gather(var4);
      return var16.thenApply(var4x -> {
         ArrayList var5x = Lists.newArrayList();
         int var6x = 0;

         for (Either var8x : var4x) {
            Optional var9x = var8x.left();
            if (!var9x.isPresent()) {
               return Either.right(new sg.тЫ.Л(this, var5, var6x, var2, var6, var8x));
            }

            var5x.add((чы)var9x.get());
            var6x++;
         }

         return Either.left(var5x);
      });
   }

   private void func_241089_g_(ъС var1) {
      this.field_241087_z_.put(var1.asLong(), (byte)-1);
   }

   private CompletableFuture chunkLoad(ъС var1) {
      return CompletableFuture.supplyAsync(() -> {
         this.world.getProfiler().func_230035_c_("chunkLoad");
         ЛЛ var2 = this.loadChunkData(var1);
         if (var2 != null) {
            boolean var3 = var2.contains("Level", 10) && var2.getCompound("Level").contains("Status", 8);
            if (var3) {
               ьI var4 = Ещ.read(this.world, this.templateManager, this.pointOfInterestManager, var1, var2);
               var4.setLastSaveTime(this.world.getGameTime());
               this.func_241088_a_(var1, var4.getStatus().getType());
               return Either.left(var4);
            }

            LOGGER.error("Chunk file at {} is missing level data, skipping", var1);
         }

         this.func_241089_g_(var1);
         return Either.left(new ьI(var1, Х1.EMPTY));
      }, this.mainThread);
   }

   protected Iterable getLoadedChunksIterable() {
      return Iterables.unmodifiableIterable(this.immutableLoadedChunks.values());
   }

   private static double getDistanceSquaredToChunk(ъС var0, ЪЮ var1) {
      double var2 = (double)(var0.x * 16 + 8);
      double var4 = (double)(var0.z * 16 + 8);
      double var6 = var2 - var1.getPosX();
      double var8 = var4 - var1.getPosZ();
      return var6 * var6 + var8 * var8;
   }

   protected boolean refreshOffThreadCache() {
      if (!this.immutableLoadedChunksDirty) {
         return false;
      } else {
         this.immutableLoadedChunks = this.loadedChunks.clone();
         this.immutableLoadedChunksDirty = false;
         return true;
      }
   }

   protected void untrack(ЪЮ var1) {
      if (var1 instanceof ГЕ) {
         ГЕ var2 = (ГЕ)var1;
         this.setPlayerTracking(var2, false);
         ObjectIterator var3 = this.entities.values().iterator();

         while (var3.hasNext()) {
            тЫ$ж var4 = (тЫ$ж)var3.next();
            var4.removeTracker(var2);
         }
      }

      тЫ$ж var5 = (тЫ$ж)this.entities.remove(var1.getEntityId());
      if (var5 != null) {
         var5.removeAllTrackers();
      }
   }

   private Тц setChunkLevel(long var1, int var3, Тц var4, int var5) {
      if (var5 > MAX_LOADED_LEVEL && var3 > MAX_LOADED_LEVEL) {
         return var4;
      } else {
         if (var4 != null) {
            var4.setChunkLevel(var3);
         }

         if (var4 != null) {
            if (var3 > MAX_LOADED_LEVEL) {
               this.unloadableChunks.add(var1);
            } else {
               this.unloadableChunks.remove(var1);
            }
         }

         if (var3 <= MAX_LOADED_LEVEL && var4 == null) {
            var4 = (Тц)this.chunksToUnload.remove(var1);
            if (var4 != null) {
               var4.setChunkLevel(var3);
            } else {
               var4 = new Тц(new ъС(var1), var3, this.lightManager, this.field_219263_q, this);
            }

            this.loadedChunks.put(var1, var4);
            this.immutableLoadedChunksDirty = true;
         }

         return var4;
      }
   }

   private ЛЛ loadChunkData(ъС var1) {
      ЛЛ var2 = this.readChunk(var1);
      return var2 == null ? null : this.func_235968_a_(this.world.getDimensionKey(), this.field_219259_m, var2);
   }

   private static String func_225402_a(CompletableFuture var0) {
      Either var1 = (Either)var0.getNow((Either)null);
      return var1 != null ? (String)var1.map(var0x -> "done", var0x -> "unloaded") : "not completed";
   }

   private boolean chunkSave(чы var1) {
      this.pointOfInterestManager.saveIfDirty(var1.getPos());
      if (!var1.isModified()) {
         return false;
      } else {
         var1.setLastSaveTime(this.world.getGameTime());
         var1.setModified(false);
         ъС var2 = var1.getPos();
         РМ var3 = var1.getStatus();
         if (var3.getType() != РМ$Л.LEVELCHUNK) {
            if (this.func_241090_h_(var2)) {
               return false;
            }

            if (var3 == РМ.EMPTY && var1.getStructureStarts().values().stream().noneMatch(衣д::isValid)) {
               return false;
            }
         }

         this.world.getProfiler().func_230035_c_("chunkSave");
         ЛЛ var4 = Ещ.write(this.world, var1);
         if (Reflector.chunkDataEventSaveCtor.exists()) {
            Вг var5 = (Вг)Reflector.invokeObject(var1, Reflector.chunkGetWorldForge);
            Reflector.newInstanceBoolean(Reflector.chunkDataEventSaveCtor, var1, var5 != null ? var5 : this.world, var4);
         }

         this.writeChunk(var2, var4);
         this.func_241088_a_(var2, var3.getType());
         return true;
      }
   }

   @Override
   public Stream getTrackingPlayers(ъС var1, boolean var2) {
      return this.playerGenerationTracker.getGeneratingPlayers(var1.asLong()).filter(var3 -> {
         int var4 = func_219215_b(var1, var3, true);
         return var4 > this.viewDistance ? false : !var2 || var4 == this.viewDistance;
      });
   }

   protected тЫ$西 getTicketManager() {
      return this.ticketManager;
   }

   private byte func_241088_a_(ъС var1, РМ$Л var2) {
      return this.field_241087_z_.put(var1.asLong(), (byte)(var2 == РМ$Л.PROTOCHUNK ? -1 : 1));
   }

   public CompletableFuture func_219244_a(Тц var1, РМ var2) {
      ъС var3 = var1.getPosition();
      if (var2 == РМ.EMPTY) {
         return this.chunkLoad(var3);
      } else {
         CompletableFuture var4 = var1.func_219276_a(var2.getParent(), this);
         return var4.thenComposeAsync(var4x -> {
            Optional var5 = var4x.left();
            if (!var5.isPresent()) {
               return CompletableFuture.completedFuture(var4x);
            } else {
               if (var2 == РМ.LIGHT) {
                  this.ticketManager.registerWithLevel(бв.LIGHT, var3, 33 + РМ.getDistance(РМ.FEATURES), var3);
               }

               чы var6 = (чы)var5.get();
               if (var6.getStatus().isAtLeast(var2)) {
                  CompletableFuture var7;
                  if (var2 == РМ.LIGHT) {
                     var7 = this.chunkGenerate(var1, var2);
                  } else {
                     var7 = var2.doLoadingWork(this.world, this.templateManager, this.lightManager, var2xx -> this.func_219200_b(var1), var6);
                  }

                  this.field_219266_t.statusChanged(var3, var2);
                  return var7;
               } else {
                  return this.chunkGenerate(var1, var2);
               }
            }
         }, this.mainThread);
      }
   }

   protected void setChunkLoadedAtClient(ГЕ var1, ъС var2, Вя[] var3, boolean var4, boolean var5) {
      if (var1.world == this.world) {
         if (Reflector.iForgeEntityOnRemovedFromWorld.3ч()) {
            Reflector.iForgeEntityOnRemovedFromWorld.3(var4, var5, var1, var2, this.world);
         }

         if (var5 && !var4) {
            Тц var6 = this.func_219219_b(var2.asLong());
            if (var6 != null) {
               Пх var7 = var6.getChunkIfComplete();
               if (var7 != null) {
                  this.sendChunkData(var1, var3, var7);
               }

               Э9.sendChuckPos(this.world, var2);
            }
         }

         if (!var5 && var4) {
            var1.sendChunkUnload(var2);
         }
      }
   }

   protected Тц func_219219_b(long var1) {
      return (Тц)this.immutableLoadedChunks.get(var1);
   }

   private void sendChunkData(ГЕ var1, Вя[] var2, Пх var3) {
      if (var2[0] == null) {
         var2[0] = new рO(var3, 65535);
         var2[1] = new ДЩ(var3.getPos(), this.lightManager, true);
      }

      var1.sendChunkLoad(var3.getPos(), var2[0], var2[1]);
      Э9.sendChuckPos(this.world, var3.getPos());
      ArrayList var4 = Lists.newArrayList();
      ArrayList var5 = Lists.newArrayList();
      ObjectIterator var6 = this.entities.values().iterator();

      while (var6.hasNext()) {
         тЫ$ж var7 = (тЫ$ж)var6.next();
         ЪЮ var8 = var7.entity;
         if (var8 != var1 && var8.chunkCoordX == var3.getPos().x && var8.chunkCoordZ == var3.getPos().z) {
            var7.updateTrackingState(var1);
            if (var8 instanceof 0Ф && ((0Ф)var8).getLeashHolder() != null) {
               var4.add(var8);
            }

            if (!var8.getPassengers().isEmpty()) {
               var5.add(var8);
            }
         }
      }

      if (!var4.isEmpty()) {
         for (ЪЮ var11 : var4) {
            var1.connection.sendPacket(new Iь(var11, ((0Ф)var11).getLeashHolder()));
         }
      }

      if (!var5.isEmpty()) {
         for (ЪЮ var12 : var5) {
            var1.connection.sendPacket(new 36(var12));
         }
      }
   }

   protected void setViewDistance(int var1) {
      int var2 = УХ.clamp(var1 + 1, 3, 64);
      if (var2 != this.viewDistance) {
         int var3 = this.viewDistance;
         this.viewDistance = var2;
         this.ticketManager.setViewDistance(this.viewDistance);
         ObjectIterator var4 = this.loadedChunks.values().iterator();

         while (var4.hasNext()) {
            Тц var5 = (Тц)var4.next();
            ъС var6 = var5.getPosition();
            Вя[] var7 = new Вя[2];
            this.getTrackingPlayers(var6, false).forEach(var4x -> {
               int var5x = func_219215_b(var6, var4x, true);
               boolean var6x = var5x <= var3;
               boolean var7x = var5x <= this.viewDistance;
               this.setChunkLoadedAtClient(var4x, var6, var7, var6x, var7x);
            });
         }
      }
   }

   private Гд func_223489_c(ГЕ var1) {
      Гд var2 = Гд.from(var1);
      var1.setManagedSectionPos(var2);
      var1.connection.sendPacket(new 8Е(var2.getSectionX(), var2.getSectionZ()));
      return var2;
   }

   private void scheduleUnloads(BooleanSupplier var1) {
      LongIterator var2 = this.unloadableChunks.iterator();

      for (int var3 = 0; var2.hasNext() && (var1.getAsBoolean() || var3 < 200 || this.unloadableChunks.size() > 2000); var2.remove()) {
         long var4 = var2.nextLong();
         Тц var6 = (Тц)this.loadedChunks.remove(var4);
         if (var6 != null) {
            this.chunksToUnload.put(var4, var6);
            this.immutableLoadedChunksDirty = true;
            var3++;
            this.scheduleSave(var4, var6);
         }
      }

      Runnable var7;
      while ((var1.getAsBoolean() || this.saveTasks.size() > 2000) && (var7 = (Runnable)this.saveTasks.poll()) != null) {
         var7.run();
      }
   }

   protected М1 getPointOfInterestManager() {
      return this.pointOfInterestManager;
   }

   public void updatePlayerPosition(ГЕ var1) {
      ObjectIterator var2 = this.entities.values().iterator();

      while (var2.hasNext()) {
         тЫ$ж var3 = (тЫ$ж)var2.next();
         if (var3.entity == var1) {
            var3.updateTrackingState(this.world.getPlayers());
         } else {
            var3.updateTrackingState(var1);
         }
      }

      int var24 = УХ.floor(var1.getPosX()) >> 4;
      int var25 = УХ.floor(var1.getPosZ()) >> 4;
      Гд var4 = var1.getManagedSectionPos();
      Гд var5 = Гд.from(var1);
      long var6 = var4.asChunkPos().asLong();
      long var8 = var5.asChunkPos().asLong();
      boolean var10 = this.playerGenerationTracker.canGeneratePlayer(var1);
      boolean var11 = this.cannotGenerateChunks(var1);
      boolean var12 = var4.asLong() != var5.asLong();
      if (var12 || var10 != var11) {
         this.func_223489_c(var1);
         if (!var10) {
            this.ticketManager.removePlayer(var4, var1);
         }

         if (!var11) {
            this.ticketManager.updatePlayerPosition(var5, var1);
         }

         if (!var10 && var11) {
            this.playerGenerationTracker.disableGeneration(var1);
         }

         if (var10 && !var11) {
            this.playerGenerationTracker.enableGeneration(var1);
         }

         if (var6 != var8) {
            this.playerGenerationTracker.updatePlayerPosition(var6, var8, var1);
         }
      }

      int var13 = var4.getSectionX();
      int var14 = var4.getSectionZ();
      if (Math.abs(var13 - var24) <= this.viewDistance * 2 && Math.abs(var14 - var25) <= this.viewDistance * 2) {
         int var27 = Math.min(var24, var13) - this.viewDistance;
         int var29 = Math.min(var25, var14) - this.viewDistance;
         int var31 = Math.max(var24, var13) + this.viewDistance;
         int var33 = Math.max(var25, var14) + this.viewDistance;

         for (int var35 = var27; var35 <= var31; var35++) {
            for (int var20 = var29; var20 <= var33; var20++) {
               ъС var21 = new ъС(var35, var20);
               boolean var22 = getChunkDistance(var21, var13, var14) <= this.viewDistance;
               boolean var23 = getChunkDistance(var21, var24, var25) <= this.viewDistance;
               this.setChunkLoadedAtClient(var1, var21, new Вя[2], var22, var23);
            }
         }
      } else {
         for (int var15 = var13 - this.viewDistance; var15 <= var13 + this.viewDistance; var15++) {
            for (int var16 = var14 - this.viewDistance; var16 <= var14 + this.viewDistance; var16++) {
               ъС var17 = new ъС(var15, var16);
               boolean var18 = true;
               boolean var19 = false;
               this.setChunkLoadedAtClient(var1, var17, new Вя[2], true, false);
            }
         }

         for (int var26 = var24 - this.viewDistance; var26 <= var24 + this.viewDistance; var26++) {
            for (int var28 = var25 - this.viewDistance; var28 <= var25 + this.viewDistance; var28++) {
               ъС var30 = new ъС(var26, var28);
               boolean var32 = false;
               boolean var34 = true;
               this.setChunkLoadedAtClient(var1, var30, new Вя[2], false, true);
            }
         }
      }
   }

   private static int getChunkDistance(ъС var0, int var1, int var2) {
      int var3 = var0.x - var1;
      int var4 = var0.z - var2;
      return Math.max(Math.abs(var3), Math.abs(var4));
   }

   public CompletableFuture func_222961_b(Тц var1) {
      return var1.func_219276_a(РМ.FULL, this).thenApplyAsync(var0 -> var0.mapLeft(var0x -> {
            Пх var1x = (Пх)var0x;
            var1x.rescheduleTicks();
            return var1x;
         }), var2 -> this.field_219265_s.enqueue(6К.func_219081_a(var1, var2)));
   }

   public CompletableFuture func_219188_b(ъС var1) {
      return this.func_219236_a(var1, 2, var0 -> РМ.FULL).thenApplyAsync(var0 -> var0.mapLeft(var0x -> (Пх)var0x.get(var0x.size() / 2)), this.mainThread);
   }

   @Override
   public void close() {
      this.field_219263_q.close();
      this.pointOfInterestManager.close();
      super.close();
   }

   private CompletableFuture chunkGenerate(Тц var1, РМ var2) {
      ъС var3 = var1.getPosition();
      CompletableFuture var4 = this.func_219236_a(var3, var2.getTaskRange(), var2x -> this.func_219205_a(var2, var2x));
      this.world.getProfiler().func_230036_c_(() -> "chunkGenerate " + var2.getName());
      return var4.thenComposeAsync(
         var4x -> (CompletionStage)var4x.map(
               var4xx -> {
                  CompletableFuture var5 = var2.doGenerationWork(
                     this.world, this.generator, this.templateManager, this.lightManager, var2xxx -> this.func_219200_b(var1), var4xx
                  );
                  this.field_219266_t.statusChanged(var3, var2);
                  return var5;
               },
               var2xx -> {
                  this.func_219209_c(var3);
                  return CompletableFuture.completedFuture(Either.right(var2xx));
               }
            ),
         var2x -> this.field_219264_r.enqueue(6К.func_219081_a(var1, var2x))
      );
   }

   private void scheduleSave(long var1, Тц var3) {
      CompletableFuture var4 = var3.func_219302_f();
      var4.thenAcceptAsync(var5 -> {
         CompletableFuture var6 = var3.func_219302_f();
         if (var6 != var4) {
            this.scheduleSave(var1, var3);
         } else if (this.chunksToUnload.remove(var1, var3) && var5 != null) {
            if (var5 instanceof Пх) {
               ((Пх)var5).setLoaded(false);
               if (Reflector.chunkEventUnloadCtor.exists()) {
                  Reflector.newInstanceBoolean(Reflector.chunkEventUnloadCtor, var5);
               }
            }

            this.chunkSave(var5);
            if (this.loadedPositions.remove(var1) && var5 instanceof Пх) {
               Пх var7 = (Пх)var5;
               this.world.onChunkUnloading(var7);
            }

            this.lightManager.updateChunkStatus(var5.getPos());
            this.lightManager.func_215588_z_();
            this.field_219266_t.statusChanged(var5.getPos(), (РМ)null);
         }
      }, this.saveTasks::add).whenComplete((var1x, var2) -> {
         if (var2 != null) {
            LOGGER.error("Failed to save chunk " + var3.getPosition(), var2);
         }
      });
   }

   private static int func_219215_b(ъС var0, ГЕ var1, boolean var2) {
      int var3;
      int var4;
      if (var2) {
         Гд var5 = var1.getManagedSectionPos();
         var3 = var5.getSectionX();
         var4 = var5.getSectionZ();
      } else {
         var3 = УХ.floor(var1.getPosX() / 16.0);
         var4 = УХ.floor(var1.getPosZ() / 16.0);
      }

      return getChunkDistance(var0, var3, var4);
   }
}
