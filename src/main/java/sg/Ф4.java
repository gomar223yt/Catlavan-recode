package sg;

import java.util.Random;
import java.util.function.BiFunction;

public class Ф4 extends Кя implements BiFunction, щй, Р西 {
   public static ии builder() {
      return builder(Ф4::new);
   }

   public мЕ doApply(мЕ var1, 9O var2) {
      Float var3 = (Float)var2.get(西т.EXPLOSION_RADIUS);
      if (var3 != null) {
         Random var4 = var2.getRandom();
         float var5 = 1.0F / var3;
         int var6 = var1.getCount();
         int var7 = 0;

         for (int var8 = 0; var8 < var6; var8++) {
            if (var4.nextFloat() <= var5) {
               var7++;
            }
         }

         var1.setCount(var7);
      }

      return var1;
   }

   @Override
   public ъш getFunctionType() {
      return Жй.EXPLOSION_DECAY;
   }

   private Ф4(_Ъ[] var1) {
      super(var1);
   }
}
