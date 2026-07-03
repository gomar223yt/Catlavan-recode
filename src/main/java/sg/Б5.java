package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class Б5 extends ыу {
   public Stream func_241857_a(9Б var1, Random var2, ФЧ var3, цМ var4) {
      if (var2.nextInt(var3.chance / 10) == 0) {
         int var5 = var2.nextInt(16) + var4.getX();
         int var6 = var2.nextInt(16) + var4.getZ();
         int var7 = var2.nextInt(var2.nextInt(var1.func_242891_a() - 8) + 8);
         if (var7 < var1.func_242895_b() || var2.nextInt(var3.chance / 8) == 0) {
            return Stream.of(new цМ(var5, var7, var6));
         }
      }

      return Stream.empty();
   }

   public Б5(Codec var1) {
      super(var1);
   }
}
