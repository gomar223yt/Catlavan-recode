package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Дп extends ыу implements Function {
   public Дп(Codec var1) {
      super(var1);
   }

   public Stream func_241857_a(9Б var1, Random var2, _т var3, цМ var4) {
      double var5 = 1У.INFO_NOISE.noiseAt((double)var4.getX() / 200.0, (double)var4.getZ() / 200.0, false);
      int var7 = var5 < var3.noiseLevel ? var3.belowNoise : var3.aboveNoise;
      return IntStream.range(0, var7).mapToObj(var1x -> var4);
   }
}
