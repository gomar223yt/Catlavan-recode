package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class _弟 implements Function {
   static int MAX_LOADED_LEVELS = 78;
   List chunkPriorityQueue = IntStream.range(0, MAX_LOADED_LEVELS).mapToObj(var0 -> new Long2ObjectLinkedOpenHashMap()).collect(Collectors.toList());
   int maxLoaded = MAX_LOADED_LEVELS;
   LongSet loadedChunks = new LongOpenHashSet();
   String queueName;
   int priority;

   private Runnable func_219418_a(long var1) {
      return () -> this.loadedChunks.add(var1);
   }

   protected void func_219407_a(int var1, ъС var2, int var3) {
      if (var1 < MAX_LOADED_LEVELS) {
         Long2ObjectLinkedOpenHashMap var4 = (Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(var1);
         List var5 = (List)var4.remove(var2.asLong());
         if (var1 == this.maxLoaded) {
            while (this.maxLoaded < MAX_LOADED_LEVELS && ((Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(this.maxLoaded)).isEmpty()) {
               this.maxLoaded++;
            }
         }

         if (var5 != null && !var5.isEmpty()) {
            ((List)((Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(var3)).computeIfAbsent(var2.asLong(), var0 -> Lists.newArrayList())).addAll(var5);
            this.maxLoaded = Math.min(this.maxLoaded, var3);
         }
      }
   }

   public static void _щ/* $VF was: 6щ*/() {
      MAX_LOADED_LEVELS = тЫ.MAX_LOADED_LEVEL + 2 + 32;
   }

   LongSet getLoadedChunks() {
      return new LongOpenHashSet(this.loadedChunks);
   }

   @Override
   public String toString() {
      return this.queueName + " " + this.maxLoaded + "...";
   }

   public Stream func_219417_a() {
      if (this.loadedChunks.size() >= this.priority) {
         return null;
      } else if (this.maxLoaded >= MAX_LOADED_LEVELS) {
         return null;
      } else {
         int var1 = this.maxLoaded;
         Long2ObjectLinkedOpenHashMap var2 = (Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(var1);
         long var3 = var2.firstLongKey();
         List var5 = (List)var2.removeFirst();

         while (this.maxLoaded < MAX_LOADED_LEVELS && ((Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(this.maxLoaded)).isEmpty()) {
            this.maxLoaded++;
         }

         return var5.stream().map(var3x -> var3x.<Either>map(Either::left).orElseGet(() -> Either.right(this.func_219418_a(var3))));
      }
   }

   protected void clearChunkFromQueue(long var1, boolean var3) {
      for (Long2ObjectLinkedOpenHashMap var5 : this.chunkPriorityQueue) {
         List var6 = (List)var5.get(var1);
         if (var6 != null) {
            if (var3) {
               var6.clear();
            } else {
               var6.removeIf(var0 -> !var0.isPresent());
            }

            if (var6.isEmpty()) {
               var5.remove(var1);
            }
         }
      }

      while (this.maxLoaded < MAX_LOADED_LEVELS && ((Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(this.maxLoaded)).isEmpty()) {
         this.maxLoaded++;
      }

      this.loadedChunks.remove(var1);
   }

   public _弟(String var1, int var2) {
      this.queueName = var1;
      this.priority = var2;
   }

   protected void addTaskToChunk(Optional var1, long var2, int var4) {
      ((List)((Long2ObjectLinkedOpenHashMap)this.chunkPriorityQueue.get(var4)).computeIfAbsent(var2, var0 -> Lists.newArrayList())).add(var1);
      this.maxLoaded = Math.min(this.maxLoaded, var4);
   }
}
