package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class 诶Е extends Ю4 {
   public 诶Е(Codec var1) {
      super(var1);
   }

   public void buildSurface(Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, а7 var14) {
      double var15 = 1У.INFO_NOISE.noiseAt((double)var4 * 0.25, (double)var5 * 0.25, false);
      if (var15 > 0.0) {
         int var17 = var4 & 15;
         int var18 = var5 & 15;
         цМ$Л var19 = new цМ$Л();

         for (int var20 = var6; var20 >= 0; var20--) {
            var19.setPos(var17, var20, var18);
            if (!var2.getBlockState(var19).isAir()) {
               if (var20 == 62 && !var2.getBlockState(var19).isIn(var10.getBlock())) {
                  var2.setBlockState(var19, var10, false);
               }
               break;
            }
         }
      }

      Ю4.DEFAULT.buildSurface(var1, var2, var3, var4, var5, var6, var7, var9, var10, var11, var12, var14);
   }
}
