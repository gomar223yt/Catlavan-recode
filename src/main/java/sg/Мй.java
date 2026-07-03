package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class Мй extends нЧ implements МЖ {
   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ЧП var5) {
      float var6 = (float)(var3.nextInt(3) + 4);

      for (int var7 = 0; var6 > 0.5F; var7--) {
         for (int var8 = УХ.floor(-var6); var8 <= УХ.ceil(var6); var8++) {
            for (int var9 = УХ.floor(-var6); var9 <= УХ.ceil(var6); var9++) {
               if ((float)(var8 * var8 + var9 * var9) <= (var6 + 1.0F) * (var6 + 1.0F)) {
                  this.setBlockState(var1, var4.add(var8, var7, var9), Рщ.END_STONE.getDefaultState());
               }
            }
         }

         var6 = (float)((double)var6 - ((double)var3.nextInt(2) + 0.5));
      }

      return true;
   }

   public Мй(Codec var1) {
      super(var1);
   }
}
