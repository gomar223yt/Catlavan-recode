package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class лл extends Ю4 {
   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      if (var7 < -1.0 || var7 > 2.0) {
         Ю4.DEFAULT.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var11, var12, Ю4.GRAVEL_CONFIG);
      } else if (var7 > 1.0) {
         Ю4.DEFAULT.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var11, var12, Ю4.STONE_STONE_GRAVEL_CONFIG);
      } else {
         Ю4.DEFAULT.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var11, var12, Ю4.GRASS_DIRT_GRAVEL_CONFIG);
      }
   }

   public лл(Codec var1) {
      super(var1);
   }
}
