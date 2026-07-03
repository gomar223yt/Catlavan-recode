package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class 7Л extends ВЯ implements Function {
   public _Л/* $VF was: 7Л*/(Codec var1) {
      super(var1);
   }

   protected 必Ч$西 func_241858_a(45 var1) {
      return 必Ч$西.MOTION_BLOCKING;
   }

   public Stream func_241857_a(9Б var1, Random var2, 45 var3, цМ var4) {
      return IntStream.range(0, 16).mapToObj(var5 -> {
         int var6 = var5 / 4;
         int var7 = var5 % 4;
         int var8 = var6 * 4 + 1 + var2.nextInt(3) + var4.getX();
         int var9 = var7 * 4 + 1 + var2.nextInt(3) + var4.getZ();
         int var10 = var1.func_242893_a(this.func_241858_a(var3), var8, var9);
         return new цМ(var8, var10, var9);
      });
   }
}
