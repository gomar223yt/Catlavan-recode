package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class ЕЗ extends ыу implements Function {
   public ЕЗ(Codec var1) {
      super(var1);
   }

   public Stream func_241857_a(9Б var1, Random var2, 45 var3, цМ var4) {
      if (var2.nextInt(700) == 0) {
         int var5 = var2.nextInt(16) + var4.getX();
         int var6 = var2.nextInt(16) + var4.getZ();
         int var7 = var1.func_242893_a(必Ч$西.MOTION_BLOCKING, var5, var6);
         if (var7 > 0) {
            int var8 = var7 + 3 + var2.nextInt(7);
            return Stream.of(new цМ(var5, var8, var6));
         }
      }

      return Stream.empty();
   }
}
