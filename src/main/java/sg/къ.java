package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class къ extends аЪ implements Function {
   public къ(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, аэ var2, цМ var3) {
      return IntStream.range(0, var2.func_242799_a().func_242259_a(var1)).mapToObj(var1x -> var3);
   }
}
