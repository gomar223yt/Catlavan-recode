package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class _9 extends нЧ implements МЖ {
   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ит var5) {
      for (ыТ var7 : var5.features) {
         if (var3.nextFloat() < var7.chance) {
            return var7.func_242787_a(var1, var2, var3, var4);
         }
      }

      return ((ьу)var5.defaultFeature.get()).func_242765_a(var1, var2, var3, var4);
   }

   public _9(Codec var1) {
      super(var1);
   }
}
