package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class ЬЭ extends нЧ implements МЖ {
   public ЬЭ(Codec var1) {
      super(var1);
   }

   public static boolean func_236325_a_(西Б var0, Random var1, цМ var2, ьх var3, int var4, int var5) {
      Лм var6 = var0.getBlockState(var2.down()).getBlock();
      if (!var6.isIn(Еи.NYLIUM)) {
         return false;
      } else {
         int var7 = var2.getY();
         if (var7 >= 1 && var7 + 1 < 256) {
            int var8 = 0;

            for (int var9 = 0; var9 < var4 * var4; var9++) {
               цМ var10 = var2.add(var1.nextInt(var4) - var1.nextInt(var4), var1.nextInt(var5) - var1.nextInt(var5), var1.nextInt(var4) - var1.nextInt(var4));
               йщ var11 = var3.field_227268_a_.getBlockState(var1, var10);
               if (var0.isAirBlock(var10) && var10.getY() > 0 && var11.isValidPosition(var0, var10)) {
                  var0.setBlockState(var10, var11, 2);
                  var8++;
               }
            }

            return var8 > 0;
         } else {
            return false;
         }
      }
   }

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ьх var5) {
      return func_236325_a_(var1, var3, var4, var5, 8, 4);
   }
}
