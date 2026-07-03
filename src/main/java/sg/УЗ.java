package sg;

import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;

public final class УЗ implements 9ч {
   Long2IntLinkedOpenHashMap cachedValues;
   П5 pixelTransformer;
   int maxCacheSize;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int getValue(int var1, int var2) {
      long var3 = ъС.asLong(var1, var2);
      Long2IntLinkedOpenHashMap var5 = this.cachedValues;
      synchronized (this.cachedValues){} // $VF: monitorenter 
      int var6 = this.cachedValues.get(var3);
      if (var6 != Integer.MIN_VALUE) {
         // $VF: monitorexit
         return var6;
      } else {
         int var7 = this.pixelTransformer.apply(var1, var2);
         this.cachedValues.put(var3, var7);
         if (this.cachedValues.size() > this.maxCacheSize) {
            for (int var8 = 0; var8 < this.maxCacheSize / 16; var8++) {
               this.cachedValues.removeFirstInt();
            }
         }

         // $VF: monitorexit
         return var7;
      }
   }

   public УЗ(Long2IntLinkedOpenHashMap var1, int var2, П5 var3) {
      this.cachedValues = var1;
      this.maxCacheSize = var2;
      this.pixelTransformer = var3;
   }

   public int getmaxCacheSize() {
      return this.maxCacheSize;
   }
}
