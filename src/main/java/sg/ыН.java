package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Stream;

public class ыН extends аЪ implements Function {
   public ыН(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, ФЧ var2, цМ var3) {
      return var1.nextFloat() < 1.0F / (float)var2.chance ? Stream.of(var3) : Stream.empty();
   }
}
