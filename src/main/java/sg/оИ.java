package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class оИ extends аЪ {
   public Stream getPositions(Random var1, аэ var2, цМ var3) {
      return IntStream.range(0, var1.nextInt(var1.nextInt(var2.func_242799_a().func_242259_a(var1)) + 1)).mapToObj(var2x -> {
         int var3x = var1.nextInt(16) + var3.getX();
         int var4 = var1.nextInt(16) + var3.getZ();
         int var5 = var1.nextInt(120) + 4;
         return new цМ(var3x, var5, var4);
      });
   }

   public оИ(Codec var1) {
      super(var1);
   }
}
