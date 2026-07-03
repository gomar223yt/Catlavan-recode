package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;

public class РМ implements Supplier {
   РМ$ф loadingWorker;
   int taskRange;
   РМ parent;
   static List STATUS_BY_RANGE;
   static РМ EMPTY;
   static РМ FULL;
   РМ$Л type;
   static IntList RANGE_BY_STATUS;
   EnumSet heightmaps;
   EnumSet PRE_FEATURES;
   EnumSet POST_FEATURES;
   РМ$ф NOOP_LOADING_WORKER;
   РМ STRUCTURE_STARTS;
   РМ STRUCTURE_REFERENCES;
   РМ BIOMES;
   РМ NOISE;
   РМ SURFACE;
   РМ CARVERS;
   РМ LIQUID_CARVERS;
   РМ FEATURES;
   РМ LIGHT;
   РМ SPAWN;
   РМ HEIGHTMAPS;
   String name;
   РМ$ж generationWorker;
   int ordinal;

   public CompletableFuture doLoadingWork(Oм var1, ЗД var2, ъ_ var3, Function var4, чы var5) {
      return this.loadingWorker.doWork(this, var1, var2, var3, var4, var5);
   }

   public int getTaskRange() {
      return this.taskRange;
   }

   public РМ getParent() {
      return this.parent;
   }

   public static РМ getStatus(int var0) {
      if (var0 >= STATUS_BY_RANGE.size()) {
         return EMPTY;
      } else {
         return var0 < 0 ? FULL : (РМ)STATUS_BY_RANGE.get(var0);
      }
   }

   private static boolean isLighted(РМ var0, чы var1) {
      return var1.getStatus().isAtLeast(var0) && var1.hasLight();
   }

   private static РМ registerSelective(String var0, РМ var1, int var2, EnumSet var3, РМ$Л var4, РМ$西 var5) {
      return register(var0, var1, var2, var3, var4, var5);
   }

   private static РМ register(String var0, РМ var1, int var2, EnumSet var3, РМ$Л var4, РМ$ж var5, РМ$ф var6) {
      return (РМ)2У.register(2У.CHUNK_STATUS, var0, new РМ(var0, var1, var2, var3, var4, var5, var6));
   }

   public static РМ byName(String var0) {
      return (РМ)2У.CHUNK_STATUS.getOrDefault(до.tryCreate(var0));
   }

   public РМ$Л getType() {
      return this.type;
   }

   public static int getDistance(РМ var0) {
      return RANGE_BY_STATUS.getInt(var0.ordinal());
   }

   public EnumSet getHeightMaps() {
      return this.heightmaps;
   }

   public static void ЧЧ() {
      PRE_FEATURES = EnumSet.of(必Ч$西.OCEAN_FLOOR_WG, 必Ч$西.WORLD_SURFACE_WG);
      POST_FEATURES = EnumSet.of(必Ч$西.OCEAN_FLOOR, 必Ч$西.WORLD_SURFACE, 必Ч$西.MOTION_BLOCKING, 必Ч$西.MOTION_BLOCKING_NO_LEAVES);
      NOOP_LOADING_WORKER = (var0, var1, var2, var3, var4, var5) -> {
         if (var5 instanceof ьI && !var5.getStatus().isAtLeast(var0)) {
            ((ьI)var5).setStatus(var0);
         }

         return CompletableFuture.completedFuture(Either.left(var5));
      };
      EMPTY = registerSelective("empty", (РМ)null, -1, PRE_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> {
      });
      STRUCTURE_STARTS = register("structure_starts", EMPTY, 0, PRE_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3, var4, var5, var6, var7) -> {
         if (!var7.getStatus().isAtLeast(var0)) {
            if (var1.getServer().func_240793_aU_().getDimensionGeneratorSettings().doesGenerateFeatures()) {
               var2.func_242707_a(var1.func_241828_r(), var1.func_241112_a_(), var7, var3, var1.getSeed());
            }

            if (var7 instanceof ьI) {
               ((ьI)var7).setStatus(var0);
            }
         }

         return CompletableFuture.completedFuture(Either.left(var7));
      });
      STRUCTURE_REFERENCES = registerSelective("structure_references", STRUCTURE_STARTS, 8, PRE_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> {
         аА var4 = new аА(var0, var2);
         var1.func_235953_a_(var4, var0.func_241112_a_().func_241464_a_(var4), var3);
      });
      BIOMES = registerSelective(
         "biomes",
         STRUCTURE_REFERENCES,
         0,
         PRE_FEATURES,
         РМ$Л.PROTOCHUNK,
         (var0, var1, var2, var3) -> var1.func_242706_a(var0.func_241828_r().getRegistry(2У.BIOME_KEY), var3)
      );
      NOISE = registerSelective("noise", BIOMES, 8, PRE_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> {
         аА var4 = new аА(var0, var2);
         var1.func_230352_b_(var4, var0.func_241112_a_().func_241464_a_(var4), var3);
      });
      SURFACE = registerSelective(
         "surface", NOISE, 0, PRE_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> var1.generateSurface(new аА(var0, var2), var3)
      );
      CARVERS = registerSelective(
         "carvers",
         SURFACE,
         0,
         PRE_FEATURES,
         РМ$Л.PROTOCHUNK,
         (var0, var1, var2, var3) -> var1.func_230350_a_(var0.getSeed(), var0.getBiomeManager(), var3, Ъ5$西.AIR)
      );
      LIQUID_CARVERS = registerSelective(
         "liquid_carvers",
         CARVERS,
         0,
         POST_FEATURES,
         РМ$Л.PROTOCHUNK,
         (var0, var1, var2, var3) -> var1.func_230350_a_(var0.getSeed(), var0.getBiomeManager(), var3, Ъ5$西.LIQUID)
      );
      FEATURES = register("features", LIQUID_CARVERS, 8, POST_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3, var4, var5, var6, var7) -> {
         ьI var8 = (ьI)var7;
         var8.setLightManager(var4);
         if (!var7.getStatus().isAtLeast(var0)) {
            必Ч.updateChunkHeightmaps(var7, EnumSet.of(必Ч$西.MOTION_BLOCKING, 必Ч$西.MOTION_BLOCKING_NO_LEAVES, 必Ч$西.OCEAN_FLOOR, 必Ч$西.WORLD_SURFACE));
            аА var9 = new аА(var1, var6);
            var2.func_230351_a_(var9, var1.func_241112_a_().func_241464_a_(var9));
            var8.setStatus(var0);
         }

         return CompletableFuture.completedFuture(Either.left(var7));
      });
      LIGHT = register(
         "light",
         FEATURES,
         1,
         POST_FEATURES,
         РМ$Л.PROTOCHUNK,
         (var0, var1, var2, var3, var4, var5, var6, var7) -> lightChunk(var0, var4, var7),
         (var0, var1, var2, var3, var4, var5) -> lightChunk(var0, var3, var5)
      );
      SPAWN = registerSelective("spawn", LIGHT, 0, POST_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> var1.func_230354_a_(new аА(var0, var2)));
      HEIGHTMAPS = registerSelective("heightmaps", SPAWN, 0, POST_FEATURES, РМ$Л.PROTOCHUNK, (var0, var1, var2, var3) -> {
      });
      FULL = register(
         "full",
         HEIGHTMAPS,
         0,
         POST_FEATURES,
         РМ$Л.LEVELCHUNK,
         (var0, var1, var2, var3, var4, var5, var6, var7) -> (CompletableFuture)var5.apply(var7),
         (var0, var1, var2, var3, var4, var5) -> (CompletableFuture)var4.apply(var5)
      );
      STATUS_BY_RANGE = ImmutableList.of(
         FULL,
         FEATURES,
         LIQUID_CARVERS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS,
         STRUCTURE_STARTS
      );
      RANGE_BY_STATUS = (IntList)诶У.make(new IntArrayList(getAll().size()), var0 -> {
         int var1 = 0;

         for (int var2 = getAll().size() - 1; var2 >= 0; var2--) {
            while (var1 + 1 < STATUS_BY_RANGE.size() && var2 <= ((РМ)STATUS_BY_RANGE.get(var1 + 1)).ordinal()) {
               var1++;
            }

            var0.add(0, var1);
         }
      });
   }

   public boolean isAtLeast(РМ var1) {
      return this.ordinal() >= var1.ordinal();
   }

   РМ(String var1, РМ var2, int var3, EnumSet var4, РМ$Л var5, РМ$ж var6, РМ$ф var7) {
      this.name = var1;
      this.parent = var2 == null ? this : var2;
      this.generationWorker = var6;
      this.loadingWorker = var7;
      this.taskRange = var3;
      this.type = var5;
      this.heightmaps = var4;
      this.ordinal = var2 == null ? 0 : var2.ordinal() + 1;
   }

   private static РМ register(String var0, РМ var1, int var2, EnumSet var3, РМ$Л var4, РМ$ж var5) {
      return register(var0, var1, var2, var3, var4, var5, NOOP_LOADING_WORKER);
   }

   private static CompletableFuture lightChunk(РМ var0, ъ_ var1, чы var2) {
      boolean var3 = isLighted(var0, var2);
      if (!var2.getStatus().isAtLeast(var0)) {
         ((ьI)var2).setStatus(var0);
      }

      return var1.lightChunk(var2, var3).thenApply(Either::left);
   }

   @Override
   public String toString() {
      return 2У.CHUNK_STATUS.getKey(this).toString();
   }

   public int ordinal() {
      return this.ordinal;
   }

   public static List getAll() {
      ArrayList var0 = Lists.newArrayList();

      РМ var1;
      for (var1 = FULL; var1.getParent() != var1; var1 = var1.getParent()) {
         var0.add(var1);
      }

      var0.add(var1);
      Collections.reverse(var0);
      return var0;
   }

   public CompletableFuture doGenerationWork(Oм var1, Га var2, ЗД var3, ъ_ var4, Function var5, List var6) {
      return this.generationWorker.doWork(this, var1, var2, var3, var4, var5, var6, (чы)var6.get(var6.size() / 2));
   }

   public static int maxDistance() {
      return STATUS_BY_RANGE.size();
   }

   public String getName() {
      return this.name;
   }
}
