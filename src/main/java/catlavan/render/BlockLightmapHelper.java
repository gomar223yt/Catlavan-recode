package catlavan.render;

import com.google.gson.JsonDeserializer;
import sg.Б弟;
import sg.В8;
import sg.Чн;
import sg.йщ;
import sg.цМ;

public class BlockLightmapHelper implements JsonDeserializer {
   public static final int getPackedLight(йщ var0, В8 var1, цМ var2) {
      if (var1 instanceof WorldRegionCache) {
         WorldRegionCache var3 = (WorldRegionCache)var1;
         int[] var4 = var3.getLightData();
         int var5 = var3.getPosIndex(var2);
         if (var5 >= 0 && var5 < var4.length && var4 != null) {
            int var6 = var4[var5];
            if (var6 == -1) {
               var6 = Б弟.getPackedLightmapCoords(var1, var0, var2);
               var4[var5] = var6;
            }

            return var6;
         } else {
            return Б弟.getPackedLightmapCoords(var1, var0, var2);
         }
      } else {
         return Б弟.getPackedLightmapCoords(var1, var0, var2);
      }
   }

   public static final float getAoLight(йщ var0, В8 var1, цМ var2) {
      float var3 = var0.getAmbientOcclusionLightValue(var1, var2);
      return Чн.fixAoLightValue(var3);
   }
}
