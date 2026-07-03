package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.Stream;

public class ЙЧ extends ыу {
   public Stream func_241857_a(9Б var1, Random var2, 45 var3, цМ var4) {
      int var5 = var1.func_242895_b();
      int var6 = var5 - 5 + var2.nextInt(10);
      return Stream.of(new цМ(var4.getX(), var6, var4.getZ()));
   }

   public ЙЧ(Codec var1) {
      super(var1);
   }
}
