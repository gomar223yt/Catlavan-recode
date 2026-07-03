package sg;

import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import java.util.function.Supplier;

class цХ implements Supplier {
   boolean enabled;
   Long2IntLinkedOpenHashMap packedLightCache = (Long2IntLinkedOpenHashMap)诶У.make(() -> {
      6ч var1 = new 6ч(this, 100, 0.25F);
      var1.defaultReturnValue(Integer.MAX_VALUE);
      return var1;
   });
   Long2FloatLinkedOpenHashMap brightnessCache = (Long2FloatLinkedOpenHashMap)诶У.make(() -> {
      нщ var1 = new нщ(this, 100, 0.25F);
      var1.defaultReturnValue(Float.NaN);
      return var1;
   });

   public void disable() {
      this.enabled = false;
      this.packedLightCache.clear();
      this.brightnessCache.clear();
   }

   public int getPackedLight(йщ var1, В8 var2, цМ var3) {
      long var4 = var3.toLong();
      if (this.enabled) {
         int var6 = this.packedLightCache.get(var4);
         if (var6 != Integer.MAX_VALUE) {
            return var6;
         }
      }

      int var7 = Б弟.getPackedLightmapCoords(var2, var1, var3);
      if (this.enabled) {
         if (this.packedLightCache.size() == 100) {
            this.packedLightCache.removeFirstInt();
         }

         this.packedLightCache.put(var4, var7);
      }

      return var7;
   }

   private цХ() {
   }

   public float getBrightness(йщ var1, В8 var2, цМ var3) {
      long var4 = var3.toLong();
      if (this.enabled) {
         float var6 = this.brightnessCache.get(var4);
         if (!Float.isNaN(var6)) {
            return var6;
         }
      }

      float var7 = var1.getAmbientOcclusionLightValue(var2, var3);
      if (this.enabled) {
         if (this.brightnessCache.size() == 100) {
            this.brightnessCache.removeFirstFloat();
         }

         this.brightnessCache.put(var4, var7);
      }

      return var7;
   }

   public void enable() {
      this.enabled = true;
   }
}
