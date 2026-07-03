package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ви extends аЪ implements Function {
   public ви(Codec var1) {
      super(var1);
   }

   public Stream getPositions(Random var1, 6l var2, цМ var3) {
      int var4 = var2.count + (var1.nextFloat() < var2.extraChance ? var2.extraCount : 0);
      return IntStream.range(0, var4).mapToObj(var1x -> var3);
   }
}
