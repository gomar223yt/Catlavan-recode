package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class Oя extends ыу implements Function {
   public Oя(Codec var1) {
      super(var1);
   }

   public Stream func_241857_a(9Б var1, Random var2, 7Я var3, цМ var4) {
      return var3.func_242886_a().func_242876_a(var1, var2, var4).flatMap(var3x -> var3.func_242888_b().func_242876_a(var1, var2, var3x));
   }
}
