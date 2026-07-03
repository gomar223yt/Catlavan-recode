package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public abstract class иш implements жА, Бй {
   long[] recentPositions = new long[2];
   1Ъ[] recentArrays = new 1Ъ[2];
   Long2ObjectOpenHashMap arrays;
   boolean useCaching;

   public void invalidateCaches() {
      for (int var1 = 0; var1 < 2; var1++) {
         this.recentPositions[var1] = Long.MAX_VALUE;
         this.recentArrays[var1] = null;
      }
   }

   public 1Ъ removeArray(long var1) {
      return (1Ъ)this.arrays.remove(var1);
   }

   protected иш(Long2ObjectOpenHashMap var1) {
      this.arrays = var1;
      this.invalidateCaches();
      this.useCaching = true;
   }

   public void disableCaching() {
      this.useCaching = false;
   }

   public void copyArray(long var1) {
      this.arrays.put(var1, ((1Ъ)this.arrays.get(var1)).copy());
      this.invalidateCaches();
   }

   public void setArray(long var1, 1Ъ var3) {
      this.arrays.put(var1, var3);
   }

   public abstract иш copy();

   public 1Ъ getArray(long var1) {
      if (this.useCaching) {
         for (int var3 = 0; var3 < 2; var3++) {
            if (var1 == this.recentPositions[var3]) {
               return this.recentArrays[var3];
            }
         }
      }

      1Ъ var5 = (1Ъ)this.arrays.get(var1);
      if (var5 == null) {
         return null;
      } else {
         if (this.useCaching) {
            for (int var4 = 1; var4 > 0; var4--) {
               this.recentPositions[var4] = this.recentPositions[var4 - 1];
               this.recentArrays[var4] = this.recentArrays[var4 - 1];
            }

            this.recentPositions[0] = var1;
            this.recentArrays[0] = var5;
         }

         return var5;
      }
   }

   public boolean hasArray(long var1) {
      return this.arrays.containsKey(var1);
   }
}
