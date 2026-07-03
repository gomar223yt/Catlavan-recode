package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class ъз extends ВЯ implements Function {
   public ъз(Codec var1) {
      super(var1);
   }

   @Override
   public Stream func_241857_a(9Б var1, Random var2, ЙO var3, цМ var4) {
      int var5 = var4.getX();
      int var6 = var4.getZ();
      int var7 = var1.func_242893_a(this.func_241858_a(var3), var5, var6);
      return var7 == 0 ? Stream.of() : Stream.of(new цМ(var5, var2.nextInt(var7 * 2), var6));
   }

   @Override
   protected 必Ч$西 func_241858_a(ЙO var1) {
      return 必Ч$西.MOTION_BLOCKING;
   }
}
