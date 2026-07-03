package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class юй extends аЪ implements Function {
   public юй(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, ЩВ var2, цМ var3) {
      double var4 = 1У.INFO_NOISE.noiseAt((double)var3.getX() / var2.noiseFactor, (double)var3.getZ() / var2.noiseFactor, false);
      int var6 = (int)Math.ceil((var4 + var2.noiseOffset) * (double)var2.noiseToCountRatio);
      return IntStream.range(0, var6).mapToObj(var1x -> var3);
   }
}
