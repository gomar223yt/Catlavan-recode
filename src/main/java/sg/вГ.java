package sg;

import catlavan.render.EmissiveTextureManager;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;

public class вГ implements 9З {
   public Int2IntFunction func_225538_a_(ев var1) {
      return var0 -> var0;
   }

   public Int2IntFunction func_225539_a_(ев var1, ев var2) {
      return var2x -> {
         if (EmissiveTextureManager.isRenderingEmissivePass()) {
            return 4Щ.MAX_BRIGHTNESS;
         } else {
            int var3 = Б弟.getCombinedLight(var1.getWorld(), var1.getPos());
            int var4 = Б弟.getCombinedLight(var2.getWorld(), var2.getPos());
            int var5 = 4Щ.getLightBlock(var3);
            int var6 = 4Щ.getLightBlock(var4);
            int var7 = 4Щ.getLightSky(var3);
            int var8 = 4Щ.getLightSky(var4);
            return 4Щ.packLight(Math.max(var5, var6), Math.max(var7, var8));
         }
      };
   }

   public Int2IntFunction func_225537_b_() {
      return var0 -> var0;
   }
}
