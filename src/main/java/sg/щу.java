package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class щу implements Supplier {
   ReentrantReadWriteLock lock;
   Long2ObjectLinkedOpenHashMap cache;
   ThreadLocal threadCacheEntry = ThreadLocal.withInitial(() -> new еР());

   public void invalidateAll() {
      this.lock.writeLock().lock();
      this.cache.clear();
      this.lock.writeLock().unlock();
   }

   public щу() {
      this.cache = new Long2ObjectLinkedOpenHashMap(256, 0.25F);
      this.lock = new ReentrantReadWriteLock();
   }

   public void invalidateChunk(int var1, int var2) {
      this.lock.writeLock().lock();

      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            long var5 = ъС.asLong(var1 + var3, var2 + var4);
            this.cache.remove(var5);
         }
      }

      this.lock.writeLock().unlock();
   }

   private int[] getChunkCache(int var1, int var2) {
      long var3 = ъС.asLong(var1, var2);
      this.lock.readLock().lock();
      int[] var5 = (int[])this.cache.get(var3);
      this.lock.readLock().unlock();
      if (var5 != null) {
         return var5;
      } else {
         int[] var6 = new int[256];
         Arrays.fill(var6, -1);
         this.lock.writeLock().lock();
         if (this.cache.size() >= 256) {
            this.cache.removeFirst();
         }

         this.cache.put(var3, var6);
         this.lock.writeLock().unlock();
         return var6;
      }
   }

   public int getColor(цМ var1, IntSupplier var2) {
      int var3 = var1.getX() >> 4;
      int var4 = var1.getZ() >> 4;
      еР var5 = (еР)this.threadCacheEntry.get();
      if (var5.chunkX != var3 || var5.chunkZ != var4) {
         var5.chunkX = var3;
         var5.chunkZ = var4;
         var5.colorCache = this.getChunkCache(var3, var4);
      }

      int var6 = var1.getX() & 15;
      int var7 = var1.getZ() & 15;
      int var8 = var7 << 4 | var6;
      int var9 = var5.colorCache[var8];
      if (var9 != -1) {
         return var9;
      } else {
         int var10 = var2.getAsInt();
         var5.colorCache[var8] = var10;
         return var10;
      }
   }
}
