package sg;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public final class Ы必 extends иш {
   Long2IntOpenHashMap surfaceSections;
   int minY;
   Long2ObjectOpenHashMap arrays;

   public Ы必(Long2ObjectOpenHashMap var1, Long2IntOpenHashMap var2, int var3) {
      super(var1);
      this.surfaceSections = var2;
      var2.defaultReturnValue(var3);
      this.minY = var3;
   }

   public Ы必 copy() {
      return new Ы必(this.arrays.clone(), this.surfaceSections.clone(), this.minY);
   }
}
